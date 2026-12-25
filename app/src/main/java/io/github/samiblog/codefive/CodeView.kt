package io.github.samiblog.codefive

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.times

/** 가림 상태: 그대로 보이기, 가리기, 답을 표시하기 */
enum class Mask { NONE, HIDDEN, ANSWER }

val CODE_PADDING = 10.dp
const val LINE_HEIGHT = 1.4f
private const val MAX_CODE_SP = 15f
private const val MIN_CODE_SP = 9f

/** 한글이 섞인 줄은 글꼴이 달라 더 높아지므로, 줄 높이를 똑같이 고정한다. */
fun codeStyle(size: TextUnit) = TextStyle(
    fontFamily = FontFamily.Monospace,
    fontSize = size,
    lineHeight = size * LINE_HEIGHT,
    lineHeightStyle = LineHeightStyle(LineHeightStyle.Alignment.Center, LineHeightStyle.Trim.None),
)

/**
 * 가장 긴 줄이 [width] 안에 들어가는 글자 크기. 코드가 옆으로 잘리지 않게 하는 핵심이다.
 * 가장 작은 크기로도 넘치면 줄을 바꿔 보여 준다.
 */
@Composable
fun fittedCodeSize(texts: List<String>, width: Dp): TextUnit {
    val measurer = rememberTextMeasurer()
    val density = LocalDensity.current
    return remember(texts, width, density) {
        val room = with(density) { (width - CODE_PADDING * 2).toPx() } - 1f
        val widest = { size: Float ->
            texts.maxOf { measurer.measure(it, codeStyle(size.sp), softWrap = false).size.width }
        }
        // 한글과 영문의 폭은 글자 크기에 꼭 비례하지 않아서, 줄인 크기로 다시 재며 맞춘다.
        var size = minOf(MAX_CODE_SP, MAX_CODE_SP * room / widest(MAX_CODE_SP))
        size = kotlin.math.floor(size * 4) / 4
        while (size > MIN_CODE_SP && widest(size) > room) size -= 0.25f
        size.coerceAtLeast(MIN_CODE_SP).sp
    }
}

@Composable
fun codeText(lang: Lang, shown: Shown, mask: Mask, markKey: Boolean): AnnotatedString {
    val colors = LocalCodeColors.current
    return remember(lang, shown, mask, markKey, colors) {
        val hide = shown.hide
        // 가린 부분은 글자 자체를 빈칸으로 바꿔서, 화면 낭독기로도 답이 새지 않는다.
        val text = if (mask == Mask.HIDDEN && hide != null) {
            shown.text.replaceRange(hide, "\u00A0".repeat(hide.last - hide.first + 1))
        } else {
            shown.text
        }
        buildAnnotatedString {
            append(text)
            for (m in highlight(lang, shown.text)) {
                val color = when (m.tone) {
                    Tone.KEYWORD -> colors.keyword
                    Tone.TEXT -> colors.string
                    Tone.NUMBER -> colors.number
                }
                addStyle(SpanStyle(color = color), m.start, m.end)
            }
            if (markKey) addStyle(SpanStyle(background = colors.keyLine), shown.key.first, shown.key.last + 1)
            if (hide != null && mask != Mask.NONE) {
                val style = if (mask == Mask.HIDDEN) {
                    SpanStyle(background = colors.cover)
                } else {
                    SpanStyle(background = colors.answer, fontWeight = FontWeight.Bold)
                }
                addStyle(style, hide.first, hide.last + 1)
            }
        }
    }
}

@Composable
fun LangLabel(lang: Lang, lacks: Boolean, modifier: Modifier = Modifier) {
    Row(modifier, verticalAlignment = Alignment.CenterVertically) {
        Text(
            lang.label,
            color = LocalCodeColors.current.langs.getValue(lang),
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
        )
        if (lacks) {
            Text(
                "없음",
                Modifier.padding(start = 8.dp).clip(RoundedCornerShape(6.dp))
                    .background(LocalCodeColors.current.lack).padding(horizontal = 6.dp, vertical = 1.dp),
                color = LocalCodeColors.current.text,
                style = MaterialTheme.typography.labelMedium,
            )
        }
    }
}

