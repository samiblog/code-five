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

### 자세히

- **읽는 법:** `re.findall(모양, 글)`은 모양에 맞는 부분을 모두 찾아 글의 목록으로 줍니다. 숫자를 찾아도 결과는 글이라, 셈하려면 `int`로 바꿉니다.
- **괄호로 나눠 받기:** 모양에 괄호가 있으면 괄호 안만 돌려줍니다. 괄호가 둘 이상이면 튜플의 목록이 됩니다.
- **하나만 찾기:** `re.search`는 처음 맞는 것 하나를, 없으면 `None`을 줍니다. 맞은 글은 `m.group()`이나 `m[1]`로 읽습니다. `re.fullmatch`는 글 전체가 맞는지 봅니다.
- **바꾸기:** `re.sub(모양, 바꿀 글, 글)`을 씁니다.
- **먼저 쉬운 방법부터:** 정해진 글자를 찾거나 나누는 일은 `in`, `split`, `replace`로 충분합니다. 모양이 들쭉날쭉할 때 `re`를 씁니다.

```python
import re

text = "철광석 105, 니켈 98"
print(re.findall(r"(\w+) (\d+)", text))
m = re.search(r"니켈 (\d+)", text)
if m:
    print(int(m[1]) + 1)
print(re.sub(r"\d+", "?", text))
```

```text
[('철광석', '105'), ('니켈', '98')]
99
철광석 ?, 니켈 ?
```

## JavaScript

```javascript
const text = "철광석 105, 니켈 98";
for (const m of text.matchAll(/\d+/g)) {
  console.log(m[0]);
}
```

- 핵심: `for (const m of text.matchAll(/\d+/g)) {`
- 가릴 곳: `/\d+/g`

### 자세히

- **읽는 법:** 빗금 둘 사이가 찾을 모양이고, 뒤의 `g`는 설정입니다. `matchAll`은 맞는 것을 하나씩 내주고, 그 하나인 `m`에서 `m[0]`이 찾은 글 전체입니다.
- **괄호로 일부만 꺼내기:** `/(\S+) (\d+)/`처럼 묶으면 `m[1]`이 첫 괄호, `m[2]`가 둘째 괄호입니다. `(?<price>\d+)`로 이름을 붙이면 `m.groups.price`로 꺼냅니다.
- **있는지만 볼 때:** `/니켈/.test(text)`가 참거짓을 돌려줍니다. 바꿀 때는 `text.replace(/\s+/g, " ")`처럼 넘깁니다.
- **나온 것은 글입니다:** `m[0]`은 `"105"`라는 글이므로 계산하려면 `Number`로 바꿉니다.
- **`g`와 `test`를 함께 쓰지 않기:** `g`가 있는 정규식을 변수에 두고 `test`를 거듭 부르면 지난번에 찾은 자리부터 이어 찾아 결과가 번갈아 나옵니다.

```javascript
const text = "철광석 105, 니켈 98";
const shape = /(?<name>\S+) (?<price>\d+)/g;
for (const m of text.matchAll(shape)) {
  const { name, price } = m.groups;
  console.log(name, Number(price) + 1);
}
console.log(/구리/.test(text));
```

```text
철광석 106
니켈 99
false
```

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

### 자세히

- **읽는 법:** `Regex("""\d+""")`는 찾을 모양을 담은 객체입니다. `findAll(text)`은 맞는 곳을 앞에서부터 하나씩 내주고, `m.value`가 찾은 글입니다. 글이므로 숫자로 쓰려면 `toInt()`를 붙입니다.
- **하나만 찾거나 확인하기:** `find`는 처음 하나를 주고 없으면 `null`입니다. `containsMatchIn(text)`는 들어 있는지, `matches(text)`는 글 전체가 모양에 맞는지 봅니다.
- **묶어서 꺼내기:** 모양에 소괄호를 두면 그 부분만 따로 받습니다. `m.destructured`로 풀거나 `m.groupValues[1]`로 읽습니다. 0번은 찾은 글 전체입니다.
- **바꾸기:** `text.replace(Regex("""\s+"""), " ")`는 이어진 빈칸을 하나로 줄입니다. `replace`에 그냥 문자열을 넘기면 모양이 아니라 글자 그대로 찾습니다.

