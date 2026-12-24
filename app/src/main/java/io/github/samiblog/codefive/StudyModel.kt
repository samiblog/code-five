package io.github.samiblog.codefive

import android.app.Application
import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.content.edit
import androidx.lifecycle.AndroidViewModel
import java.time.LocalDate

enum class Screen { HOME, STUDY, BROWSE, DONE }

/** 폰을 접거나 펴서 화면이 다시 만들어져도 이 객체는 남으므로, 보던 카드가 그대로 이어진다. */
class StudyModel(app: Application) : AndroidViewModel(app) {
    private val prefs = app.getSharedPreferences("study", Context.MODE_PRIVATE)

    val cards: List<Card> = app.assets.list("").orEmpty()
        .filter { it.endsWith(".md") }
        .map { name -> parseCard(name, app.assets.open(name).bufferedReader().use { it.readText() }) }
        .sortedBy { it.number }
    private val ids = cards.map { it.id }

    var study by mutableStateOf(decodeStudy(prefs.getString(KEY, "").orEmpty(), ids))
        private set
    var today by mutableStateOf(LocalDate.now().toEpochDay())
        private set
    var screen by mutableStateOf(Screen.HOME)
        private set

    /** 목록에서 연 카드 */
    var browseIndex by mutableStateOf(0)
        private set

    /** 접은 화면에서 코드 전체를 보고 있는 언어. null이면 핵심 다섯 줄을 본다. */
    var openLang by mutableStateOf<Lang?>(null)

    val dueCount get() = dueIds(ids, study, today).size
    val newCount get() = newIds(ids, study).size
    val nextDue get() = study.records.filterKeys { it in ids }.values.minOfOrNull { it.due }

    fun card(id: String) = cards.first { it.id == id }

    fun refreshToday() {
        today = LocalDate.now().toEpochDay()
    }

    fun startOrResume() {
        refreshToday()
        if (study.session == null) save(study.copy(session = startSession(ids, study, today)))
        openLang = null
        screen = if (study.session == null) Screen.HOME else Screen.STUDY
    }

    fun advance(stage: Stage) {
        val session = study.session ?: return
        openLang = null
        save(study.copy(session = session.copy(stage = stage)))
    }

    fun mark(known: Boolean) {
        refreshToday()
        openLang = null
        save(study.mark(known, today))
        if (study.session == null) screen = Screen.DONE
    }

    fun browse(index: Int) {
        openLang = null
        browseIndex = index.coerceIn(cards.indices)
        screen = Screen.BROWSE
    }

    /** 접은 화면에서 코드 전체를 보고 있었으면 핵심 줄로, 아니면 처음 화면으로 돌아간다. */
    fun back(wide: Boolean) {
        if (openLang != null && !wide) openLang = null else home()
    }

    fun home() {
        openLang = null
        screen = Screen.HOME
    }

    private fun save(next: Study) {
        study = next
        prefs.edit(commit = true) { putString(KEY, encodeStudy(next)) }
    }

    private companion object {
        const val KEY = "study"
    }
}
