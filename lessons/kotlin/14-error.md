# 예외와 runCatching, use

- 하는 일: 멈추는 오류를 받아 넘기고, 다 쓴 것을 꼭 닫습니다.
- 견줄 카드: throw-catch, custom-error, cleanup, wrap-error

## 던지고 잡기

일을 이어 갈 수 없으면 예외를 던집니다. 던지면 함수가 그 자리에서 끝나고, 부른 쪽으로 거슬러 올라가며 잡아 줄 `catch`를 찾습니다. 아무도 없으면 프로그램이 멈춥니다.

위험한 코드를 `try`에 넣고, `catch`에 잡을 종류를 적습니다. `finally`는 성공이든 실패든 마지막에 실행됩니다.

```kotlin
fun read(text: String) {
    try {
        val n = text.toInt()
        println(n + 1)
    } catch (e: NumberFormatException) {
        println("숫자 아님")
    } finally {
        println("끝")
    }
}

fun main() {
    read("105")
    read("미정")
}
```

```text
106
끝
숫자 아님
끝
```

## try도 식입니다

`if`처럼 `try`도 값이 됩니다. 성공하면 `try`의 마지막 식, 실패하면 `catch`의 마지막 식입니다.

던지는 쪽은 `throw`를 씁니다. 받은 값이 틀렸을 때는 `require`가 짧습니다. 조건이 거짓이면 `IllegalArgumentException`을 던집니다.

```kotlin
fun rate(now: Int, before: Int): Int {
    require(before > 0) { "이전 $before" }
    return (now - before) * 100 / before
}

fun main() {
    println(rate(110, 100))
    val r = try {
        rate(110, 0)
    } catch (e: IllegalArgumentException) {
        println("건너뜀: ${e.message}")
        0
    }
    println(r)
}
```

```text
10
건너뜀: 이전 0
0
```

직접 종류를 만들고 싶으면 `class PriceError(m: String) : Exception(m)`처럼 `Exception`을 물려받습니다.

예외는 정말 이어 갈 수 없을 때 씁니다. 자료에 빈 칸이 있는 것처럼 흔한 일은 `toIntOrNull`과 같이 `null`로 알리는 편이 Kotlin답습니다.

## runCatching

`runCatching { }`은 중괄호를 실행하고, 성공한 값이나 난 예외를 `Result`라는 상자에 담아 줍니다. 그다음 상자에서 꺼내는 방법을 고릅니다.

- `getOrNull()`은 실패면 `null`입니다.
- `getOrElse { }`는 실패면 중괄호의 값을 씁니다.
- `onFailure { }`는 실패했을 때만, `onSuccess { }`는 성공했을 때만 할 일입니다.

```kotlin
fun main() {
    val good = runCatching { "105".toInt() }
    val bad = runCatching { "미정".toInt() }
    println(good.getOrNull())
    println(bad.getOrNull())
    println(bad.getOrElse { -1 })
    println(bad.isSuccess)
    good.onSuccess { println(it * 2) }
}
```

```text
105
null
-1
false
210
```

편하지만 모든 예외를 담으므로 내 실수까지 숨을 수 있습니다. 어떤 예외가 날지 알면 `try`와 `catch`로 그 종류만 잡습니다. 다음 편의 코루틴 안에서는 취소하는 신호까지 붙잡으니 특히 조심합니다.

## 다 쓰면 닫는 use

파일이나 연결은 다 쓰면 닫아야 합니다. `close()`가 있는 객체에 `use { }`를 부르면, 중괄호가 끝날 때 저절로 닫습니다. 중간에 예외가 나도 닫고 나서 예외를 올려 보냅니다.

여기서는 닫는 때를 보려고 `AutoCloseable`이라는 약속을 지키는 작은 클래스를 만들었습니다.

```kotlin
class Source : AutoCloseable {
    fun read(n: Int): Int {
        require(n > 0) { "잘못된 번호" }
        return n * 100
    }
    override fun close() = println("닫음")
}

fun main() {
    val v = Source().use { it.read(1) }
    println(v)
    runCatching {
        Source().use { it.read(0) }
    }.onFailure { println(it.message) }
}
```

```text
닫음
100
닫음
잘못된 번호
```

`use`도 중괄호의 결과를 돌려줍니다. 실패한 쪽도 `닫음`이 먼저 찍힌 것을 눈여겨봅니다.

## 확인 문제

### 고르기

- 물음: `runCatching { "9".toInt() }`가 돌려주는 것은?
- 답: 값이나 예외를 담은 `Result`
- 보기: 정수 `9`
- 보기: 문자열 `"9"`
- 보기: 성공했다는 뜻의 `true`
- 풀이: 바로 값이 나오지 않습니다. `getOrNull()` 같은 함수로 꺼냅니다.

### 출력

```kotlin
fun main() {
    val n = try {
        "열".toInt()
    } catch (e: NumberFormatException) {
        7
    }
    println(n + 1)
}
```

- 답: `8`
- 보기: `7`
- 보기: `1`
- 보기: `오류`
- 풀이: 바꾸지 못해 `catch`의 값 7이 `n`에 담깁니다.

### 출력

```kotlin
fun main() {
    try {
        "열".toInt()
    } catch (e: IllegalStateException) {
        println("잡음")
    }
}
```

- 답: `오류`
- 보기: `잡음`
- 보기: `열`
- 보기: `null`
- 풀이: 난 예외는 `NumberFormatException`입니다. 종류가 맞지 않아 잡지 못하고 멈춥니다.