```kotlin
fun main() {
    val text = "철광석 105, 니켈 98"
    val row = Regex("""(\S+) (\d+)""")
    for (m in row.findAll(text)) {
        val (name, price) = m.destructured
        val next = price.toInt() + 1
        println("$name=$next")
    }
    val digits = Regex("""\d+""")
    println(digits.matches("105원"))
    println(digits.containsMatchIn("105원"))
}
```

```text
철광석=106
니켈=99
false
true
```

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

### 자세히

- **읽는 법:** `MustCompile`은 모양을 적은 글을 정규식 객체로 만듭니다. `FindAllString(text, -1)`은 맞는 부분을 모두 모아 `[]string`으로 줍니다. 숫자처럼 보여도 문자열입니다.
- **`Must`의 뜻:** 모양이 잘못되면 프로그램을 멈춥니다. 코드에 직접 적은 모양에 씁니다. 사용자가 적은 모양이라면 오류를 돌려주는 `regexp.Compile`을 씁니다.
- **한 번만 만들기:** 만드는 데 시간이 듭니다. 반복문 안이 아니라 함수 밖에 `var re = regexp.MustCompile(…)`로 둡니다.
- **괄호로 나눠 꺼내기:** `FindStringSubmatch`는 전체, 첫째 괄호, 둘째 괄호 차례로 줍니다. 못 찾으면 `nil`이니 먼저 확인합니다. 맞는지만 볼 때는 `MatchString`입니다.
- **없는 기능:** 앞뒤를 내다보는 `(?=…)`나 앞의 묶음을 다시 부르는 `\1`은 쓸 수 없습니다. 대신 어떤 글이 와도 걸리는 시간이 글 길이에 비례합니다.

```go
import "regexp"

var re = regexp.MustCompile(`(\S+) (\d+)`)

func main() {
	text := "니켈 15"
	m := re.FindStringSubmatch(text)
	if m != nil {
		fmt.Println(m[1], m[2])
	}
	s := re.ReplaceAllString(text, "$2 $1")
	fmt.Println(s)
	fmt.Println(re.MatchString("미정"))
}
```

```text
니켈 15
15 니켈
false
```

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

### 자세히

- **읽는 법:** `RegExp(r"\d+")`는 찾을 모양을 담은 객체입니다. 앞의 `r`은 역슬래시를 글자 그대로 두라는 표시입니다. `allMatches(text)`는 맞은 곳을 차례로 주고, `m[0]`이 맞은 글입니다.
- **있는지만 볼 때:** `number.hasMatch(text)`가 참·거짓을 줍니다. 첫 하나만 필요하면 `firstMatch`이고, 없으면 `null`입니다.
- **부분 꺼내기:** 모양 안의 괄호가 순서대로 `m[1]`, `m[2]`가 됩니다. `(?<name>...)`으로 이름을 붙이면 `m.namedGroup("name")`으로 꺼냅니다.
- **다른 메서드에도 넣습니다:** `split`, `replaceAll`, `contains`는 글 대신 `RegExp`도 받습니다.
- **나온 값은 글입니다:** 숫자로 셈하려면 `int.parse(m[0]!)`처럼 바꿉니다. `m[0]`의 타입이 `String?`라서 `!`가 붙습니다.

```dart
void main() {
  final text = "니켈 98, 리튬 9";
  final row = RegExp(r"(\S+) (\d+)");
  var sum = 0;
  for (final m in row.allMatches(text)) {
    print("${m[1]}: ${m[2]}");
    sum += int.parse(m[2]!);
  }
  print(sum);
}
```

```text
니켈: 98
리튬: 9
107
```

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
