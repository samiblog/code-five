package io.github.samiblog.codefive

/** 카드 한 장의 학습 기록. [due]는 다시 볼 날(1970년 1월 1일부터 센 날수). */
data class Record(val level: Int, val due: Long, val seen: Int)

/** 카드 한 장을 보는 순서: 보기 → 가려 맞히기 → 확인하고 표시하기 */
enum class Stage { LOOK, GUESS, CHECK }

/** 한 번에 보는 카드 묶음. 중간에 내려도 [index]와 [stage]에서 이어진다. */
data class Session(val ids: List<String>, val index: Int = 0, val stage: Stage = Stage.LOOK) {
    val currentId get() = ids[index]
}

data class Study(val records: Map<String, Record> = emptyMap(), val session: Session? = null)

const val REVIEW_PER_SESSION = 5
const val NEW_PER_SESSION = 3
const val CONFUSED_DAYS = 1L
val KNOWN_DAYS = listOf(3L, 7L, 21L)

fun dueIds(ids: List<String>, study: Study, today: Long): List<String> =
    ids.filter { id -> study.records[id]?.let { it.due <= today } ?: false }
        .sortedBy { study.records.getValue(it).due }

fun newIds(ids: List<String>, study: Study): List<String> = ids.filter { it !in study.records }

/** 복습할 카드를 먼저, 새 카드를 뒤에 놓는다. 볼 카드가 없으면 null. */
fun startSession(ids: List<String>, study: Study, today: Long): Session? {
    val picked = dueIds(ids, study, today).take(REVIEW_PER_SESSION) + newIds(ids, study).take(NEW_PER_SESSION)
    return if (picked.isEmpty()) null else Session(picked)
}

fun nextRecord(old: Record?, known: Boolean, today: Long): Record {
    val seen = (old?.seen ?: 0) + 1
    if (!known) return Record(0, today + CONFUSED_DAYS, seen)
    val level = ((old?.level ?: 0) + 1).coerceAtMost(KNOWN_DAYS.size)
    return Record(level, today + KNOWN_DAYS[level - 1], seen)
}

/** 지금 카드를 표시하고 다음 카드로 넘어간다. 마지막 카드였으면 묶음을 끝낸다. */
fun Study.mark(known: Boolean, today: Long): Study {
    val now = session ?: return this
    val updated = records + (now.currentId to nextRecord(records[now.currentId], known, today))
    val next = now.index + 1
    return Study(updated, if (next < now.ids.size) Session(now.ids, next) else null)
}

/** 볼 때마다 가리는 언어가 바뀐다. 기준인 Python은 가리지 않는다. */
fun hiddenLang(card: Card, record: Record?): Lang {
    val choices = Lang.entries.drop(1)
    return choices[(card.number - 1 + (record?.seen ?: 0)) % choices.size]
}

/** 기록을 글로 저장한다. 한 줄에 카드 하나: "card variable 2 20500 3" */
fun encodeStudy(study: Study): String = buildString {
    appendLine("v1")
    for ((id, r) in study.records) appendLine("card $id ${r.level} ${r.due} ${r.seen}")
    study.session?.let { appendLine("session ${it.index} ${it.stage} ${it.ids.joinToString(",")}") }
}

/** 읽을 수 없는 줄과 지금 앱에 없는 카드는 건너뛴다. 없는 카드의 기록은 다음 판을 위해 남겨 둔다. */
fun decodeStudy(text: String, ids: List<String>): Study {
    val records = linkedMapOf<String, Record>()
    var session: Session? = null
    for (line in text.lines()) {
        val part = line.split(" ")
        if (part[0] == "card" && part.size == 5) {
            val level = part[2].toIntOrNull() ?: continue
            val due = part[3].toLongOrNull() ?: continue
            val seen = part[4].toIntOrNull() ?: continue
            records[part[1]] = Record(level.coerceIn(0, KNOWN_DAYS.size), due, seen.coerceAtLeast(0))
        } else if (part[0] == "session" && part.size == 4) {
            val index = part[1].toIntOrNull() ?: continue
            val stage = Stage.entries.find { it.name == part[2] } ?: continue
            val saved = part[3].split(",")
            val current = saved.getOrNull(index)
            val kept = saved.filter { it in ids }
            if (current in kept) {
                session = Session(kept, kept.indexOf(current), stage)
            } else if (kept.isNotEmpty()) {
                // 보던 카드가 사라졌으면 그 뒤의 카드부터 잇는다.
                val before = saved.take(index.coerceIn(0, saved.size)).count { it in ids }
                if (before < kept.size) session = Session(kept, before)
            }
        }
    }
    return Study(records, session)
}
