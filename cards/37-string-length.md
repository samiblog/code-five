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

### 자세히

- **읽는 법:** `len(s)`는 문자열에 든 글자의 수를 돌려줍니다. 정확히는 유니코드에서 번호가 붙은 글자를 하나씩 셉니다. 목록, 사전, 집합에도 똑같이 `len`을 씁니다.
- **바이트 수:** 저장하거나 보낼 때의 크기는 `len(s.encode("utf-8"))`입니다. 한글은 한 글자가 3바이트입니다.
- **눈에 같은 글이 다를 때:** 맥에서 만든 파일 이름처럼 한글이 자모로 나뉘어 온 글이 있습니다. ‘가’가 두 글자로 세어지고 `==`도 거짓입니다. `unicodedata.normalize("NFC", s)`로 합칩니다.
- **화면 너비는 다릅니다:** 한글은 보통 두 칸을 차지합니다. `len`으로 표의 칸을 맞추면 어긋납니다.

```python
import unicodedata

s = "가격"
nfd = unicodedata.normalize("NFD", s)
print(len(s), len(s.encode("utf-8")))
print(len(nfd), s == nfd)
nfc = unicodedata.normalize("NFC", nfd)
print(nfc == s)
```

```text
2 6
5 False
True
```

## JavaScript

```javascript
const s = "철광석🚢";
console.log([...s].length);
```

- 핵심: `console.log([...s].length);`
- 가릴 곳: `[...s].length`

### 자세히

- **읽는 법:** `[...s]`는 문자열을 글자 하나씩 풀어 배열로 만듭니다. 그 배열의 `length`가 글자 수입니다.
- **한 글자 꺼내기:** `s[0]`이나 `s.at(-1)`로 꺼냅니다. 그림 글자는 대개 두 조각 이상이라 일부만 나올 수 있습니다. 섞여 있으면 `[...s].at(-1)`로 꺼냅니다.
- **한글만 있으면 `length`:** 보통 쓰는 한글과 영문, 숫자는 한 글자가 1이라 `s.length`로 충분합니다.
- **눈에 보이는 글자로:** `Intl.Segmenter`는 이어 붙은 그림 글자도 하나로 셉니다. 글자 수 제한처럼 보이는 대로 세야 할 때 씁니다.

```javascript
const s = "니켈👨‍👩‍👧";
const cut = new Intl.Segmenter("ko");
console.log(s.length, [...s].length);
console.log([...cut.segment(s)].length);
console.log("철광석".at(-1));
```

```text
10 7
3
석
```

## Kotlin

```kotlin
fun main() {
    val s = "철광석🚢"
    println(s.codePointCount(0, s.length))
}
```

- 핵심: `println(s.codePointCount(0, s.length))`
- 가릴 곳: `s.codePointCount(0, s.length)`

### 자세히

- **읽는 법:** `s.codePointCount(0, s.length)`는 처음부터 끝까지 글자 번호를 셉니다. 두 숫자는 셀 자리의 시작과 끝입니다. 글자마다 하나씩 붙은 번호를 코드 포인트라고 합니다.
- **보통은 `length`면 됩니다:** 한글, 영어, 숫자만 있으면 `s.length`가 눈에 보이는 글자 수와 같습니다. 그림 글자가 섞일 수 있을 때만 카드의 방법을 씁니다.
- **글자 하나 꺼내기:** `s[0]`은 첫 글자이고 타입은 `Char`입니다. `for (c in s)`로 차례로 돕니다. `s.count { it.isDigit() }`은 조건에 맞는 글자를 셉니다.
- **자를 때도 조심합니다:** `take`와 `substring`도 `length`와 같은 조각으로 셉니다. 그림 글자 한가운데를 자르면 깨진 글자가 남습니다.

```kotlin
fun main() {
    val s = "철광석 105"
    println(s.length)
    println(s[0])
    println(s.count { it.isDigit() })
    println(s.take(3))
    println("🚢".length)
}
```

```text
7
철
3
철광석
2
```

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

### 자세히

- **읽는 법:** `utf8.RuneCountInString(s)`는 문자열에 든 문자의 개수를 셉니다. 룬(rune)은 Go에서 문자 번호 하나를 담는 타입입니다. `len`은 바이트를 셉니다.
- **글자 하나씩 돌기:** `for i, r := range s`는 바이트가 아니라 룬을 하나씩 줍니다. `i`는 그 글자가 시작하는 바이트 자리라서 한글이면 0, 3, 6으로 뜁니다.
- **글자 자리로 자르기:** `s[0]`은 첫 글자가 아니라 첫 바이트입니다. `r := []rune(s)`로 바꾸면 `r[0]`, `r[:2]`처럼 글자 단위로 다룹니다. 다시 `string(r[:2])`로 돌립니다.
- **룬은 숫자입니다:** 그냥 출력하면 번호가 나옵니다. 글자로 보려면 `string(r)`이나 `%c`를 씁니다. 작은따옴표 `'니'`가 룬 하나입니다.
- **`len`으로 충분할 때:** 비었는지 보거나 저장할 크기를 볼 때는 `len(s)`가 맞습니다.

```go
func main() {
	s := "철광석"
	fmt.Println(len(s), len([]rune(s)))
	for i, r := range s {
		fmt.Println(i, string(r))
	}
	fmt.Println(string([]rune(s)[:2]))
}
```

```text
9 3
0 철
3 광
6 석
철광
```

## Dart

```dart
void main() {
  final s = "철광석🚢";
  print(s.runes.length);
}
```

- 핵심: `print(s.runes.length);`
- 가릴 곳: `s.runes.length`

### 자세히

- **읽는 법:** `s.runes`는 글을 유니코드 번호로 하나씩 내놓습니다. 유니코드는 세상의 글자마다 붙인 번호입니다. 그 개수가 `length`입니다.
- **평소에는 `length`:** 한글, 영문, 숫자만 있으면 `s.length`로 충분합니다. 그림 글자가 섞일 수 있을 때만 `runes`를 씁니다.
- **번호를 글자로:** `runes`의 값은 정수입니다. `String.fromCharCode(번호)`로 다시 글자가 됩니다.
- **자를 때도 조심:** `substring`과 `s[0]`은 저장하는 조각을 셉니다. 그림 글자 가운데를 자르면 깨진 글자가 나옵니다.
- **눈에 보이는 대로 세기:** 공식 꾸러미 `characters`를 더하면 `s.characters.length`가 여럿을 이은 그림 글자도 하나로 셉니다.

```dart
void main() {
  final s = "선박🚢";
  print(s.length);
  print(s.runes.length);
  final last = s.runes.last;
  print(String.fromCharCode(last));
}
```

```text
4
3
🚢
```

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
