package io.github.samiblog.codefive

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private val EDGE = 12.dp

@Composable
private fun isWide() = LocalConfiguration.current.screenWidthDp.dp >= WIDE

@Composable
fun App(model: StudyModel) {
    Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Box(Modifier.fillMaxSize().safeDrawingPadding()) {
            val wide = isWide()
            BackHandler(model.screen != Screen.HOME) { model.back(wide) }
            when (model.screen) {
                Screen.HOME -> Home(model)
                Screen.STUDY -> StudyScreen(model)
                Screen.BROWSE -> BrowseScreen(model)
                Screen.DONE -> Done(model)
            }
        }
    }
}

@Composable
private fun Home(model: StudyModel) {
    val session = model.study.session
    Column(Modifier.fillMaxSize().padding(horizontal = EDGE)) {
        LazyColumn(Modifier.weight(1f).fillMaxWidth()) {
            item {
                Text(
                    "코드 다섯",
                    Modifier.padding(top = 20.dp),
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    summary(model),
                    Modifier.padding(top = 4.dp, bottom = 12.dp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyLarge,
                )
            }
            itemsIndexed(model.cards) { i, card ->
                if (i == 0 || model.cards[i - 1].topic != card.topic) {
                    Text(
                        card.topic,
                        Modifier.padding(top = 16.dp, bottom = 4.dp),
                        color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                    )
                }
                Row(
                    Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { model.browse(i) }
                        .heightIn(min = 48.dp)
                        .padding(horizontal = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text("${card.number}. ${card.title}", Modifier.weight(1f), style = MaterialTheme.typography.bodyLarge)
                    Text(
                        status(model.study.records[card.id], model.today),
                        Modifier.padding(start = 8.dp),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.bodySmall,
                    )
                }
            }
        }
        if (session != null || model.dueCount + model.newCount > 0) {
            BottomBar { BigButton(if (session != null) "이어 보기" else "시작하기", Modifier.weight(1f)) { model.startOrResume() } }
        }
    }
}

private fun summary(model: StudyModel): String {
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
    record == null -> "새 카드"
    record.due <= today -> "복습할 차례"
    record.due == today + 1 -> "내일 복습"
    else -> "${record.due - today}일 뒤 복습"
}

@Composable
private fun StudyScreen(model: StudyModel) {
    val session = model.study.session ?: return
    val card = model.card(session.currentId)
    val masked = hiddenLang(card, model.study.records[card.id])
    Column(Modifier.fillMaxSize().padding(horizontal = EDGE)) {
        TopBar("${session.index + 1} / ${session.ids.size}", card.topic, model)
        CardView(card, masked, session.stage, model.openLang, { model.openLang = it }, isWide(), Modifier.weight(1f))
        BottomBar {
            when (session.stage) {
                Stage.LOOK -> BigButton("가려 맞히기", Modifier.weight(1f)) { model.advance(Stage.GUESS) }
                Stage.GUESS -> BigButton("${masked.label} 답 확인하기", Modifier.weight(1f)) { model.advance(Stage.CHECK) }
                Stage.CHECK -> {
                    FilledTonalButton({ model.mark(false) }, Modifier.weight(1f).heightIn(min = 56.dp)) {
                        Text("헷갈림", style = MaterialTheme.typography.titleMedium)
                    }
                    BigButton("알겠음", Modifier.weight(1f)) { model.mark(true) }
                }
            }
        }
    }
}

@Composable
private fun BrowseScreen(model: StudyModel) {
    val i = model.browseIndex
    val card = model.cards[i]
    Column(Modifier.fillMaxSize().padding(horizontal = EDGE)) {
        TopBar("${card.number}번 카드", card.topic, model)
        CardView(card, null, Stage.LOOK, model.openLang, { model.openLang = it }, isWide(), Modifier.weight(1f))
        BottomBar {
            FilledTonalButton({ model.browse(i - 1) }, Modifier.weight(1f).heightIn(min = 56.dp), enabled = i > 0) {
                Text("이전 카드", style = MaterialTheme.typography.titleMedium)
            }
            FilledTonalButton(
                { model.browse(i + 1) },
                Modifier.weight(1f).heightIn(min = 56.dp),
                enabled = i < model.cards.lastIndex,
            ) {
                Text("다음 카드", style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}

@Composable
private fun Done(model: StudyModel) {
    Column(
        Modifier.fillMaxSize().padding(horizontal = EDGE),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(Modifier.weight(1f), Arrangement.Center, Alignment.CenterHorizontally) {
            Text("이번 묶음을 다 봤습니다", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text(
                summary(model),
                Modifier.padding(top = 8.dp),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodyLarge,
            )
        }
        BottomBar {
            FilledTonalButton({ model.home() }, Modifier.weight(1f).heightIn(min = 56.dp)) {
                Text("처음으로", style = MaterialTheme.typography.titleMedium)
            }
            if (model.dueCount + model.newCount > 0) {
                BigButton("더 보기", Modifier.weight(1f)) { model.startOrResume() }
            }
        }
    }
}

@Composable
private fun TopBar(count: String, topic: String, model: StudyModel) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        val wide = isWide()
        TextButton({ model.back(wide) }) { Text(if (model.openLang != null && !wide) "핵심 보기" else "처음으로") }
        Text(
            topic,
            Modifier.weight(1f).padding(horizontal = 8.dp),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.bodySmall,
            maxLines = 1,
        )
        Text(count, style = MaterialTheme.typography.labelLarge)
    }
}

@Composable
private fun BottomBar(content: @Composable androidx.compose.foundation.layout.RowScope.() -> Unit) {
    Row(
        Modifier.widthIn(max = 560.dp).fillMaxWidth().padding(vertical = 10.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        content = content,
    )
}

@Composable
private fun BigButton(text: String, modifier: Modifier, onClick: () -> Unit) {
    Button(onClick, modifier.heightIn(min = 56.dp)) { Text(text, style = MaterialTheme.typography.titleMedium) }
}
