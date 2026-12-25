# data, enum, object, sealed

- 하는 일: 자주 쓰는 모양의 클래스를 짧은 말로 만듭니다.
- 견줄 카드: data-class, copy-with, enum, static, sealed

## 자료를 담는 data class

값을 담는 것이 목적이면 `class` 앞에 `data`를 붙입니다. 세 가지가 저절로 생깁니다.

- 출력하면 안에 든 값이 보입니다.
- `==`가 내용을 견줍니다.
- `copy`로 일부만 바꾼 새 객체를 만듭니다.

```kotlin
data class Item(
    val name: String,
    val price: Int,
)

fun main() {
    val a = Item("니켈", 15)
    println(a)
    println(a == Item("니켈", 15))
    val b = a.copy(price = 16)
    println("${a.price} ${b.price}")
    val (name, price) = b
    println("$name $price")
}
```

```text
Item(name=니켈, price=15)
true
15 16
니켈 16
```

속성은 `val`로 두고, 바꿀 일이 있으면 `copy`로 새로 만듭니다. 다른 곳에서 쓰던 값이 몰래 바뀌지 않습니다. 끝의 괄호처럼 적은 순서대로 풀어 받을 수도 있습니다.

## 정해진 값만 있는 enum

요일이나 단위처럼 값이 몇 개로 정해져 있으면 `enum class`로 만듭니다. 글로 적으면 오타가 나도 모르지만, `enum`은 없는 이름을 컴파일러가 막습니다.

`when`에서 모든 값을 다루면 `else`를 적지 않아도 됩니다.

```kotlin
enum class Trade(val label: String) {
    BUY("매수"),
    SELL("매도"),
}

fun sign(t: Trade) = when (t) {
    Trade.BUY -> 1
    Trade.SELL -> -1
}

fun main() {
    for (t in Trade.entries) {
        println("${t.label} ${sign(t)}")
    }
    println(Trade.valueOf("BUY").name)
}
```

```text
매수 1
매도 -1
BUY
```

`entries`는 모든 값을 적은 순서대로 줍니다. `valueOf`는 글로 값을 찾는데, 글까지는 컴파일러가 살피지 못하므로 없는 이름이면 실행 중에 멈춥니다. `name`은 코드에 적은 이름입니다.

## 하나뿐인 object

`object`는 클래스를 만들면서 객체도 딱 하나 만듭니다. 이름으로 바로 씁니다.

클래스 안에 `companion object`를 두면 클래스 이름으로 부르는 값과 함수가 됩니다. 상수나, 객체를 만들어 주는 함수를 둡니다.

```kotlin
object Rates {
    val usd = 1300
}

class Money(val won: Int) {
    companion object {
        const val UNIT = "원"
        fun ofDollar(n: Int) =
            Money(n * Rates.usd)
    }
}

fun main() {
    val m = Money.ofDollar(2)
    println("${m.won}${Money.UNIT}")
}
```

```text
2600원
```

`const val`은 컴파일할 때 이미 정해지는 상수입니다. 숫자와 글, 참·거짓에만 씁니다.

## 종류를 닫아 두는 sealed

결과가 성공이거나 실패인데, 성공에는 가격이 있고 실패에는 이유가 있다고 해 봅시다. 담는 값이 서로 다르면 `enum`으로는 안 됩니다.

`sealed interface`는 이 약속을 지키는 종류를 여기서 끝낸다는 뜻입니다. `is`로 종류를 확인한 줄에서는 그 종류의 속성을 바로 읽습니다.

```kotlin
sealed interface Load
data class Done(val price: Int) : Load
data class Failed(val why: String) : Load
data object Waiting : Load

fun text(s: Load) = when (s) {
    is Done -> "${s.price}달러"
    is Failed -> "실패: ${s.why}"
    Waiting -> "기다리는 중"
}

fun main() {
    println(text(Done(105)))
    println(text(Failed("끊김")))
    println(text(Waiting))
}
```

```text
105달러
실패: 끊김
기다리는 중
```

종류를 하나 더하면, `when`에서 빠뜨린 곳을 컴파일러가 모두 알려 줍니다. 그래서 `else`를 적지 않는 편이 좋습니다. 앱에서 화면의 상태를 나타낼 때 이 모양을 자주 만납니다.

## 확인 문제

### 고르기

- 물음: 종류마다 담는 값이 다르고, 종류의 수는 정해져 있다. 알맞은 것은?
- 답: `sealed interface`
- 보기: `enum class`
- 보기: `companion object`
- 보기: `open class`
- 풀이: `enum`은 값마다 모양이 같아야 합니다. `open`은 종류의 수를 막지 못합니다.

### 출력

```kotlin
data class P(val x: Int, val y: Int)

fun main() {
    val a = P(1, 2)
    val b = a.copy(y = 5)
    println(a.y + b.x + b.y)
}
```

- 답: `8`
- 보기: `11`
- 보기: `5`
- 보기: `7`
- 풀이: `a.y`는 2 그대로이고, `b`는 `x`가 1, `y`가 5입니다.

### 출력

```kotlin
class Box(val n: Int)

fun main() {
    println(Box(1) == Box(1))
}
```

- 답: `false`
- 보기: `true`
- 보기: `오류`
- 보기: `1`
- 풀이: `data`가 없으면 `==`는 같은 객체인지만 봅니다. 둘은 따로 만든 객체입니다.
