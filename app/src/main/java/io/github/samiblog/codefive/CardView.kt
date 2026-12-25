package io.github.samiblog.codefive

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp

/** 안드로이드의 창 크기 구분에서 600dp부터 넓은 화면으로 본다. 폴드 5를 펼치면 여기에 든다. */
val WIDE = 600.dp
private val GAP = 12.dp
private val STRIPE = 5.dp
private val LACK_ROOM = 64.dp

/**
 * 카드 한 장. [wide]가 아니면 핵심 다섯 줄, 맞으면 코드 전체를 그린다.
 * [masked]는 가릴 언어(가리지 않으면 null), [stage]가 GUESS면 답이 될 설명도 함께 감춘다.
 */
@Composable
fun CardView(card: Card, masked: Lang?, stage: Stage, model: StudyModel, wide: Boolean, modifier: Modifier = Modifier) {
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
            if (wide) WideCard(card, maskOf, masked, stage, model, width, height) else NarrowCard(card, maskOf, stage, model, width)
        }
    }
}

/** 접은 화면: 언어마다 핵심 한 줄. 누르면 그 자리에서 코드 전체와 자세한 설명이 펼쳐진다. */
@Composable
private fun NarrowCard(card: Card, maskOf: (Lang) -> Mask, stage: Stage, model: StudyModel, width: Dp) {
    val size = fittedCodeSize(remember(card) { card.samples.values.map { it.key } }, width - STRIPE)
    val colors = LocalCodeColors.current
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        CardHead(card)
        for ((lang, sample) in card.samples) {
            val open = lang in model.openLangs
            val stripe = colors.langs.getValue(lang)
            Column(
                Modifier
                    .padding(top = 8.dp)
                    .fillMaxWidth()
                    .clip(PANEL)
                    .background(if (open) MaterialTheme.colorScheme.background else colors.background)
                    .drawBehind { drawRect(stripe, size = Size(STRIPE.toPx(), this.size.height)) },
            ) {
                Column(
                    Modifier
                        .fillMaxWidth()
                        .clickable(onClickLabel = if (open) "접기" else "자세히 보기", role = Role.Button) { model.toggleLang(lang) }
                        .padding(start = STRIPE + CODE_PADDING, end = CODE_PADDING, top = 7.dp, bottom = 7.dp),
                ) {
                    LangRow(lang, sample.lack.isNotEmpty(), open)
                    if (!open) {
                        val shown = remember(sample) { showKey(sample) }
                        Text(codeText(lang, shown, maskOf(lang), markKey = false), color = colors.text, style = codeStyle(size))
                        // 가리고 있는 언어의 설명에는 답이 들어 있을 수 있어서 함께 감춘다.
                        if (maskOf(lang) != Mask.HIDDEN) Lack(sample.lack)
                    }
                }
                if (open) {
                    Column(Modifier.padding(start = STRIPE + 4.dp, end = 4.dp, bottom = 12.dp)) {
                        val full = fittedCodeSize(remember(sample) { listOf(showCode(sample).text) }, width - STRIPE - 8.dp)
                        CodeBlock(lang, sample, full, maskOf(lang))
                        Explained(lang, sample, maskOf(lang), Modifier.padding(horizontal = 6.dp))
                    }
                }
            }
        }
        if (stage != Stage.GUESS) Notes(card)
        Spacer(Modifier.height(16.dp))
    }
}

/** 코드 아래에 펼치는 것: 없는 기능의 대신, 자세한 설명, 예제. 답을 맞히는 동안에는 감춘다. */
@Composable
private fun Explained(lang: Lang, sample: Sample, mask: Mask, modifier: Modifier = Modifier) {
    if (mask == Mask.HIDDEN) {
        Lack("답을 확인하면 설명이 나옵니다.", modifier)
        return
    }
    Lack(sample.lack, modifier)
    sample.detail?.let { DetailBody(lang, it, modifier) }
}

/** 카드 한 장에서 한 언어의 문법만 자세히 본다. */
@Composable
fun SyntaxPage(card: Card, lang: Lang, onCompare: () -> Unit) {
    val sample = card.samples.getValue(lang)
    BoxWithConstraints(Modifier.fillMaxSize()) {
        val size = fittedCodeSize(remember(sample) { listOf(showCode(sample).text) }, maxWidth)
        Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
            CardHead(card)
            LangLabel(lang, sample.lack.isNotEmpty(), Modifier.padding(start = CODE_PADDING, top = 12.dp, bottom = 4.dp))
            CodeBlock(lang, sample, size, Mask.NONE)
            CodeResult(card.output)
            Explained(lang, sample, Mask.NONE, Modifier.padding(top = 4.dp))
            SecondButton("다섯 언어로 견주기", Modifier.fillMaxWidth().padding(vertical = 16.dp), onClick = onCompare)
        }
    }
}

