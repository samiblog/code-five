package io.github.samiblog.codefive

enum class Tone { KEYWORD, TEXT, NUMBER }

data class Mark(val start: Int, val end: Int, val tone: Tone)

private val KEYWORDS = mapOf(
    Lang.PYTHON to "def return if else elif for in is not and or None True False from import try except raise as match case lambda class finally pass async await while with yield nonlocal global break continue",
    Lang.JAVASCRIPT to "const let function return if else for of in switch case default new throw try catch null undefined class extends finally async await break continue while do static get set super this import export yield typeof instanceof",
    Lang.KOTLIN to "fun val var return if else for in when null try catch throw is class data enum interface override private operator suspend vararg finally object import open abstract sealed companion init constructor is while do break continue this super",
    Lang.GO to "package import func return if else for range var const switch case default map continue nil type struct interface defer go chan break select",
    Lang.DART to "void final const var return if else for in switch case default null throw try on catch int double String class enum extension implements abstract interface async await finally operator required late break continue while do factory get set static mixin with extends sealed super this import yield is bool",
).mapValues { it.value.split(" ").toSet() }

private val TOKEN = Regex(
    """`[^`]*`|\"{3}[\s\S]*?\"{3}|'[^'\n]*'|"(?:\\.|\$\{[^}]*\}|[^"\\\n])*"|\b\d+(?:\.\d+)?\b|[A-Za-z_][A-Za-z_0-9]*""",
)

/** 눈으로 훑기 쉽게 예약어, 문자열, 숫자만 색을 달리한다. */
fun highlight(lang: Lang, code: String): List<Mark> = TOKEN.findAll(code).mapNotNull { m ->
    val tone = when {
        m.value[0] in "\"`'" -> Tone.TEXT
        m.value[0].isDigit() -> Tone.NUMBER
        m.value in KEYWORDS.getValue(lang) -> Tone.KEYWORD
        else -> null
    }
    tone?.let { Mark(m.range.first, m.range.last + 1, it) }
}.toList()

/** 화면에 그릴 코드. 탭은 네 칸으로 펴고, 핵심 줄과 가릴 곳의 위치를 함께 알려 준다. */
data class Shown(val text: String, val key: IntRange, val hide: IntRange?)

fun showCode(sample: Sample): Shown {
    val text = sample.code.replace("\t", "    ")
    var start = 0
    for (line in text.split("\n")) {
        if (line.trim() == sample.key) {
            start += line.indexOf(sample.key)
            break
        }
        start += line.length + 1
    }
    return Shown(text, start until start + sample.key.length, hideRange(sample, start))
}

fun showKey(sample: Sample): Shown = Shown(sample.key, sample.key.indices, hideRange(sample, 0))

private const val BLANK_WIDTH = 6

/** 퀴즈에서 빈칸을 뚫은 코드. 빈칸의 길이가 답을 알려 주지 않게 늘 같은 너비로 둔다. */
fun showBlank(sample: Sample): Shown {
    val shown = showCode(sample)
    val hide = shown.hide ?: return shown
    val text = shown.text.replaceRange(hide, "\u00A0".repeat(BLANK_WIDTH))
    return Shown(text, shown.key, hide.first until hide.first + BLANK_WIDTH)
}

private fun hideRange(sample: Sample, keyStart: Int): IntRange? {
    if (sample.hide.isEmpty()) return null
    val at = keyStart + sample.key.indexOf(sample.hide)
    return at until at + sample.hide.length
}
