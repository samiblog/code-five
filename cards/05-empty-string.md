# 빈 문자열 확인하기

- 번호: 5
- 주제: 변수, 타입, 빈 값
- 하는 일: 이름이 비어 있으면 ‘이름 없음’, 있으면 이름을 출력합니다.

## 출력

```text
이름 없음
니켈
```

## Python

```python
for name in ["", "니켈"]:
    if not name:
        print("이름 없음")
    else:
        print(name)
```

- 핵심: `if not name:`

### 자세히

- **읽는 법:** `if not name:`은 ‘이름이 비었으면’입니다. 빈 문자열은 거짓으로 보고, `not`이 이를 뒤집어 참으로 만듭니다.
- **거짓으로 보는 값:** `""`, `0`, `0.0`, `None`, `[]`, `{}`, `()`, `set()`은 거짓입니다. 나머지는 거의 모두 참입니다. `"0"`과 `" "`도 글자가 있으니 참입니다.
- **빈칸만 있는 글:** 사용자가 적은 글은 `name.strip()`으로 앞뒤 공백을 없앤 뒤 확인합니다.
- **조심할 것:** `None`과 빈 문자열을 나눠야 하면 `name is None`을 따로 확인합니다. `not name`은 둘을 구별하지 못합니다.

```python
for s in ["", " ", "0", None]:
    print(repr(s), bool(s))
print("  ".strip() == "")
```

```text
'' False
' ' True
'0' True
None False
True
```

## JavaScript

```javascript
for (const name of ["", "니켈"]) {
  if (!name) {
    console.log("이름 없음");
  } else {
    console.log(name);
  }
}
```

- 핵심: `if (!name) {`
- 가릴 곳: `!name`

### 자세히

- **읽는 법:** `!name`의 `!`는 ‘아니다’라는 뜻입니다. `name`이 비어 있으면 거짓으로 치므로, 뒤집은 `!name`이 참이 되어 첫 중괄호가 실행됩니다.
- **거짓으로 치는 값:** `false`, `0`, `""`, `null`, `undefined`, `NaN`이 대표입니다. 글자가 하나라도 있으면 참이라서 `"0"`과 빈칸 하나도 참입니다.
- **숫자에는 조심:** `if (!price)`는 가격이 없을 때뿐 아니라 `0`일 때도 걸립니다. 0이 올 수 있는 값은 `price === undefined`처럼 콕 집어 견줍니다.
- **빈 글자만 확인:** `name === ""`이나 `name.length === 0`으로 적으면 뜻이 분명합니다. 빈칸만 든 글까지 거르려면 `name.trim() === ""`으로 견줍니다.

```javascript
for (const v of ["", " ", "0", 0, null]) {
  console.log([v], v ? "참" : "거짓");
}
```

```text
[ '' ] 거짓
[ ' ' ] 참
[ '0' ] 참
[ 0 ] 거짓
[ null ] 거짓
```

## Kotlin

```kotlin
fun main() {
    for (name in listOf("", "니켈")) {
        if (name.isEmpty()) {
            println("이름 없음")
        } else {
            println(name)
        }
    }
}
```

- 핵심: `if (name.isEmpty()) {`
- 가릴 곳: `.isEmpty()`

### 자세히

- **읽는 법:** `isEmpty()`는 문자열에 딸린 함수입니다. 글자가 하나도 없으면 `true`를 돌려주고, `if`는 그 값을 보고 갈래를 고릅니다.
- **반대말과 공백:** `isNotEmpty()`는 글자가 있는지 봅니다. `isBlank()`는 빈칸만 있는 것도 비었다고 봅니다. 사람이 적은 글을 살필 때는 `isBlank()`가 더 알맞습니다.
- **비었으면 다른 글로:** `name.ifEmpty { "이름 없음" }`은 비었을 때만 중괄호 안의 값을 쓰고, 아니면 원래 글을 돌려줍니다. 카드의 `if`를 한 줄로 줄일 수 있습니다. `ifBlank`도 있습니다.
- **`null`일 수도 있을 때:** 타입이 `String?`이면 `isNullOrEmpty()`나 `isNullOrBlank()`로 한 번에 봅니다. 빈 문자열과 `null`은 서로 다른 값입니다.

```kotlin
fun main() {
    val typed = "   "
    println(typed.isEmpty())
    println(typed.isBlank())
    println(typed.ifBlank { "이름 없음" })
    println("니켈".ifBlank { "이름 없음" })
}
```

