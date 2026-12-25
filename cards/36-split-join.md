# 나누고 다시 잇기

- 번호: 36
- 주제: 문자열 다루기
- 하는 일: 쉼표로 나눈 품목을 빗금으로 다시 잇습니다.

## 출력

```text
3
니켈 / 리튬 / 구리
```

## Python

```python
parts = "니켈,리튬,구리".split(",")
print(len(parts))
print(" / ".join(parts))
```

- 핵심: `print(" / ".join(parts))`

### 자세히

- **읽는 법:** `split(",")`은 쉼표마다 잘라 목록을 만듭니다. `" / ".join(parts)`는 목록의 값 사이사이에 점 앞의 글을 끼워 하나로 잇습니다.
- **빈칸으로 나누기:** `split()`처럼 비워 두면 이어진 공백을 하나로 보고 나눕니다. `split(" ")`은 빈칸 하나하나를 기준으로 삼아 빈 문자열이 섞입니다.
- **몇 번만 나누기:** `split(":", 1)`은 처음 한 번만 자릅니다. 뒤에 같은 글자가 더 있어도 둘로만 나뉩니다.
- **줄로 나누기:** `splitlines()`를 씁니다. 맨 끝 줄바꿈 때문에 빈 줄이 하나 더 생기지 않습니다.
- **숫자는 먼저 바꿉니다:** `join`은 글만 잇습니다. 숫자 목록은 `",".join(str(n) for n in nums)`로 씁니다.

```python
print("니켈  15 달러".split())
print("니켈  15 달러".split(" "))
print("메모:10:30 회의".split(":", 1))
print(",".join(str(n) for n in [105, 98]))
```

```text
['니켈', '15', '달러']
['니켈', '', '15', '달러']
['메모', '10:30 회의']
105,98
```

## JavaScript

```javascript
const parts = "니켈,리튬,구리".split(",");
console.log(parts.length);
console.log(parts.join(" / "));
```

- 핵심: `console.log(parts.join(" / "));`
- 가릴 곳: `.join(" / ")`

### 자세히

- **읽는 법:** `split(",")`은 쉼표가 나올 때마다 글을 끊어 배열로 줍니다. 쉼표는 사라집니다. `join(" / ")`은 배열의 값 사이마다 그 글을 넣어 한 글로 잇습니다.
- **빈 조각:** `"니켈,,구리"`를 나누면 가운데에 빈 문자열이 생깁니다. 빈 글 `""`을 나누어도 `[""]`이라 길이가 1입니다. `filter((s) => s !== "")`로 거릅니다.
- **쉼표 뒤 빈칸:** `"니켈, 리튬"`은 둘째가 빈칸으로 시작합니다. `split(",").map((s) => s.trim())`으로 함께 다듬습니다.
- **`join`의 기본값:** 아무것도 넘기지 않으면 쉼표로 잇습니다. 사이에 아무것도 넣지 않으려면 `join("")`입니다.

```javascript
const line = "니켈, 리튬,, 구리";
const parts = line
  .split(",")
  .map((s) => s.trim())
  .filter((s) => s !== "");
console.log(parts);
console.log("".split(",").length);
console.log(["철", "광", "석"].join(""));
```

```text
[ '니켈', '리튬', '구리' ]
1
철광석
```

## Kotlin

```kotlin
fun main() {
    val parts = "니켈,리튬,구리".split(",")
    println(parts.size)
    println(parts.joinToString(" / "))
}
```

- 핵심: `println(parts.joinToString(" / "))`
- 가릴 곳: `.joinToString(" / ")`

### 자세히

- **읽는 법:** `split(",")`은 쉼표가 있는 자리마다 끊어 문자열 목록을 만듭니다. `joinToString(" / ")`은 목록의 값 사이에 빗금을 넣어 한 문자열로 잇습니다. 끝에는 붙지 않습니다.
- **빈칸은 남습니다:** `"니켈, 리튬"`을 쉼표로 나누면 둘째 값은 앞에 빈칸이 있습니다. `.map { it.trim() }`을 이어 다듬습니다.
- **빈 글을 나누면:** `"".split(",")`은 빈 목록이 아니라 빈 문자열 하나가 든 목록입니다. 개수가 1로 나와 놀라기 쉽습니다. `filter { it.isNotBlank() }`로 거릅니다.
- **이으면서 바꾸기:** `joinToString(", ") { it.uppercase() }`처럼 중괄호를 붙이면 값마다 바꿔서 잇습니다. `prefix`와 `postfix`로 앞뒤에 붙일 글도 정합니다.
- **줄로 나누기:** `lines()`가 줄마다 끊어 줍니다.

```kotlin
fun main() {
    val raw = "니켈, 리튬,,구리"
    val names = raw.split(",")
        .map { it.trim() }
        .filter { it.isNotEmpty() }
    println(names)
    println("".split(",").size)
    println(names.joinToString(
        prefix = "<", postfix = ">",
    ) { it.take(1) })
}
```

