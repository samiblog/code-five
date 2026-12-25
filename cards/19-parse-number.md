# 글자를 숫자로 바꾸기

- 번호: 19
- 주제: 실패 다루기
- 하는 일: 숫자로 바꿀 수 있으면 그 값을, 아니면 ‘숫자 아님’을 출력합니다.

## 출력

```text
105.5
숫자 아님
```

## Python

```python
def show(s):
    try:
        print(float(s))
    except ValueError:
        print("숫자 아님")

show("105.5")
show("미정")
```

- 핵심: `print(float(s))`

### 자세히

- **읽는 법:** `float(s)`가 글을 소수로 바꿉니다. 바꿀 수 없으면 `ValueError`가 나고, `except ValueError:` 아래가 실행됩니다.
- **정수와 소수:** `int("105.5")`는 오류입니다. 소수점이 있는 글은 `float`로 읽습니다. 앞뒤 공백은 둘 다 알아서 무시합니다.
- **쉼표:** `float("1,234")`는 오류입니다. `s.replace(",", "")`로 쉼표를 먼저 없앱니다.
- **뜻밖에 되는 글:** `float("nan")`과 `float("inf")`는 오류 없이 특별한 값이 됩니다. 자료에 `nan`이라는 글이 있으면 `math.isnan`으로 따로 거릅니다.
- **`try`는 좁게:** 바꾸는 줄만 넣습니다. 다른 곳에서 난 `ValueError`까지 숫자 문제로 오해하지 않게 됩니다.

```python
def to_float(s):
    try:
        return float(s.replace(",", ""))
    except ValueError:
        return None

for s in ["1,234.5", " 98 ", "", "nan"]:
    print(to_float(s))
```

```text
1234.5
98.0
None
nan
```

## JavaScript

```javascript
function show(s) {
  const n = Number(s);
  if (Number.isNaN(n)) {
    console.log("숫자 아님");
  } else {
    console.log(n);
  }
}

show("105.5");
show("미정");
```

- 핵심: `if (Number.isNaN(n)) {`
- 가릴 곳: `Number.isNaN(n)`

### 자세히

- **읽는 법:** `Number(s)`는 글 전체를 숫자로 바꾸고, 못 바꾸면 `NaN`을 돌려줍니다. `Number.isNaN(n)`이 참이면 바꾸지 못한 것입니다.
- **앞부분만 읽기:** `parseFloat("15.5달러")`는 읽을 수 있는 데까지 읽어 `15.5`를 줍니다. 정수만 원하면 `parseInt("15톤", 10)`입니다. 뒤의 `10`은 십진수라는 뜻입니다.
- **쉼표가 있으면:** `Number("1,300")`은 `NaN`이고, `parseFloat("1,300")`은 쉼표 앞에서 멈춰 `1`입니다. 먼저 `replaceAll(",", "")`로 쉼표를 지웁니다.
- **`NaN`은 번집니다:** `NaN`에 무엇을 더해도 `NaN`입니다. 읽은 자리에서 바로 확인해야 나중에 합계가 통째로 망가지지 않습니다.

```javascript
console.log(parseFloat("15.5달러"));
console.log(Number("1,300"));
console.log(parseFloat("1,300"));
const s = "1,300".replaceAll(",", "");
console.log(Number(s) + 1);
```

```text
15.5
NaN
1
1301
```

## Kotlin

```kotlin
fun show(s: String) {
    val n = s.toDoubleOrNull()
    println(n ?: "숫자 아님")
}

fun main() {
    show("105.5")
    show("미정")
}
```

- 핵심: `val n = s.toDoubleOrNull()`
- 가릴 곳: `toDoubleOrNull()`

### 자세히

- **읽는 법:** `s.toDoubleOrNull()`은 글을 소수로 바꿉니다. 못 바꾸면 `null`을 주므로 `n`의 타입은 `Double?`입니다. `n ?: "숫자 아님"`은 `null`일 때만 오른쪽을 씁니다.
- **타입마다 짝이 있습니다:** `toIntOrNull()`, `toLongOrNull()`도 있습니다. `"105.5".toIntOrNull()`은 정수 모양이 아니라서 `null`입니다. 쉼표가 있는 `"1,050"`도 `null`이니 `replace(",", "")`로 먼저 뺍니다.
- **못 바꾸면 돌아가기:** `val n = s.toIntOrNull() ?: return`이라고 적으면 실패했을 때 함수를 끝냅니다. 그 아래에서 `n`은 `null`이 아닌 `Int`입니다. Kotlin에서 아주 흔한 모양입니다.
- **언제 무엇을 쓰나:** 사람이 적은 글처럼 틀릴 수 있으면 `OrNull`을, 틀리면 안 되는 자리에는 예외를 내는 `toInt()`를 씁니다.

```kotlin
fun show(s: String) {
    val n = s.replace(",", "").toIntOrNull()
        ?: return println("건너뜀: $s")
    println(n + 1)
}

fun main() {
    show("1,050")
    show("105.5")
}
```