@Composable
private fun WideCard(
    card: Card,
    maskOf: (Lang) -> Mask,
    masked: Lang?,
    stage: Stage,
    model: StudyModel,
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
                CodeColumn(card, Lang.entries.take(split), size, maskOf, model, Modifier.weight(1f))
                CodeColumn(card, Lang.entries.drop(split), size, maskOf, model, Modifier.weight(1f))
            } else {
                // 다섯 언어가 한 화면에 다 들어가지 않으면 두 언어를 골라 나란히 견준다.
                val left = model.leftLang
                val right = model.rightLang
                    ?: masked?.takeIf { stage != Stage.LOOK && it != left }
                    ?: Lang.entries.first { it != left && it != Lang.PYTHON }
                val pair = fittedCodeSize(
                    remember(card, left, right) { listOf(left, right).map { showCode(card.samples.getValue(it)).text } },
                    column,
                )
                Chosen(card, left, pair, maskOf, model, Modifier.weight(1f)) { model.compare(true, it, right) }
                Chosen(card, right, pair, maskOf, model, Modifier.weight(1f)) { model.compare(false, it, right) }
            }
        }
        if (split == null && card.lacks.isNotEmpty() && stage != Stage.GUESS) {
            Heading("없는 언어와 대신 쓰는 방법")
            for (lang in card.lacks) {
                Row(Modifier.padding(bottom = 6.dp)) {
                    LangLabel(lang, false, Modifier.width(96.dp))
                    Text(inlineCode(card.samples.getValue(lang).lack), style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
        if (stage != Stage.GUESS) Notes(card)
        Spacer(Modifier.height(16.dp))
    }
}

/** 언어를 고르는 줄과, 고른 언어의 코드 전체 */
@Composable
private fun Chosen(
    card: Card,
    lang: Lang,
    size: TextUnit,
    maskOf: (Lang) -> Mask,
    model: StudyModel,
    modifier: Modifier,
    onChoose: (Lang) -> Unit,
) {
    Column(modifier) {
        LangTabs(lang, onChoose)
        Spacer(Modifier.height(4.dp))
        Opening(lang, card.samples.getValue(lang), size, maskOf(lang), model)
    }
}

/** 왼쪽 단에 놓을 언어의 수. 두 단이 [room] 안에 들어가지 않으면 null. */
private fun splitColumns(card: Card, lineHeight: Dp, room: Dp): Int? {
    // 없는 기능의 설명은 두세 줄로 접힌다고 보고 자리를 넉넉히 잡는다.
    val heights = card.samples.values.map {
        codeHeight(it, lineHeight).value + GAP.value + if (it.lack.isEmpty()) 0f else LACK_ROOM.value
    }
    val taller = { n: Int -> maxOf(heights.take(n).sum(), heights.drop(n).sum()) }
    val best = (1 until heights.size).minBy(taller)
    return best.takeIf { taller(it) <= room.value }
}

@Composable
private fun CodeColumn(card: Card, langs: List<Lang>, size: TextUnit, maskOf: (Lang) -> Mask, model: StudyModel, modifier: Modifier) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(GAP)) {
        for (lang in langs) Opening(lang, card.samples.getValue(lang), size, maskOf(lang), model, showLack = true)
    }
}

/** 펼친 화면의 한 언어: 누르면 코드 아래로 설명이 펼쳐진다. */
@Composable
private fun Opening(lang: Lang, sample: Sample, size: TextUnit, mask: Mask, model: StudyModel, showLack: Boolean = false) {
    val open = lang in model.openLangs
    Column {
        Column(
            Modifier.clip(RoundedCornerShape(10.dp))
                .clickable(onClickLabel = if (open) "접기" else "자세히 보기", role = Role.Button) { model.toggleLang(lang) },
        ) {
            LangRow(lang, sample.lack.isNotEmpty(), open, Modifier.heightIn(min = LABEL_HEIGHT).padding(horizontal = CODE_PADDING))
            CodeBlock(lang, sample, size, mask)
        }
        if (open) {
            Explained(lang, sample, mask, Modifier.padding(horizontal = 4.dp))
        } else if (showLack && mask != Mask.HIDDEN) {
            Lack(sample.lack, Modifier.padding(horizontal = CODE_PADDING))
        }
    }
}

@Composable
private fun LangTabs(chosen: Lang, onChoose: (Lang) -> Unit) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        for (lang in Lang.entries) {
            val on = lang == chosen
            Box(
                Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .background(if (on) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.background)
                    .clickable(role = Role.Tab) { onChoose(lang) }
                    .semantics { selected = on }
                    .heightIn(min = 44.dp)
                    .padding(horizontal = 6.dp),
                Alignment.Center,
            ) {
                Text(
                    lang.label,
                    color = LocalCodeColors.current.langs.getValue(lang),
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = if (on) FontWeight.Bold else FontWeight.Normal,
                    maxLines = 1,
                )
            }
        }
    }
}

/** 그 언어에 무엇이 없고 대신 어떻게 하는지 */
@Composable
fun Lack(text: String, modifier: Modifier = Modifier) {
    if (text.isEmpty()) return
    Text(
        inlineCode(text),
        modifier.padding(top = 4.dp),
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        style = MaterialTheme.typography.bodyMedium,
    )
}

@Composable
private fun CardHead(card: Card) {
    Text(card.title, Modifier.padding(top = 8.dp), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
    Text(
        inlineCode(card.task),
        Modifier.padding(top = 2.dp),
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        style = MaterialTheme.typography.bodyLarge,
    )
}

@Composable
fun Output(text: String) {
    val colors = LocalCodeColors.current
    Heading("출력")
    Text(text, color = colors.text, style = codeStyle(MaterialTheme.typography.bodyLarge.fontSize))
}

@Composable
private fun Notes(card: Card) {
    Output(card.output)
    Heading("눈여겨볼 차이")
    for (note in card.notes) {
        NoteText(note, Modifier.padding(bottom = 12.dp))
    }
}
