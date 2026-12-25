# 함수와 기본값, 이름 붙인 인자

- 하는 일: 되풀이하는 일을 함수로 묶고, 부르기 편하게 만듭니다.
- 견줄 카드: function, default-argument, named-argument, two-results

## 받고 돌려주기

함수는 `fun 이름(받을 값: 타입): 돌려줄 타입` 꼴입니다. 받을 값을 인자라고 합니다. 결과는 `return`으로 돌려줍니다.

인자의 타입은 반드시 적습니다. 함수의 첫 줄만 읽어도 무엇을 넣고 무엇이 나오는지 알 수 있습니다.

```kotlin
fun total(price: Int, count: Int): Int {
    return price * count
}

fun main() {
    val sum = total(105, 3)
    println(sum)
    println(total(15, 2) + 1)
}
```

```text
315
31
```

함수를 적는 순서는 상관없습니다. `main` 아래에 두어도 부를 수 있습니다.

## 한 줄 함수

몸통이 식 하나면 중괄호와 `return`을 빼고 `=` 뒤에 식을 적습니다. 돌려줄 타입도 컴파일러가 알아내므로 뺄 수 있습니다.

`if`와 `when`이 식이라서, 갈래를 나누는 함수도 이렇게 적을 때가 많습니다.

```kotlin
fun total(price: Int, count: Int) =
    price * count

fun level(price: Int): String = when {
    price > 100 -> "높음"
    price > 50 -> "보통"
    else -> "낮음"
}

fun main() {
    println(total(105, 3))
    println(level(98))
}
```

```text
315
보통
```

## 돌려줄 값이 없는 함수

화면에 찍기만 하는 함수는 돌려줄 타입을 적지 않습니다. 이때의 타입은 `Unit`이고, 쓸 값이 없다는 뜻입니다.

이런 함수에서 `return`은 ‘여기서 끝낸다’는 말로 씁니다. 잘못된 경우를 앞에서 먼저 보내면 뒤가 가벼워집니다.

```kotlin
fun report(name: String, text: String) {
    val price = text.toIntOrNull()
    if (price == null) {
        println("$name 자료 없음")
        return
    }
    println("$name ${price}달러")
}

fun main() {
    report("니켈", "15")
    report("리튬", "미정")
}
```

```text
니켈 15달러
리튬 자료 없음
```

앞의 과정에서 배운 `?:`를 쓰면 `val price = text.toIntOrNull() ?: return`처럼 한 줄로 줄어듭니다.

## 기본값과 이름

인자에 `= 값`을 붙이면 기본값이 됩니다. 부를 때 넘기지 않으면 그 값을 씁니다.

부를 때 `이름 = 값`으로 적으면 순서를 몰라도 되고, 무엇을 넘기는지 글로 드러납니다. 가운데 인자를 건너뛸 때도 이름을 붙입니다.

```kotlin
fun quote(
    price: Int,
    unit: String = "달러",
    note: String = "",
) = "$price$unit$note"

fun main() {
    println(quote(105))
    println(quote(105, "원"))
    println(quote(105, note = " (예상)"))
    println(quote(unit = "엔", price = 9))
}
```

```text
105달러
105원
105달러 (예상)
9엔
```

## 확인 문제

### 고르기

- 물음: `fun f(a: Int, b: Int = 2, c: Int = 3)`에서 `c`만 바꿔 부르는 것은?
- 답: `f(1, c = 9)`
- 보기: `f(1, , 9)`
- 보기: `f(1, 9)`
- 보기: `f(1, c: 9)`
- 풀이: `f(1, 9)`는 둘째 자리인 `b`를 바꿉니다. 건너뛸 때는 이름을 붙입니다.

### 출력

```kotlin
fun fee(price: Int, rate: Int = 10) =
    price * rate / 100

fun main() {
    println(fee(200) + fee(200, 5))
}
```

- 답: `30`
- 보기: `40`
- 보기: `20`
- 보기: `2010`
- 풀이: 첫째는 기본값 10으로 20, 둘째는 10입니다. 더해서 30입니다.
