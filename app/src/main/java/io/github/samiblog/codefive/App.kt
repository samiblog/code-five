package io.github.samiblog.codefive

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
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
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.key
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@Composable
fun isWide() = LocalConfiguration.current.screenWidthDp.dp >= WIDE

@Composable
fun App(model: StudyModel) {
    Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Box(Modifier.fillMaxSize().safeDrawingPadding()) {
            val wide = isWide()
            BackHandler(model.screen != Screen.TODAY) { model.back(wide) }
            when (model.screen) {
                Screen.TODAY -> Tabs(model) { TodayTab(model, wide, it) }
                Screen.CARDS -> Tabs(model) { CardsTab(model, wide, it) }
                Screen.QUIZZES -> Tabs(model) { QuizTab(model, wide, it) }
                Screen.STUDY -> StudyScreen(model, wide)
                Screen.STUDY_DONE -> StudyDone(model)
                Screen.BROWSE -> key(model.browseCards) { BrowseScreen(model, wide) }
                Screen.QUIZ -> QuizScreen(model, wide)
                Screen.QUIZ_DONE -> QuizDone(model)
            }
        }
    }
}

private val TABS = listOf(Screen.TODAY to "오늘", Screen.CARDS to "카드", Screen.QUIZZES to "퀴즈")

/** 세 갈래의 첫 화면. 갈래를 고르는 줄은 엄지가 닿는 맨 아래에 둔다. */
@Composable
private fun Tabs(model: StudyModel, content: @Composable (Modifier) -> Unit) {
    val scheme = MaterialTheme.colorScheme
    Column(Modifier.fillMaxSize().padding(horizontal = EDGE)) {
        content(Modifier.weight(1f))
        Row(
            Modifier.fillMaxWidth().padding(bottom = 6.dp).clip(RoundedCornerShape(18.dp))
                .background(scheme.secondaryContainer).padding(4.dp),
            Arrangement.spacedBy(4.dp),
        ) {
            for ((tab, label) in TABS) {
                val on = model.screen == tab
                Box(
                    Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(14.dp))
                        .background(if (on) scheme.background else scheme.secondaryContainer)
                        .clickable(role = Role.Tab) { model.go(tab) }
                        .semantics { selected = on }
                        .heightIn(min = 48.dp),
                    Alignment.Center,
                ) {
                    Text(
                        label,
                        color = if (on) scheme.primary else scheme.onSurfaceVariant,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = if (on) FontWeight.Bold else FontWeight.Normal,
                    )
                }
            }
        }
    }
}

@Composable
private fun StudyScreen(model: StudyModel, wide: Boolean) {
    val session = model.study.session ?: return
    val card = model.card(session.currentId)
    val masked = hiddenLang(card, model.study.records[card.id])
    Column(Modifier.fillMaxSize().padding(horizontal = EDGE)) {
        TopLine(card.topic, session.index, session.ids.size)
        CardView(card, masked, session.stage, model, wide, Modifier.weight(1f))
        BottomBar {
            if (model.openLang != null && !wide) {
                BackButton("핵심 보기") { model.back(wide) }
            } else if (session.stage != Stage.CHECK) {
                BackButton("나가기") { model.back(wide) }
            }
            when (session.stage) {
                Stage.LOOK -> MainButton("가려 맞히기", Modifier.weight(1f)) { model.advance(Stage.GUESS) }
                Stage.GUESS -> MainButton("답 확인하기", Modifier.weight(1f)) { model.advance(Stage.CHECK) }
                Stage.CHECK -> {
                    SecondButton("헷갈림", Modifier.weight(1f)) { model.mark(false) }
                    MainButton("알겠음", Modifier.weight(1f)) { model.mark(true) }
                }
            }
        }
    }
}

/** 목록에서 연 카드. 옆으로 밀거나 아래 단추로 넘긴다. */
@Composable
private fun BrowseScreen(model: StudyModel, wide: Boolean) {
    val cards = model.browseCards
    val pager = rememberPagerState(model.browseIndex) { cards.size }
    val scope = rememberCoroutineScope()
    LaunchedEffect(pager) { snapshotFlow { pager.settledPage }.collect { model.browse(it) } }
    fun turn(by: Int) {
        val to = (pager.targetPage + by).coerceIn(cards.indices)
        model.openLang = null
        scope.launch { pager.animateScrollToPage(to) }
    }
    Column(Modifier.fillMaxSize().padding(horizontal = EDGE)) {
        TopLine(cards[pager.currentPage].topic, pager.currentPage, cards.size)
        HorizontalPager(
            pager,
            Modifier.weight(1f),
            pageSpacing = EDGE,
            // 한 언어의 코드를 보는 동안에는 옆으로 밀면 언어가 바뀐다.
            userScrollEnabled = wide || model.openLang == null,
        ) { page -> CardView(cards[page], null, Stage.LOOK, model, wide) }
        BottomBar {
            if (model.openLang != null && !wide) {
                BackButton("핵심 보기") { model.back(wide) }
            } else {
                BackButton("목록") { model.back(wide) }
            }
            SecondButton("이전", Modifier.weight(1f), pager.targetPage > 0) { turn(-1) }
            SecondButton("다음", Modifier.weight(1f), pager.targetPage < cards.lastIndex) { turn(1) }
        }
    }
}

@Composable
private fun StudyDone(model: StudyModel) {
    Column(Modifier.fillMaxSize().padding(horizontal = EDGE), horizontalAlignment = Alignment.CenterHorizontally) {
        Column(Modifier.weight(1f), Arrangement.Center, Alignment.CenterHorizontally) {
            Text("이번 묶음을 다 봤습니다", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text(
                keepWords(summary(model)),
                Modifier.padding(top = 8.dp),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodyLarge,
            )
        }
        BottomBar {
            BackButton("처음으로") { model.go(Screen.TODAY) }
            MainButton("본 카드로 퀴즈 풀기", Modifier.weight(1f)) {
                model.quizScope = SCOPE_SEEN
                model.startQuiz()
            }
        }
        if (model.dueCount + model.newCount > 0) {
            SecondButton("카드 더 보기", Modifier.fillMaxWidth().padding(bottom = 8.dp)) { model.startOrResume() }
        }
    }
}
