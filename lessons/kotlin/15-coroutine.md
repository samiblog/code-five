# 코루틴의 기초와 마무리

- 하는 일: 기다리는 일을 겹쳐서 하고, 배운 것을 모아 작은 프로그램을 씁니다.
- 견줄 카드: await, together, timeout, channel

## 멈췄다 이어 가는 함수

자료를 내려받는 일은 대부분 기다리는 시간입니다. **코루틴**은 기다리는 동안 자리를 비켜 주고, 준비되면 멈춘 곳부터 이어 가는 일거리입니다.

중간에 멈출 수 있는 함수에는 `suspend`를 붙입니다. `delay(10)`은 0.01초 쉬는 함수로, 여기서는 내려받기를 흉내 냅니다.

`suspend` 함수는 코루틴이나 다른 `suspend` 함수 안에서만 부를 수 있습니다. `runBlocking`이 `main`에서 코루틴을 열어 주고, 안의 일이 모두 끝날 때까지 기다립니다.

```kotlin
import kotlinx.coroutines.*

suspend fun load(name: String): Int {
    delay(10)
    return name.length * 10
}

fun main() = runBlocking {
    println("시작")
    val price = load("철광석")
    println(price)
}
```

```text
시작
30
```

코루틴 도구는 `kotlinx.coroutines` 라이브러리에 있습니다. 첫 줄의 `import`가 이것을 불러옵니다. 읽는 방법은 보통 함수와 같습니다. `load`가 끝나야 다음 줄로 갑니다.

## launch로 시켜 두기

`launch { }`는 새 코루틴을 시작시키고 바로 다음 줄로 갑니다. 결과를 돌려받지 않는 일에 씁니다.

아래에서는 오래 걸리는 일을 먼저 시켰는데, 짧은 일이 먼저 끝납니다. `주문 끝`은 둘 다 기다리지 않고 찍힙니다.

```kotlin
import kotlinx.coroutines.*

fun main() = runBlocking {
    launch {
        delay(60)
        println("니켈 도착")
    }
    launch {
        delay(10)
        println("구리 도착")
    }
    println("주문 끝")
}
```

```text
주문 끝
구리 도착
니켈 도착
```

`runBlocking`은 안에서 시작한 코루틴이 다 끝나야 끝납니다. 이렇게 코루틴은 자기를 시작한 묶음에 딸려 있어서, 시켜 놓고 잊어버리는 일이 적습니다.

## async로 결과 모으기

결과가 필요하면 `async { }`로 시작하고 `await()`로 받습니다. 먼저 모두 시작하고 나중에 받으면, 기다리는 시간이 겹쳐서 빨라집니다.

목록과도 잘 어울립니다. `map`으로 모두 시작하고 `awaitAll()`로 한꺼번에 받습니다. 끝난 차례와 상관없이 처음 순서대로 나옵니다.

```kotlin
import kotlinx.coroutines.*

suspend fun load(n: Int): Int {
    delay(10)
    return n * 100
}

fun main() = runBlocking {
    val a = async { load(1) }
    val b = async { load(2) }
    println(a.await() + b.await())
    val all = listOf(3, 4, 5)
        .map { async { load(it) } }
        .awaitAll()
    println(all)
}
```

```text
300
[300, 400, 500]
```

`async { … }.await()`처럼 바로 이어 붙이면 하나씩 차례로 하는 것이 됩니다. 시작과 기다림을 떼어 놓아야 겹칩니다.

## 마무리 프로그램

배운 것을 모았습니다. 원료 셋의 가격을 함께 불러와, 값이 있는 것만 비싼 순서로 찍고, 없는 것은 따로 알립니다.

`data class`, `Map`, `null`이 되는 타입, 이어 부르기, `async`가 어디에 쓰였는지 짚어 가며 읽어 봅니다.

```kotlin
import kotlinx.coroutines.*

data class Quote(
    val name: String,
    val p: Int?,
)

val table = mapOf("니켈" to 15, "구리" to 9)

suspend fun load(name: String): Quote {
    delay(10)
    return Quote(name, table[name])
}

fun main() = runBlocking {
    val quotes =
        listOf("구리", "리튬", "니켈")
            .map { async { load(it) } }
            .awaitAll()
    val (found, lost) =
        quotes.partition { it.p != null }
    found.sortedByDescending { it.p ?: 0 }
        .forEach { println(it) }
    println("없음: ${lost.map { it.name }}")
}
```

```text
Quote(name=니켈, p=15)
Quote(name=구리, p=9)
없음: [리튬]
```

`partition`은 조건에 맞는 것과 안 맞는 것을 두 목록으로 나눕니다. 처음 보는 함수를 만나면 점 앞의 타입, 중괄호가 돌려주는 값, 전체가 돌려주는 값을 차례로 봅니다. 이 셋을 알면 낯선 줄도 따라 읽을 수 있습니다.

값을 바꿔 가며 연습해 봅니다. 표에 `리튬`을 더하거나, 평균을 찍는 줄을 붙이거나, `load`가 가끔 예외를 던지게 만들고 받아 봅니다.

## 확인 문제

### 고르기

- 물음: 결과를 돌려받아야 하는 일을 겹쳐 시작할 때 쓰는 것은?
- 답: `async`
- 보기: `launch`
- 보기: `runBlocking`
- 보기: `delay`
- 풀이: `async`는 나중에 `await()`로 결과를 받습니다. `launch`는 시키기만 합니다.

### 고르기

- 물음: `suspend` 함수를 보통 함수 `main`에서 쓰려면?
- 답: `runBlocking`으로 코루틴을 연다
- 보기: 이름 앞에 `::`를 붙인다
- 보기: 뒤에 `!!`를 붙인다
- 보기: `try`로 감싼다
- 풀이: `suspend` 함수는 코루틴이나 다른 `suspend` 함수 안에서만 부를 수 있습니다.

### 출력

```kotlin
import kotlinx.coroutines.*

fun main() = runBlocking {
    launch { print("가") }
    print("나")
    delay(10)
    println("다")
}
```

- 답: `나가다`
- 보기: `가나다`
- 보기: `나다가`
- 보기: `나다`
- 풀이: `launch`는 시작만 시키고 지나갑니다. `delay`로 자리를 비킬 때 `가`가 찍힙니다.
