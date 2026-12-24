# 문자열에 값 넣기

- 번호: 3
- 주제: 변수, 타입, 빈 값
- 하는 일: 품목 이름과 가격을 한 문장으로 만듭니다.

## 출력

```text
니켈: 15.5달러
```

## Python

```python
name = "니켈"
price = 15.5
print(f"{name}: {price}달러")
```

- 핵심: `print(f"{name}: {price}달러")`

## JavaScript

```javascript
const name = "니켈";
const price = 15.5;
console.log(`${name}: ${price}달러`);
```

- 핵심: `` console.log(`${name}: ${price}달러`); ``
- 가릴 곳: `${name}: ${price}`

## Kotlin

```kotlin
fun main() {
    val name = "니켈"
    val price = 15.5
    println("$name: ${price}달러")
}
```

- 핵심: `println("$name: ${price}달러")`
- 가릴 곳: `$name: ${price}`

## Go

```go
package main

import "fmt"

func main() {
	name := "니켈"
	price := 15.5
	fmt.Printf("%s: %.1f달러\n",
		name, price)
}
```

- 핵심: `fmt.Printf("%s: %.1f달러\n",`
- 가릴 곳: `%s: %.1f`
- 없음: 문자열 안에 변수를 바로 넣는 문법이 없습니다. `Printf`에 자리 표시를 적고 값을 따로 넘깁니다.

## Dart

```dart
void main() {
  final name = "니켈";
  final price = 15.5;
  print("$name: ${price}달러");
}
```

- 핵심: `print("$name: ${price}달러");`
- 가릴 곳: `$name: ${price}`

## 눈여겨볼 차이

- **감싸는 기호:** Python은 따옴표 앞에 `f`를 붙이고 `{}`를 씁니다. JavaScript는 따옴표 대신 백틱으로 감싸고 `${}`를 씁니다. Kotlin과 Dart는 보통 따옴표 안에 바로 `$`를 씁니다.
- **Kotlin의 중괄호:** `$price달러`라고 쓰면 `price달러`라는 이름을 찾다가 오류가 납니다. 한글이 바로 붙을 때는 `${price}`로 감쌉니다.
- **Go의 자리 표시:** `%s`는 문자열, `%.1f`는 소수 첫째 자리까지의 숫자가 들어갈 자리입니다. `Printf`는 줄을 바꾸지 않아서 `\n`을 직접 씁니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `{name}: {price}`
- 보기: `%s: %s`
- 보기: `#{name}: #{price}`

### 빈칸 JavaScript

- 보기: `$name: $price`
- 보기: `{name}: {price}`
- 보기: `%s: %s`

### 없는 언어

- 물음: 문자열 안에 변수를 바로 넣는 문법이 없는 언어는?

### 출력 JavaScript

```javascript
console.log("${1 + 1}");
```

- 답: `${1 + 1}`
- 보기: `2`
- 보기: `1 + 1`
- 보기: `오류`
- 풀이: 백틱이 아니라 보통 따옴표로 감싸면 글자 그대로 나옵니다.
