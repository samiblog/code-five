package io.github.samiblog.codefive

/** 카드에 담는 언어. 익숙한 Python이 늘 기준이라 맨 앞에 둔다. */
enum class Lang(val label: String) {
    PYTHON("Python"),
    JAVASCRIPT("JavaScript"),
    KOTLIN("Kotlin"),
    GO("Go"),
    DART("Dart"),
}

/**
 * 한 언어의 코드. [key]는 핵심 한 줄, [hide]는 그 줄에서 가릴 부분(Python은 비어 있음).
 * [lack]은 그 언어에 무엇이 없고 대신 어떻게 하는지. 있는 언어는 비어 있다.
 */
data class Sample(
    val code: String,
    val key: String,
    val hide: String,
    val lack: String = "",
    val detail: Detail? = null,
)

/** 언어를 누르면 펼쳐지는 자세한 설명과 예제 */
data class Detail(val notes: List<Note>, val code: String, val output: String)

/** 빈칸에 들어갈 코드, 그 기능이 없는 언어, 짧은 코드의 출력, 네 가지 말 가운데 맞는 것을 묻는다. */
enum class QuizKind { BLANK, LACK, OUTPUT, CHOICE }

/** 퀴즈 한 문제. [sourceId]는 문제가 나온 카드나 과정이다. [code]는 출력 문제의 코드이고, 빈칸 문제는 카드의 코드를 쓴다. */
data class Quiz(
    val id: String,
    val sourceId: String,
    val kind: QuizKind,
    val lang: Lang,
    val ask: String,
    val code: String,
    val answer: String,
    val wrong: List<String>,
    val why: String,
)

data class Note(val title: String, val body: String)

/** "- **제목:** 본문" 한 줄 */
private fun parseNote(line: String): Note {
    val end = line.indexOf("**", 4)
    return Note(line.substring(4, end).trim(), line.substring(end + 2).trim())
}

const val DETAIL_HEAD = "### 자세히"

data class Card(
    val id: String,
    val number: Int,
    val title: String,
    val topic: String,
    val task: String,
    val output: String,
    val samples: Map<Lang, Sample>,
    val notes: List<Note>,
    val quizzes: List<Quiz> = emptyList(),
) {
    /** 이 카드의 기능이 없는 언어 */
    val lacks: List<Lang> get() = samples.filterValues { it.lack.isNotEmpty() }.keys.toList()
}

/** 퀴즈 하나를 읽는 동안 모아 두는 값 */
class QuizDraft(val head: String) {
    var ask = ""
    var code = ""
    var answer = ""
    var why = ""
    val wrong = mutableListOf<String>()

    /** "- 답: …" 같은 한 줄. 답과 보기에 [clean]을 거친다. */
    fun read(line: String, clean: (String) -> String) {
        val (name, value) = line.removePrefix("- ").split(": ", limit = 2)
        when (name) {
            "물음" -> ask = value
            "답" -> answer = clean(value)
            "보기" -> wrong += clean(value)
            "풀이" -> why = value
        }
    }
}

/** 한 언어의 ‘자세히’를 읽는 동안 모아 두는 값 */
private class DetailDraft {
    val notes = mutableListOf<Note>()
    var code = ""
    var output = ""
}

