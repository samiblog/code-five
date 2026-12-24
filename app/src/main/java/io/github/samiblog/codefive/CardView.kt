package io.github.samiblog.codefive

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

/** 안드로이드의 창 크기 구분에서 600dp부터 넓은 화면으로 본다. 폴드 5를 펼치면 여기에 든다. */
val WIDE = 600.dp
private val GAP = 12.dp

private val HANGUL_PAIR = Regex("(?<=[가-힣])(?=[가-힣])")
private const val JOINER = "\u2060"

/** 한글 낱말이 줄 끝에서 쪼개지지 않게, 글자 사이에 보이지 않는 이음표를 넣는다. */
private fun keepWords(text: String) = text.replace(HANGUL_PAIR, JOINER)

/**
 * 카드 한 장. [wide]가 아니면 핵심 다섯 줄, 맞으면 다섯 언어의 코드 전체를 그린다.
 * [masked]는 가릴 언어(가리지 않으면 null), [stage]가 GUESS면 답이 될 설명도 함께 감춘다.
 */
@Composable
fun CardView(
    card: Card,
    masked: Lang?,
    stage: Stage,
    openLang: Lang?,
    onOpenLang: (Lang?) -> Unit,
    wide: Boolean,
    modifier: Modifier = Modifier,
) {
    val maskOf = { lang: Lang ->
        when {
            lang != masked || stage == Stage.LOOK -> Mask.NONE
            stage == Stage.GUESS -> Mask.HIDDEN
            else -> Mask.ANSWER
        }
    }
    BoxWithConstraints(modifier.fillMaxSize()) {
        val width = maxWidth
        val height = maxHeight
        key(card.id) {
            when {
                wide -> WideCard(card, maskOf, stage, openLang, onOpenLang, width, height)
                openLang != null -> LangPager(card, Lang.entries, maskOf, openLang, onOpenLang, width, Modifier.fillMaxSize(), scroll = true)
                else -> NarrowCard(card, maskOf, stage, onOpenLang, width)
            }
        }
    }
}

@Composable
private fun NarrowCard(card: Card, maskOf: (Lang) -> Mask, stage: Stage, onOpenLang: (Lang) -> Unit, width: Dp) {
    val size = fittedCodeSize(remember(card) { card.samples.values.map { it.key } }, width)
    val colors = LocalCodeColors.current
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        CardHead(card)
        for ((lang, sample) in card.samples) {
            val shown = remember(sample) { showKey(sample) }
            Column(
                Modifier
                    .padding(top = 8.dp)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(colors.background)
                    .clickable(onClickLabel = "코드 전체 보기", role = Role.Button) { onOpenLang(lang) }
                    .padding(horizontal = CODE_PADDING, vertical = 8.dp),
            ) {
                LangLabel(lang)
                Text(codeText(lang, shown, maskOf(lang), markKey = false), color = colors.text, style = codeStyle(size))
            }
        }
        Text(
            "언어를 누르면 코드 전체가 나옵니다.",
            Modifier.padding(top = 8.dp),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.bodySmall,
        )
        if (stage != Stage.GUESS) Notes(card)
        Spacer(Modifier.height(16.dp))
    }
}

@Composable
private fun WideCard(
    card: Card,
    maskOf: (Lang) -> Mask,
    stage: Stage,
    openLang: Lang?,
    onOpenLang: (Lang?) -> Unit,
    width: Dp,
    height: Dp,
) {
    val column = (width - GAP) / 2
    val size = fittedCodeSize(remember(card) { card.samples.values.map { showCode(it).text } }, column)
    val lineHeight = with(LocalDensity.current) { (size * LINE_HEIGHT).toDp() }
    val split = remember(card, lineHeight, height) { splitColumns(card, lineHeight, height - 96.dp) }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        CardHead(card)
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(GAP)) {
            if (split != null) {
                CodeColumn(card, Lang.entries.take(split), size, maskOf, Modifier.weight(1f))
                CodeColumn(card, Lang.entries.drop(split), size, maskOf, Modifier.weight(1f))
            } else {
                // 다섯 언어가 한 화면에 다 들어가지 않으면 Python을 왼쪽에 두고 오른쪽만 밀어 바꾼다.
                CodeColumn(card, listOf(Lang.PYTHON), size, maskOf, Modifier.weight(1f))
                LangPager(
                    card, Lang.entries.drop(1), maskOf, openLang, onOpenLang, column, Modifier.weight(1f),
                    scroll = false, codeSize = size, masked = Lang.entries.find { maskOf(it) != Mask.NONE },
                )
            }
        }
        if (stage != Stage.GUESS) Notes(card)
        Spacer(Modifier.height(16.dp))
    }
}

