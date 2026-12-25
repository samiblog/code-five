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

### 자세히

- **읽는 법:** `raise`는 오류를 일으키고 함수를 그 자리에서 끝냅니다. `ValueError("0 이하")`는 오류의 종류와 이유입니다. `as e`로 받으면 `print(e)`로 이유를 봅니다.
- **이미 있는 종류:** 값이 이상하면 `ValueError`, 타입이 틀리면 `TypeError`, 없는 키면 `KeyError`를 씁니다. 대개 새로 만들지 않아도 됩니다.
- **여러 종류:** `except (ValueError, KeyError) as e:`처럼 괄호로 묶습니다. 종류마다 `except`를 따로 적어도 됩니다.
- **`else`와 `finally`:** `else`는 오류가 없었을 때만, `finally`는 늘 실행됩니다.
- **조심할 것:** 종류 없이 `except:`만 쓰면 Ctrl+C까지 삼킵니다. 넓게 잡아야 하면 `except Exception`을 쓰고, 이유를 꼭 남깁니다.

```python
def read(prices, name):
    try:
        value = float(prices[name])
    except (KeyError, ValueError) as e:
        print(type(e).__name__)
    else:
        print("가격", value)

data = {"니켈": "15.5", "리튬": "미정"}
for name in ["니켈", "리튬", "구리"]:
    read(data, name)
```

```text
가격 15.5
ValueError
KeyError
```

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

### 자세히

- **읽는 법:** `new Error("0 이하")`가 오류 객체를 만들고 `throw`가 던집니다. 던지는 순간 함수가 끝나고, 부른 쪽 `try`의 짝인 `catch (e)`로 건너뜁니다. `e.message`에 적은 글이 들어 있습니다.
- **오류에 든 것:** `e.name`은 `Error`나 `TypeError` 같은 종류 이름, `e.stack`은 어디를 거쳐 났는지 적은 글입니다.
- **잡을 것만 잡기:** `catch`에서 다룰 수 없는 오류는 `throw e;`로 다시 던집니다. 빈 `catch {}`로 삼키면 오타 때문에 난 오류까지 숨습니다.
- **글을 던지지 않습니다:** `throw "실패"`도 되지만 `message`와 `stack`이 없어 찾기 어렵습니다. 늘 `new Error(...)`를 던집니다.

```javascript
try {
  const item = undefined;
  console.log(item.price);
} catch (e) {
  console.log(e.name);
  console.log(e instanceof Error);
}
```

```text
TypeError
true
```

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

### 자세히

- **읽는 법:** `require(조건) { "말" }`은 조건이 거짓이면 그 말을 담은 예외를 던집니다. 던진 순간 함수는 멈추고, 부른 쪽의 `try`로 올라가 맞는 `catch`를 찾습니다. `e.message`가 담아 둔 말입니다.
- **직접 던지기:** `throw IllegalStateException("이유")`처럼 적습니다. `error("이유")`는 이 예외를 던지는 짧은 함수입니다. 받은 인자가 틀렸으면 `require`, 지금 상태가 틀렸으면 `check`를 씁니다.
- **`try`도 값입니다:** `val n = try { s.toInt() } catch (e: NumberFormatException) { 0 }`처럼 결과를 바로 담을 수 있습니다. 갈래마다 마지막 식이 값이 됩니다.
- **`catch`를 여러 개 적을 때:** 위에서부터 맞는 것 하나만 실행합니다. 좁은 종류를 위에, `Exception` 같은 넓은 종류를 아래에 둡니다. 아무도 잡지 않으면 프로그램이 멈춥니다.

```kotlin
fun parse(s: String): Int =
    try {
        s.toInt()
    } catch (e: NumberFormatException) {
        println("못 읽음: $s")
        0
    }

fun main() {
    println(parse("105"))
    println(parse("미정"))
}
```

```text
105
못 읽음: 미정
0
```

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

### 자세히

- **읽는 법:** `(int, error)`는 값과 오류를 함께 돌려준다는 뜻입니다. 잘못되면 `0`과 새 오류를, 잘되면 값과 `nil`을 돌려줍니다. `nil`은 ‘오류 없음’입니다.
- **오류는 보통 값입니다:** `error`는 `Error()` 메서드로 글을 돌려주는 인터페이스입니다. 변수에 담고, 목록에 모으고, 다른 함수에 넘길 수 있습니다. 특별한 흐름이 따로 없습니다.
- **정해진 모양:** 부른 다음 줄에서 `if err != nil`로 확인하고, 잘못된 길을 먼저 `return`이나 `continue`로 내보냅니다. 잘된 길은 들여쓰기 없이 아래로 이어집니다.
- **왜 이렇게 쓸까:** 어느 줄이 실패할 수 있는지 코드에 다 드러납니다. 줄 수는 늘지만, 오류가 어디로 튀는지 찾아다니지 않아도 됩니다.
- **`panic`은 다릅니다:** 프로그램을 멈추는 `panic`이 따로 있습니다. 목록의 없는 자리를 읽는 것 같은 프로그래머의 실수에 씁니다. 파일이 없거나 입력이 틀린 일에는 쓰지 않습니다.

```go
import "errors"

var ErrEmpty = errors.New("빈 목록")

func first(p []int) (int, error) {
	if len(p) == 0 {
		return 0, ErrEmpty
	}
	return p[0], nil
}

func main() {
	_, err := first(nil)
	fmt.Println(err, err == ErrEmpty)
}
```

```text
빈 목록 true
```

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

### 자세히

- **읽는 법:** `throw`는 오류 객체를 던지고, 다음 줄로 가지 않고 잡아 줄 곳을 찾아 나갑니다. `FormatException("0 이하")`가 던질 객체입니다. `on FormatException catch (e)`는 그 종류만 잡아 `e`에 담습니다.
- **`on`과 `catch`:** `e`를 쓰지 않으면 `on FormatException { }`만 적습니다. `on` 없이 `catch (e)`만 적으면 모두 잡습니다. 좁은 종류를 위에, 넓은 것을 아래에 둡니다.
- **`Exception`과 `Error`:** 미리 대비할 일은 `Exception` 쪽, 코드를 고쳐야 하는 실수는 `Error` 쪽입니다. 목록 번호가 넘치는 `RangeError`는 잡기보다 고칩니다.
- **다시 던지기:** 잡은 뒤 기록만 남기고 넘기려면 `rethrow;`를 씁니다. 처음 어디서 났는지가 그대로 남습니다.
- **표시가 없습니다:** 어떤 함수가 무엇을 던지는지 문법에 적지 않습니다. 설명 글을 보거나 직접 알아야 합니다.

```dart
int read(String s) {
  try {
    return int.parse(s);
  } on FormatException {
    print("기록: $s");
    rethrow;
  }
}

void main() {
  try {
    read("미정");
  } catch (e) {
    print(e is FormatException);
  }
}
```

```text
기록: 미정
true
```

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
