package io.github.samiblog.codefive

import android.app.Application
import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.content.edit
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import java.time.LocalDate
import kotlin.random.Random
import kotlinx.coroutines.launch

enum class Screen { TODAY, CARDS, QUIZZES, STUDY, STUDY_DONE, BROWSE, QUIZ, QUIZ_DONE }

/** 카드 목록에서 골라 보는 방법 */
enum class CardFilter(val label: String) { ALL("전체"), CONFUSED("헷갈린 카드"), LACKS("없는 기능") }

/** 폰을 접거나 펴서 화면이 다시 만들어져도 이 객체는 남으므로, 보던 카드와 풀던 문제가 그대로 이어진다. */
class StudyModel(app: Application) : AndroidViewModel(app) {
    private val prefs = app.getSharedPreferences("study", Context.MODE_PRIVATE)

    private val store = CardStore(app)

    /** 지금 쓰는 카드 한 벌 */
    var deck by mutableStateOf(store.load())
        private set
    val cards get() = deck.cards
    val topics get() = deck.topics
    val quizzes get() = deck.quizzes
    private val ids get() = deck.ids

    var study by mutableStateOf(decodeStudy(prefs.getString(STUDY, "").orEmpty(), ids))
        private set
    var quizLog by mutableStateOf(decodeQuiz(prefs.getString(QUIZ, "").orEmpty(), deck.quizById.keys))
        private set
    var today by mutableStateOf(LocalDate.now().toEpochDay())
        private set
    var screen by mutableStateOf(Screen.TODAY)
        private set

    /** 카드를 덮고 돌아갈 화면 */
    private var browseFrom = Screen.CARDS

    /** 목록에서 연 카드들과, 그 가운데 지금 보는 자리 */
    var browseCards by mutableStateOf(cards)
        private set
    var browseIndex by mutableStateOf(0)
        private set

    var filter by mutableStateOf(CardFilter.ALL)
    var openTopics by mutableStateOf(setOf(cards.first().topic))
        private set
    var quizScope by mutableStateOf(SCOPE_ALL)

    /** 접은 화면에서 코드 전체를 보고 있는 언어. null이면 핵심 다섯 줄을 본다. */
    var openLang by mutableStateOf<Lang?>(null)

    /** 펼친 화면에서 견주는 두 언어. 오른쪽을 고르지 않았으면 null이고, 가린 언어나 JavaScript를 보여 준다. */
    var leftLang by mutableStateOf(Lang.PYTHON)
        private set
    var rightLang by mutableStateOf<Lang?>(null)
        private set

    /** 새 카드를 확인한 기록 */
    var checkup by mutableStateOf(decodeCheckup(prefs.getString(CHECKUP, "").orEmpty()))
        private set
    var checking by mutableStateOf(false)
        private set

    /** 단추를 눌러 확인한 결과. 저절로 확인한 것은 알리지 않는다. */
    var checkResult by mutableStateOf("")
        private set
    private var waiting: Deck? = store.waiting(deck.version)
    private var triedAt = 0L

    init {
        useWaiting()
    }

    val dueCount get() = dueIds(ids, study, today).size
    val newCount get() = newIds(ids, study).size
    val nextDue get() = study.records.filterKeys { it in ids }.values.minOfOrNull { it.due }

    /** 오늘 볼 카드: 보던 묶음의 남은 카드, 없으면 새로 시작할 묶음 */
    val upNext: List<Card>
        get() = (study.session?.let { it.ids.drop(it.index) } ?: startSession(ids, study, today)?.ids).orEmpty().map(::card)

    fun card(id: String) = cards.first { it.id == id }

    fun quiz(id: String) = deck.quizById.getValue(id)

    fun refreshToday() {
        today = LocalDate.now().toEpochDay()
    }

    /** 앱을 열거나 첫 화면으로 돌아올 때 부른다. 마지막 확인에서 반나절이 지났을 때만, 조용히 확인한다. */
    fun checkQuietly() {
        val now = System.currentTimeMillis()
        if (now - checkup.at in 0 until CHECK_EVERY || now - triedAt in 0 until RETRY_AFTER) return
        checkCards(asked = false)
    }

    fun checkCards(asked: Boolean) {
        if (checking) return
        checking = true
        checkResult = ""
        triedAt = System.currentTimeMillis()
        viewModelScope.launch {
            val got = store.fetch(maxOf(deck.version, waiting?.version ?: 0))
            checking = false
            if (got != Fetched.Failed) saveCheckup(checkup.copy(at = triedAt, needsApp = got == Fetched.NeedsApp))
            if (got is Fetched.New) {
                waiting = got.deck
                useWaiting()
            }
            if (asked) {
                checkResult = when (got) {
                    is Fetched.New -> "새 카드를 받았습니다."
                    Fetched.Same -> "이미 가장 새 카드입니다."
                    Fetched.NeedsApp -> ""
                    Fetched.Failed -> "지금은 확인하지 못했습니다. 폰에 있는 카드는 그대로 볼 수 있습니다."
                }
            }
        }
    }

