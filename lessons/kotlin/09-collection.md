# List와 Map과 Set

- 하는 일: 여러 값을 담고, 골라내고, 바꾸는 일을 이어 씁니다.
- 견줄 카드: append, filter, map, dictionary, set

## 두 가지 목록

`listOf`가 만드는 `List`는 읽기 전용입니다. 안의 값을 더하거나 빼거나 바꾸는 기능이 없습니다. 정수를 담은 목록의 타입은 `List<Int>`라고 적습니다. 바꿀 목록은 `mutableListOf`로 만듭니다. `mutable`은 바꿀 수 있다는 뜻입니다.

`val`과는 다른 이야기입니다. `val`은 이름에 다른 목록을 넣지 못하게 할 뿐이고, 목록의 안을 바꿀 수 있는지는 목록의 종류가 정합니다.

```kotlin
fun main() {
    val names =
        mutableListOf("니켈", "리튬")
    names.add("구리")
    names[0] = "코발트"
    names.remove("리튬")
    println(names)
    println("${names.size} ${names.last()}")
    val fixed = listOf(105, 98)
    println(fixed + 110)
    println(fixed.getOrNull(5))
}
```

```text
[코발트, 구리]
2 구리
[105, 98, 110]
null
```

`fixed + 110`은 원래 목록을 두고 새 목록을 만듭니다. 없는 번호를 `fixed[5]`로 읽으면 멈추지만, `getOrNull`은 `null`을 줍니다.

## 이어 부르기

목록을 다루는 함수는 새 목록을 돌려주므로, 점을 찍어 계속 이을 수 있습니다. 위에서 아래로 읽으면 자료가 바뀌는 순서가 보입니다.

- `filter`는 고르고, `map`은 바꾸고, `sorted`는 작은 것부터 줄 세웁니다. `sortedDescending`은 큰 것부터입니다.
- `sum`, `average`, `max`는 값 하나로 줄입니다.
- `joinToString`은 글 하나로 잇습니다.

```kotlin
fun main() {
    val raw = listOf("105", "미정", "98")
    val prices = raw
        .mapNotNull { it.toIntOrNull() }
        .sortedDescending()
    println(prices)
    val text = prices
        .filter { it > 90 }
        .joinToString(" / ") { "${it}달러" }
    println(text)
    println(prices.sum())
}
```

```text
[105, 98]
105달러 / 98달러
203
```

`mapNotNull`은 바꾼 결과가 `null`이면 버립니다. 숫자가 아닌 자료를 거르는 데 딱 맞습니다.

## 이름으로 찾는 Map

`Map`은 키로 값을 찾는 사전입니다. `키 to 값`이 한 쌍입니다. 바꾸려면 `mutableMapOf`로 만듭니다.

`prices["구리"]`처럼 꺼낸 값은 늘 `?`가 붙은 타입입니다. 키가 없을 수 있기 때문입니다. 배운 대로 `?:`로 받습니다.

```kotlin
fun main() {
    val prices = mutableMapOf("니켈" to 15)
    prices["리튬"] = 9
    println(prices["니켈"] ?: 0)
    println(prices["구리"] ?: 0)
    for ((name, p) in prices) {
        println("$name $p")
    }
    println("리튬" in prices)
}
```

```text
15
0
니켈 15
리튬 9
true
```

## 겹치지 않는 Set

`Set`은 같은 값을 한 번만 담습니다. 가짓수를 세거나, 들어 있는지 물을 때 씁니다. 번호로 꺼내지는 못합니다.

목록에서 `toSet()`으로 바로 만들 수 있습니다.

```kotlin
fun main() {
    val sold =
        listOf("니켈", "구리", "니켈")
    val kinds = sold.toSet()
    println(kinds)
    println(kinds.size)
    println("리튬" in kinds)
    val count = sold.groupBy { it }
        .mapValues { it.value.size }
    println(count)
}
```

```text
[니켈, 구리]
2
false
{니켈=2, 구리=1}
```

끝의 `groupBy`는 람다가 준 값을 키로 삼아 같은 것끼리 목록으로 묶습니다. `mapValues`는 키를 두고 값만 바꿉니다.

## 확인 문제

### 고르기

- 물음: `val a = listOf(1, 2)`에 3을 더한 목록을 얻으려면?
- 답: `val b = a + 3`
- 보기: `a.add(3)`
- 보기: `a[2] = 3`
- 보기: `a.append(3)`
- 풀이: 읽기 전용 목록에는 바꾸는 기능이 없습니다. `+`로 새 목록을 만듭니다.

### 출력

```kotlin
fun main() {
    val n = listOf(4, 9, 12)
        .filter { it > 5 }
        .map { it / 3 }
        .sum()
    println(n)
}
```

- 답: `7`
- 보기: `21`
- 보기: `8`
- 보기: `[3, 4]`
- 풀이: 9와 12가 남고, 3과 4로 바뀐 뒤, 더해서 7입니다.

### 출력

```kotlin
fun main() {
    val stock = mapOf("니켈" to 30)
    println(stock["구리"])
}
```

- 답: `null`
- 보기: `0`
- 보기: `오류`
- 보기: `구리`
- 풀이: 없는 키를 대괄호로 읽으면 멈추지 않고 `null`이 나옵니다.
