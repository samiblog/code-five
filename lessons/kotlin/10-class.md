# 클래스와 주 생성자, 속성

- 하는 일: 자료와 그 자료를 다루는 함수를 한 타입으로 묶습니다.
- 견줄 카드: class-create, method-state, constructor-check, getter, private

## 클래스와 객체

클래스는 새 타입을 만드는 틀입니다. 클래스로 만든 하나하나를 객체라고 합니다.

`class Item(val name: String, val price: Int)`의 괄호는 만들 때 받을 값입니다. 이것을 **주 생성자**라고 합니다. `val`이나 `var`를 붙이면 받은 값이 그대로 객체의 **속성**이 됩니다.

```kotlin
class Item(
    val name: String,
    val price: Int,
) {
    fun label() = "$name ${price}달러"
}

fun main() {
    val a = Item("니켈", 15)
    val b = Item(name = "리튬", price = 9)
    println(a.name)
    println(b.label())
}
```

```text
니켈
리튬 9달러
```

만들 때 `new` 같은 말은 없습니다. 클래스 이름을 함수처럼 부릅니다. 클래스 안의 함수는 메서드라고 하고, 자기 속성을 이름만으로 읽습니다.

## 바뀌는 속성

객체마다 자기 값을 따로 갖습니다. 괄호에서 받지 않는 속성은 몸통에 처음 값과 함께 적습니다.

`private set`을 붙이면 밖에서는 읽기만 하고, 바꾸는 일은 메서드를 거치게 합니다. 값을 검사할 곳이 한 군데로 모입니다.

```kotlin
class Stock(val name: String) {
    var count = 0
        private set

    fun add(n: Int) {
        if (n > 0) count += n
    }
}

fun main() {
    val nickel = Stock("니켈")
    nickel.add(30)
    nickel.add(-10)
    println(nickel.count)
}
```

```text
30
```

아예 밖에 보이지 않게 하려면 `private var`라고 적습니다.

## 만들 때 할 일

주 생성자의 괄호에는 코드를 적을 수 없습니다. 만들 때 할 일은 `init { }`에 적습니다.

`require(조건) { "말" }`은 조건이 거짓이면 오류를 내고 멈춥니다. 잘못된 객체가 생기는 것을 문 앞에서 막는 셈입니다.

```kotlin
class Item(
    val name: String,
    val price: Int,
) {
    init {
        require(price >= 0) { "bad price" }
    }
}

fun main() {
    println(Item("니켈", 15).price)
    println(Item("리튬", -9).price)
}
```

```text
오류: bad price
```

첫 줄은 15를 찍고, 둘째 줄에서 객체를 만들다가 멈춥니다. 멈추지 않고 다루는 방법은 14편에서 배웁니다.

## 계산해서 읽는 속성

다른 속성에서 나오는 값은 저장하지 않고 읽을 때 계산하게 합니다. `get() =` 뒤에 식을 적습니다. 쓰는 쪽은 보통 속성처럼 괄호 없이 읽습니다.

```kotlin
class Lot(val price: Int, var count: Int) {
    val fixed = price * count
    val worth get() = price * count
}

fun main() {
    val lot = Lot(15, 10)
    lot.count = 20
    println(lot.fixed)
    println(lot.worth)
}
```

```text
150
300
```

`fixed`는 만들 때 한 번 계산한 값이 남아 있고, `worth`는 읽을 때마다 새로 계산합니다. `get()`이 있는지가 둘을 가릅니다.

## 확인 문제

### 고르기

- 물음: `class Item(name: String)`에서 `item.name`이 안 되는 까닭은?
- 답: `val`이 없어 속성이 되지 않아서
- 보기: 몸통이 비어 있어서
- 보기: `new`를 붙이지 않고 만들어서
- 보기: `get()`을 적지 않아서
- 풀이: `val`이나 `var`가 없는 인자는 만들 때만 쓰고 담아 두지 않습니다.

### 출력

```kotlin
class Stock(var count: Int)

fun main() {
    val a = Stock(100)
    val b = a
    b.count = 70
    println(a.count)
}
```

- 답: `70`
- 보기: `100`
- 보기: `170`
- 보기: `오류`
- 풀이: `b = a`는 객체를 하나 더 만들지 않습니다. 두 이름이 같은 객체를 가리킵니다.
