# 없을 수도 있는 값

- 번호: 6
- 주제: 변수, 타입, 빈 값
- 하는 일: 가격표에 있는 품목은 가격을, 없는 품목은 ‘자료 없음’을 보여 줍니다.

## 출력

```text
105.5달러
자료 없음
```

## Python

```python
def label(price: float | None) -> str:
    if price is None:
        return "자료 없음"
    return f"{price:.1f}달러"

prices = {"철광석": 105.5}
for name in ["철광석", "리튬"]:
    print(label(prices.get(name)))
```

- 핵심: `if price is None:`

## JavaScript

```javascript
const label = (price) =>
  price == null
    ? "자료 없음"
    : `${price.toFixed(1)}달러`;

const prices = new Map([["철광석", 105.5]]);
for (const name of ["철광석", "리튬"]) {
  console.log(label(prices.get(name)));
}
```

- 핵심: `price == null`
- 가릴 곳: `== null`

## Kotlin

```kotlin
fun label(price: Double?): String =
    price?.let { "%.1f달러".format(it) }
        ?: "자료 없음"

fun main() {
    val prices = mapOf("철광석" to 105.5)
    for (name in listOf("철광석", "리튬")) {
        println(label(prices[name]))
    }
}
```

- 핵심: `price?.let { "%.1f달러".format(it) }`
- 가릴 곳: `?.let`

## Go

```go
package main

import "fmt"

func main() {
	prices := map[string]float64{
		"철광석": 105.5,
	}
	names := []string{"철광석", "리튬"}
	for _, name := range names {
		price, ok := prices[name]
		if !ok {
			fmt.Println("자료 없음")
			continue
		}
		fmt.Printf("%.1f달러\n", price)
	}
}
```

- 핵심: `price, ok := prices[name]`
- 가릴 곳: `, ok`
- 없음: `float64`에는 빈 값을 담을 수 없습니다. 있었는지를 두 번째 값 `ok`로 따로 받습니다.

## Dart

```dart
String label(double? price) =>
    price == null
        ? "자료 없음"
        : "${price.toStringAsFixed(1)}달러";

void main() {
  final prices = {"철광석": 105.5};
  for (final name in ["철광석", "리튬"]) {
    print(label(prices[name]));
  }
}
```

- 핵심: `price == null`
- 가릴 곳: `== null`

## 눈여겨볼 차이

- **타입의 물음표:** Kotlin의 `Double?`와 Dart의 `double?`는 빈 값이 올 수 있다는 표시입니다. 확인하지 않고 쓰면 실행 전에 오류로 잡힙니다.
- **Go의 `ok`:** 없는 품목을 읽어도 오류 없이 `0`이 나옵니다. 정말 있었는지는 두 번째 값 `ok`로 확인합니다.
- **JavaScript의 `== null`:** `null`과 `undefined`를 한 번에 거릅니다. `Map`에 없는 키를 읽으면 `undefined`가 나옵니다.
- **Kotlin의 `?.`와 `?:`:** `?.let`은 값이 있을 때만 이어 가고, `?:`는 비어 있을 때 대신 쓸 값을 정합니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `.let`
- 보기: `!!.let`
- 보기: `??.let`

### 빈칸 Go

- 보기: `?`
- 보기: `, err`
- 보기: `, null`

### 출력 JavaScript

```javascript
console.log(undefined == null, 0 == null);
```

- 답: `true false`
- 보기: `true true`
- 보기: `false false`
- 보기: `false true`
- 풀이: `== null`은 `null`과 `undefined`만 거릅니다. `0`은 빈 값이 아닙니다.
