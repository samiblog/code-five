# 상속과 인터페이스, 추상 클래스

- 하는 일: 공통된 것을 부모나 약속에 두고, 다른 부분만 따로 적습니다.
- 견줄 카드: inherit, super-constructor, override, interface, abstract

## open과 상속

클래스를 물려받으면 부모의 속성과 메서드를 그대로 씁니다. Kotlin의 클래스는 닫혀 있어서, 물려받게 하려면 부모에 `open`을 붙입니다.

쌍점 뒤에 부모를 적고, 괄호로 부모의 생성자에 값을 넘깁니다.

```kotlin
open class Material(val name: String) {
    open fun unit() = "톤"
    fun line(n: Int) = "$name $n${unit()}"
}

class Ore : Material("철광석")

class Lithium : Material("리튬") {
    override fun unit() = "킬로그램"
}

fun main() {
    println(Ore().line(3))
    println(Lithium().line(5))
}
```

```text
철광석 3톤
리튬 5킬로그램
```

메서드도 `open`이어야 바꿀 수 있고, 바꾸는 쪽은 `override`를 꼭 적습니다.

`line`은 부모에만 있는데도 리튬에서는 `킬로그램`이 나왔습니다. 부모의 코드가 `unit()`을 불러도, 실제 객체가 가진 것이 불리기 때문입니다.

## 인터페이스

인터페이스는 ‘이런 것을 할 수 있다’는 약속입니다. 이름과 타입만 적고, 내용은 지키는 클래스가 채웁니다. `open`은 필요 없습니다.

인터페이스에는 부를 생성자가 없으니 쌍점 뒤에 괄호를 붙이지 않습니다. 부모 클래스는 하나뿐이지만 인터페이스는 쉼표로 여러 개를 적습니다.

```kotlin
interface Priced {
    val price: Int
    fun tax() = price / 10
}

class Nickel : Priced {
    override val price = 150
}

class Copper(
    override val price: Int,
) : Priced

fun main() {
    val all = listOf(Nickel(), Copper(90))
    for (p in all) {
        println("${p.price} ${p.tax()}")
    }
}
```

```text
150 15
90 9
```

`tax`처럼 내용이 있는 메서드를 두면, 지키는 쪽은 적지 않아도 쓸 수 있습니다. 주 생성자의 인자에도 `override`를 붙일 수 있습니다.

## 추상 클래스

`abstract class`는 빈칸을 남긴 부모입니다. 그대로는 객체를 만들 수 없습니다. `abstract`가 붙은 자리를 자식이 채웁니다.

인터페이스와 달리 값을 담을 수 있습니다. 하는 순서는 같고 한두 군데만 다를 때 씁니다.

```kotlin
abstract class Report(val title: String) {
    abstract fun body(): String

    fun show() {
        println("[$title]")
        println(body())
    }
}

class Daily : Report("일간") {
    override fun body() = "니켈 상승"
}

fun main() {
    Daily().show()
}
```

```text
[일간]
니켈 상승
```

## 빼먹으면 알려 줍니다

약속한 것을 채우지 않으면 컴파일러가 막습니다.

```kotlin
interface Priced {
    fun price(): Int
}

class Nickel : Priced

fun main() {
    println(Nickel())
}
```

```text
오류: does not implement abstract member
```

무엇을 고를지는 이렇게 정합니다. 약속만 필요하면 인터페이스, 함께 쓸 값과 코드가 있으면 추상 클래스입니다. 코드를 같이 쓰고 싶을 뿐이라면 상속하지 말고, 그 객체를 속성으로 품는 편이 고치기 쉽습니다.

## 확인 문제

### 고르기

- 물음: 부모의 메서드를 자식이 바꾸려면 필요한 짝은?
- 답: 부모에 `open`, 자식에 `override`
- 보기: 부모에 `override`, 자식에 `open`
- 보기: 부모에 `val`, 자식에 `var`
- 보기: 양쪽 모두 `abstract`
- 풀이: 열어 둔 것만 바꿀 수 있고, 바꾼다는 것을 밝혀 적습니다.

### 출력

```kotlin
open class A {
    open fun name() = "부모"
    fun hello() = name() + "!"
}

class B : A() {
    override fun name() = "자식"
}

fun main() {
    val x: A = B()
    println(x.hello())
}
```

- 답: `자식!`
- 보기: `부모!`
- 보기: `부모자식!`
- 보기: `오류`
- 풀이: 이름의 타입은 `A`여도 담긴 객체는 `B`입니다. `name()`은 `B`의 것이 불립니다.

### 출력

```kotlin
class Metal(val name: String)

class Nickel : Metal("니켈")

fun main() {
    println(Nickel().name)
}
```

- 답: `오류`
- 보기: `니켈`
- 보기: `Nickel`
- 보기: `null`
- 풀이: `Metal`에 `open`이 없어서 물려받을 수 없습니다.
