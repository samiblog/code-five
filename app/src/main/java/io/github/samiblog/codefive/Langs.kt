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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/** 언어: 한 언어를 골라 그 언어만 배운다. */
@Composable
fun LangsTab(model: StudyModel, wide: Boolean, modifier: Modifier) {
    val next = model.nextLesson
    Column(modifier) {
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState())) {
            TabTitle("언어", "한 언어를 골라 기초부터 차례로 배웁니다.")
            for (row in Lang.entries.chunked(if (wide) 2 else 1)) {
                Row(Modifier.padding(bottom = EDGE), Arrangement.spacedBy(EDGE)) {
                    for (lang in row) LangCard(model, lang, Modifier.weight(1f))
                    if (wide && row.size == 1) Spacer(Modifier.weight(1f))
                }
            }
        }
        if (next != null) BottomBar {
            MainButton("${next.lang.label} 이어 배우기", Modifier.weight(1f)) { model.openLesson(next) }
        }
    }
}

@Composable
private fun LangCard(model: StudyModel, lang: Lang, modifier: Modifier) {
    val lessons = model.lessons(lang)
    val done = lessons.count { it.id in model.course.done }
    Panel(modifier.clip(PANEL).clickable(role = Role.Button) { model.openLang(lang) }) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                lang.label,
                Modifier.weight(1f),
                color = LocalCodeColors.current.langs.getValue(lang),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
            )
            Text(
                "$done / ${lessons.size}편",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodyMedium,
            )
        }
        Text(
            keepWords(model.course.next(lessons)?.let { "다음: ${it.title}" } ?: "과정을 모두 마쳤습니다."),
            Modifier.padding(top = 2.dp, bottom = 8.dp),
            style = MaterialTheme.typography.bodyMedium,
        )
        Bar(done.toFloat() / lessons.size, Modifier.fillMaxWidth())
    }
}

/** 고른 언어 하나: 차례로 배우는 과정과, 카드마다 이 언어의 문법만 모은 목록 */
@Composable
fun LangScreen(model: StudyModel, wide: Boolean) {
    val lang = model.lang
    Column(Modifier.fillMaxSize().padding(horizontal = EDGE)) {
        key(model.langPart) {
            LazyVerticalGrid(
                GridCells.Fixed(if (wide) 2 else 1),
                Modifier.weight(1f),
                rememberLazyGridState(),
                horizontalArrangement = Arrangement.spacedBy(EDGE),
            ) {
                item(span = { GridItemSpan(maxLineSpan) }) {
                    Column {
                        TabTitle(
                            lang.label,
                            if (model.langPart == LangPart.COURSE) "앞에서부터 차례로 읽으면 뼈대가 잡힙니다."
                            else "카드 ${model.cards.size}장에 나오는 문법을 ${lang.label}만 봅니다.",
                        )
                    }
                }
                if (model.langPart == LangPart.COURSE) {
                    items(model.lessons(lang), key = { it.id }) { lesson ->
                        LessonRow(lesson, lesson.id in model.course.done) { model.openLesson(lesson) }
                    }
                } else {
                    for ((topic, cards) in model.topics) {
                        val open = topic in model.openTopics
                        item(key = topic, span = { GridItemSpan(maxLineSpan) }) {
                            TopicRow(topic, cards.size, open, true) { model.toggle(topic) }
                        }
                        if (open) items(cards, key = { it.id }) { card ->
                            CardRow(card, "", card.lacks.filter { it == lang }) { model.open(card, model.cards, lang) }
                        }
                    }
                }
            }
        }
        Row(Modifier.padding(top = 8.dp), Arrangement.spacedBy(8.dp)) {
            for (part in LangPart.entries) Chip(part.label, part == model.langPart, Modifier.weight(1f)) { model.langPart = part }
        }
        BottomBar {
            BackButton("언어 목록") { model.back() }
            SecondButton("${lang.label} 퀴즈", Modifier.weight(1f)) {
                model.quizScope = lang.label
                model.startQuiz()
            }
        }
    }
}

