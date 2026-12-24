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
