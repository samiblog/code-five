# 오류에 이유 덧붙이기

- 번호: 81
- 주제: 실패 다루기
- 하는 일: 숫자를 못 읽은 오류를 받아, 무엇을 하다 그랬는지 덧붙여 다시 던집니다.

## 출력

```text
읽기 실패
원인: 숫자 아님
```

## Python

```python
def read(text):
    try:
        return int(text)
    except ValueError as e:
        raise OSError("읽기 실패") from e

try:
    read("열다섯")
except OSError as e:
    print(e)
    if isinstance(e.__cause__, ValueError):
        print("원인: 숫자 아님")
```

- 핵심: `raise OSError("읽기 실패") from e`

### 자세히

- **읽는 법:** 안쪽 `except`가 `ValueError`를 `e`로 받고, `raise OSError("읽기 실패") from e`가 새 오류를 던지며 원인을 이어 붙입니다. 밖에서는 `e.__cause__`로 원인을 꺼냅니다.
- **그대로 다시 던지기:** 기록만 남기고 넘기려면 `raise` 한 단어만 적습니다. 처음 난 자리까지 그대로 남습니다. `raise e`는 지나온 자리를 하나 더 적습니다.
- **설명만 덧붙이기:** 종류를 바꾸지 않고 말만 더하려면 `e.add_note("글")` 뒤에 `raise`를 씁니다. Python 3.11부터 됩니다.
- **원인을 감추기:** `raise 새 오류 from None`은 앞의 오류를 출력하지 않습니다. 쓰는 사람에게 도움이 되지 않을 때만 씁니다.
- **언제 바꾸나:** 부르는 쪽이 이해하는 종류로 바꿀 때 씁니다. 할 수 있는 일이 없으면 잡지 말고 지나가게 둡니다.

```python
def read(row, text):
    try:
        return int(text)
    except ValueError as e:
        e.add_note(f"{row}째 줄")
        raise

try:
    read(3, "열다섯")
except ValueError as e:
    print(e.__notes__)
```

```text
['3째 줄']
```

## JavaScript

```javascript
function read(text) {
  try {
    return JSON.parse(text);
  } catch (e) {
    const why = "읽기 실패";
    throw new Error(why, { cause: e });
  }
}

try {
  read("열다섯");
} catch (e) {
  console.log(e.message);
  if (e.cause instanceof SyntaxError) {
    console.log("원인: 숫자 아님");
  }
}
```

- 핵심: `throw new Error(why, { cause: e });`
- 가릴 곳: `{ cause: e }`

### 자세히

- **읽는 법:** `JSON.parse`가 던진 오류를 `e`로 받고, `new Error(why, { cause: e })`로 새 오류에 담아 던집니다. 바깥에서는 `message`로 하던 일을, `cause`로 처음 원인을 봅니다.
- **그대로 출력하면:** `console.error(e)`는 새 오류와 함께 `[cause]` 아래에 원래 오류까지 보여 줍니다. 원인을 따로 적지 않아도 기록에 남습니다.
- **글로 이어 붙이지 않기:** `"읽기 실패: " + e.message`처럼 글만 합치면 종류와 `stack`이 사라집니다. `cause`에 오류를 통째로 넣습니다.
- **내 클래스에도:** `class PriceError extends Error {}`는 생성자를 따로 적지 않았으면 `new PriceError("음수", { cause: e })`도 그대로 받습니다.
- **어디서 감싸나:** 더할 말이 있는 자리에서만 감쌉니다. 층마다 감싸면 같은 말이 겹쳐 읽기 어렵습니다.

```javascript
class LoadError extends Error {}

try {
  try {
    JSON.parse("{");
  } catch (e) {
    const why = "가격표 읽기 실패";
    throw new LoadError(why, { cause: e });
  }
} catch (e) {
  console.log(e instanceof LoadError);
  console.log(e.message);
  console.log(e.cause.name);
}
```

```text
true
가격표 읽기 실패
SyntaxError
```

