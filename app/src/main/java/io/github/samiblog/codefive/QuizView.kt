package io.github.samiblog.codefive

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.flow.collectLatest

/** 답이 ‘오류’인 문제는 코드가 아니라 말로 보여 준다. */
private const val ERROR = "오류"

/** 이보다 긴 보기가 있으면 한 줄에 하나씩 놓는다. */
private const val SHORT_OPTION = 11

/** 글자를 이만큼 키워 쓰면 보기를 나란히 놓지 않는다. */
private const val BIG_FONT = 1.15f

/** 퀴즈: 낼 범위를 고르고 시작한다. */
@Composable
fun QuizTab(model: StudyModel, wide: Boolean, modifier: Modifier) {
    val log = model.quizLog
    val scopes = buildList {
        add(SCOPE_ALL)
        if (model.study.records.isNotEmpty()) add(SCOPE_SEEN)
        if (missedIds(log).isNotEmpty()) add(SCOPE_MISSED)
        addAll(Lang.entries.map { it.label })
        addAll(model.topics.keys)
    }
    val scope = model.quizScope.takeIf { it in scopes } ?: SCOPE_ALL
    val count = model.quizzesIn(scope).size
    Column(modifier) {
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState())) {
            val solved = model.quizzes.count { it.id in log.tallies }
            val right = log.tallies.values.sumOf { it.right }
            val tried = right + log.tallies.values.sumOf { it.wrong }
            TabTitle(
                "퀴즈",
                if (tried == 0) "모두 ${model.quizzes.size}문제가 있습니다. 한 번에 ${QUIZ_PER_RUN}문제씩 풉니다."
                else "${model.quizzes.size}문제 가운데 ${solved}문제를 풀었고, 푼 답의 ${right * 100 / tried}%가 맞았습니다.",
            )
            Text("어디서 낼까요?", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            for (row in scopes.chunked(if (wide) 4 else 2)) {
                Row(Modifier.fillMaxWidth().padding(top = 8.dp), Arrangement.spacedBy(8.dp)) {
                    for (label in row) Chip(label, label == scope, Modifier.weight(1f)) { model.quizScope = label }
                    repeat((if (wide) 4 else 2) - row.size) { Spacer(Modifier.weight(1f)) }
                }
            }
            Spacer(Modifier.height(16.dp))
        }
        val run = log.run
        BottomBar {
            if (run != null) {
                SecondButton("새로 풀기", Modifier.weight(1f)) { model.startQuiz(model.quizzesIn(scope)) }
                val left = run.ids.size - run.index - if (run.picked != null) 1 else 0
                MainButton(if (left > 0) "이어 풀기" else "결과 보기", Modifier.weight(1f)) { model.resumeQuiz() }
            } else {
                MainButton("${minOf(count, QUIZ_PER_RUN)}문제 풀기", Modifier.weight(1f)) {
                    model.startQuiz(model.quizzesIn(scope))
                }
            }
        }
    }
}

@Composable
fun QuizScreen(model: StudyModel, wide: Boolean) {
    val run = model.quizLog.run ?: return
    val quiz = model.quiz(run.currentId)
    val card = model.deck.cardById[quiz.sourceId]
    val choices = remember(quiz.id, run.seed) { options(quiz, run.seed) }
    val answered = run.picked != null
    Column(Modifier.fillMaxSize().padding(horizontal = EDGE)) {
        TopLine(model.sourceTopic(quiz), run.index, run.ids.size)
        key(quiz.id) {
            if (wide) {
                Row(Modifier.weight(1f).padding(top = 12.dp), Arrangement.spacedBy(EDGE)) {
                    Column(Modifier.weight(1f).verticalScroll(rememberScrollState())) { Question(quiz, card, answered) }
                    // 두 손으로 들어도 엄지가 닿게 보기를 아래에 붙인다.
                    Column(Modifier.weight(1f).fillMaxHeight().verticalScroll(rememberScrollState()), Arrangement.Bottom) {
                        if (answered) Verdict(quiz, choices, run.picked)
                        Spacer(Modifier.height(8.dp))
                        Options(quiz, choices, run.picked, false) { model.answer(it) }
                    }
                }
            } else {
                val scroll = rememberScrollState()
                // 답을 고르면 풀이가 보이는 데까지 내려간다.
                LaunchedEffect(answered) {
                    if (answered) snapshotFlow { scroll.maxValue }.collectLatest { scroll.animateScrollTo(it) }
                }
                Column(Modifier.weight(1f).padding(top = 10.dp).verticalScroll(scroll)) {
                    Question(quiz, card, answered)
                    if (answered) Verdict(quiz, choices, run.picked)
                    Spacer(Modifier.height(8.dp))
                }
                val short = choices.all { columns(it) <= SHORT_OPTION } && LocalDensity.current.fontScale < BIG_FONT
                Options(quiz, choices, run.picked, short, trim = true) { model.answer(it) }
            }
        }
        BottomBar {
            BackButton("나가기") { model.back() }
            if (answered) {
                MainButton(if (run.isLast) "결과 보기" else "다음 문제", Modifier.weight(1f)) { model.nextQuiz() }
            } else {
                SecondButton("모르겠음", Modifier.weight(1f)) { model.answer(DONT_KNOW) }
            }
        }
    }
}

/** 한글을 두 칸으로 센 글자 수 */
private fun columns(text: String) = text.length + text.count { it.code >= 0x1100 }

