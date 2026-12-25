package io.github.samiblog.codefive

import kotlin.random.Random

/** 문제 하나를 맞히고 틀린 횟수와, 마지막에 맞혔는지 */
data class Tally(val right: Int, val wrong: Int, val lastRight: Boolean)

/** 풀고 있는 문제 묶음. [picked]는 지금 문제에서 고른 답이고, 아직 고르지 않았으면 null이다. */
data class QuizRun(
    val ids: List<String>,
    val seed: Int,
    val index: Int = 0,
    val picked: Int? = null,
    val missed: List<String> = emptyList(),
) {
    val currentId get() = ids[index]
    val isLast get() = index == ids.lastIndex
}

data class QuizLog(val tallies: Map<String, Tally> = emptyMap(), val run: QuizRun? = null)

/** 퀴즈를 낼 범위. 주제 이름이면 그 주제만, 언어 이름이면 그 언어만 낸다. */
const val SCOPE_ALL = "전체"
const val SCOPE_SEEN = "본 카드만"
const val SCOPE_MISSED = "틀린 문제만"

const val QUIZ_PER_RUN = 10

/** ‘모르겠음’을 골랐을 때의 번호 */
const val DONT_KNOW = -1
private const val MISSED_PER_RUN = 4

/** 보기의 순서. 화면이 다시 만들어져도 같도록 묶음의 씨앗과 문제 id로 정한다. 언어 이름은 늘 같은 순서다. */
fun options(quiz: Quiz, seed: Int): List<String> =
    if (quiz.kind == QuizKind.LACK) {
        Lang.entries.map { it.label }
    } else {
        (quiz.wrong + quiz.answer).sorted().shuffled(Random(seed * 31 + quiz.id.hashCode()))
    }

fun missedIds(log: QuizLog): Set<String> = log.tallies.filterValues { !it.lastRight }.keys

/** 지난번에 틀린 문제를 몇 개 넣고, 처음 보는 문제, 풀어 본 문제 순서로 채운 뒤 섞는다. */
fun startRun(quizzes: List<Quiz>, log: QuizLog, seed: Int): QuizRun? {
    if (quizzes.isEmpty()) return null
    val random = Random(seed)
    val ids = quizzes.map { it.id }.shuffled(random)
    val missed = ids.filter { it in missedIds(log) }
    val fresh = ids.filter { it !in log.tallies }
    val rest = ids.filter { it in log.tallies && it !in missed }
    val picked = (missed.take(MISSED_PER_RUN) + fresh + rest + missed.drop(MISSED_PER_RUN)).take(QUIZ_PER_RUN)
    return QuizRun(picked.shuffled(random), seed)
}

/** 답을 고른다. 이미 고른 문제에서 한 번 더 누른 것은 세지 않는다. */
fun QuizLog.pick(choice: Int, right: Boolean): QuizLog {
    val now = run ?: return this
    if (now.picked != null) return this
    return note(now.currentId, right)
        .copy(run = now.copy(picked = choice, missed = if (right) now.missed else now.missed + now.currentId))
}

/** "v1" 아래에 한 줄씩: "quiz variable/blank-go 2 1 1", "run 42 3 - 1 문제들 틀린문제들" */
fun encodeQuiz(log: QuizLog): String = buildString {
    appendLine("v1")
    for ((id, t) in log.tallies) appendLine("quiz $id ${t.right} ${t.wrong} ${if (t.lastRight) 1 else 0}")
    log.run?.let {
        appendLine("run ${it.seed} ${it.index} ${it.picked ?: "-"} ${it.ids.joinToString(",")} ${it.missed.joinToString(",")}")
    }
}

/** 과정 안에서 푼 문제 하나의 결과. 풀던 묶음은 그대로 둔다. */
fun QuizLog.note(id: String, right: Boolean): QuizLog {
    val old = tallies[id] ?: Tally(0, 0, true)
    return copy(tallies = tallies + (id to Tally(old.right + if (right) 1 else 0, old.wrong + if (right) 0 else 1, right)))
}

/** 읽을 수 없는 줄은 건너뛴다. 풀던 묶음에 지금 앱에 없는 문제가 있으면 묶음만 버리고 기록은 남긴다. */
fun decodeQuiz(text: String, ids: Set<String>): QuizLog {
    val tallies = linkedMapOf<String, Tally>()
    var run: QuizRun? = null
    for (line in text.lines()) {
        val part = line.split(" ")
        if (part[0] == "quiz" && part.size == 5) {
            val right = part[2].toIntOrNull() ?: continue
            val wrong = part[3].toIntOrNull() ?: continue
            tallies[part[1]] = Tally(right.coerceAtLeast(0), wrong.coerceAtLeast(0), part[4] == "1")
        } else if (part[0] == "run" && part.size == 6) {
            val seed = part[1].toIntOrNull() ?: continue
            val index = part[2].toIntOrNull() ?: continue
            val picked = if (part[3] == "-") null else part[3].toIntOrNull() ?: continue
            val all = part[4].split(",")
            val missed = part[5].split(",").filter { it.isNotEmpty() }
            if (index in all.indices && ids.containsAll(all)) run = QuizRun(all, seed, index, picked, missed)
        }
    }
    return QuizLog(tallies, run)
}