## Kotlin

```kotlin
fun read(text: String): Int {
    try {
        return text.toInt()
    } catch (e: NumberFormatException) {
        throw Exception("읽기 실패", e)
    }
}

fun main() {
    try {
        read("열다섯")
    } catch (e: Exception) {
        println(e.message)
        val why = e.cause
        if (why is NumberFormatException) {
            println("원인: 숫자 아님")
        }
    }
}
```

- 핵심: `throw Exception("읽기 실패", e)`
- 가릴 곳: `, e`

### 자세히

- **읽는 법:** `throw Exception("읽기 실패", e)`의 둘째 인자가 원인입니다. 위에서는 `e.message`로 덧붙인 말을, `e.cause`로 원래 오류를 읽습니다. 원인은 없을 수도 있어서 타입에 `?`가 있습니다.
- **`why`에 담은 까닭:** `e.cause`는 읽을 때마다 같은 값이라는 보장이 없어서, 확인해도 타입이 좁혀지지 않습니다. `val`에 담아 두면 `is`로 확인한 뒤 그 타입으로 쓸 수 있습니다.
- **원인을 빼먹으면:** `Exception("읽기 실패")`만 던지면 처음 오류가 어디서 났는지 사라집니다. 다시 던질 때는 늘 `e`를 함께 넘깁니다.
- **모두 감싸지는 않습니다:** 덧붙일 말이 있을 때만 잡아서 감쌉니다. 그대로 다시 던질 것이면 `throw e`라고 적거나 아예 잡지 않습니다.
- **전체를 보려면:** `e.printStackTrace()`가 원인까지 이어서 보여 줍니다.

```kotlin
fun price(line: String): Int {
    val text = line.substringAfter(",")
    try {
        return text.toInt()
    } catch (e: NumberFormatException) {
        throw Exception("줄: $line", e)
    }
}

fun main() {
    try {
        price("니켈,미정")
    } catch (e: Exception) {
        println(e.message)
        println(e.cause?.message)
    }
}
```

```text
줄: 니켈,미정
For input string: "미정"
```

## Go

```go
package main

import (
	"errors"
	"fmt"
	"strconv"
)

func read(text string) error {
	_, err := strconv.Atoi(text)
	if err != nil {
		return fmt.Errorf("실패 %w", err)
	}
	return nil
}

func main() {
	err := read("열다섯")
	fmt.Println("읽기 실패")
	if errors.Is(err, strconv.ErrSyntax) {
		fmt.Println("원인: 숫자 아님")
	}
}
```

- 핵심: `return fmt.Errorf("실패 %w", err)`
- 가릴 곳: `%w`

### 자세히

- **읽는 법:** `fmt.Errorf("실패 %w", err)`는 새 오류를 만들면서 원래 `err`를 안에 품습니다. `errors.Is(err, strconv.ErrSyntax)`는 겉에서부터 한 겹씩 벗기며 그 오류가 있는지 찾습니다.
- **`==`로는 못 찾습니다:** 감싸고 나면 겉의 오류는 다른 값입니다. 그래서 `err == strconv.ErrSyntax`는 거짓입니다. 오류를 견줄 때는 늘 `errors.Is`를 씁니다.
- **덧붙이는 말:** 하던 일과 대상을 적습니다. `가격 읽기 "열다섯": %w`처럼 쓰면 겹겹이 이어져 어디서 왔는지 한 줄로 읽힙니다. ‘실패’라는 말은 층마다 되풀이되기 쉬워 빼는 편입니다.
- **감추고 싶으면 `%v`:** `%w`로 감싸면 부르는 쪽이 안의 오류에 기댈 수 있습니다. 속사정이라 나중에 바꿀 것이면 `%v`로 글만 남깁니다.
- **출력은 한 번만:** 중간마다 출력하고 또 돌려주면 같은 오류가 여러 번 찍힙니다. 중간에서는 감싸서 돌려주고, 맨 위에서 한 번 출력합니다.

