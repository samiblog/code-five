package io.github.samiblog.codefive

import java.io.File
import java.security.MessageDigest
import java.time.LocalDate
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Test

/** 저장소에 올릴 묶음 그대로를 읽어 본다. CODE_FIVE_BUNDLE에 tools/bundle_cards.py가 만든 파일을 적는다. */
class BundleTest {
    private val file = System.getenv("CODE_FIVE_BUNDLE")?.let(::File)
    private val text by lazy { file!!.readText() }
    private val body by lazy { text.substring(0, text.lastIndexOf("sha256 ")) }
    private val deck by lazy { (readBundle(text.toByteArray()) as Reading.Good).deck }

    private fun sealed(body: String): ByteArray {
        val sum = MessageDigest.getInstance("SHA-256").digest(body.toByteArray()).joinToString("") { "%02x".format(it) }
        return "${body}sha256 $sum\n".toByteArray()
    }

    private fun broken(bytes: ByteArray) = (readBundle(bytes) as? Reading.Broken)?.why

    /** 내용을 고치고 sha256까지 맞춘 묶음은 형식 확인에서 걸려야 한다. */
    private fun assertRefused(from: String, to: String) {
        assertTrue(from, from in body)
        assertTrue("$from -> $to", broken(sealed(body.replaceFirst(from, to))) != null)
    }

    @Test fun `올릴 묶음을 앱이 그대로 읽는다`() {
        assumeTrue(file != null)
        val dir = listOf(File("cards"), File("../cards")).first { it.isDirectory }
        val cards = dir.listFiles()!!.filter { it.name.endsWith(".md") }.map { parseCard(it.name, it.readText().removeSuffix("\n")) }
        assertEquals(cards.inTopicOrder(), deck.cards)
        val lessons = Lang.entries.flatMap { lang ->
            File(dir.absoluteFile.parentFile, "lessons/${lang.folder}").listFiles()!!.sorted()
                .map { parseLesson("${lang.folder}/${it.name}", it.readText().removeSuffix("\n")) }
        }
        assertEquals(lessons, deck.lessons.values.flatten())
        val (version, date) = File(dir, "version.txt").readText().trim().split(" ")
        assertEquals(version.toInt(), deck.version)
        assertEquals(LocalDate.parse(date), deck.date)
    }

    @Test fun `어디서 끊겨도 쓰지 않는다`() {
        assumeTrue(file != null)
        val bytes = text.toByteArray()
        for (size in (0 until bytes.size step 997) + (bytes.size - 100 until bytes.size)) {
            assertTrue("$size", broken(bytes.copyOf(size)) != null)
        }
        val flipped = bytes.copyOf().also { it[bytes.size / 2] = (it[bytes.size / 2] + 1).toByte() }
        assertTrue(broken(flipped) != null)
        assertTrue(broken("<html><body>와이파이에 로그인하세요</body></html>".toByteArray()) != null)
    }

    @Test fun `이 앱보다 새로운 형식은 새 앱이 필요하다고 알린다`() {
        assumeTrue(file != null)
        assertEquals(Reading.TooNew, readBundle("code-five-cards 3\n앞으로 정할 형식".toByteArray()))
    }

    @Test fun `그릴 수 없거나 모르는 내용이 있으면 통째로 거절한다`() {
        assumeTrue(file != null)
        assertTrue(readBundle(sealed(body)) is Reading.Good)
        assertRefused("\n## Dart\n", "\n## Rust\n")
        assertRefused("\n## 눈여겨볼 차이\n", "\n## 눈여겨볼 차이\n\n![그림](https://example.com/a.png)\n")
        assertRefused("- 가릴 곳: `", "- 새로운 항목: 값\n- 가릴 곳: `")
        assertRefused("- 핵심: `", "- 핵심: `없는 줄 ")
        assertRefused("- 가릴 곳: `", "- 가릴 곳: `없는 곳 ")
        assertRefused("- 보기: `", "- 보기: `가`\n- 보기: `")
        assertRefused("### 출력 ", "### 새문제 ")
        assertRefused("- 번호: 1\n", "- 번호: 2\n")
        assertRefused("==> 01-variable.md", "==> ../variable.md")
        assertRefused("### 자세히\n", "### 자세히\n\n### 자세히\n")
        assertRefused("### 자세히\n", "### 새 부분\n")
        assertRefused("\nlessons ", "\nlessons 1")
        assertRefused("==> python/01-start.md", "==> rust/01-start.md")
        assertRefused("==> python/01-start.md", "==> python/../01-start.md")
        assertRefused("### 고르기\n", "### 새문제\n")
        assertRefused("- 견줄 카드: ", "- 견줄 카드: no-such-card, ")
        assertRefused("- 견줄 카드: ", "- 새 항목: ")
        assertRefused("\n## 확인 문제\n", "\n![그림](https://example.com/a.png)\n\n## 확인 문제\n")
        assertRefused("==> 02-", "==> 02-variable.md\n==> 02-")
        assertRefused("\ncards ", "\ncards 1")
        assertRefused("version ", "version -")
        assertRefused("```\n\n- 핵심", "\n- 핵심")
        assertRefused("- 하는 일: ", "- 하는 일: ${"가".repeat(500)}")
    }

