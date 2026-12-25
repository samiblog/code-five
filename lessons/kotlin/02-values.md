# val과 var, 기본 타입

- 하는 일: 값에 이름을 붙이고, 타입이 어떻게 정해지는지 봅니다.
- 견줄 카드: variable, constant, division, convert-type

## 먼저 val

값에 이름을 붙이는 말은 둘입니다. `val`은 한 번 넣으면 바꿀 수 없고, `var`는 다시 넣을 수 있습니다.

`var`로 만든 이름을 바꿀 때는 `var`를 빼고 `=`만 씁니다.

```kotlin
fun main() {
    val name = "철광석"
    var stock = 100
    stock = stock + 30
    stock += 20
    println(name)
    println(stock)
}
```

```text
철광석
150
```

늘 `val`로 시작하고, 바꿔야 할 때만 `var`로 고칩니다. 코드를 읽는 사람은 `val`을 보면 그 뒤로 값이 그대로라는 것을 압니다.

`val`에 다시 넣으면 컴파일러가 막습니다.

```kotlin
fun main() {
    val price = 105
    price = 98
    println(price)
}
```

```text
오류: 'val' cannot be reassigned
```

## 타입은 이름에 붙습니다

타입은 값의 종류입니다. `val price = 105`라고 적으면 컴파일러가 105를 보고 `price`를 `Int`로 정합니다. 이렇게 알아서 정하는 것을 **타입 추론**이라고 합니다.

한번 정한 타입은 바뀌지 않습니다. `var`라도 `Int`였던 이름에 글을 넣을 수 없습니다.

직접 적으려면 이름 뒤에 `: 타입`을 붙입니다. Kotlin에서는 언제나 이름이 먼저, 타입이 뒤입니다.

- `Int`는 정수입니다. 대략 -21억에서 21억까지 담습니다.
- `Long`은 훨씬 큰 정수입니다. `Int`에 담기지 않는 수를 적으면 저절로 `Long`이 되고, 작은 수는 `5L`처럼 `L`을 붙입니다.
- `Double`은 소수입니다.
- `Boolean`은 `true`와 `false`입니다.
- `String`은 문자열입니다.

```kotlin
fun main() {
    val price: Double = 105.5
    val count = 3
    val big: Long = 9_000_000_000
    val open = count > 0
    println(price * count)
    println(big)
    println(open)
}
```

```text
316.5
9000000000
true
```

숫자 사이의 `_`는 읽기 좋으라고 넣은 것입니다. 값에는 영향이 없습니다.

## 정수 나눗셈

정수끼리 나누면 결과도 정수입니다. 소수점 아래는 버립니다. 나머지는 `%`로 구합니다.

소수로 얻으려면 한쪽을 `Double`로 바꿉니다. `toDouble()`처럼 `to타입()` 꼴의 함수를 점 뒤에 붙입니다.

```kotlin
fun main() {
    val total = 7
    println(total / 2)
    println(total % 2)
    println(total.toDouble() / 2)
    println(3.9.toInt())
}
```

```text
3
1
3.5
3
```

## 타입은 저절로 바뀌지 않습니다

`price * count`처럼 계산할 때는 `Double`과 `Int`를 섞어도 됩니다. 하지만 어떤 타입의 자리에 다른 타입의 값을 넣을 수는 없습니다. `Int`로 만든 이름을 `Long` 자리에 넣는 것도 막습니다. 어디서 바뀌는지 코드에 드러나게 하려는 것입니다.

```kotlin
fun main() {
    val count = 5
    val big: Long = count
    println(big)
}
```

```text
오류: expected 'Long', actual 'Int'
```

이럴 때 `count.toLong()`이라고 적으면 됩니다. 오류 글의 `expected`는 있어야 할 타입, `actual`은 실제로 온 타입입니다. 이 두 낱말을 견주면 무엇을 바꿔야 할지 보입니다.

## 확인 문제

### 고르기

- 물음: `var n = 10` 다음에 쓸 수 없는 줄은?
- 답: `n = "열"`
- 보기: `n = 20`
- 보기: `n += 1`
- 보기: `n = n * 2`
- 풀이: `n`은 처음 값 때문에 `Int`로 정해졌습니다. 값은 바꿀 수 있어도 타입은 못 바꿉니다.

### 출력

```kotlin
fun main() {
    val sum = 15
    println(sum / 4)
}
```

- 답: `3`
- 보기: `3.75`
- 보기: `4`
- 보기: `오류`
- 풀이: 정수끼리 나누면 몫만 남습니다.

### 출력

```kotlin
fun main() {
    val n = 3
    n += 1
    println(n)
}
```

- 답: `오류`
- 보기: `4`
- 보기: `3`
- 보기: `31`
- 풀이: `+=`도 다시 넣는 일입니다. `val`에는 쓸 수 없습니다.
