package io.github.samiblog.codefive

import java.nio.ByteBuffer
import java.nio.charset.CodingErrorAction
import java.security.MessageDigest
import java.time.LocalDate

/** 이 앱이 읽는 카드 묶음의 형식. 카드에 이 앱이 모르는 것을 더할 때는 숫자를 올리고 다른 주소로 내보낸다. */
const val BUNDLE_FORMAT = 2
private const val BUNDLE_NAME = "code-five-cards"
private const val FILE_MARK = "==> "

/** 카드 한 벌. [version]은 카드를 고칠 때마다 커지고, [date]는 그날이다. */
class Deck(val version: Int, val date: LocalDate, all: List<Card>, allLessons: List<Lesson> = emptyList()) {
    val cards = all.inTopicOrder()
    val ids = cards.map { it.id }
    val topics: Map<String, List<Card>> = cards.groupBy { it.topic }
    val cardById = cards.associateBy { it.id }
    val lessons: Map<Lang, List<Lesson>> =
        Lang.entries.associateWith { lang -> allLessons.filter { it.lang == lang }.sortedBy { it.number } }
    val lessonById = allLessons.associateBy { it.id }
    val quizzes = cards.flatMap { it.quizzes } + lessons.values.flatten().flatMap { it.quizzes }
    val quizById = quizzes.associateBy { it.id }
}

/** 받은 묶음을 읽은 결과 */
sealed interface Reading {
    class Good(val deck: Deck) : Reading

    /** 멀쩡하지만 이 앱보다 새로운 형식이다. */
    data object TooNew : Reading

    /** 중간에 끊겼거나, 카드 묶음이 아니거나, 앱이 그릴 수 없는 카드가 있다. */
    class Broken(val why: String) : Reading
}

/**
 * 받은 묶음을 끝까지 확인하며 읽는다. 카드 한 장이라도 이상하면 묶음을 통째로 쓰지 않는다.
 * 카드는 화면에 그리는 글일 뿐이고, 이 안의 어떤 것도 실행하거나 열지 않는다.
 */
fun readBundle(bytes: ByteArray): Reading = try {
    val text = Charsets.UTF_8.newDecoder().onMalformedInput(CodingErrorAction.REPORT).decode(ByteBuffer.wrap(bytes)).toString()
    val first = text.substringBefore("\n").split(" ")
    check(first.size == 2 && first[0] == BUNDLE_NAME) { "카드 묶음이 아님" }
    if (first[1].toInt() > BUNDLE_FORMAT) Reading.TooNew else Reading.Good(readDeck(text))
} catch (e: Exception) {
    Reading.Broken(e.message ?: e.javaClass.simpleName)
} catch (e: StackOverflowError) {
    Reading.Broken("너무 복잡한 글")
}

private fun readDeck(text: String): Deck {
    val at = text.lastIndexOf("sha256 ")
    check(at > 0 && text[at - 1] == '\n') { "끝이 잘림" }
    val body = text.substring(0, at)
    val sum = MessageDigest.getInstance("SHA-256").digest(body.toByteArray()).joinToString("") { "%02x".format(it) }
    check(text.substring(at) == "sha256 $sum\n") { "받은 내용이 올린 것과 다름" }

    val lines = body.split("\n").dropLast(1)
    val start = lines.indexOfFirst { it.startsWith(FILE_MARK) }
    val head = lines.subList(1, start).associate { it.substringBefore(" ") to it.substringAfter(" ") }
    val files = mutableListOf<Pair<String, MutableList<String>>>()
    for (line in lines.drop(start)) {
        if (line.startsWith(FILE_MARK)) files += line.removePrefix(FILE_MARK) to mutableListOf() else files.last().second += line
    }
    val (lessonFiles, cardFiles) = files.partition { "/" in it.first }
    check(cardFiles.size == head.getValue("cards").toInt()) { "카드 수가 다름" }
    check(lessonFiles.size == head.getValue("lessons").toInt()) { "과정 수가 다름" }
    fun <T> read(file: Pair<String, List<String>>, how: (String, String) -> T): T = try {
        how(file.first, file.second.joinToString("\n"))
    } catch (e: Exception) {
        throw IllegalStateException("${file.first}: ${e.message}")
    }
    val cards = cardFiles.map { file ->
        read(file) { name, content -> checkLines(content); parseCard(name, content).also { checkCard(name, it) } }
    }
    val lessons = lessonFiles.map { file ->
        read(file) { name, content -> parseLesson(name, content).also { checkLesson(name, content, it) } }
    }
    val deck = Deck(head.getValue("version").toInt(), LocalDate.parse(head.getValue("date")), cards, lessons)
    check(deck.version > 0 && deck.cards.isNotEmpty()) { "빈 묶음" }
    check(deck.ids.toSet().size == cards.size && cards.map { it.number }.toSet().size == cards.size) { "같은 카드가 둘" }
    check(deck.lessonById.size == lessons.size && deck.lessons.values.all { it.isNotEmpty() }) { "같은 과정이 둘이거나, 과정이 없는 언어" }
    check(lessons.all { deck.cardById.keys.containsAll(it.related) }) { "없는 카드를 견주는 과정" }
    check(deck.quizById.size == deck.quizzes.size) { "같은 퀴즈가 둘" }
    return deck
}

