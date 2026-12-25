# 람다와 함수를 받는 함수

- 하는 일: 할 일을 값처럼 넘기는 중괄호를 읽고 씁니다.
- 견줄 카드: function-value, closure

## 이름 없는 함수

함수도 값입니다. 변수에 담고 다른 함수에 넘길 수 있습니다. 중괄호로 바로 적은 이름 없는 함수를 **람다**라고 합니다.

`{ n: Int -> n * 2 }`에서 화살표 앞은 받을 값, 뒤는 할 일입니다. 마지막 식이 결과가 됩니다. `return`은 적지 않습니다.

```kotlin
fun main() {
    val twice = { n: Int -> n * 2 }
    println(twice(15))
    val line = { name: String, p: Int ->
        val won = p * 1300
        "$name ${won}원"
    }
    println(line("니켈", 15))
}
```

```text
30
니켈 19500원
```

람다를 만드는 순간에는 안이 실행되지 않습니다. `twice(15)`처럼 부를 때 실행됩니다.

## 함수를 받는 함수

함수의 타입은 `(받는 타입) -> 돌려주는 타입`으로 적습니다. `(Int) -> Int`는 정수를 받아 정수를 돌려주는 함수입니다.

이 타입으로 인자를 받으면, 무엇을 할지는 부르는 쪽이 정합니다.

```kotlin
fun change(n: Int, f: (Int) -> Int): Int {
    println("처음 $n")
    return f(n)
}

fun main() {
    println(change(100, { n -> n + 5 }))
    println(change(100) { n -> n / 2 })
}
```

```text
처음 100
105
처음 100
50
```

`main`의 두 줄은 같은 문법입니다. 마지막 인자가 람다면 괄호 밖으로 뺄 수 있습니다. Kotlin 코드에서 `이름(…) { … }` 모양은 대부분 이것입니다.

람다 하나만 넘길 때는 소괄호까지 뺍니다. 그래서 바로 아래에 나올 `filter`와 `map` 뒤에는 중괄호가 곧장 옵니다.

## it

받는 값이 하나뿐이면 이름과 화살표를 빼고 `it`이라고 부를 수 있습니다.

아래의 `filter`는 목록에서 람다가 참이라고 한 것만 남기고, `map`은 값을 하나씩 바꿉니다.

```kotlin
fun main() {
    val prices = listOf(105, 98, 110)
    println(prices.filter { it > 100 })
    println(prices.map { it - 100 })
    println(prices.map { p -> "${p}달러" })
    repeat(2) { println("점검 $it") }
}
```

```text
[105, 110]
[5, -2, 10]
[105달러, 98달러, 110달러]
점검 0
점검 1
```

짧으면 `it`, 길거나 람다가 겹치면 이름을 짓습니다. 겹친 곳에서는 어느 `it`인지 헷갈리기 때문입니다.

## 이미 있는 함수 넘기기

이름이 있는 함수를 넘길 때는 앞에 `::`를 붙입니다. `half(10)`은 부르는 것이고, `::half`는 함수 자체입니다.

람다 안에서는 바깥의 변수도 읽고 바꿀 수 있습니다. 아래에서 `sum`은 람다 밖에 있습니다.

```kotlin
fun half(n: Int) = n / 2

fun main() {
    val stock = listOf(100, 60)
    println(stock.map(::half))
    var sum = 0
    stock.forEach { sum += it }
    println(sum)
}
```

```text
[50, 30]
160
```

`forEach`는 값마다 람다를 실행하기만 하고 결과를 모으지 않습니다. 바꾼 목록이 필요하면 `map`을 씁니다.

## 확인 문제

### 고르기

- 물음: 글을 받아 참·거짓을 돌려주는 함수의 타입은?
- 답: `(String) -> Boolean`
- 보기: `String(Boolean)`
- 보기: `(Boolean) -> String`
- 보기: `fun String: Boolean`
- 풀이: 화살표 앞이 받는 것, 뒤가 돌려주는 것입니다.

### 출력

```kotlin
fun twice(f: (Int) -> Int) = f(f(3))

fun main() {
    println(twice { it + 2 })
}
```

- 답: `7`
- 보기: `5`
- 보기: `10`
- 보기: `6`
- 풀이: 안쪽 `f(3)`이 5, 바깥의 `f(5)`가 7입니다.

### 출력

```kotlin
fun main() {
    var n = 1
    val add = { n += 10 }
    println(n)
    add()
}
```

- 답: `1`
- 보기: `11`
- 보기: `10`
- 보기: `오류`
- 풀이: 람다는 만들 때 실행되지 않습니다. 찍을 때는 아직 `add()`를 부르기 전입니다.