/** 코드 전체와, 핵심 줄 표시 */
@Composable
fun CodeBlock(lang: Lang, sample: Sample, size: TextUnit, mask: Mask) {
    val colors = LocalCodeColors.current
    val shown = remember(sample) { showCode(sample) }
    Column(Modifier.fillMaxWidth()) {
        Text(
            codeText(lang, shown, mask, markKey = true),
            Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(10.dp))
                .background(colors.background)
                .padding(CODE_PADDING),
            color = colors.text,
            style = codeStyle(size),
        )
    }
}

fun codeHeight(sample: Sample, lineHeight: Dp): Dp = sample.code.split("\n").size * lineHeight + CODE_PADDING * 2 + LABEL_HEIGHT

/** 누르면 설명이 펼쳐지는 언어 이름 줄의 높이 */
val LABEL_HEIGHT = 40.dp

/** 언어 이름과, 오른쪽 끝에 설명을 펼치고 접는 표시. 줄 전체를 누른다. */
@Composable
fun LangRow(lang: Lang, lacks: Boolean, open: Boolean, modifier: Modifier = Modifier) {
    Row(modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        LangLabel(lang, lacks, Modifier.weight(1f))
        Text(
            if (open) "접기 ▴" else "자세히 ▾",
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.labelMedium,
        )
    }
}

/** 핵심 표시 없이 보여 주는 코드. 글자 크기는 [size]를 주지 않으면 이 코드에 맞춘다. */
@Composable
fun PlainCode(lang: Lang, code: String, modifier: Modifier = Modifier, size: TextUnit? = null) {
    val colors = LocalCodeColors.current
    val shown = remember(code) { Shown(code.replace("\t", "    "), IntRange.EMPTY, null) }
    BoxWithConstraints(modifier.fillMaxWidth()) {
        Text(
            codeText(lang, shown, Mask.NONE, markKey = false),
            Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(colors.background).padding(CODE_PADDING),
            color = colors.text,
            style = codeStyle(size ?: fittedCodeSize(remember(shown) { listOf(shown.text) }, maxWidth)),
        )
    }
}

private const val STOPS = "오류: "

/** 코드의 출력. 일부러 멈추는 코드는 오류에 나오는 말을 보여 준다. */
@Composable
fun CodeResult(text: String, modifier: Modifier = Modifier) {
    val colors = LocalCodeColors.current
    val stops = text.startsWith(STOPS)
    Column(modifier.fillMaxWidth().padding(horizontal = CODE_PADDING)) {
        Text(
            if (stops) "실행하면 오류가 납니다" else "출력",
            Modifier.padding(top = 6.dp, bottom = 2.dp),
            color = if (stops) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.labelMedium,
        )
        BoxWithConstraints {
            val size = fittedCodeSize(remember(text) { listOf(text) }, maxWidth + CODE_PADDING * 2)
            Text(text.removePrefix(STOPS), color = colors.text, style = codeStyle(size))
        }
    }
}

/** 한 언어의 문법을 풀어 쓴 설명과 예제 */
@Composable
fun DetailBody(lang: Lang, detail: Detail, modifier: Modifier = Modifier) {
    Column(modifier) {
        for (note in detail.notes) NoteText(note, Modifier.padding(top = 10.dp))
        Text(
            "예제",
            Modifier.padding(top = 12.dp, bottom = 4.dp),
            color = LocalCodeColors.current.langs.getValue(lang),
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
        )
        PlainCode(lang, detail.code)
        CodeResult(detail.output)
    }
}

@Composable
fun NoteText(note: Note, modifier: Modifier = Modifier) {
    Text(
        inlineCode("**${note.title}** ${note.body}"),
        modifier,
        style = MaterialTheme.typography.bodyLarge,
    )
}
