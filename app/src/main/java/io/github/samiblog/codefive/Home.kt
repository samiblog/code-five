package io.github.samiblog.codefive

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

@Composable
fun TabTitle(title: String, detail: String) {
    Text(
        keepWords(title),
        Modifier.padding(top = 18.dp),
        style = MaterialTheme.typography.headlineSmall,
        fontWeight = FontWeight.Bold,
    )
    Text(
        keepWords(detail),
        Modifier.padding(top = 2.dp, bottom = 12.dp),
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        style = MaterialTheme.typography.bodyLarge,
    )
}

@Composable
fun Panel(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    Column(
        modifier.fillMaxWidth().clip(PANEL).background(LocalCodeColors.current.background)
            .padding(horizontal = 14.dp, vertical = 12.dp),
    ) { content() }
}

/** 오늘: 지금 볼 카드와 주제마다 본 정도 */
@Composable
fun TodayTab(model: StudyModel, wide: Boolean, modifier: Modifier) {
    val next = model.upNext
    Column(modifier) {
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState())) {
            TabTitle("코드 다섯", summary(model))
            newsLine(model.checkup, model.today).takeIf { it.isNotEmpty() }?.let {
                Text(keepWords(it), Modifier.padding(bottom = 12.dp), MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.bodyLarge)
            }
            if (wide) {
                Row(horizontalArrangement = Arrangement.spacedBy(EDGE)) {
                    Column(Modifier.weight(1f), Arrangement.spacedBy(EDGE)) {
                        UpNext(model, next, Modifier)
                        NextLesson(model)
                    }
                    Progress(model, Modifier.weight(1f))
                }
            } else {
                UpNext(model, next, Modifier)
                Spacer(Modifier.height(EDGE))
                NextLesson(model)
                Spacer(Modifier.height(EDGE))
                Progress(model, Modifier)
            }
        }
        BottomBar {
            if (next.isEmpty()) {
                MainButton("퀴즈 풀기", Modifier.weight(1f)) { model.go(Screen.QUIZZES) }
            } else {
                val label = if (model.study.session != null) "이어 보기" else "시작하기"
                MainButton(label, Modifier.weight(1f)) { model.startOrResume() }
            }
        }
    }
}