```text
1051
건너뜀: 105.5
```

## Go

```go
package main

import (
	"fmt"
	"strconv"
)

func show(s string) {
	n, err := strconv.ParseFloat(s, 64)
	if err != nil {
		fmt.Println("숫자 아님")
		return
	}
	fmt.Println(n)
}

func main() {
	show("105.5")
	show("미정")
}
```

- 핵심: `n, err := strconv.ParseFloat(s, 64)`
- 가릴 곳: `n, err :=`

### 자세히

- **읽는 법:** `ParseFloat(s, 64)`의 64는 64비트 소수로 읽으라는 뜻입니다. 결과 `n`과 오류 `err`를 함께 줍니다. `err != nil`이면 실패입니다. 이때 `n`은 쓰지 않습니다.
- **타입마다 함수가 다릅니다:** 정수는 `strconv.Atoi`, 진법까지 정하려면 `ParseInt(s, 10, 64)`, 참·거짓은 `ParseBool`입니다.
- **까다롭게 읽습니다:** `" 5"`처럼 빈칸이 있거나 `"1,000"`처럼 쉼표가 있으면 실패합니다. `strings.TrimSpace`와 `strings.ReplaceAll`로 먼저 다듬습니다.
- **`NaN`도 숫자로 읽습니다:** `ParseFloat("NaN", 64)`는 오류 없이 통과합니다. 자료 파일에 이런 글자가 섞일 수 있으면 `math.IsNaN`으로 한 번 더 봅니다.
- **오류를 그대로 보여 주기:** `err`를 출력하면 어떤 함수가 어떤 글에서 막혔는지까지 나옵니다.

```go
import (
	"strconv"
	"strings"
)

func main() {
	s := " 1,050 "
	_, err := strconv.Atoi("미정")
	fmt.Println(err != nil)

	s = strings.TrimSpace(s)
	s = strings.ReplaceAll(s, ",", "")
	n, err := strconv.Atoi(s)
	fmt.Println(n, err)
}
```

```text
true
1050 <nil>
```

## Dart

```dart
void show(String s) {
  final n = double.tryParse(s);
  print(n ?? "숫자 아님");
}

void main() {
  show("105.5");
  show("미정");
}
```

- 핵심: `final n = double.tryParse(s);`
- 가릴 곳: `tryParse`

### 자세히

- **읽는 법:** `double.tryParse(s)`는 글을 소수로 읽어 봅니다. 읽지 못하면 `null`을 줍니다. 그래서 `n`의 타입은 `double?`이고, `??`로 대신 보일 말을 정합니다.
- **정수는 `int.tryParse`:** `"105.5"`처럼 소수점이 있으면 `null`입니다. 정수인지 소수인지 모르면 `num.tryParse`로 읽습니다. `num`은 `int`와 `double`을 함께 부르는 타입입니다.
- **공백과 쉼표:** 앞뒤 공백은 알아서 무시합니다. `"1,200"`의 쉼표는 읽지 못하니 `replaceAll(",", "")`로 먼저 지웁니다.
- **언제 무엇을:** 사용자가 적은 글이나 파일의 글처럼 틀릴 수 있으면 `tryParse`, 틀리면 멈춰야 하는 값이면 `parse`가 맞습니다.

```dart
void main() {
  print(int.tryParse("105.5"));
  print(num.tryParse("105"));
  print(int.tryParse(" 105 "));
  final raw = "1,200";
  print(int.tryParse(raw));
  final clean = raw.replaceAll(",", "");
  print(int.tryParse(clean));
}
```

```text
null
105
105
null
1200
```

## 눈여겨볼 차이

- **실패를 알리는 방법:** Python은 예외, JavaScript는 `NaN`이라는 특별한 숫자, Kotlin과 Dart는 빈 값 `null`, Go는 두 번째 값 `err`로 알려 줍니다.
- **JavaScript의 함정:** `Number("")`은 `NaN`이 아니라 `0`입니다. `NaN`은 자기 자신과도 같지 않아서 `===` 대신 `Number.isNaN`으로 확인합니다.
- **비었을 때 대신 쓸 값:** 같은 일을 Kotlin은 `?:`, Dart는 `??`로 씁니다. JavaScript에도 `??`가 있지만 `NaN`은 걸러 주지 않습니다.
- **예외를 내는 짝:** Kotlin의 `toDouble()`과 Dart의 `double.parse()`는 실패하면 예외를 냅니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `toDouble()`
- 보기: `tryParse()`
- 보기: `toDoubleOrNaN()`

### 빈칸 Dart

- 보기: `parse`
- 보기: `toDoubleOrNull`
- 보기: `parseOrNull`

### 출력 JavaScript

```javascript
console.log(Number(""));
```

- 답: `0`
- 보기: `NaN`
- 보기: `null`
- 보기: `오류`
- 풀이: 빈 문자열은 `NaN`이 아니라 `0`이 됩니다.
