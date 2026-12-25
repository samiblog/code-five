package io.github.samiblog.codefive

/** 과정을 이루는 한 조각. 화면에 위에서부터 차례로 그린다. */
sealed interface Block {
    val text: String

    data class Head(override val text: String) : Block
    data class Para(override val text: String) : Block
    data class Item(override val text: String) : Block
    data class Code(override val text: String) : Block

    /** 바로 위 코드의 출력. 멈추는 코드는 "오류: 오류에 나오는 말"이다. */
    data class Out(override val text: String) : Block
}

/** 한 언어만 배우는 과정 한 편. [id]는 "python/start"처럼 언어와 파일 이름으로 정하고, 배운 기록과 이어진다. */
data class Lesson(
    val id: String,
    val lang: Lang,
    val number: Int,
    val title: String,
    val task: String,
    /** 다섯 언어로 견주어 볼 카드의 id */
    val related: List<String>,
    val blocks: List<Block>,
    val quizzes: List<Quiz>,
)

val Lang.folder get() = label.lowercase()

private const val QUIZ_HEAD = "## 확인 문제"

/** lessons 폴더의 마크다운 한 편을 읽는다. [path]는 "python/01-start.md"다. */
fun parseLesson(path: String, text: String): Lesson {
    val (folder, file) = path.split("/")
    val lang = Lang.entries.first { it.folder == folder }
    val (number, name) = file.removeSuffix(".md").split("-", limit = 2)
    val id = "$folder/$name"
    var title = ""
    val meta = mutableMapOf<String, String>()
    val blocks = mutableListOf<Block>()
    val drafts = mutableListOf<QuizDraft>()

    var inQuiz = false
    var label = ""
    var fence: MutableList<String>? = null
    for (line in text.replace("\r\n", "\n").split("\n")) {
        val open = fence
        when {
            open != null && line == "```" -> {
                val body = open.joinToString("\n")
                if (inQuiz) drafts.last().code = body else blocks += if (label == "text") Block.Out(body) else Block.Code(body)
                fence = null
            }
            open != null -> open += line
            line.isBlank() -> Unit
            line.startsWith("```") -> {
                label = line.removePrefix("```")
                fence = mutableListOf()
            }
            line == QUIZ_HEAD -> inQuiz = true
            line.startsWith("### ") -> drafts += QuizDraft(line.removePrefix("### "))
            line.startsWith("## ") -> blocks += Block.Head(line.removePrefix("## "))
            line.startsWith("# ") -> title = line.removePrefix("# ")
            inQuiz -> drafts.last().let { it.read(line, if (it.head == "출력") ::unquote else { s -> s }) }
            blocks.isEmpty() -> line.removePrefix("- ").split(": ", limit = 2).let { (key, value) -> meta[key] = value }
            line.startsWith("- ") -> blocks += Block.Item(line.removePrefix("- "))
            else -> blocks += Block.Para(line)
        }
    }
    return Lesson(
        id, lang, number.toInt(), title, meta.getValue("하는 일"),
        meta["견줄 카드"]?.split(", ").orEmpty(), blocks,
        // 문제의 id는 기록과 이어진다. 몇 번째인지로 정하므로, 새 문제는 뒤에 더한다.
        drafts.mapIndexed { i, draft ->
            val quiz = "$id/${i + 1}"
            if (draft.head == "출력") outputQuiz(quiz, id, lang, draft)
            else Quiz(quiz, id, QuizKind.CHOICE, lang, draft.ask, draft.code, draft.answer, draft.wrong, draft.why)
        },
    )
}

/** 앱이 모르는 줄이 있는 과정은 새로운 쓰임일 수 있으니 거절한다. */
fun checkLesson(path: String, text: String, lesson: Lesson) {
    check(LESSON_PATH.matches(path)) { "파일 이름" }
    var fence = false
    var part = 0 // 0: 머리, 1: 본문, 2: 확인 문제
    for ((i, line) in text.split("\n").withIndex()) {
        checkText(i, line)
        val known = when {
            fence -> true.also { if (line == "```") fence = false }
            line.isBlank() -> true
            line.startsWith("```") -> (part > 0 && line.removePrefix("```") in listOf("text", lesson.lang.folder)).also { fence = true }
            line == QUIZ_HEAD -> (part == 1).also { part = 2 }
            line.startsWith("### ") -> part == 2 && line in listOf("### 고르기", "### 출력")
            line.startsWith("## ") -> (part < 2).also { part = 1 }
            line.startsWith("# ") -> i == 0
            part == 0 -> Regex("- (하는 일|견줄 카드): .+").matches(line)
            part == 2 -> Regex("- (물음|답|보기|풀이): .+").matches(line)
            else -> line[0] !in "#>|!" && !Regex("""\s.*|\d+\. .*""").matches(line)
        }
        check(known) { "${i + 1}번째 줄을 알 수 없음" }
    }
    check(!fence && part == 2 && lesson.title.isNotBlank() && lesson.task.isNotBlank()) { "빠진 부분이 있음" }
    check(lesson.blocks.first() is Block.Head) { "제목" }
    for ((block, next) in lesson.blocks.zipWithNext() + (lesson.blocks.last() to null)) {
        check((next is Block.Out) == (block is Block.Code)) { "코드와 출력의 짝" }
        if (block is Block.Code) highlight(lesson.lang, block.text)
    }
    lesson.quizzes.forEach(::checkQuiz)
}

private val LESSON_PATH = Regex("""[a-z]+/\d{2,3}-[a-z0-9]+(-[a-z0-9]+)*\.md""")
