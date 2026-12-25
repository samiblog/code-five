package io.github.samiblog.codefive

/** 언어별 과정을 배운 기록. [done]은 다 배운 과정과 그날, [last]는 마지막으로 연 과정이다. */
data class Course(val done: Map<String, Long> = emptyMap(), val last: String? = null)

/** 이어서 배울 과정: 아직 배우지 않은 것 가운데 맨 앞. 마지막으로 연 과정이 남아 있으면 그것부터다. */
fun Course.next(lessons: List<Lesson>): Lesson? =
    lessons.find { it.id == last && it.id !in done } ?: lessons.find { it.id !in done }

/** "v1" 아래에 한 줄씩: "done python/start 20812", "last python/values" */
fun encodeCourse(course: Course): String = buildString {
    appendLine("v1")
    for ((id, day) in course.done) appendLine("done $id $day")
    course.last?.let { appendLine("last $it") }
}

/** 읽을 수 없는 줄은 건너뛴다. 지금 앱에 없는 과정의 기록도 남겨 둔다. */
fun decodeCourse(text: String): Course {
    val done = linkedMapOf<String, Long>()
    var last: String? = null
    for (line in text.lines()) {
        val part = line.split(" ")
        if (part[0] == "done" && part.size == 3) done[part[1]] = part[2].toLongOrNull() ?: continue
        if (part[0] == "last" && part.size == 2) last = part[1]
    }
    return Course(done, last)
}
