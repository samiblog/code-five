package io.github.samiblog.codefive

import android.app.Application
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.URL
import java.time.LocalDate
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/** 새 카드를 확인한 결과 */
sealed interface Fetched {
    class New(val deck: Deck) : Fetched
    data object Same : Fetched
    data object NeedsApp : Fetched
    data object Failed : Fetched
}

/**
 * 카드를 두는 곳. 앱에 담긴 카드는 늘 있고, 받은 카드는 그보다 새것일 때만 쓴다.
 * 받은 묶음은 끝까지 확인한 뒤 [waiting]에 두었다가, 카드를 보고 있지 않을 때 [current]와 한 번에 바꾼다.
 */
class CardStore(private val app: Application) {
    private val current = File(app.filesDir, "cards-$BUNDLE_FORMAT.txt")
    private val waiting = File(app.filesDir, "cards-$BUNDLE_FORMAT.new")
    private val partial = File(app.filesDir, "cards-$BUNDLE_FORMAT.part")

    init {
        // 옛 형식으로 받아 둔 카드는 이 앱이 읽지 않는다. 앱에 담긴 카드에 모두 들어 있다.
        for (old in 1 until BUNDLE_FORMAT) for (end in listOf("txt", "new", "part")) File(app.filesDir, "cards-$old.$end").delete()
    }

    fun load(): Deck {
        val (version, date) = app.assets.open("version.txt").bufferedReader().use { it.readText() }.trim().split(" ")
        read(current)?.let { if (it.version > version.toInt()) return it }
        fun <T> all(folder: String, how: (String, String) -> T) = app.assets.list(folder).orEmpty().filter { it.endsWith(".md") }
            .map { if (folder.isEmpty()) it else "$folder/$it" }
            .map { path -> how(path, app.assets.open(path).bufferedReader().use { it.readText() }) }
        val lessons = Lang.entries.flatMap { all(it.folder, ::parseLesson) }
        return Deck(version.toInt(), LocalDate.parse(date), all("", ::parseCard), lessons)
    }

    /** 받아 두고 아직 바꾸지 않은 카드 */
    fun waiting(version: Int): Deck? = read(waiting)?.takeIf { it.version > version }

    fun accept() {
        waiting.renameTo(current)
    }

    private fun read(file: File): Deck? =
        if (file.isFile) (readBundle(file.readBytes()) as? Reading.Good)?.deck else null

    /** 공개 저장소에서 카드 묶음 하나를 받는다. 폰의 정보나 학습 기록은 보내지 않는다. */
    suspend fun fetch(version: Int): Fetched = withContext(Dispatchers.IO) {
        try {
            val bytes = download()
            when (val got = readBundle(bytes)) {
                is Reading.Broken -> Fetched.Failed
                Reading.TooNew -> Fetched.NeedsApp
                is Reading.Good -> if (got.deck.version <= version) Fetched.Same else {
                    FileOutputStream(partial).use { it.write(bytes); it.fd.sync() }
                    if (partial.renameTo(waiting)) Fetched.New(got.deck) else Fetched.Failed
                }
            }
        } catch (e: Exception) {
            Fetched.Failed
        }
    }

    private fun download(): ByteArray {
        val link = URL(BuildConfig.CARDS_URL).openConnection() as HttpURLConnection
        try {
            link.connectTimeout = 10_000
            link.readTimeout = 10_000
            link.useCaches = false
            link.setRequestProperty("User-Agent", "code-five")
            check(link.responseCode == 200) { "응답 ${link.responseCode}" }
            val out = ByteArrayOutputStream()
            val end = System.nanoTime() + 60_000_000_000
            val part = ByteArray(16_384)
            link.inputStream.use {
                while (true) {
                    val n = it.read(part)
                    if (n < 0) break
                    out.write(part, 0, n)
                    check(out.size() <= MAX_BYTES && System.nanoTime() < end) { "너무 크거나 느림" }
                }
            }
            return out.toByteArray()
        } finally {
            link.disconnect()
        }
    }

    private companion object {
        const val MAX_BYTES = 4_000_000
    }
}
