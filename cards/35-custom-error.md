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

### 자세히

- **읽는 법:** `PriceError(Exception)`은 `Exception`을 물려받아 새 종류를 만듭니다. 몸통에 적을 것이 없어 `pass`를 씁니다. 이유를 담는 일은 부모가 해 줍니다.
- **이름:** 끝을 `Error`로 짓는 것이 관례입니다.
- **값을 함께 담기:** `__init__`에서 `super().__init__(글)`을 부르고 `self.price`처럼 더 담습니다. 받은 쪽이 `e.price`로 읽습니다.
- **묶어서 잡기:** 부모 종류로 잡으면 자식도 잡힙니다. 우리 프로그램의 오류를 `AppError` 하나에서 갈라지게 만들면 한 번에 받을 수 있습니다.
- **`except`의 순서:** 위에서부터 처음 맞는 하나만 실행합니다. 자식을 먼저, 부모를 나중에 적습니다.

```python
class AppError(Exception):
    pass

class PriceError(AppError):
    def __init__(self, price):
        super().__init__(f"가격 {price}")
        self.price = price

try:
    raise PriceError(-3)
except AppError as e:
    print(type(e).__name__, e, e.price)
```

```text
PriceError 가격 -3 -3
```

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

### 자세히

- **읽는 법:** `class PriceError extends Error {}`는 `Error`를 물려받은 새 종류를 만듭니다. 중괄호가 비어 있어도 메시지를 받는 일은 부모가 해 줍니다. `instanceof`는 그 종류로 만든 객체인지 묻습니다.
- **값을 함께 담기:** 생성자를 적어 `super(message)`를 부른 뒤 `this.price = price`처럼 더 담습니다. 받는 쪽이 글을 뜯어보지 않고 값을 꺼내 씁니다.
- **이름도 바꾸기:** `name`은 그대로 두면 `Error`입니다. 클래스 안에 `name = "PriceError";`라고 적어 두면 기록에 종류가 드러납니다.
- **나머지는 다시 던지기:** `instanceof`에 걸리지 않은 오류는 `else`에서 `throw e;`로 넘깁니다. 그러지 않으면 모르는 오류가 조용히 사라집니다.

```javascript
class PriceError extends Error {
  name = "PriceError";
  constructor(message, price) {
    super(message);
    this.price = price;
  }
}

try {
  throw new PriceError("음수", -3);
} catch (e) {
  console.log(e.name, e.message, e.price);
}
```

```text
PriceError 음수 -3
```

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

### 자세히

- **읽는 법:** `class PriceError(m: String)`은 말을 하나 받는 클래스이고, `: Exception(m)`은 `Exception`을 물려받으며 그 말을 넘긴다는 뜻입니다. 몸통이 없으면 중괄호를 뺍니다. 던질 때 만든 객체를 `catch`가 `e`로 받습니다.
- **자료를 함께 담기:** `class PriceError(val price: Int) : Exception("가격 $price")`처럼 속성을 두면, 잡은 쪽에서 `e.price`로 읽습니다. 글을 다시 나누지 않아도 됩니다.
- **무엇을 물려받나:** 보통 `Exception`입니다. 인자가 틀렸다는 뜻이면 `IllegalArgumentException`을 물려받아도 됩니다. 단, 이미 알맞은 예외가 있으면 새로 만들지 않습니다.
- **반드시 잡으라고 하지 않습니다:** Kotlin은 예외를 잡지 않아도 컴파일을 막지 않습니다. 어떤 예외를 던지는지는 함수 설명에 적어 둡니다.

```kotlin
class ShortError(val need: Int) :
    Exception("재고 부족")

fun take(stock: Int, n: Int): Int {
    val short = n - stock
    if (short > 0) throw ShortError(short)
    return stock - n
}

fun main() {
    try {
        take(30, 50)
    } catch (e: ShortError) {
        println("${e.message}: ${e.need}")
    }
}
```

```text
재고 부족: 20
```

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

### 자세히

- **읽는 법:** `PriceError`는 글 하나를 담은 구조체입니다. `Error() string` 메서드를 달면 `error` 자리에 넣을 수 있습니다. `errors.As(err, &pe)`는 `err`가 그 종류면 `pe`에 옮겨 담고 참을 돌려줍니다.
- **왜 `&pe`인가:** 함수가 바깥 변수에 값을 채워 넣으려면 그 변수의 주소가 필요합니다. `&`를 빼면 실행 중에 멈춥니다.
- **더 짧은 꼴:** Go 1.26부터는 `errors.AsType`이 있습니다. 대괄호 안에 찾을 종류를 적으면 찾은 오류와 `ok`를 바로 돌려줍니다. 미리 변수를 만들지 않아도 됩니다.
- **종류를 만들 때와 안 만들 때:** 받는 쪽이 품목이나 값을 꺼내 써야 하면 구조체로 만듭니다. 종류만 알면 되면 `var ErrNegative = errors.New("음수")` 하나로 충분하고 `errors.Is`로 견줍니다. 읽을 글만 필요하면 `fmt.Errorf`입니다.
- **돌려주는 타입은 `error`로:** 함수의 결과를 `*PriceError`로 적으면, 비어 있는 포인터가 `error`에 담길 때 `nil`이 아닌 것으로 보입니다. 늘 `error`라고 적습니다.

```go
import "errors"

type PriceError struct{ Price int }

func (e PriceError) Error() string {
	return "잘못된 가격"
}

func check(p int) error {
	return PriceError{p}
}

func main() {
	err := check(-3)
	pe, ok := errors.AsType[PriceError](err)
	fmt.Println(ok, pe.Price, pe)
}
```

```text
true -3 잘못된 가격
```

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

### 자세히

- **읽는 법:** `implements Exception`은 이 클래스가 예외의 한 종류라고 밝히는 말입니다. `msg`에 이유를 담고, `throw PriceError("음수")`로 만들어 던집니다.
- **보기 좋게 출력하기:** `toString`을 만들어 두면 잡지 못한 오류가 화면에 찍힐 때 이유가 보입니다. 없으면 `Instance of 'PriceError'`라고만 나옵니다.
- **값도 담습니다:** 글뿐 아니라 잘못된 가격이나 품목 이름을 필드로 담으면, 잡은 쪽이 그 값으로 다음 일을 정할 수 있습니다.
- **만들 필요가 없을 때:** 형식이 틀렸으면 `FormatException`, 인자가 틀렸으면 `ArgumentError`, 지금 부를 때가 아니면 `StateError`가 이미 있습니다.
- **종류를 나누기:** `sealed class`로 부모를 만들고 그 아래에 종류를 두면, 잡은 뒤 `switch`로 빠짐없이 나눌 수 있습니다.

```dart
class PriceError implements Exception {
  final int price;
  PriceError(this.price);

  @override
  String toString() => "가격 오류: $price";
}

void main() {
  try {
    throw PriceError(-3);
  } on PriceError catch (e) {
    print(e);
    print(e.price.abs());
  }
}
```

```text
가격 오류: -3
3
```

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
