package io.github.samiblog.codefive

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

val EDGE = 12.dp
val PANEL = RoundedCornerShape(14.dp)
private val BUTTON_HEIGHT = 56.dp

private val HANGUL_PAIR = Regex("(?<=[0-9A-Za-z%가-힣])(?=[가-힣])")
private const val JOINER = "\u2060"

/** 이보다 짧은 `코드`는 줄 끝에서 쪼개지지 않게 한다. */
private const val SHORT_CODE = 14

/** 한글 낱말이 줄 끝에서 쪼개지지 않게, 글자 사이에 보이지 않는 이음표를 넣는다. */
fun keepWords(text: String) = text.replace(HANGUL_PAIR, JOINER)

/** 설명 글의 `코드`를 고정폭 글자로, **굵게**를 굵은 글자로 바꾼다. */
@Composable
fun inlineCode(text: String) = buildAnnotatedString {
    val background = MaterialTheme.colorScheme.secondaryContainer
    var bold = false
    for ((i, part) in text.split("`").withIndex()) {
        if (i % 2 == 1) {
            withStyle(SpanStyle(fontFamily = FontFamily.Monospace, background = background, fontWeight = boldIf(bold))) { append(if (part.length <= SHORT_CODE && ' ' !in part) part.toList().joinToString(JOINER) else part) }
        } else {
            // 코드 바로 뒤의 조사도 떨어지지 않게 잇는다.
            if (i > 0 && part.isNotEmpty() && part[0] in '가'..'힣') append(JOINER)
            for ((n, piece) in part.split("**").withIndex()) {
                if (n > 0) bold = !bold
                withStyle(SpanStyle(fontWeight = boldIf(bold))) { append(keepWords(piece)) }
            }
        }
    }
}

private fun boldIf(on: Boolean) = if (on) FontWeight.Bold else null

@Composable
fun Heading(text: String, modifier: Modifier = Modifier) {
    Text(
        text,
        modifier.padding(top = 18.dp, bottom = 6.dp),
        color = MaterialTheme.colorScheme.primary,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.Bold,
    )
}

/** [value]만큼 채운 가로 막대 */
@Composable
fun Bar(value: Float, modifier: Modifier = Modifier) {
    Box(modifier.height(6.dp).clip(RoundedCornerShape(3.dp)).background(MaterialTheme.colorScheme.secondaryContainer)) {
        Box(
            Modifier.fillMaxWidth(value.coerceIn(0f, 1f)).fillMaxHeight()
                .background(MaterialTheme.colorScheme.primary, RoundedCornerShape(3.dp)),
        )
    }
}

/** 화면 맨 위의 한 줄: 왼쪽에 주제, 오른쪽에 몇 번째인지. 누를 것은 모두 화면 아래에 둔다. */
@Composable
fun TopLine(topic: String, index: Int, size: Int) {
    Row(
        Modifier.fillMaxWidth().padding(top = 12.dp, bottom = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            topic,
            Modifier.weight(1f),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.bodyMedium,
            maxLines = 1,
        )
        Text("${index + 1} / $size", style = MaterialTheme.typography.labelLarge)
    }
    Bar((index + 1f) / size, Modifier.fillMaxWidth())
}

@Composable
fun BottomBar(content: @Composable RowScope.() -> Unit) {
    Row(
        Modifier.fillMaxWidth().padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        content = content,
    )
}

/** 지금 할 일. 화면마다 하나만 둔다. */
@Composable
fun MainButton(text: String, modifier: Modifier = Modifier, enabled: Boolean = true, onClick: () -> Unit) {
    Button(onClick, modifier.heightIn(min = BUTTON_HEIGHT), enabled, contentPadding = TIGHT) { ButtonText(text) }
}

@Composable
fun SecondButton(text: String, modifier: Modifier = Modifier, enabled: Boolean = true, onClick: () -> Unit) {
    FilledTonalButton(onClick, modifier.heightIn(min = BUTTON_HEIGHT), enabled, contentPadding = TIGHT) { ButtonText(text) }
}

/** 나가거나 돌아가는 단추 */
@Composable
fun BackButton(text: String, onClick: () -> Unit) {
    OutlinedButton(onClick, Modifier.heightIn(min = BUTTON_HEIGHT), contentPadding = TIGHT) { ButtonText(text) }
}

private val TIGHT = PaddingValues(horizontal = 16.dp, vertical = 8.dp)

@Composable
private fun ButtonText(text: String) = Text(text, style = MaterialTheme.typography.titleMedium, maxLines = 1)

/** 하나를 고르는 단추 줄. 넘치면 옆으로 민다. */
@Composable
fun Choices(labels: List<String>, chosen: String, modifier: Modifier = Modifier, onChoose: (String) -> Unit) {
    Row(modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), Arrangement.spacedBy(8.dp)) {
        for (label in labels) Chip(label, label == chosen) { onChoose(label) }
    }
}

@Composable
fun Chip(label: String, on: Boolean, modifier: Modifier = Modifier, onClick: () -> Unit) {
    val scheme = MaterialTheme.colorScheme
    Box(
        modifier
            .clip(RoundedCornerShape(12.dp))
            .background(if (on) scheme.primary else scheme.secondaryContainer)
            .clickable(role = Role.RadioButton, onClick = onClick)
            .semantics { selected = on }
            .heightIn(min = 44.dp)
            .padding(horizontal = 12.dp, vertical = 4.dp),
        Alignment.Center,
    ) {
        Text(
            label,
            color = if (on) scheme.onPrimary else scheme.onSecondaryContainer,
            style = MaterialTheme.typography.labelLarge,
            textAlign = TextAlign.Center,
            maxLines = 2,
        )
    }
}
