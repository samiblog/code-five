# 확장 함수와 let, apply, also, run, with

- 하는 일: 있는 타입에 함수를 붙이고, 객체 하나를 두고 하는 일을 묶습니다.
- 견줄 카드: extension, swap, nullable

## 확장 함수

내가 만들지 않은 타입에도 함수를 붙일 수 있습니다. 함수 이름 앞에 타입과 점을 적으면 됩니다. 안에서는 `this`가 점 앞의 값입니다.

`won(15)`가 아니라 `15.won()`으로 부르게 되어, 왼쪽에서 오른쪽으로 읽힙니다. 원래 타입이 바뀌는 것은 아닙니다.

```kotlin
fun Int.won() = "%,d원".format(this)

fun List<Int>.spread(): Int {
    return this.max() - min()
}

fun main() {
    println(19500.won())
    val prices = listOf(105, 98, 110)
    println(prices.spread())
    println(prices.spread().won())
}
```

```text
19,500원
12
12원
```

`min()` 앞에는 `this.`을 뺐습니다. 클래스 안의 메서드처럼 생략해도 됩니다. 그동안 써 온 `trim`, `filter`, `toInt`도 이렇게 만든 확장 함수입니다.

## let과 also

이제 다섯 함수를 봅니다. 모두 ‘점 앞의 객체를 두고 중괄호를 실행’하는 함수입니다. 둘만 구별하면 됩니다. 안에서 객체를 `it`으로 부르는지 `this`로 부르는지, 그리고 무엇을 돌려주는지입니다.

- `let`은 `it`으로 부르고, **중괄호의 결과**를 돌려줍니다. 바꾸는 데 씁니다.
- `also`는 `it`으로 부르고, **객체 자신**을 돌려줍니다. 곁들여 할 일에 씁니다.

```kotlin
fun main() {
    val n = "105".toIntOrNull()
    val text = n?.let { "${it}달러" }
    println(text ?: "없음")
    val sum = listOf(3, 1, 2)
        .also { println("받음 $it") }
        .sum()
    println(sum)
}
```

```text
105달러
받음 [3, 1, 2]
6
```

`?.let { }`은 `null`이 아닐 때만 실행하는 관용구입니다. `also`는 흐름을 끊지 않고 중간 값을 찍어 볼 때 편합니다.

## apply와 run, with

나머지 셋은 안에서 객체를 `this`로 부릅니다. 그래서 속성과 메서드를 이름만으로 적습니다.

- `apply`는 **객체 자신**을 돌려줍니다. 만들면서 값을 채울 때 씁니다.
- `run`은 **중괄호의 결과**를 돌려줍니다.
- `with(객체) { }`는 `run`과 같고, 객체를 괄호에 넣습니다.

```kotlin
class Order {
    var name = ""
    var count = 0
}

fun main() {
    val order = Order().apply {
        name = "니켈"
        count = 30
    }
    val line = with(order) {
        "$name ${count}톤"
    }
    println(line)
    println(order.run { count * 15 })
}
```

```text
니켈 30톤
450
```

남의 코드에서 가장 많이 만나는 것은 `?.let`과 `apply`입니다. 이 둘부터 눈에 익힙니다.

## 고르는 법

새 객체의 값을 채우면 `apply`, `null`이 아닐 때 바꾸면 `?.let`, 중간에 찍거나 기록하면 `also`입니다. 한 객체의 여러 값을 읽어 하나를 만들면 `with`입니다.

겹쳐 쓰면 `it`과 `this`가 누구인지 알기 어렵습니다. 그럴 때는 보통 변수에 담는 편이 낫습니다.

아래의 `<String>`은 담을 타입입니다. 빈 목록이라 컴파일러가 알아낼 값이 없어서 직접 적습니다. `firstOrNull()`은 첫 값을 주고, 비었으면 `null`을 줍니다.

```kotlin
fun main() {
    val names = mutableListOf<String>()
        .apply {
            add("철광석")
            add("니켈")
        }
        .also { println("${it.size}개") }
    val first = names.firstOrNull()
        ?.let { it.take(1) }
    println(first)
}
```

```text
2개
철
```

## 확인 문제

### 고르기

- 물음: 중괄호의 결과가 아니라 객체 자신을 돌려주는 둘은?
- 답: `apply`와 `also`
- 보기: `let`과 `run`
- 보기: `with`와 `let`
- 보기: `run`과 `apply`
- 풀이: 둘 다 객체가 그대로 나와서 뒤에 이어 부르기 좋습니다.

### 출력

```kotlin
fun main() {
    val a = 5.let { it + 1 }
    var c = 0
    val b = 5.also { c = it + 1 }
    println("$a $b $c")
}
```

- 답: `6 5 6`
- 보기: `6 6 6`
- 보기: `5 6 6`
- 보기: `5 5 6`
- 풀이: `let`은 중괄호의 결과 6을, `also`는 원래 값 5를 돌려줍니다. 그래도 중괄호는 실행되어 `c`는 6입니다.

### 출력

```kotlin
fun String.twice() = this + this

fun main() {
    println("Ni".twice().length)
}
```

- 답: `4`
- 보기: `2`
- 보기: `NiNi`
- 보기: `8`
- 풀이: `NiNi`가 된 다음 길이를 셉니다.