```text
[니켈, 리튬, 구리]
1
<니, 리, 구>
```

## Go

```go
package main

import (
	"fmt"
	"strings"
)

func main() {
	s := "니켈,리튬,구리"
	parts := strings.Split(s, ",")
	fmt.Println(len(parts))
	fmt.Println(strings.Join(parts, " / "))
}
```

- 핵심: `fmt.Println(strings.Join(parts, " / "))`
- 가릴 곳: `strings.Join(parts, " / ")`

### 자세히

- **읽는 법:** `strings.Split(s, ",")`는 쉼표마다 끊어 `[]string`을 돌려줍니다. `strings.Join(parts, " / ")`은 목록을 그 글로 이어 문자열 하나로 만듭니다.
- **빈칸으로 나누기:** `strings.Fields`는 공백이 몇 개든 하나로 보고 나눕니다. 줄바꿈과 탭도 공백으로 칩니다. 표로 된 글을 읽을 때 좋습니다.
- **둘로만 나누기:** `이름:값`처럼 한 번만 끊을 때는 `strings.Cut`이 좋습니다. 앞, 뒤, 찾았는지를 함께 줍니다.
- **빈 문자열의 함정:** `strings.Split("", ",")`의 길이는 0이 아니라 1입니다. 빈 문자열 하나가 들어 있습니다.
- **문자열 목록만 잇습니다:** `Join`에 정수 목록은 넣을 수 없습니다. 먼저 문자열 목록으로 바꿉니다. 반복문으로 길게 이어 붙일 때는 `strings.Builder`가 빠릅니다.

```go
import "strings"

func main() {
	line := "니켈   15\t톤"
	fmt.Println(strings.Fields(line))

	k, v, ok := strings.Cut("니켈:15", ":")
	fmt.Println(k, v, ok)

	empty := strings.Split("", ",")
	fmt.Println(len(empty))
}
```

```text
[니켈 15 톤]
니켈 15 true
1
```

## Dart

```dart
void main() {
  final parts = "니켈,리튬,구리".split(",");
  print(parts.length);
  print(parts.join(" / "));
}
```

- 핵심: `print(parts.join(" / "));`
- 가릴 곳: `.join(" / ")`

### 자세히

- **읽는 법:** `split(",")`은 쉼표를 만날 때마다 끊어 글 목록을 만듭니다. `parts.join(" / ")`는 목록의 값 사이에 ` / `를 넣어 한 글로 잇습니다.
- **공백은 남습니다:** `"니켈, 리튬"`을 쉼표로 나누면 둘째 값이 `" 리튬"`입니다. `map((s) => s.trim())`으로 다듬습니다.
- **빈 글도 나옵니다:** `"a,,b"`는 가운데 빈 글까지 셋으로 나뉩니다. 빈 문자열을 나누면 빈 목록이 아니라 빈 글 하나가 든 목록입니다.
- **모양으로 나누기:** 공백이 몇 칸이든 하나로 보려면 `split(RegExp(r"\s+"))`를 씁니다.
- **글이 아니어도 이어집니다:** `join`은 숫자 목록에도 됩니다. 값을 알아서 글로 바꿉니다. 괄호를 비우면 사이에 아무것도 넣지 않습니다.

```dart
void main() {
  final raw = "니켈, 리튬 ,구리";
  final parts = raw
      .split(",")
      .map((s) => s.trim())
      .toList();
  print(parts);
  print("a,,b".split(",").length);
  print([2026, 12, 25].join("-"));
}
```

```text
[니켈, 리튬, 구리]
3
2026-12-25
```

## 눈여겨볼 차이

- **Python만 거꾸로입니다:** 잇는 문자열이 앞에 오고 목록을 넘깁니다. JavaScript와 Dart는 목록에 `join`을 붙입니다.
- **Kotlin의 이름:** `join`이 아니라 `joinToString`입니다. 아무것도 넘기지 않으면 쉼표와 빈칸으로 잇습니다.
- **Go는 함수로:** 문자열에 메서드가 없어서 `strings` 꾸러미의 함수에 목록과 잇는 말을 차례로 넘깁니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `.join(" / ")`
- 보기: `.toString(" / ")`
- 보기: `.concat(" / ")`

### 빈칸 Go

- 보기: `parts.Join(" / ")`
- 보기: `strings.Join(" / ", parts)`
- 보기: `join(parts, " / ")`

### 출력 JavaScript

```javascript
console.log("a,,b".split(",").length);
```

- 답: `3`
- 보기: `2`
- 보기: `1`
- 보기: `오류`
- 풀이: 쉼표 사이의 빈 문자열도 한 칸으로 셉니다.
