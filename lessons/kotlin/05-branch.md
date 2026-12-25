# if와 when을 식으로 쓰기

- 하는 일: 조건에 따라 갈래를 나누고, 그 결과를 바로 값으로 받습니다.
- 견줄 카드: branch, choose-value

## 조건으로 나누기

`if` 뒤의 괄호에는 참·거짓이 되는 식만 들어갑니다. 숫자나 글을 그대로 넣을 수 없습니다.

`&&`는 ‘그리고’, `||`는 ‘또는’, `!`는 ‘아니다’입니다.

```kotlin
fun main() {
    val stock = 40
    val rain = true
    if (stock < 50 && rain) {
        println("서둘러 주문")
    } else if (stock < 50) {
        println("주문")
    } else {
        println("기다림")
    }
}
```

```text
서둘러 주문
```

## if는 값이 됩니다

첫 과정에서 식과 문을 나눴습니다. Kotlin의 `if`는 식입니다. 고른 갈래의 값이 `if` 전체의 값이 됩니다.

그래서 빈 이름을 `var`로 먼저 만들고 갈래마다 채우지 않습니다. `val`로 한 번에 받습니다. 갈래가 여러 줄이면 마지막 줄이 값입니다.

```kotlin
fun main() {
    val p = 105
    val level =
        if (p > 100) "높음" else "낮음"
    println(level)
    val fee = if (p > 100) {
        val over = p - 100
        over * 2
    } else {
        0
    }
    println(fee)
}
```

```text
높음
10
```

값으로 쓸 때는 `else`가 꼭 있어야 합니다. 조건이 거짓일 때 넣을 값이 없으면 안 되기 때문입니다.

## when으로 여러 갈래

값 하나를 여러 경우와 견줄 때는 `when`을 씁니다. 위에서부터 보다가 맞는 줄 하나만 실행합니다.

왼쪽에는 값, 쉼표로 이은 여러 값, `in`과 범위를 적을 수 있습니다. `90..110`은 90부터 110까지입니다.

```kotlin
fun main() {
    val code = "Co"
    val name = when (code) {
        "Ni" -> "니켈"
        "Co", "Li" -> "전지 원료"
        else -> "모름"
    }
    println(name)
    val price = 95
    val level = when (price) {
        in 0..89 -> "낮음"
        in 90..110 -> "보통"
        else -> "높음"
    }
    println(level)
}
```

```text
전지 원료
보통
```

## 괄호 없는 when

`when` 뒤에 값을 적지 않으면 줄마다 조건을 자유롭게 씁니다. 길게 이어지는 `else if`를 가지런히 만들 때 좋습니다.

```kotlin
fun main() {
    val stock = 20
    val price = 105
    val todo = when {
        stock == 0 -> "바로 주문"
        stock < 50 && price < 100 -> "많이"
        stock < 50 -> "조금만"
        else -> "기다림"
    }
    println(todo)
}
```

```text
조금만
```

줄의 순서가 중요합니다. 앞줄이 맞으면 뒤는 보지 않으므로, 좁은 조건을 위에 둡니다.

## 확인 문제

### 고르기

- 물음: `val s = if (p > 100) "높음"`은 왜 오류인가?
- 답: 값으로 쓰는데 `else`가 없어서
- 보기: 중괄호를 쓰지 않아서
- 보기: `val`에는 `if`를 쓸 수 없어서
- 보기: `s`의 타입을 적지 않아서
- 풀이: 조건이 거짓일 때 `s`에 넣을 값이 정해지지 않았습니다.

### 출력

```kotlin
fun main() {
    val n = 105
    val s = when {
        n > 50 -> "가"
        n > 100 -> "나"
        else -> "다"
    }
    println(s)
}
```

- 답: `가`
- 보기: `나`
- 보기: `가나`
- 보기: `다`
- 풀이: 105는 둘 다 맞지만, 먼저 맞은 윗줄에서 끝납니다.

### 출력

```kotlin
fun main() {
    val stock = 3
    if (stock) {
        println("있음")
    }
}
```

- 답: `오류`
- 보기: `있음`
- 보기: `3`
- 보기: `true`
- 풀이: 조건에는 `Boolean`만 됩니다. `stock > 0`이라고 적어야 합니다.