/** cards 폴더의 마크다운 한 장을 읽는다. 파일 이름 "06-nullable.md"에서 "nullable"이 카드의 id다. */
fun parseCard(fileName: String, text: String): Card {
    var title = ""
    var output = ""
    val meta = mutableMapOf<String, String>()
    val code = mutableMapOf<Lang, String>()
    val key = mutableMapOf<Lang, String>()
    val hide = mutableMapOf<Lang, String>()
    val lack = mutableMapOf<Lang, String>()
    val notes = mutableListOf<Note>()
    val drafts = mutableListOf<QuizDraft>()
    val details = mutableMapOf<Lang, DetailDraft>()

    var section = ""
    var detail: DetailDraft? = null
    var label = ""
    var fence: MutableList<String>? = null
    for (line in text.replace("\r\n", "\n").split("\n")) {
        val lang = Lang.entries.find { it.label == section }
        val open = fence
        when {
            open != null && line == "```" -> {
                val body = open.joinToString("\n")
                val inside = detail
                when {
                    inside != null -> if (label == "text") inside.output = body else inside.code = body
                    lang != null -> code[lang] = body
                    section == "출력" -> output = body
                    else -> drafts.last().code = body
                }
                fence = null
            }
            open != null -> open += line
            line.startsWith("```") -> {
                label = line.removePrefix("```")
                fence = mutableListOf()
            }
            line == DETAIL_HEAD && lang != null -> detail = DetailDraft().also { details[lang] = it }
            line.startsWith("### ") -> drafts += QuizDraft(line.removePrefix("### ").trim())
            line.startsWith("## ") -> {
                section = line.removePrefix("## ").trim()
                detail = null
            }
            line.startsWith("# ") -> title = line.removePrefix("# ").trim()
            line.startsWith("- 핵심: ") && lang != null -> key[lang] = unquote(line.removePrefix("- 핵심: "))
            line.startsWith("- 가릴 곳: ") && lang != null -> hide[lang] = unquote(line.removePrefix("- 가릴 곳: "))
            line.startsWith("- 없음: ") && lang != null -> lack[lang] = line.removePrefix("- 없음: ").trim()
            line.startsWith("- ") && section == "퀴즈" -> {
                drafts.last().read(line, ::unquote)
            }
            line.startsWith("- **") -> (detail?.notes ?: notes) += parseNote(line)
            line.startsWith("- ") && section.isEmpty() -> {
                val (name, value) = line.removePrefix("- ").split(": ", limit = 2)
                meta[name] = value.trim()
            }
        }
    }
    val id = fileName.removeSuffix(".md").substringAfter("-")
    val samples = Lang.entries.associateWith {
        Sample(
            code.getValue(it), key.getValue(it), hide[it].orEmpty(), lack[it].orEmpty(),
            details[it]?.let { d -> Detail(d.notes, d.code, d.output) },
        )
    }
    return Card(
        id = id,
        number = meta.getValue("번호").toInt(),
        title = title,
        topic = meta.getValue("주제"),
        task = meta.getValue("하는 일"),
        output = output,
        samples = samples,
        notes = notes,
        quizzes = drafts.map { draft ->
            makeQuiz(id, draft, drafts.filter { it.head.startsWith("출력") }.indexOf(draft) + 1, samples, notes)
        },
    )
}

/** 문제의 id는 기록과 이어진다. 출력 문제는 몇 번째인지([number])로 정하므로, 새 문제는 뒤에 더한다. */
private fun makeQuiz(card: String, draft: QuizDraft, number: Int, samples: Map<Lang, Sample>, notes: List<Note>): Quiz {
    if (draft.head == "없는 언어") {
        val (lang, sample) = samples.entries.single { it.value.lack.isNotEmpty() }
        val others = Lang.entries.filter { it != lang }.map { it.label }
        return Quiz("$card/lack", card, QuizKind.LACK, lang, draft.ask, "", lang.label, others, sample.lack)
    }
    val (kind, label) = draft.head.split(" ")
    val lang = Lang.entries.first { it.label == label }
    if (kind == "출력") {
        return outputQuiz("$card/output-$number", card, lang, draft)
    }
    // 빈칸 문제의 풀이로는 그 언어를 다룬 설명을 보여 준다.
    val about = notes.find { lang.label in it.title } ?: notes.find { lang.label in it.body } ?: notes.first()
    return Quiz(
        "$card/blank-${lang.label.lowercase()}", card, QuizKind.BLANK, lang, "빈칸에 들어갈 ${lang.label} 코드는?",
        "", samples.getValue(lang).hide, draft.wrong, "${about.title} ${about.body}",
    )
}

fun outputQuiz(id: String, source: String, lang: Lang, draft: QuizDraft) = Quiz(
    id, source, QuizKind.OUTPUT, lang, "이 ${lang.label} 코드의 출력은?", draft.code, draft.answer, draft.wrong, draft.why,
)

/** 주제를 놓는 순서. 여기에 없는 새 주제는 맨 뒤에 놓는다. */
private val TOPIC_ORDER = listOf(
    "변수, 타입, 빈 값", "함수와 흐름", "목록과 사전", "문자열 다루기", "실패 다루기",
    "클래스와 구조체", "클래스와 상속", "동시에 처리하기", "핵심 라이브러리",
)

/** 주제끼리 모으고, 그 안에서는 번호 순서로 놓는다. 나중에 더한 카드도 제 주제 아래로 간다. */
fun List<Card>.inTopicOrder(): List<Card> {
    val first = groupBy { it.topic }.mapValues { (_, cards) -> cards.minOf { it.number } }
    val place = { topic: String -> TOPIC_ORDER.indexOf(topic).let { if (it < 0) TOPIC_ORDER.size else it } }
    return sortedWith(compareBy({ place(it.topic) }, { first.getValue(it.topic) }, { it.number }))
}

fun unquote(text: String): String {
    val quoted = text.trim()
    val ticks = quoted.takeWhile { it == '`' }.length
    val body = quoted.substring(ticks, quoted.length - ticks)
    return if (ticks > 1 && body.startsWith(" ") && body.endsWith(" ")) {
        body.substring(1, body.length - 1)
    } else {
        body
    }
}
