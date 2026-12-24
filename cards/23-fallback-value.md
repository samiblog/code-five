# 비었을 때 대신 쓸 값

- 번호: 23
- 주제: 변수, 타입, 빈 값
- 하는 일: 가격표에 없는 품목은 -1로 보여 줍니다.

## 출력

```text
105
-1
```

## Python

```python
prices = {"철광석": 105}
print(prices.get("철광석", -1))
print(prices.get("리튬", -1))
```

- 핵심: `print(prices.get("리튬", -1))`

## JavaScript

```javascript
const prices = new Map([["철광석", 105]]);
console.log(prices.get("철광석") ?? -1);
console.log(prices.get("리튬") ?? -1);
```

- 핵심: `console.log(prices.get("리튬") ?? -1);`
- 가릴 곳: `??`

## Kotlin

```kotlin
fun main() {
    val prices = mapOf("철광석" to 105)
    println(prices["철광석"] ?: -1)
    println(prices["리튬"] ?: -1)
}
```

- 핵심: `println(prices["리튬"] ?: -1)`
- 가릴 곳: `?:`

## Go

```go
package main

import "fmt"

func priceOf(name string) int {
	prices := map[string]int{"철광석": 105}
	price, ok := prices[name]
	if !ok {
		return -1
	}
	return price
}

func main() {
	fmt.Println(priceOf("철광석"))
	fmt.Println(priceOf("리튬"))
}
```

- 핵심: `if !ok {`
- 가릴 곳: `!ok`
- 없음: 비었을 때 대신 쓸 값을 정하는 기호가 없습니다. 있었는지 확인하고 `if`로 정합니다.

## Dart

```dart
void main() {
  final prices = {"철광석": 105};
  print(prices["철광석"] ?? -1);
  print(prices["리튬"] ?? -1);
}
```

- 핵심: `print(prices["리튬"] ?? -1);`
- 가릴 곳: `??`

## 눈여겨볼 차이

- **기호:** JavaScript와 Dart는 `??`, Kotlin은 `?:`입니다. Python은 사전의 `get`에 두 번째 값으로 넘깁니다.
- **JavaScript의 `||`와 다릅니다:** `||`는 `0`이나 빈 문자열도 비었다고 봅니다. 가격이 `0`일 수 있으면 `??`를 씁니다.
- **Python의 `or`도 같습니다:** `price or -1`은 가격이 `0`일 때도 `-1`이 됩니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `?:`
- 보기: `&&`
- 보기: `!!`

### 빈칸 Kotlin

- 보기: `??`
- 보기: `||`
- 보기: `!!`

### 없는 언어

- 물음: 비었을 때 대신 쓸 값을 정하는 기호나 메서드가 따로 없는 언어는?

### 출력 JavaScript

```javascript
console.log(0 || 5, 0 ?? 5);
```

- 답: `5 0`
- 보기: `0 0`
- 보기: `5 5`
- 보기: `0 5`
- 풀이: `||`는 `0`을 거짓으로 보고 `5`를 고르지만, `??`는 `null`과 `undefined`일 때만 바꿉니다.