```text
false
true
이름 없음
니켈
```

## Go

```go
package main

import "fmt"

func main() {
	names := []string{"", "니켈"}
	for _, name := range names {
		if name == "" {
			fmt.Println("이름 없음")
		} else {
			fmt.Println(name)
		}
	}
}
```

- 핵심: `if name == "" {`
- 가릴 곳: `== ""`

### 자세히

- **읽는 법:** `name == ""`는 이름이 빈 문자열과 같은지 묻습니다. 문자열은 `==`로 내용을 견줍니다. 조건에 괄호는 적지 않습니다.
- **길이로 묻기:** `len(name) == 0`도 같은 뜻입니다. 둘 다 쓰이지만, 문자열이라는 것이 바로 보이는 `name == ""`를 많이 씁니다.
- **문자열은 늘 있습니다:** `string` 변수에는 `nil`(없음)을 담을 수 없습니다. 값을 주지 않은 문자열은 빈 문자열입니다. 그래서 ‘없음’과 ‘비어 있음’을 나누려면 다른 표시가 필요합니다.
- **빈칸만 있는 글:** `"  "`는 비어 있지 않습니다. 사용자가 적은 글이라면 `strings.TrimSpace`로 앞뒤 공백을 없앤 뒤 견줍니다.
- **빈 목록과 빈 사전:** 목록과 사전은 `len(items) == 0`으로 묻습니다. 아직 만들지 않은 `nil`도 길이가 0이라 함께 걸립니다.

```go
import "strings"

func main() {
	raw := "   "
	fmt.Println(raw == "")
	clean := strings.TrimSpace(raw)
	fmt.Println(clean == "")

	var items []string
	fmt.Println(len(items) == 0)
}
```

```text
false
true
true
```

## Dart

```dart
void main() {
  for (final name in ["", "니켈"]) {
    if (name.isEmpty) {
      print("이름 없음");
    } else {
      print(name);
    }
  }
}
```

- 핵심: `if (name.isEmpty) {`
- 가릴 곳: `.isEmpty`

### 자세히

- **읽는 법:** `name.isEmpty`는 문자열에게 비었는지 묻는 속성입니다. `true`나 `false`가 나오고, `if`가 그 값을 봅니다. `isEmpty` 뒤에 괄호를 붙이면 오류입니다.
- **반대로 묻기:** `isNotEmpty`가 따로 있습니다. `!name.isEmpty`보다 읽기 쉬워서 이쪽을 많이 씁니다.
- **목록에도 똑같습니다:** 리스트, 집합, 맵에도 `isEmpty`와 `isNotEmpty`가 있습니다. 하나만 익히면 됩니다.
- **공백만 있는 글:** `" "`는 비어 있지 않습니다. 사용자가 적은 글이라면 `name.trim().isEmpty`처럼 앞뒤 공백을 떼고 봅니다.
- **`null`일 수도 있다면:** `String? name`에는 바로 `isEmpty`를 쓸 수 없습니다. `name == null || name.isEmpty`처럼 먼저 `null`인지 봅니다.

```dart
void main() {
  final typed = "  ";
  print(typed.isEmpty);
  print(typed.trim().isEmpty);
  print([105, 98].isNotEmpty);
}
```

```text
false
true
true
```

## 눈여겨볼 차이

- **조건에 넣을 수 있는 것:** Python과 JavaScript는 문자열을 조건에 바로 넣고, 빈 문자열을 거짓으로 봅니다. Kotlin, Go, Dart의 조건에는 참·거짓 값만 들어갑니다.
- **괄호 하나 차이:** Kotlin은 `isEmpty()`, Dart는 괄호 없이 `isEmpty`입니다.
- **빈 목록은 다릅니다:** Python은 빈 목록도 거짓이지만, JavaScript는 빈 배열 `[]`을 참으로 봅니다.

## 퀴즈

### 빈칸 Dart

- 보기: `.isEmpty()`
- 보기: `== null`
- 보기: `.length`

### 빈칸 Kotlin

- 보기: `.isEmpty`
- 보기: `== null`
- 보기: `.empty()`

### 출력 JavaScript

```javascript
console.log([] ? "참" : "거짓");
```

- 답: `참`
- 보기: `거짓`
- 보기: `undefined`
- 보기: `오류`
- 풀이: JavaScript는 빈 배열을 참으로 봅니다. Python의 빈 목록은 거짓입니다.