    /** 받아 둔 카드로 바꾼다. 카드나 퀴즈를 보는 동안에는 바꾸지 않고, 학습 기록은 건드리지 않는다. */
    private fun useWaiting() {
        val next = waiting ?: return
        if (screen != Screen.TODAY && screen != Screen.CARDS && screen != Screen.QUIZZES) return
        val old = deck
        val run = carryRun(quizLog.run, old, next)
        if (run != quizLog.run) saveQuiz(quizLog.copy(run = run))
        store.accept()
        waiting = null
        deck = next
        study = decodeStudy(encodeStudy(study), next.ids)
        browseCards = next.cards
        browseIndex = 0
        val day = LocalDate.now().toEpochDay()
        val before = checkup.news.takeIf { checkup.newsDay == day } ?: News(0, 0)
        val news = newsBetween(old, next)
        saveCheckup(checkup.copy(newsDay = day, news = News(before.added + news.added, before.changed + news.changed)))
    }

    fun startOrResume() {
        refreshToday()
        if (study.session == null) save(study.copy(session = startSession(ids, study, today)))
        resetLangs()
        screen = if (study.session == null) Screen.TODAY else Screen.STUDY
    }

    fun advance(stage: Stage) {
        val session = study.session ?: return
        openLang = null
        if (stage == Stage.GUESS) rightLang = null
        save(study.copy(session = session.copy(stage = stage)))
    }

    fun mark(known: Boolean) {
        refreshToday()
        resetLangs()
        save(study.mark(known, today))
        if (study.session == null) screen = Screen.STUDY_DONE
    }

    fun filtered(topicCards: List<Card>): List<Card> = when (filter) {
        CardFilter.ALL -> topicCards
        CardFilter.CONFUSED -> topicCards.filter { study.records[it.id]?.level == 0 }
        CardFilter.LACKS -> topicCards.filter { it.lacks.isNotEmpty() }
    }

    fun toggle(topic: String) {
        openTopics = if (topic in openTopics) openTopics - topic else openTopics + topic
    }

    fun open(card: Card, among: List<Card>) {
        resetLangs()
        browseFrom = screen
        browseCards = among
        browseIndex = among.indexOf(card)
        screen = Screen.BROWSE
    }

    fun browse(index: Int) {
        if (index == browseIndex) return
        openLang = null
        browseIndex = index.coerceIn(browseCards.indices)
    }

    /** 한쪽에서 다른 쪽이 보여 주는 언어를 고르면 둘을 맞바꾼다. */
    fun compare(left: Boolean, lang: Lang, shownRight: Lang) {
        if (left) {
            rightLang = if (lang == shownRight) leftLang else shownRight
            leftLang = lang
        } else {
            if (lang == leftLang) leftLang = shownRight
            rightLang = lang
        }
    }

    fun quizzesIn(scope: String): List<Quiz> = when (scope) {
        SCOPE_ALL -> quizzes
        SCOPE_SEEN -> quizzes.filter { it.cardId in study.records }
        SCOPE_MISSED -> missedIds(quizLog).let { missed -> quizzes.filter { it.id in missed } }
        else -> topics[scope].orEmpty().flatMap { it.quizzes }
    }

    fun startQuiz(from: List<Quiz> = quizzesIn(quizScope)) {
        val run = startRun(from, quizLog, Random.nextInt(1, 1_000_000)) ?: return
        saveQuiz(quizLog.copy(run = run))
        screen = Screen.QUIZ
    }

    fun resumeQuiz() {
        if (quizLog.run != null) screen = Screen.QUIZ
    }

    fun answer(choice: Int) {
        val run = quizLog.run ?: return
        val quiz = quiz(run.currentId)
        saveQuiz(quizLog.pick(choice, options(quiz, run.seed).getOrNull(choice) == quiz.answer))
    }

    fun nextQuiz() {
        val run = quizLog.run ?: return
        if (run.isLast) {
            screen = Screen.QUIZ_DONE
        } else {
            saveQuiz(quizLog.copy(run = run.copy(index = run.index + 1, picked = null)))
        }
    }

    fun go(tab: Screen) {
        openLang = null
        checkResult = ""
        if (screen == Screen.QUIZ_DONE) saveQuiz(quizLog.copy(run = null))
        screen = tab
        useWaiting()
        checkQuietly()
    }

    /** 접은 화면에서 코드 전체를 보고 있었으면 핵심 줄로, 아니면 들어온 화면으로 돌아간다. */
    fun back(wide: Boolean) = when {
        openLang != null && !wide -> openLang = null
        screen == Screen.BROWSE -> {
            openLang = null
            screen = browseFrom
            useWaiting()
        }
        screen == Screen.QUIZ || screen == Screen.QUIZ_DONE -> go(Screen.QUIZZES)
        else -> go(Screen.TODAY)
    }

    private fun resetLangs() {
        openLang = null
        leftLang = Lang.PYTHON
        rightLang = null
    }

    private fun save(next: Study) {
        study = next
        prefs.edit(commit = true) { putString(STUDY, encodeStudy(next)) }
    }

    private fun saveQuiz(next: QuizLog) {
        quizLog = next
        prefs.edit(commit = true) { putString(QUIZ, encodeQuiz(next)) }
    }

    private fun saveCheckup(next: Checkup) {
        checkup = next
        prefs.edit(commit = true) { putString(CHECKUP, encodeCheckup(next)) }
    }

    private companion object {
        /** 첫 판부터 쓰던 이름이라 바꾸지 않는다. 퀴즈 기록은 따로 둔다. */
        const val STUDY = "study"
        const val QUIZ = "quiz"
        const val CHECKUP = "cards"
        const val CHECK_EVERY = 12 * 60 * 60 * 1000L
        const val RETRY_AFTER = 5 * 60 * 1000L
    }
}
