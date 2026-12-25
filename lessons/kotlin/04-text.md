# 문자열과 템플릿

- 하는 일: 글에 값을 끼우고, 다듬고, 나누고, 모양을 맞춥니다.
- 견줄 카드: interpolation, trim-case, text-replace, number-format, multiline-text

## 값을 끼우기

큰따옴표 안에 `$이름`을 적으면 그 값이 들어갑니다. 이것을 **템플릿**이라고 합니다.

계산을 넣거나, 이름 바로 뒤에 한글이 붙을 때는 `${ }`로 감쌉니다. 중괄호가 어디까지가 코드인지 알려 줍니다.

```kotlin
fun main() {
    val name = "니켈"
    val price = 15
    println("$name 가격 $price")
    println("${price}달러")
    println("세 배는 ${price * 3}")
}
```

```text
니켈 가격 15
15달러
세 배는 45
```

`+`로 이어도 되지만, 템플릿이 읽기 쉽습니다.

## 다듬고 찾기

문자열 뒤에 점을 찍으면 쓸 수 있는 기능이 이어집니다. 원래 글은 바뀌지 않고, 바뀐 새 글이 나옵니다. 그래서 결과를 받아 써야 합니다. Kotlin 2.5부터는 받지 않고 버리면 컴파일러가 경고합니다.

- `length`는 길이입니다. 괄호가 없습니다.
- `trim()`은 앞뒤 공백을 없앱니다.
- `uppercase()`는 대문자로 바꿉니다.
- `replace("가", "나")`는 모두 찾아 바꿉니다.

```kotlin
fun main() {
    val raw = "  lme nickel "
    val clean = raw.trim()
    println(clean.uppercase())
    println(clean.length)
    println(clean.replace("lme", "shfe"))
    println("nickel" in clean)
    println(clean.startsWith("lme"))
}
```

```text
LME NICKEL
10
shfe nickel
true
true
```

`in`은 글 안에 그 말이 들어 있는지 묻습니다.

## 일부만 꺼내기

글자의 번호는 0부터 셉니다. `s[0]`은 첫 글자입니다. 글자 하나의 타입은 `Char`이고, 작은따옴표로 적습니다. `take(2)`는 앞의 두 글자를 꺼냅니다.

자료가 `이름:값` 모양이면 `substringBefore`와 `substringAfter`가 편합니다.

```kotlin
fun main() {
    val row = "리튬:9"
    println(row[0])
    println(row.take(2))
    val name = row.substringBefore(":")
    val price =
        row.substringAfter(":").toInt()
    println("$name ${price + 1}")
}
```

```text
리
리튬
리튬 10
```

## 숫자의 모양 맞추기

소수 자리나 쉼표는 `format`으로 맞춥니다. `%`로 시작하는 부분이 값이 들어갈 자리입니다.

- `%.1f`는 소수 한 자리입니다.
- `%,d`는 세 자리마다 쉼표를 찍은 정수입니다.

```kotlin
fun main() {
    println("%.1f".format(105.46))
    println("%,d".format(1234567))
    println("%.2f달러".format(9.5))
}
```

```text
105.5
1,234,567
9.50달러
```

## 여러 줄 글

큰따옴표 세 개로 감싸면 줄바꿈까지 그대로 들어갑니다. 끝에 `.trimIndent()`를 붙이면 코드 때문에 생긴 앞 빈칸을 지웁니다.

```kotlin
fun main() {
    val price = 105
    val memo = """
        품목: 철광석
        가격: $price
    """.trimIndent()
    println(memo)
}
```

```text
품목: 철광석
가격: 105
```

## 확인 문제

### 고르기

- 물음: `val n = 15`일 때 `15톤`을 찍는 것은?
- 답: `println("${n}톤")`
- 보기: `println("$n톤")`
- 보기: `println("{n}톤")`
- 보기: `println(n + "톤")`
- 풀이: `$n톤`은 `n톤`이라는 이름을 찾습니다. 숫자가 왼쪽에 오는 `+`도 안 됩니다.

### 출력

```kotlin
fun main() {
    val s = "coal"
    val t = s.uppercase()
    println("$s $t")
}
```

- 답: `coal COAL`
- 보기: `COAL COAL`
- 보기: `coal coal`
- 보기: `오류`
- 풀이: `uppercase()`는 새 글을 돌려줍니다. `s`는 그대로입니다.
