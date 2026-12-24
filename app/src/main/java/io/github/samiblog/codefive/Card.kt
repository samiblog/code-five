package io.github.samiblog.codefive

/** 카드에 담는 언어. 익숙한 Python이 늘 기준이라 맨 앞에 둔다. */
enum class Lang(val label: String) {
    PYTHON("Python"),
    JAVASCRIPT("JavaScript"),
    KOTLIN("Kotlin"),
    GO("Go"),
    DART("Dart"),
}

/** 한 언어의 코드. [key]는 핵심 한 줄, [hide]는 그 줄에서 가릴 부분(Python은 비어 있음). */
data class Sample(val code: String, val key: String, val hide: String)

data class Note(val title: String, val body: String)

data class Card(
    val id: String,
    val number: Int,
    val title: String,
    val topic: String,
    val task: String,
    val output: String,
    val samples: Map<Lang, Sample>,
    val notes: List<Note>,
)

/** cards 폴더의 마크다운 한 장을 읽는다. 파일 이름 "06-nullable.md"에서 "nullable"이 카드의 id다. */
fun parseCard(fileName: String, text: String): Card {
    var title = ""
    var output = ""
    val meta = mutableMapOf<String, String>()
    val code = mutableMapOf<Lang, String>()
    val key = mutableMapOf<Lang, String>()
    val hide = mutableMapOf<Lang, String>()
    val notes = mutableListOf<Note>()

    var section = ""
    var fence: MutableList<String>? = null
    for (line in text.replace("\r\n", "\n").split("\n")) {
        val lang = Lang.entries.find { it.label == section }
        val open = fence
        when {
            open != null && line == "```" -> {
                val body = open.joinToString("\n")
                if (lang != null) code[lang] = body else if (section == "출력") output = body
                fence = null
            }
            open != null -> open += line
            line.startsWith("```") -> fence = mutableListOf()
            line.startsWith("## ") -> section = line.removePrefix("## ").trim()
            line.startsWith("# ") -> title = line.removePrefix("# ").trim()
            line.startsWith("- 핵심: ") && lang != null -> key[lang] = unquote(line.removePrefix("- 핵심: "))
            line.startsWith("- 가릴 곳: ") && lang != null -> hide[lang] = unquote(line.removePrefix("- 가릴 곳: "))
            line.startsWith("- **") -> {
                val end = line.indexOf("**", 4)
                notes += Note(line.substring(4, end).trim(), line.substring(end + 2).trim())
            }
            line.startsWith("- ") && section.isEmpty() -> {
                val (name, value) = line.removePrefix("- ").split(": ", limit = 2)
                meta[name] = value.trim()
            }
        }
    }
    return Card(
        id = fileName.removeSuffix(".md").substringAfter("-"),
        number = meta.getValue("번호").toInt(),
        title = title,
        topic = meta.getValue("주제"),
        task = meta.getValue("하는 일"),
        output = output,
        samples = Lang.entries.associateWith {
            Sample(code.getValue(it), key.getValue(it), hide[it].orEmpty())
        },
        notes = notes,
    )
}

private fun unquote(text: String): String {
    val quoted = text.trim()
    val ticks = quoted.takeWhile { it == '`' }.length
    val body = quoted.substring(ticks, quoted.length - ticks)
    return if (ticks > 1 && body.startsWith(" ") && body.endsWith(" ")) {
        body.substring(1, body.length - 1)
    } else {
        body
    }
}
