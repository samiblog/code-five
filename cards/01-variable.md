# 변수 만들고 바꾸기

- 번호: 1
- 주제: 변수, 타입, 빈 값
- 하는 일: 가격을 100으로 두었다가 5를 더합니다.

## 출력

```text
100
105
```

## Python

```python
price = 100
print(price)
price = price + 5
print(price)
```

- 핵심: `price = 100`

## JavaScript

```javascript
let price = 100;
console.log(price);
price = price + 5;
console.log(price);
```

- 핵심: `let price = 100;`
- 가릴 곳: `let`

## Kotlin

```kotlin
fun main() {
    var price = 100
    println(price)
    price = price + 5
    println(price)
}
```

- 핵심: `var price = 100`
- 가릴 곳: `var`

## Go

```go
package main

import "fmt"

func main() {
	price := 100
	fmt.Println(price)
	price = price + 5
	fmt.Println(price)
}
```

- 핵심: `price := 100`
- 가릴 곳: `:=`

## Dart

```dart
void main() {
  var price = 100;
  print(price);
  price = price + 5;
  print(price);
}
```

- 핵심: `var price = 100;`
- 가릴 곳: `var`

## 눈여겨볼 차이

- **선언하는 말:** Python은 이름에 값을 넣으면 변수가 생깁니다. 나머지는 처음 만들 때 `let`, `var`, `:=`로 표시합니다.
- **Go의 `:=`:** 새로 만들 때는 `:=`, 이미 있는 변수를 바꿀 때는 `=`입니다. `:=`는 함수 안에서만 씁니다.
- **타입:** Kotlin, Go, Dart는 처음 넣은 값으로 타입이 정해집니다. 숫자 변수에 문자열을 넣으면 실행 전에 오류가 납니다. Python과 JavaScript는 그대로 들어갑니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `const`
- 보기: `:=`
- 보기: `val`

### 빈칸 Go

- 보기: `=`
- 보기: `var`
- 보기: `==`

### 출력 Python

```python
a = 1
a = "둘"
print(a)
```

- 답: `둘`
- 보기: `1`
- 보기: `오류`
- 보기: `None`
- 풀이: Python의 이름에는 어떤 타입의 값이든 다시 넣을 수 있습니다.

### 출력 Go

```go
func main() {
	a, b := 1, 2
	fmt.Println(a)
}
```

- 답: `오류`
- 보기: `1`
- 보기: `2`
- 보기: `0`
- 풀이: Go는 만들고 쓰지 않은 변수가 있으면 실행하지 않습니다.
