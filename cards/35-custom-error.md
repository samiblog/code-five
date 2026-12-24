# 나만의 오류 만들기

- 번호: 35
- 주제: 실패 다루기
- 하는 일: 가격 오류라는 종류를 만들어 던지고, 그 종류만 골라 잡습니다.

## 출력

```text
가격 오류: 음수
```

## Python

```python
class PriceError(Exception):
    pass

try:
    raise PriceError("음수")
except PriceError as e:
    print("가격 오류:", e)
```

- 핵심: `class PriceError(Exception):`

## JavaScript

```javascript
class PriceError extends Error {}

try {
  throw new PriceError("음수");
} catch (e) {
  if (e instanceof PriceError) {
    console.log("가격 오류:", e.message);
  }
}
```

- 핵심: `class PriceError extends Error {}`
- 가릴 곳: `extends Error`

## Kotlin

```kotlin
class PriceError(m: String) : Exception(m)

fun main() {
    try {
        throw PriceError("음수")
    } catch (e: PriceError) {
        println("가격 오류: ${e.message}")
    }
}
```

- 핵심: `class PriceError(m: String) : Exception(m)`
- 가릴 곳: `Exception(m)`

## Go

```go
package main

import (
	"errors"
	"fmt"
)

type PriceError struct{ Msg string }

func (e PriceError) Error() string {
	return e.Msg
}

func main() {
	var err error = PriceError{"음수"}
	var pe PriceError
	if errors.As(err, &pe) {
		fmt.Println("가격 오류:", pe)
	}
}
```

- 핵심: `func (e PriceError) Error() string {`
- 가릴 곳: `Error() string`
- 없음: 물려받을 예외 클래스가 없습니다. `Error()` 메서드가 있는 타입이면 오류로 쓸 수 있습니다.

## Dart

```dart
class PriceError implements Exception {
  final String msg;
  PriceError(this.msg);
}

void main() {
  try {
    throw PriceError("음수");
  } on PriceError catch (e) {
    print("가격 오류: ${e.msg}");
  }
}
```

- 핵심: `class PriceError implements Exception {`
- 가릴 곳: `implements Exception`

## 눈여겨볼 차이

- **골라 잡기:** JavaScript의 `catch`는 모두 잡으므로 안에서 `instanceof`로 확인합니다. Go는 `errors.As`로 종류를 확인합니다.
- **Dart의 `implements`:** `Exception`은 물려받는 클래스가 아니라 약속이라서 `extends`를 쓰지 않습니다. 메시지도 직접 담습니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `extends Exception`
- 보기: `extends Throwable`
- 보기: `: Error`

### 빈칸 Kotlin

- 보기: `Exception`
- 보기: `extends Exception(m)`
- 보기: `implements Exception`

### 없는 언어

- 물음: 물려받을 예외 클래스가 없어 `Error()` 메서드로 오류를 만드는 언어는?

### 출력 JavaScript

```javascript
class PriceError extends Error {}
const e = new PriceError("음수");
console.log(e instanceof Error);
```

- 답: `true`
- 보기: `false`
- 보기: `undefined`
- 보기: `오류`
- 풀이: 물려받은 클래스로 만든 값은 `Error`이기도 합니다.