    private fun quizCard(id: String, wrong: String) = deck.cards.first().let { c ->
        c.copy(id = id, quizzes = listOf(Quiz("$id/q", id, QuizKind.BLANK, Lang.GO, "?", "", "답", listOf(wrong, "나", "다"), "풀이")))
    }

    @Test fun `풀던 퀴즈는 새 카드에서도 맞고 틀린 결과가 같다`() {
        assumeTrue(file != null)
        val old = Deck(1, deck.date, listOf(quizCard("a", "가"), quizCard("b", "가")))
        val new = Deck(2, deck.date, listOf(quizCard("a", "라"), quizCard("b", "가")))
        val run = QuizRun(listOf("a/q", "b/q"), 7)
        assertEquals(run, carryRun(run, old, new))
        for (seed in 1..20) {
            val right = carryRun(run.copy(seed = seed, picked = 0), old, new)!!
            assertEquals("답", options(new.quizzes[0], seed)[right.picked!!])
        }
        assertEquals(DONT_KNOW, carryRun(run.copy(picked = 0, missed = listOf("a/q")), old, new)!!.picked)
        val same = run.copy(index = 1, picked = 2)
        assertEquals(same, carryRun(same, old, new))
        assertNull(carryRun(run, old, Deck(2, deck.date, listOf(quizCard("a", "가")))))
        assertEquals(News(0, 1), newsBetween(old, new))
        assertEquals(News(1, 0), newsBetween(Deck(1, deck.date, old.cards.take(1)), old))
    }

    @Test fun `확인한 기록과 알리는 글`() {
        val checkup = Checkup(5, true, 20, News(2, 1))
        assertEquals("형식이 바뀐 새 앱은 옛 기록을 버린다", Checkup(), decodeCheckup("v1 5 true 20 2 1"))
        assertEquals(checkup, decodeCheckup(encodeCheckup(checkup)))
        for (bad in listOf("", "깨진 글", "v1 a b c d e")) assertEquals(Checkup(), decodeCheckup(bad))
        val day = LocalDate.of(2027, 1, 2)
        val some = Deck(1, LocalDate.of(2026, 12, 24), emptyList())
        assertEquals("2026년 12월 24일 카드 · 오늘 확인함", deckLine(some, Checkup(), day, day))
        assertEquals("2026년 12월 24일 카드 · 1월 1일에 확인함", deckLine(some, Checkup(), day.plusDays(3), day.minusDays(1)))
        assertTrue("앱을 새 판으로" in deckLine(some, checkup, day, day))
        assertEquals("오늘 새 카드 2장을 받고, 카드 1장을 고쳤습니다.", newsLine(checkup, 20))
        assertEquals("오늘 새 카드 1장, 새 과정 2편을 받았습니다.", newsLine(Checkup(newsDay = 3, news = News(1, 0, 2)), 3))
        assertEquals("오늘 새 과정 2편을 받고, 카드 1장을 고쳤습니다.", newsLine(Checkup(newsDay = 3, news = News(0, 1, 2)), 3))
        assertEquals("", newsLine(checkup, 21))
        assertFalse(newsLine(Checkup(newsDay = 3, news = News(0, 4)), 3).isEmpty())
    }
}