/** 왼쪽 단에 놓을 언어의 수. 두 단이 [room] 안에 들어가지 않으면 null. */
private fun splitColumns(card: Card, lineHeight: Dp, room: Dp): Int? {
    val heights = card.samples.values.map { codeHeight(it, lineHeight).value + GAP.value }
    val taller = { n: Int -> maxOf(heights.take(n).sum(), heights.drop(n).sum()) }
    val best = (1 until heights.size).minBy(taller)
    return best.takeIf { taller(it) <= room.value }
}

@Composable
private fun CodeColumn(card: Card, langs: List<Lang>, size: TextUnit, maskOf: (Lang) -> Mask, modifier: Modifier) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(GAP)) {
        for (lang in langs) CodeBlock(lang, card.samples.getValue(lang), size, maskOf(lang))
    }
}

/** 언어 이름을 누르거나 옆으로 밀어 코드를 바꿔 본다. */
@Composable
private fun LangPager(
    card: Card,
    langs: List<Lang>,
    maskOf: (Lang) -> Mask,
    openLang: Lang?,
    onOpenLang: (Lang?) -> Unit,
    width: Dp,
    modifier: Modifier,
    scroll: Boolean,
    codeSize: TextUnit? = null,
    masked: Lang? = null,
) {
    val first = langs.indexOf(openLang).takeIf { it >= 0 } ?: langs.indexOf(masked).coerceAtLeast(0)
    val pager = rememberPagerState(first) { langs.size }
    val scope = rememberCoroutineScope()
    val report by rememberUpdatedState(onOpenLang)
    val size = codeSize ?: fittedCodeSize(remember(card) { card.samples.values.map { showCode(it).text } }, width)
    if (scroll) {
        LaunchedEffect(pager) { snapshotFlow { pager.settledPage }.collect { report(langs[it]) } }
    } else {
        // 가린 언어가 정해지면 그 언어를 바로 보여 준다.
        LaunchedEffect(masked) { langs.indexOf(masked).takeIf { it >= 0 }?.let { pager.scrollToPage(it) } }
    }
    Column(modifier) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            for ((i, lang) in langs.withIndex()) {
                val on = pager.currentPage == i
                Text(
                    lang.label,
                    Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (on) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.background)
                        .clickable(role = Role.Tab) { scope.launch { pager.animateScrollToPage(i) } }
                        .semantics { selected = on }
                        .padding(horizontal = 7.dp, vertical = if (scroll) 12.dp else 4.dp),
                    color = LocalCodeColors.current.langs.getValue(lang),
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = if (on) FontWeight.Bold else FontWeight.Normal,
                    maxLines = 1,
                )
            }
        }
        HorizontalPager(pager, verticalAlignment = Alignment.Top, pageSpacing = GAP) { page ->
            val lang = langs[page]
            val body = if (scroll) Modifier.fillMaxSize().verticalScroll(rememberScrollState()) else Modifier
            Column(body.padding(top = if (scroll) 8.dp else 0.dp)) {
                CodeBlock(lang, card.samples.getValue(lang), size, maskOf(lang), label = false)
                if (scroll) Output(card)
            }
        }
    }
}

@Composable
private fun CardHead(card: Card) {
    Text(card.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
    Text(
        keepWords(card.task),
        Modifier.padding(top = 2.dp),
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        style = MaterialTheme.typography.bodyMedium,
    )
}

@Composable
private fun Output(card: Card) {
    val colors = LocalCodeColors.current
    Heading("출력")
    Text(card.output, color = colors.text, style = codeStyle(MaterialTheme.typography.bodyMedium.fontSize))
}

@Composable
private fun Notes(card: Card) {
    Output(card)
    Heading("눈여겨볼 차이")
    for (note in card.notes) {
        Text(
            buildAnnotatedString {
                withStyle(SpanStyle(fontWeight = FontWeight.Bold)) { append(inlineCode(note.title)) }
                append(" ")
                append(inlineCode(note.body))
            },
            Modifier.padding(bottom = 10.dp),
            style = MaterialTheme.typography.bodyMedium,
        )
    }
}

@Composable
private fun Heading(text: String) {
    Text(
        text,
        Modifier.padding(top = 18.dp, bottom = 6.dp),
        color = MaterialTheme.colorScheme.primary,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.Bold,
    )
}

/** 설명 글의 `코드`를 고정폭 글자로 바꾼다. */
@Composable
private fun inlineCode(text: String) = buildAnnotatedString {
    val background = MaterialTheme.colorScheme.secondaryContainer
    for ((i, part) in text.split("`").withIndex()) {
        if (i % 2 == 1) {
            withStyle(SpanStyle(fontFamily = FontFamily.Monospace, background = background)) { append(part) }
        } else {
            // 코드 바로 뒤의 조사도 떨어지지 않게 잇는다.
            if (i > 0 && part.isNotEmpty() && part[0] in '가'..'힣') append(JOINER)
            append(keepWords(part))
        }
    }
}
