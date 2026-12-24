package io.github.samiblog.codefive

import java.io.File
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class QuizTest {
    private val dir = listOf(File("cards"), File("../cards")).first { it.isDirectory }
    private val cards = dir.listFiles()!!.filter { it.name.endsWith(".md") }.map { parseCard(it.name, it.readText()) }
    private val quizzes = cards.flatMap { it.quizzes }
    private val ids = quizzes.map { it.id }.toSet()

    @Test fun `문제를 모두 읽는다`() {
        assertTrue(quizzes.size >= 171)
        assertEquals(quizzes.size, ids.size)
        for (quiz in quizzes) {
            assertTrue(quiz.id, quiz.ask.isNotEmpty() && quiz.why.isNotEmpty() && quiz.answer.isNotEmpty())
            assertFalse(quiz.id, " " in quiz.id || "," in quiz.id)
            assertEquals(quiz.id, quiz.kind == QuizKind.OUTPUT, quiz.code.isNotEmpty())
        }
    }

    @Test fun `보기에 정답은 하나뿐이고 순서는 씨앗이 같으면 같다`() {
        for (quiz in quizzes) for (seed in listOf(1, 42, 999_999)) {
            val shown = options(quiz, seed)
            assertEquals(quiz.id, if (quiz.kind == QuizKind.LACK) 5 else 4, shown.toSet().size)
            assertEquals(quiz.id, 1, shown.count { it == quiz.answer })
            assertEquals(shown, options(quiz, seed))
        }
        val places = quizzes.filter { it.kind != QuizKind.LACK }.map { options(it, 7).indexOf(it.answer) }
        for (place in 0..3) assertTrue("정답이 $place 자리에 몰리거나 비지 않는다", places.count { it == place } in places.size / 8..places.size * 3 / 8)
    }

    @Test fun `빈칸은 답의 길이를 알려 주지 않는다`() {
        for (card in cards) for ((lang, sample) in card.samples) {
            if (lang == Lang.PYTHON) continue
            val blank = showBlank(sample)
            assertEquals(6, blank.hide!!.count())
            assertTrue(blank.text.substring(blank.hide!!).isBlank())
            assertEquals(showCode(sample).text, blank.text.replaceRange(blank.hide!!, sample.hide))
        }
    }

    @Test fun `틀린 문제를 넷까지 먼저 넣고 나머지는 새 문제로 채운다`() {
        val missed = quizzes.take(6).associate { it.id to Tally(0, 1, false) }
        val known = quizzes.drop(6).take(20).associate { it.id to Tally(1, 0, true) }
        val run = startRun(quizzes, QuizLog(missed + known), 5)!!
        assertEquals(QUIZ_PER_RUN, run.ids.toSet().size)
        assertEquals(4, run.ids.count { it in missed })
        assertEquals(0, run.ids.count { it in known })
        assertNull(startRun(emptyList(), QuizLog(), 5))
        assertEquals(3, startRun(quizzes.take(3), QuizLog(missed), 5)!!.ids.size)
    }

    @Test fun `한 문제는 한 번만 센다`() {
        val run = startRun(quizzes, QuizLog(), 5)!!
        val once = QuizLog(run = run).pick(2, right = false)
        assertEquals(once, once.pick(0, right = true))
        assertEquals(Tally(0, 1, false), once.tallies[run.currentId])
        assertEquals(listOf(run.currentId), once.run!!.missed)
        assertEquals(setOf(run.currentId), missedIds(once))
    }

    @Test fun `저장했다 읽어도 그대로다`() {
        val run = startRun(quizzes, QuizLog(), 5)!!
        val log = QuizLog(run = run).pick(DONT_KNOW, right = false)
        assertEquals(log, decodeQuiz(encodeQuiz(log), ids))
        val next = log.copy(run = log.run!!.copy(index = 1, picked = null))
        assertEquals(next, decodeQuiz(encodeQuiz(next), ids))
        assertEquals(QuizLog(), decodeQuiz("", ids))
        assertEquals(QuizLog(), decodeQuiz("깨진 글\nquiz x\nrun a b c d e", ids))
        val gone = decodeQuiz("v1\nquiz gone/lack 1 0 1\nrun 5 0 - gone/lack ", ids)
        assertNull(gone.run)
        assertTrue("gone/lack" in gone.tallies)
    }
}