@Composable
private fun LessonRow(lesson: Lesson, done: Boolean, onClick: () -> Unit) {
    Row(
        Modifier
            .padding(bottom = 8.dp)
            .fillMaxWidth()
            .clip(PANEL)
            .background(LocalCodeColors.current.background)
            .clickable(role = Role.Button, onClick = onClick)
            .heightIn(min = 64.dp)
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            "${lesson.number}",
            Modifier.width(32.dp),
            color = LocalCodeColors.current.langs.getValue(lesson.lang),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
        )
        Column(Modifier.weight(1f)) {
            Text(keepWords(lesson.title), style = MaterialTheme.typography.titleMedium)
            Text(
                inlineCode(lesson.task),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodyMedium,
            )
        }
        if (done) {
            Text(
                "배움",
                Modifier.padding(start = 8.dp),
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
            )
        }
    }
}

/** 과정 한 편: 글과 코드를 차례로 읽고, 끝에서 문제를 푼다. */
@Composable
fun LessonScreen(model: StudyModel, lesson: Lesson) {
    val lessons = model.lessons(lesson.lang)
    val last = lesson.id == lessons.last().id
    Column(Modifier.fillMaxSize().padding(horizontal = EDGE)) {
        TopLine("${lesson.lang.label} 과정", lessons.indexOf(lesson), lessons.size)
        BoxWithConstraints(Modifier.weight(1f)) {
            // 한 편 안에서는 코드의 글자 크기를 똑같이 맞춘다.
            val codes = remember(lesson) { lesson.blocks.filterIsInstance<Block.Code>().map { it.text.replace("\t", "    ") } }
            val size = fittedCodeSize(codes, maxWidth)
            Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
                Text(
                    keepWords(lesson.title),
                    Modifier.padding(top = 10.dp),
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    inlineCode(lesson.task),
                    Modifier.padding(top = 2.dp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyLarge,
                )
                for (block in lesson.blocks) when (block) {
                    is Block.Head -> Text(
                        inlineCode(block.text),
                        Modifier.padding(top = 26.dp, bottom = 2.dp),
                        color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                    )
                    is Block.Para -> Text(inlineCode(block.text), Modifier.padding(top = 8.dp), style = MaterialTheme.typography.bodyLarge)
                    is Block.Item -> Row(Modifier.padding(top = 6.dp)) {
                        Text("•", Modifier.width(16.dp), style = MaterialTheme.typography.bodyLarge)
                        Text(inlineCode(block.text), style = MaterialTheme.typography.bodyLarge)
                    }
                    is Block.Code -> PlainCode(lesson.lang, block.text, Modifier.padding(top = 12.dp), size)
                    is Block.Out -> CodeResult(block.text, Modifier.padding(bottom = 6.dp))
                }
                if (lesson.related.isNotEmpty()) Related(model, lesson)
                LessonHead("확인 문제")
                for (quiz in lesson.quizzes) {
                    val picked = model.lessonPicks[quiz.id]
                    val choices = remember(quiz.id, model.lessonSeed) { options(quiz, model.lessonSeed) }
                    Question(quiz, null, picked != null)
                    Spacer(Modifier.height(10.dp))
                    Options(quiz, choices, picked, false) { model.answerLesson(quiz, it) }
                    if (picked != null) Verdict(quiz, choices, picked)
                    Spacer(Modifier.height(28.dp))
                }
            }
        }
        BottomBar {
            BackButton("목록") { model.back() }
            val label = when {
                lesson.id in model.course.done -> if (last) "과정 끝" else "다음 과정"
                last -> "다 배웠음"
                else -> "다 배웠음, 다음"
            }
            MainButton(label, Modifier.weight(1f)) { model.finishLesson() }
        }
    }
}

@Composable
private fun LessonHead(text: String) = Text(
    text,
    Modifier.padding(top = 30.dp, bottom = 10.dp),
    color = MaterialTheme.colorScheme.primary,
    style = MaterialTheme.typography.titleLarge,
    fontWeight = FontWeight.Bold,
)

/** 이 과정에서 배운 것을 다섯 언어로 견주어 보는 카드들 */
@Composable
private fun Related(model: StudyModel, lesson: Lesson) {
    val cards = lesson.related.map(model::card)
    LessonHead("다섯 언어로 견주기")
    for (card in cards) {
        Row(
            Modifier
                .padding(bottom = 6.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(MaterialTheme.colorScheme.secondaryContainer)
                .clickable(role = Role.Button) { model.open(card, cards) }
                .heightIn(min = 48.dp)
                .padding(horizontal = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(keepWords(card.title), color = MaterialTheme.colorScheme.onSecondaryContainer, style = MaterialTheme.typography.bodyLarge)
        }
    }
}