@Composable
private fun UpNext(model: StudyModel, next: List<Card>, modifier: Modifier) {
    if (next.isEmpty()) return
    Panel(modifier) {
        Text("지금 볼 카드 ${next.size}장", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        for (card in next) {
            Row(Modifier.padding(top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                Text(card.title, Modifier.weight(1f), style = MaterialTheme.typography.bodyLarge)
                Text(
                    if (card.id in model.study.records) "복습" else "새 카드",
                    Modifier.padding(start = 8.dp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodySmall,
                )
            }
        }
    }
}

/** 한 언어 과정에서 이어서 배울 것. 아직 시작하지 않았으면 언어 화면으로 이끈다. */
@Composable
private fun NextLesson(model: StudyModel) {
    val next = model.nextLesson
    Panel(Modifier.clip(PANEL).clickable(role = Role.Button) { if (next != null) model.openLesson(next) else model.go(Screen.LANGS) }) {
        Text("한 언어씩 배우기", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        if (next != null) LangLabel(next.lang, false, Modifier.padding(top = 8.dp))
        Text(
            keepWords(next?.let { "${it.number}. ${it.title}" } ?: "언어를 골라 기초부터 차례로 배웁니다."),
            Modifier.padding(top = 2.dp),
            style = MaterialTheme.typography.bodyLarge,
        )
    }
}

@Composable
private fun Progress(model: StudyModel, modifier: Modifier) {
    Panel(modifier) {
        Text("주제마다 본 카드", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        for ((topic, cards) in model.topics) {
            val seen = cards.count { it.id in model.study.records }
            Row(Modifier.padding(top = 10.dp)) {
                Text(topic, Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
                Text(
                    "$seen / ${cards.size}",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
            Bar(seen.toFloat() / cards.size, Modifier.fillMaxWidth().padding(top = 4.dp))
        }
    }
}

fun summary(model: StudyModel): String {
    val session = model.study.session
    val due = model.dueCount
    val new = model.newCount
    return when {
        session != null -> "보던 카드가 ${session.ids.size - session.index}장 남아 있습니다."
        due > 0 && new > 0 -> "복습할 카드 ${due}장, 새 카드 ${new}장이 있습니다."
        due > 0 -> "복습할 카드가 ${due}장 있습니다."
        new > 0 -> "새 카드가 ${new}장 있습니다."
        else -> "오늘 볼 카드를 다 봤습니다. 다음 복습은 ${after(model)}입니다."
    }
}

private fun after(model: StudyModel): String {
    val days = (model.nextDue ?: model.today) - model.today
    return if (days <= 1) "내일" else "${days}일 뒤"
}

private fun status(record: Record?, today: Long): String = when {
    record == null -> ""
    record.due <= today -> "복습할 차례"
    record.due == today + 1 -> "내일 복습"
    else -> "${record.due - today}일 뒤 복습"
}

/** 카드: 주제를 펼쳐 카드를 고른다. 골라 보기를 켜면 맞는 카드만 모두 펼친다. */
@Composable
fun CardsTab(model: StudyModel, wide: Boolean, modifier: Modifier) {
    val shown = model.topics.mapValues { (_, cards) -> model.filtered(cards) }.filterValues { it.isNotEmpty() }
    val among = shown.values.flatten()
    Column(modifier) {
        LazyVerticalGrid(
            GridCells.Fixed(if (wide) 2 else 1),
            Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(EDGE),
        ) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                Column {
                    TabTitle("카드", about(model.filter, among.size))
                    DeckRow(model)
                }
            }
            for ((topic, cards) in shown) {
                val open = model.filter != CardFilter.ALL || topic in model.openTopics
                item(key = topic, span = { GridItemSpan(maxLineSpan) }) {
                    TopicRow(topic, cards.size, open, model.filter == CardFilter.ALL) { model.toggle(topic) }
                }
                if (open) {
                    items(cards, key = { it.id }) { card ->
                        CardRow(card, status(model.study.records[card.id], model.today)) { model.open(card, among) }
                    }
                }
            }
        }
        Choices(CardFilter.entries.map { it.label }, model.filter.label, Modifier.padding(vertical = 8.dp)) { label ->
            model.filter = CardFilter.entries.first { it.label == label }
        }
    }
}

/** 카드를 언제 고쳤고 언제 확인했는지. 저절로 확인하므로 단추는 작게 둔다. */
@Composable
private fun DeckRow(model: StudyModel) {
    val zone = ZoneId.systemDefault()
    val checkedOn = model.checkup.at.takeIf { it > 0 }?.let { Instant.ofEpochMilli(it).atZone(zone).toLocalDate() }
    val line = deckLine(model.deck, model.checkup, LocalDate.ofEpochDay(model.today), checkedOn)
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(
            keepWords(model.checkResult.ifEmpty { line }),
            Modifier.weight(1f),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.bodyMedium,
        )
        TextButton({ model.checkCards(asked = true) }, enabled = !model.checking) {
            Text(if (model.checking) "확인하는 중" else "새 카드 확인")
        }
    }
}

private fun about(filter: CardFilter, count: Int): String = when (filter) {
    CardFilter.ALL -> "모두 ${count}장입니다. 주제를 누르면 펼쳐집니다."
    CardFilter.CONFUSED -> if (count == 0) "헷갈림으로 표시한 카드가 없습니다." else "헷갈림으로 표시한 카드가 ${count}장 있습니다."
    CardFilter.LACKS -> "어떤 언어에 없는 기능과 대신 쓰는 방법을 적은 카드 ${count}장입니다."
}

@Composable
fun TopicRow(topic: String, count: Int, open: Boolean, canToggle: Boolean, onToggle: () -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(top = 8.dp)
            .clip(PANEL)
            .background(LocalCodeColors.current.background)
            .clickable(enabled = canToggle, onClickLabel = if (open) "접기" else "펼치기", role = Role.Button, onClick = onToggle)
            .heightIn(min = 52.dp)
            .padding(horizontal = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            topic,
            Modifier.weight(1f),
            color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
        )
        Text(
            if (canToggle) "${count}장 ${if (open) "▴" else "▾"}" else "${count}장",
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.bodyMedium,
        )
    }
}

@Composable
fun CardRow(card: Card, status: String, lacks: List<Lang> = card.lacks, onClick: () -> Unit) {
    Column(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .clickable(role = Role.Button, onClick = onClick)
            .heightIn(min = 52.dp)
            .padding(horizontal = 14.dp, vertical = 6.dp),
        Arrangement.Center,
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(card.title, Modifier.weight(1f), style = MaterialTheme.typography.bodyLarge)
            Text(
                status,
                Modifier.padding(start = 8.dp),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodySmall,
            )
        }
        if (lacks.isNotEmpty()) {
            Row(Modifier.padding(top = 2.dp), verticalAlignment = Alignment.CenterVertically) {
                for (lang in lacks) {
                    Text(
                        lang.label,
                        color = LocalCodeColors.current.langs.getValue(lang),
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Bold,
                    )
                    Spacer(Modifier.width(6.dp))
                }
                Text("없음", color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}