```go
import (
	"errors"
	"strconv"
)

func main() {
	_, err := strconv.Atoi("열다섯")
	err = fmt.Errorf("니켈 가격: %w", err)
	err = fmt.Errorf("표 읽기: %w", err)

	cause := strconv.ErrSyntax
	fmt.Println(err == cause)
	fmt.Println(errors.Is(err, cause))
	var ne *strconv.NumError
	fmt.Println(errors.As(err, &ne), ne.Num)
}
```

```text
false
true
true 열다섯
```

## Dart

```dart
class ReadError implements Exception {
  final String message;
  final Object cause;
  ReadError(this.message, this.cause);
}

int read(String text) {
  try {
    return int.parse(text);
  } on FormatException catch (e) {
    throw ReadError("읽기 실패", e);
  }
}

void main() {
  try {
    read("열다섯");
  } on ReadError catch (e) {
    print(e.message);
    if (e.cause is FormatException) {
      print("원인: 숫자 아님");
    }
  }
}
```

- 핵심: `final Object cause;`
- 가릴 곳: `cause`
- 없음: `Exception`에 원인을 담는 자리가 없습니다. 원인을 담는 오류 클래스를 직접 만듭니다.

### 자세히

- **읽는 법:** `read`는 `FormatException`을 잡아 `ReadError`로 바꿔 던집니다. 둘째 인자 `e`가 처음 오류이고, `cause`에 담아 둡니다. 부른 쪽은 `e.cause`로 진짜 원인을 봅니다.
- **타입이 `Object`인 까닭:** Dart는 `Exception`이 아닌 것도 던질 수 있습니다. 그래서 무엇이든 담게 `Object`로 둡니다.
- **어디서 났는지도 함께:** `catch (e, s)`처럼 둘째 이름을 적으면 오류가 난 자리의 기록인 `StackTrace`를 받습니다. 새 오류를 던지면 기록도 새로 시작합니다.
- **기록을 이어 가기:** `Error.throwWithStackTrace(새오류, s)`로 던지면 처음 난 자리의 기록이 그대로 붙습니다.
- **바꿀 까닭이 없으면:** 덧붙일 말이 없을 때는 새로 만들지 말고 `rethrow`로 그대로 넘깁니다.

```dart
class ReadError implements Exception {
  final Object cause;
  ReadError(this.cause);
  @override
  String toString() => "실패 <- $cause";
}

void main() {
  try {
    try {
      throw StateError("파일 없음");
    } on StateError catch (e) {
      throw ReadError(e);
    }
  } catch (e) {
    print(e);
  }
}
```

```text
실패 <- Bad state: 파일 없음
```

## 눈여겨볼 차이

- **Python의 `from`:** 적지 않아도 앞의 오류가 함께 출력되지만, `from e`를 적으면 ‘이것 때문에’라는 뜻이 분명해지고 `__cause__`에 담깁니다.
- **Go의 `%w`:** `%v`로 적으면 글만 남아서 `errors.Is`로 원인을 찾을 수 없습니다.
- **왜 덧붙이나:** `invalid literal` 같은 말만으로는 어디서 난 오류인지 알기 어렵습니다. 원인을 버리지 않고 하던 일을 함께 적습니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `{ why: e }`
- 보기: `{ error: e }`
- 보기: `{ message: e }`

### 빈칸 Go

- 보기: `%v`
- 보기: `%s`
- 보기: `%q`

### 없는 언어

- 물음: 원인을 담는 자리가 기본 오류에 없어 직접 만드는 언어는?

### 출력 Go

```go
package main

import "errors"
import "fmt"

func main() {
	base := fmt.Errorf("끊김")
	err := fmt.Errorf("실패: %v", base)
	fmt.Println(errors.Is(err, base))
}
```

- 답: `false`
- 보기: `true`
- 보기: `오류`
- 보기: `<nil>`
- 풀이: `%v`는 글만 옮겨 적습니다. 원인을 찾아가게 하려면 `%w`를 써야 합니다.