private val FILE_NAME = Regex("""\d{2,4}-[a-z0-9]+(-[a-z0-9]+)*\.md""")
private val SECTIONS = Lang.entries.map { it.label } + listOf("출력", "눈여겨볼 차이", "퀴즈")
private const val MAX_LINE = 400

fun checkText(index: Int, line: String) =
    check(line.length <= MAX_LINE && line.none { it.isISOControl() && it != '\t' }) { "${index + 1}번째 줄이 너무 길거나 읽을 수 없음" }

/** 이 앱이 모르는 줄이 있으면 새로운 쓰임일 수 있으니, 빼고 보여 주지 않고 거절한다. */
private fun checkLines(text: String) {
    var section = ""
    var fence = false
    var detail = false
    val seen = mutableSetOf<String>()
    for ((i, line) in text.split("\n").withIndex()) {
        checkText(i, line)
        val known = when {
            fence -> true.also { if (line == "```") fence = false }
            line.isBlank() -> true
            line.startsWith("```") -> (section.isNotEmpty() && section != "눈여겨볼 차이").also { fence = true }
            line == DETAIL_HEAD -> (!detail && Lang.entries.any { it.label == section }).also { detail = true }
            line.startsWith("### ") -> section == "퀴즈"
            line.startsWith("## ") -> line.removePrefix("## ").let { section = it; detail = false; it in SECTIONS && seen.add(it) }
            line.startsWith("# ") -> i == 0
            section.isEmpty() -> Regex("- (번호|주제|하는 일): .+").matches(line)
            section == "퀴즈" -> Regex("- (물음|답|보기|풀이): .+").matches(line)
            section == "눈여겨볼 차이" || detail -> Regex("""- \*\*[^*]+\*\* .+""").matches(line)
            section == "출력" -> false
            else -> Regex("- (핵심|가릴 곳|없음): .+").matches(line)
        }
        check(known) { "${i + 1}번째 줄을 알 수 없음" }
    }
    check(!fence && seen.size == SECTIONS.size) { "빠진 부분이 있음" }
}

/** 화면에 그릴 때 하는 일을 미리 해 보고, 기록과 채점에 쓰는 값이 온전한지 본다. */
private fun checkCard(name: String, card: Card) {
    check(FILE_NAME.matches(name)) { "파일 이름" }
    check(card.number > 0 && listOf(card.title, card.topic, card.task, card.output).all { it.isNotBlank() }) { "빈 항목" }
    check(card.topic !in listOf(SCOPE_ALL, SCOPE_SEEN, SCOPE_MISSED) + Lang.entries.map { it.label } && card.notes.isNotEmpty()) { "주제나 설명" }
    for ((lang, sample) in card.samples) {
        check(sample.code.split("\n").count { it.trim() == sample.key } == 1) { "${lang.label} 핵심" }
        check(if (lang == Lang.PYTHON) sample.hide.isEmpty() else sample.key.split(sample.hide).size == 2) { "${lang.label} 가릴 곳" }
        for (shown in listOf(showCode(sample), showKey(sample))) {
            check(shown.text.substring(shown.key) == sample.key) { "${lang.label} 핵심 자리" }
            check(shown.hide == null || shown.text.substring(shown.hide) == sample.hide) { "${lang.label} 가릴 자리" }
            highlight(lang, shown.text)
        }
        showBlank(sample)
        sample.detail?.let {
            check(it.notes.isNotEmpty() && it.code.isNotBlank() && it.output.isNotBlank()) { "${lang.label} 자세히" }
            highlight(lang, it.code)
        }
    }
    card.quizzes.forEach(::checkQuiz)
}

