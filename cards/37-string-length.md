# 글자 수 세기

- 번호: 37
- 주제: 문자열 다루기
- 하는 일: 한글 셋과 그림 글자 하나를 넣은 문자열의 글자 수를 셉니다.

## 출력

```text
4
```

## Python

```python
s = "철광석🚢"
print(len(s))
```

- 핵심: `print(len(s))`

## JavaScript

```javascript
const s = "철광석🚢";
console.log([...s].length);
```

- 핵심: `console.log([...s].length);`
- 가릴 곳: `[...s].length`

## Kotlin

```kotlin
fun main() {
    val s = "철광석🚢"
    println(s.codePointCount(0, s.length))
}
```

- 핵심: `println(s.codePointCount(0, s.length))`
- 가릴 곳: `s.codePointCount(0, s.length)`

## Go

```go
package main

import (
	"fmt"
	"unicode/utf8"
)

func main() {
	s := "철광석🚢"
	fmt.Println(utf8.RuneCountInString(s))
}
```

- 핵심: `fmt.Println(utf8.RuneCountInString(s))`
- 가릴 곳: `utf8.RuneCountInString(s)`

## Dart

```dart
void main() {
  final s = "철광석🚢";
  print(s.runes.length);
}
```

- 핵심: `print(s.runes.length);`
- 가릴 곳: `s.runes.length`

## 눈여겨볼 차이

- **`length`는 5입니다:** JavaScript, Kotlin, Dart의 `length`는 저장하는 조각을 셉니다. 한글은 한 조각이지만 🚢는 두 조각입니다.
- **Go의 `len`은 13입니다:** Go는 바이트를 셉니다. 한글은 3바이트, 🚢는 4바이트입니다.
- **그래도 어긋날 때:** 👨‍👩‍👧처럼 여럿을 이어 만든 그림 글자는 이렇게 세어도 5입니다.

## 퀴즈

### 빈칸 Go

- 보기: `len(s)`
- 보기: `s.length`
- 보기: `len(s) / 3 + 1`

### 빈칸 JavaScript

- 보기: `s.length`
- 보기: `s.size`
- 보기: `len(s)`

### 출력 Go

```go
func main() {
	fmt.Println(len("니켈"))
}
```

- 답: `6`
- 보기: `2`
- 보기: `4`
- 보기: `오류`
- 풀이: Go의 `len`은 글자가 아니라 바이트를 셉니다. 한글 한 글자는 3바이트입니다.
