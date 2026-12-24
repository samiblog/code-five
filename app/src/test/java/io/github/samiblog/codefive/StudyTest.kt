package io.github.samiblog.codefive

import java.io.File
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class StudyTest {
    private val dir = listOf(File("cards"), File("../cards")).first { it.isDirectory }
    private val cards = dir.listFiles()!!.filter { it.name.endsWith(".md") }
        .map { parseCard(it.name, it.readText()) }.inTopicOrder()
    private val ids = cards.map { it.id }

    @Test fun `카드 50장을 모두 읽고 주제끼리 모은다`() {
        assertEquals((1..50).toList(), cards.map { it.number }.sorted())
        assertEquals(50, ids.toSet().size)
        assertEquals(listOf(10, 11, 10, 4, 4, 7, 2, 2), cards.groupBy { it.topic }.values.map { it.size })
        assertEquals(cards.map { it.topic }.distinct().size, cards.zipWithNext().count { (a, b) -> a.topic != b.topic } + 1)
        for (card in cards) {
            assertTrue(card.title.isNotEmpty() && card.task.isNotEmpty() && card.output.isNotEmpty())
            assertTrue(card.notes.isNotEmpty() && card.notes.all { it.body.isNotEmpty() })
        }
    }

    @Test fun `없는 기능에는 대신 쓰는 방법이 있다`() {
        assertEquals(listOf(Lang.GO), cards.first { it.id == "default-argument" }.lacks)
        assertEquals(listOf(Lang.JAVASCRIPT, Lang.GO), cards.first { it.id == "enum" }.lacks)
        for (card in cards) for (lang in card.lacks) assertTrue(card.samples.getValue(lang).lack.endsWith("."))
    }

    @Test fun `핵심 줄과 가릴 곳의 위치가 맞다`() {
        for (card in cards) for ((lang, s) in card.samples) {
            for (shown in listOf(showCode(s), showKey(s))) {
                assertEquals(s.key, shown.text.substring(shown.key))
                if (lang == Lang.PYTHON) assertNull(shown.hide) else assertEquals(s.hide, shown.text.substring(shown.hide!!))
            }
            for (m in highlight(lang, showCode(s).text)) assertTrue(m.start < m.end)
        }
    }

    @Test fun `처음에는 새 카드 3장, 다음에는 복습 5장을 먼저 본다`() {
        var study = Study(session = startSession(ids, Study(), 100))
        assertEquals(ids.take(3), study.session!!.ids)
        repeat(3) { study = study.mark(known = false, today = 100) }
        assertNull(study.session)
        repeat(2) {
            study = study.copy(session = startSession(ids, study, 100))
            repeat(3) { study = study.mark(known = false, today = 100) }
        }
        val next = startSession(ids, study, 101)!!
        assertEquals(ids.take(5) + ids.subList(9, 12), next.ids)
    }

    @Test fun `복습 간격은 1일, 3일, 7일, 21일`() {
        var r = nextRecord(null, known = true, today = 10)
        assertEquals(13, r.due)
        r = nextRecord(r, true, 13); assertEquals(20, r.due)
        r = nextRecord(r, true, 20); assertEquals(41, r.due)
        r = nextRecord(r, true, 41); assertEquals(62, r.due)
        r = nextRecord(r, false, 62); assertEquals(63, r.due)
        r = nextRecord(r, true, 63); assertEquals(66, r.due)
        assertEquals(6, r.seen)
    }

    @Test fun `볼 카드가 없으면 시작하지 않는다`() {
        val all = Study(ids.associateWith { Record(1, 200, 1) })
        assertNull(startSession(ids, all, 199))
        assertEquals(5, startSession(ids, all, 200)!!.ids.size)
    }

    @Test fun `저장했다 읽어도 그대로다`() {
        val study = Study(
            mapOf("variable" to Record(2, 20500, 3), "sort" to Record(0, 20501, 1)),
            Session(listOf("sort", "map", "filter"), 1, Stage.GUESS),
        )
        assertEquals(study, decodeStudy(encodeStudy(study), ids))
        assertEquals(Study(), decodeStudy("", ids))
        assertEquals(Study(), decodeStudy("깨진 글\ncard x\nsession a b c", ids))
    }

    @Test fun `앱에서 빠진 카드가 있어도 이어진다`() {
        val text = "v1\ncard gone 1 5 1\nsession 1 CHECK sort,gone,map"
        val study = decodeStudy(text, ids)
        assertEquals(Session(listOf("sort", "map"), 1, Stage.LOOK), study.session)
        assertTrue("gone" in study.records)
        assertNull(decodeStudy("session 1 LOOK sort,gone", ids).session)
        assertEquals(Session(listOf("map"), 0, Stage.GUESS), decodeStudy("session 1 GUESS gone,map", ids).session)
    }

    @Test fun `볼 때마다 다른 언어를 가리고 Python은 가리지 않는다`() {
        val seen = (0..3).map { hiddenLang(cards[0], Record(0, 0, it)) }
        assertEquals(Lang.entries.drop(1).toSet(), seen.toSet())
    }
}
