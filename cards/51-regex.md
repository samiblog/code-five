# 글에서 모양으로 찾기

- 번호: 51
- 주제: 핵심 라이브러리
- 하는 일: 글에서 숫자만 모두 찾아 차례로 출력합니다.

## 출력

```text
105
98
```

## Python

```python
import re

text = "철광석 105, 니켈 98"
for n in re.findall(r"\d+", text):
    print(n)
```

- 핵심: `for n in re.findall(r"\d+", text):`

## JavaScript

```javascript
const text = "철광석 105, 니켈 98";
for (const m of text.matchAll(/\d+/g)) {
  console.log(m[0]);
}
```

- 핵심: `for (const m of text.matchAll(/\d+/g)) {`
- 가릴 곳: `/\d+/g`

## Kotlin

```kotlin
fun main() {
    val text = "철광석 105, 니켈 98"
    val number = Regex("""\d+""")
    for (m in number.findAll(text)) {
        println(m.value)
    }
}
```

- 핵심: `for (m in number.findAll(text)) {`
- 가릴 곳: `findAll`

## Go

```go
package main

import (
	"fmt"
	"regexp"
)

func main() {
	text := "철광석 105, 니켈 98"
	re := regexp.MustCompile(`\d+`)
	found := re.FindAllString(text, -1)
	for _, n := range found {
		fmt.Println(n)
	}
}
```

- 핵심: ``re := regexp.MustCompile(`\d+`)``
- 가릴 곳: `MustCompile`

## Dart

```dart
void main() {
  final text = "철광석 105, 니켈 98";
  final number = RegExp(r"\d+");
  for (final m in number.allMatches(text)) {
    print(m[0]);
  }
}
```

- 핵심: `final number = RegExp(r"\d+");`
- 가릴 곳: `RegExp`

## 눈여겨볼 차이

- **`\d+`는 다섯 언어가 같습니다:** `\d`는 숫자 한 글자, `+`는 하나 이상 이어진다는 뜻입니다.
- **역슬래시를 그대로 적기:** Python과 Dart는 따옴표 앞에 `r`을 붙이고, Kotlin은 큰따옴표 셋, Go는 역따옴표로 감쌉니다.
- **JavaScript의 `g`:** 모두 찾으라는 표시입니다. `matchAll`에 `g`가 없으면 오류가 납니다.
- **Go의 `-1`:** 찾을 개수입니다. `-1`이면 끝까지 모두 찾습니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `/\d+/`
- 보기: `/\d/g`
- 보기: `r"\d+"`

### 빈칸 Dart

- 보기: `Regex`
- 보기: `re.compile`
- 보기: `Pattern`

### 출력 Go

```go
import "regexp"

func main() {
	re := regexp.MustCompile(`\d+`)
	s := re.FindAllString("1, 22, 333", 2)
	fmt.Println(s)
}
```

- 답: `[1 22]`
- 보기: `[1 22 333]`
- 보기: `[22 333]`
- 보기: `[333]`
- 풀이: 마지막 값 `2`는 앞에서부터 두 개만 찾으라는 뜻입니다.
