package io.github.samiblog.codefive

import java.io.File
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class LessonTest {
    private val root = listOf(File("."), File("..")).first { File(it, "lessons").isDirectory }
    private val lessons = Lang.entries.associateWith { lang ->
        File(root, "lessons/${lang.folder}").listFiles()!!.sorted().map { parseLesson("${lang.folder}/${it.name}", it.readText()) }
    }
    private val cards = File(root, "cards").listFiles()!!.filter { it.name.endsWith(".md") }.map { parseCard(it.name, it.readText()) }

    @Test fun `언어마다 과정을 차례대로 읽는다`() {
        val ids = cards.map { it.id }.toSet()
        for ((lang, list) in lessons) {
            assertEquals((1..list.size).toList(), list.map { it.number })
            for (lesson in list) {
                val file = File(root, "lessons/${lang.folder}").listFiles()!!.first { it.name.startsWith("%02d-".format(lesson.number)) }
                checkLesson("${lang.folder}/${file.name}", file.readText(), lesson)
                assertTrue(lesson.id, ids.containsAll(lesson.related))
                assertTrue(lesson.id, lesson.quizzes.size >= 2 && lesson.quizzes.all { it.lang == lang && it.sourceId == lesson.id })
                assertTrue(lesson.id, lesson.blocks.count { it is Block.Code } >= 2)
            }
        }
    }

    @Test fun `모든 카드가 다섯 언어의 자세한 설명을 담는다`() {
        for (card in cards) for ((lang, sample) in card.samples) {
            assertNotNull("${card.id} $lang", sample.detail)
            assertTrue("${card.id} $lang", sample.detail!!.notes.size in 3..5)
        }
    }

    @Test fun `이어서 배울 과정을 고른다`() {
        val go = lessons.getValue(Lang.GO)
        assertEquals(go[0], Course().next(go))
        assertEquals(go[3], Course(last = go[3].id).next(go))
        assertEquals(go[1], Course(mapOf(go[0].id to 1, go[3].id to 1), go[3].id).next(go))
        assertNull(Course(go.associate { it.id to 1L }).next(go))
    }

    @Test fun `배운 기록을 글로 저장하고 다시 읽는다`() {
        val course = Course(mapOf("python/start" to 20812, "go/none" to 3), "python/values")
        assertEquals(course, decodeCourse(encodeCourse(course)))
        for (bad in listOf("", "깨진 글", "v1\ndone x y\nlast")) assertEquals(Course(), decodeCourse(bad))
    }

    @Test fun `과정 안에서 푼 문제는 풀던 묶음을 건드리지 않는다`() {
        val run = QuizRun(listOf("a/q", "b/q"), 7)
        val log = QuizLog(run = run).note("python/start/1", false).note("python/start/1", true)
        assertEquals(run, log.run)
        assertEquals(Tally(1, 1, true), log.tallies["python/start/1"])
    }
}