fun checkQuiz(quiz: Quiz) {
    check(' ' !in quiz.id && quiz.ask.isNotBlank() && quiz.why.isNotBlank() && quiz.answer.isNotBlank()) { "${quiz.id} 빈 항목" }
    check(quiz.kind != QuizKind.OUTPUT || quiz.code.isNotBlank()) { "${quiz.id} 코드" }
    check((quiz.wrong + quiz.answer).toSet().size == if (quiz.kind == QuizKind.LACK) Lang.entries.size else 4) { "${quiz.id} 보기" }
    highlight(quiz.lang, quiz.code)
}

/** 새 카드로 바뀌면서 무엇이 달라졌는지 */
data class News(val added: Int = 0, val changed: Int = 0, val lessons: Int = 0)

/** 새 카드를 마지막으로 확인한 때([at], 밀리초), 앱을 새로 깔아야 하는지, 마지막으로 카드가 바뀐 날과 내용 */
data class Checkup(val at: Long = 0, val needsApp: Boolean = false, val newsDay: Long = 0, val news: News = News())

/** 읽는 형식이 바뀐 앱을 새로 깔면 이 표시도 달라져서, ‘새 앱이 필요하다’는 옛 기록을 버리고 처음부터 확인한다. */
private const val CHECKUP_MARK = "v$BUNDLE_FORMAT"

fun encodeCheckup(c: Checkup) =
    "$CHECKUP_MARK ${c.at} ${c.needsApp} ${c.newsDay} ${c.news.added} ${c.news.changed} ${c.news.lessons}"

fun decodeCheckup(text: String): Checkup {
    val part = text.split(" ")
    if (part.size != 7 || part[0] != CHECKUP_MARK) return Checkup()
    val n = listOf(1, 3, 4, 5, 6).map { part[it].toLongOrNull() ?: return Checkup() }
    return Checkup(n[0], part[2] == "true", n[1], News(n[2].toInt(), n[3].toInt(), n[4].toInt()))
}

/** 카드 화면에 적는 한 줄: 카드를 마지막으로 고친 날과 확인한 날 */
fun deckLine(deck: Deck, checkup: Checkup, now: LocalDate, checkedOn: LocalDate?): String {
    fun day(d: LocalDate) = (if (d.year == now.year) "" else "${d.year}년 ") + "${d.monthValue}월 ${d.dayOfMonth}일"
    val checked = when (checkedOn) {
        null -> "확인 전"
        now -> "오늘 확인함"
        now.minusDays(1) -> "어제 확인함"
        else -> "${day(checkedOn)}에 확인함"
    }
    return if (checkup.needsApp) {
        "${day(deck.date)} 카드입니다. 더 새로운 카드를 보려면 앱을 새 판으로 설치해야 합니다."
    } else {
        "${day(deck.date)} 카드 · $checked"
    }
}

/** 카드가 바뀐 날 첫 화면에 적는 한 줄. 달라진 것이 없으면 빈 글 */
fun newsLine(checkup: Checkup, today: Long): String {
    val (added, changed, lessons) = checkup.news
    if (checkup.newsDay != today) return ""
    val new = listOfNotNull("새 카드 ${added}장".takeIf { added > 0 }, "새 과정 ${lessons}편".takeIf { lessons > 0 }).joinToString(", ")
    return when {
        new.isNotEmpty() && changed > 0 -> "오늘 ${new}을 받고, 카드 ${changed}장을 고쳤습니다."
        new.isNotEmpty() -> "오늘 ${new}을 받았습니다."
        changed > 0 -> "오늘 카드 ${changed}장을 고쳤습니다."
        else -> ""
    }
}

fun newsBetween(old: Deck, new: Deck): News {
    val before = old.cards.associateBy { it.id }
    return News(
        new.cards.count { it.id !in before },
        new.cards.count { it.id in before && it != before[it.id] },
        new.lessonById.keys.count { it !in old.lessonById },
    )
}

/**
 * 풀던 퀴즈 묶음을 새 카드로 옮긴다. 이미 답한 문제의 보기가 달라졌으면, 맞고 틀린 결과만 남도록 고른 자리를 다시 정한다.
 * 없어진 문제가 있으면 묶음만 끝내고, 문제마다 쌓인 기록은 [QuizLog.tallies]에 그대로 있다.
 */
fun carryRun(run: QuizRun?, old: Deck, new: Deck): QuizRun? {
    if (run == null || !new.quizById.keys.containsAll(run.ids)) return null
    val quiz = new.quizById.getValue(run.currentId)
    if (run.picked == null || quiz == old.quizById[run.currentId]) return run
    return run.copy(picked = if (run.currentId in run.missed) DONT_KNOW else options(quiz, run.seed).indexOf(quiz.answer))
}
