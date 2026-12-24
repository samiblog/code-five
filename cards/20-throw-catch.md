# 오류 던지고 잡기

- 번호: 20
- 주제: 실패 다루기
- 하는 일: 0 이하인 가격은 오류로 알리고, 부른 쪽에서 받아 이유를 출력합니다.

## 출력

```text
105
건너뜀: 0 이하
```

## Python

```python
def checked(price):
    if price <= 0:
        raise ValueError("0 이하")
    return price

for price in [105, -3]:
    try:
        print(checked(price))
    except ValueError as e:
        print("건너뜀:", e)
```

- 핵심: `raise ValueError("0 이하")`

## JavaScript

```javascript
function checked(price) {
  if (price <= 0) {
    throw new Error("0 이하");
  }
  return price;
}

for (const price of [105, -3]) {
  try {
    console.log(checked(price));
  } catch (e) {
    console.log("건너뜀:", e.message);
  }
}
```

- 핵심: `throw new Error("0 이하");`
- 가릴 곳: `throw new Error`

## Kotlin

```kotlin
fun checked(price: Int): Int {
    require(price > 0) { "0 이하" }
    return price
}

fun show(price: Int) {
    try {
        println(checked(price))
    } catch (e: IllegalArgumentException) {
        println("건너뜀: ${e.message}")
    }
}

fun main() {
    show(105)
    show(-3)
}
```

- 핵심: `require(price > 0) { "0 이하" }`
- 가릴 곳: `require(price > 0)`

## Go

```go
package main

import (
	"errors"
	"fmt"
)

func checked(price int) (int, error) {
	if price <= 0 {
		return 0, errors.New("0 이하")
	}
	return price, nil
}

func main() {
	for _, price := range []int{105, -3} {
		p, err := checked(price)
		if err != nil {
			fmt.Println("건너뜀:", err)
			continue
		}
		fmt.Println(p)
	}
}
```

- 핵심: `return 0, errors.New("0 이하")`
- 가릴 곳: `errors.New`
- 없음: `try`와 `catch`가 없습니다. 오류를 두 번째 값으로 돌려주고 `if`로 확인합니다.

## Dart

```dart
int checked(int price) {
  if (price <= 0) {
    throw FormatException("0 이하");
  }
  return price;
}

void main() {
  for (final price in [105, -3]) {
    try {
      print(checked(price));
    } on FormatException catch (e) {
      print("건너뜀: ${e.message}");
    }
  }
}
```

- 핵심: `throw FormatException("0 이하");`
- 가릴 곳: `throw FormatException`

## 눈여겨볼 차이

- **Go는 던지지 않습니다:** 오류를 두 번째 값으로 돌려주고, 부른 쪽이 `if err != nil`로 바로 확인합니다.
- **던지는 말:** Python은 `raise`, 나머지 셋은 `throw`입니다. Kotlin의 `require`는 조건이 거짓이면 `IllegalArgumentException`을 던지는 짧은 표현입니다.
- **잡을 종류 고르기:** Python은 `except ValueError`, Kotlin은 `catch (e: 종류)`, Dart는 `on 종류 catch (e)`로 고릅니다. JavaScript의 `catch`는 종류를 고르지 못하고 모두 잡습니다.

## 퀴즈

### 빈칸 Go

- 보기: `throw`
- 보기: `raise`
- 보기: `Error`

### 빈칸 JavaScript

- 보기: `raise Error`
- 보기: `throw Exception`
- 보기: `throws new Error`

### 없는 언어

- 물음: 오류를 던지지 않고 값으로 돌려주는 언어는?

### 출력 JavaScript

```javascript
try {
  throw 5;
} catch (e) {
  console.log(e + 1);
}
```

- 답: `6`
- 보기: `오류`
- 보기: `NaN`
- 보기: `undefined`
- 풀이: JavaScript는 아무 값이나 던질 수 있습니다. 던진 값이 그대로 `e`에 들어옵니다.
