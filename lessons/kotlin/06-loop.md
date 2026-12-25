# 범위와 반복

- 하는 일: 정해진 횟수만큼, 목록의 끝까지, 조건이 맞는 동안 되풀이합니다.
- 견줄 카드: count-loop, indexed-loop, while-loop, labeled-break

## 범위 돌기

`for (i in 범위)`는 범위에서 값을 하나씩 꺼내 `i`에 담고 중괄호를 실행합니다. `i`는 미리 만들지 않아도 됩니다.

- `1..3`은 1, 2, 3입니다.
- `0..<3`은 3을 뺀 0, 1, 2입니다.
- `3 downTo 1`은 거꾸로 내려갑니다.
- 뒤에 `step 10`을 붙이면 열씩 건너뜁니다.

```kotlin
fun main() {
    var sum = 0
    for (day in 1..3) {
        sum += day * 10
    }
    println(sum)
    for (n in 30 downTo 10 step 10) {
        println("남은 재고 $n")
    }
}
```

```text
60
남은 재고 30
남은 재고 20
남은 재고 10
```

## 목록 돌기

`listOf(…)`는 여러 값을 순서대로 담은 목록을 만듭니다. 목록은 나중에 자세히 배우고, 지금은 `for`로 도는 것만 봅니다.

번호도 필요하면 `withIndex()`를 붙이고, 괄호로 번호와 값을 함께 받습니다.

```kotlin
fun main() {
    val names = listOf("철광석", "니켈")
    for (name in names) {
        println(name)
    }
    for ((i, name) in names.withIndex()) {
        println("${i + 1}번 $name")
    }
}
```

```text
철광석
니켈
1번 철광석
2번 니켈
```

## 건너뛰고 끝내기

`continue`는 이번 차례를 그만두고 다음으로 갑니다. `break`는 반복을 아예 끝냅니다.

아래는 0 이하의 잘못된 값은 건너뛰고, 100을 넘는 값을 만나면 끝냅니다.

```kotlin
fun main() {
    val prices = listOf(98, -1, 95, 105, 90)
    for (p in prices) {
        if (p <= 0) continue
        if (p > 100) {
            println("$p 넘음")
            break
        }
        println(p)
    }
}
```

```text
98
95
105 넘음
```

## 조건이 맞는 동안

몇 번 돌지 모를 때는 `while`을 씁니다. 조건을 먼저 보고, 참이면 실행한 뒤 다시 조건으로 돌아갑니다.

안에서 조건에 쓰인 값을 바꾸지 않으면 끝나지 않습니다. `while`을 쓸 때는 무엇이 조건을 거짓으로 만드는지 먼저 확인합니다.

아래의 `days++`는 `days`에 1을 더하는 짧은 표기입니다.

```kotlin
fun main() {
    var stock = 100
    var days = 0
    while (stock > 0) {
        stock -= 30
        days++
    }
    println("${days}일 $stock")
}
```

```text
4일 -20
```

횟수만 정해져 있고 번호가 필요 없으면 `repeat(3) { … }`이 가장 짧습니다.

## 확인 문제

### 고르기

- 물음: `for (i in 1..<4)`는 몇 번 도는가?
- 답: 3번
- 보기: 4번
- 보기: 5번
- 보기: 한 번도 돌지 않는다
- 풀이: 4를 빼고 1, 2, 3을 돕니다.

### 출력

```kotlin
fun main() {
    var sum = 0
    for (n in listOf(5, 0, 7)) {
        if (n == 0) break
        sum += n
    }
    println(sum)
}
```

- 답: `5`
- 보기: `12`
- 보기: `7`
- 보기: `0`
- 풀이: 0을 만나면 `break`로 끝나서 7은 더하지 않습니다. `continue`였다면 12입니다.

### 출력

```kotlin
fun main() {
    var count = 0
    for (i in 5..1) {
        count++
    }
    println(count)
}
```

- 답: `0`
- 보기: `5`
- 보기: `4`
- 보기: `오류`
- 풀이: `5..1`은 빈 범위입니다. 내려가려면 `5 downTo 1`이라고 적습니다.