/** 문제와 코드. 과정에서 나온 문제에는 [card]가 없다. */
@Composable
fun Question(quiz: Quiz, card: Card?, answered: Boolean) {
    Text(inlineCode(quiz.ask), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
    if (card != null && quiz.kind == QuizKind.BLANK) {
        Text(
            inlineCode(card.task),
            Modifier.padding(top = 4.dp),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.bodyLarge,
        )
    }
    val sample = card?.samples?.getValue(quiz.lang)
    val shown = remember(quiz.id, answered) {
        when {
            quiz.code.isNotEmpty() -> Shown(quiz.code.replace("\t", "    "), IntRange.EMPTY, null)
            sample == null -> null
            quiz.kind == QuizKind.BLANK -> if (answered) showCode(sample) else showBlank(sample)
            // 답을 고르기 전에는 어느 언어의 코드인지 알 수 없게 아무것도 보여 주지 않는다.
            else -> if (answered) showCode(sample) else null
        }
    } ?: return
    Spacer(Modifier.height(10.dp))
    BoxWithConstraints(Modifier.fillMaxWidth()) {
        val colors = LocalCodeColors.current
        val mask = if (quiz.kind != QuizKind.BLANK) Mask.NONE else if (answered) Mask.ANSWER else Mask.HIDDEN
        Text(
            codeText(quiz.lang, shown, mask, markKey = false),
            Modifier.fillMaxWidth().clip(PANEL).background(colors.background).padding(CODE_PADDING),
            color = colors.text,
            style = codeStyle(fittedCodeSize(remember(shown) { listOf(shown.text) }, maxWidth)),
        )
    }
    if (card != null && quiz.kind == QuizKind.BLANK) Output(card.output)
}

@Composable
fun Options(
    quiz: Quiz,
    choices: List<String>,
    picked: Int?,
    paired: Boolean,
    trim: Boolean = false,
    onPick: (Int) -> Unit,
) {
    // 좁은 화면에서는 답을 고른 뒤 정답과 고른 답만 남겨, 풀이가 보일 자리를 만든다.
    val kept = choices.indices.filter { !trim || paired || picked == null || it == picked || choices[it] == quiz.answer }
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        for (row in kept.chunked(if (paired) 2 else 1)) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                for (i in row) Option(quiz, choices[i], i == picked, picked != null, Modifier.weight(1f)) { onPick(i) }
                if (paired && row.size == 1) Spacer(Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun Option(quiz: Quiz, text: String, mine: Boolean, answered: Boolean, modifier: Modifier, onPick: () -> Unit) {
    val colors = LocalCodeColors.current
    val right = answered && text == quiz.answer
    Row(
        modifier
            .clip(RoundedCornerShape(12.dp))
            .background(if (right) colors.answer else if (mine) colors.wrong else colors.background)
            .clickable(enabled = !answered, role = Role.Button, onClick = onPick)
            .heightIn(min = 50.dp)
            .padding(horizontal = 11.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        val plain = quiz.kind == QuizKind.LACK || quiz.kind == QuizKind.CHOICE || (quiz.kind == QuizKind.OUTPUT && text == ERROR)
        Text(
            when {
                quiz.kind == QuizKind.CHOICE -> inlineCode(text)
                plain && text == ERROR -> AnnotatedString("오류가 납니다")
                else -> AnnotatedString(text)
            },
            Modifier.weight(1f),
            color = if (quiz.kind == QuizKind.LACK) colors.langs.getValue(Lang.entries.first { it.label == text }) else colors.text,
            style = MaterialTheme.typography.bodyLarge,
            fontFamily = if (plain) null else FontFamily.Monospace,
            fontWeight = if (quiz.kind == QuizKind.LACK) FontWeight.Bold else null,
        )
        // 색을 가려 보기 어려워도 알 수 있게 글로도 적는다.
        val tag = if (right) "정답" else if (mine) "오답" else return@Row
        Text(tag, Modifier.padding(start = 8.dp), color = colors.text, style = MaterialTheme.typography.labelLarge)
    }
}

@Composable
fun Verdict(quiz: Quiz, choices: List<String>, picked: Int?) {
    val right = picked != null && choices.getOrNull(picked) == quiz.answer
    Heading(if (right) "맞았습니다" else if (picked == DONT_KNOW) "답을 확인해 보세요" else "틀렸습니다")
    Text(inlineCode(quiz.why.replace("**", "")), style = MaterialTheme.typography.bodyLarge)
}

@Composable
fun QuizDone(model: StudyModel) {
    val run = model.quizLog.run ?: return
    val missed = run.missed.map(model::quiz)
    Column(Modifier.fillMaxSize().padding(horizontal = EDGE)) {
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState())) {
            TabTitle(
                "${run.ids.size}문제 중 ${run.ids.size - missed.size}문제를 맞혔습니다",
                if (missed.isEmpty()) "모두 맞혔습니다." else "틀린 문제를 누르면 그 문제가 나온 카드나 과정이 열립니다.",
            )
            for (quiz in missed) {
                Column(
                    Modifier
                        .padding(bottom = 8.dp)
                        .fillMaxWidth()
                        .clip(PANEL)
                        .background(LocalCodeColors.current.background)
                        .clickable(role = Role.Button) { model.openSource(quiz, missed) }
                        .heightIn(min = 56.dp)
                        .padding(horizontal = 14.dp, vertical = 8.dp),
                    Arrangement.Center,
                ) {
                    Text(model.sourceTitle(quiz), style = MaterialTheme.typography.titleMedium)
                    Text(
                        inlineCode(quiz.ask),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
            }
        }
        BottomBar {
            BackButton("나가기") { model.go(Screen.QUIZZES) }
            if (missed.isEmpty()) {
                MainButton("10문제 더", Modifier.weight(1f)) { model.startQuiz() }
            } else {
                SecondButton("오답 다시", Modifier.weight(1f)) { model.startQuiz(missed) }
                MainButton("더 풀기", Modifier.weight(1f)) { model.startQuiz() }
            }
        }
    }
}
