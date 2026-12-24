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
