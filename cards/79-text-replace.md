# 글에서 찾아 바꾸기

- 번호: 79
- 주제: 문자열 다루기
- 하는 일: 글에 니켈이 있는지 보고, 모두 리튬으로 바꿉니다.

## 출력

```text
true
리튬 상승, 리튬 하락
```

## Python

```python
text = "니켈 상승, 니켈 하락"
print(str("니켈" in text).lower())
print(text.replace("니켈", "리튬"))
```

- 핵심: `print(text.replace("니켈", "리튬"))`

### 자세히

- **읽는 법:** `"니켈" in text`는 글 안에 그 말이 있는지 묻습니다. `text.replace("니켈", "리튬")`은 앞의 말을 뒤의 말로 바꾼 새 글입니다. 카드의 `str(...).lower()`는 출력 모양을 `true`로 맞춘 것뿐입니다.
- **몇 번만 바꾸기:** 셋째 인자로 횟수를 줍니다. `text.replace("니켈", "리튬", 1)`은 앞의 하나만 바꿉니다.
- **지우기:** 둘째에 `""`를 넣습니다. 쉼표를 없앨 때 자주 씁니다.
- **앞뒤만 보기:** `startswith`와 `endswith`가 있습니다. 앞이나 뒤의 정해진 말을 떼려면 `removeprefix`와 `removesuffix`를 씁니다.
- **어디 있는지:** `find`는 자리를 주고 없으면 `-1`입니다. `count`는 몇 번 나오는지 셉니다.

```python
text = "니켈 상승, 니켈 하락"
print(text.count("니켈"), text.find("리튬"))
print(text.replace("니켈", "리튬", 1))
print("report.csv".removesuffix(".csv"))
print("1,234,567".replace(",", ""))
```

```text
2 -1
리튬 상승, 니켈 하락
report
1234567
```

## JavaScript

```javascript
const text = "니켈 상승, 니켈 하락";
console.log(text.includes("니켈"));
const s = text.replaceAll("니켈", "리튬");
console.log(s);
```

- 핵심: `const s = text.replaceAll("니켈", "리튬");`
- 가릴 곳: `replaceAll`

### 자세히

- **읽는 법:** `includes`는 그 글이 들어 있는지 참거짓으로 답합니다. `replaceAll`은 앞의 글을 찾아 뒤의 글로 바꾼 새 문자열을 돌려줍니다.
- **앞과 끝:** `startsWith("니켈")`과 `endsWith("하락")`은 처음과 끝만 봅니다. 자리가 필요하면 `indexOf`가 번호를, 없으면 `-1`을 줍니다.
- **모양으로 바꾸기:** `text.replace(/\d+/g, "0")`처럼 정규식을 넘기면 숫자를 모두 바꿉니다. `replaceAll`에 정규식을 넘길 때도 `g`가 꼭 있어야 합니다.
- **찾은 값으로 계산하기:** 둘째 자리에 함수를 넘기면 찾은 글이 들어오고, 돌려준 값으로 바뀝니다.
- **`$`는 특별합니다:** 바꿀 글에 `$&`라고 적으면 찾은 글이 들어갑니다. `$` 글자 자체를 넣으려면 `$$`로 두 번 적습니다.

```javascript
const text = "니켈 15, 구리 9";
console.log(text.endsWith("9"));
const up = text.replace(/\d+/g, (s) =>
  Number(s) + 1,
);
console.log(up);
console.log(text.replace("니켈", "<$&>"));
```

```text
true
니켈 16, 구리 10
<니켈> 15, 구리 9
```

## Kotlin

```kotlin
fun main() {
    val text = "니켈 상승, 니켈 하락"
    println("니켈" in text)
    println(text.replace("니켈", "리튬"))
}
```

- 핵심: `println(text.replace("니켈", "리튬"))`
- 가릴 곳: `replace`

### 자세히

- **읽는 법:** `"니켈" in text`는 글 안에 그 말이 있으면 `true`입니다. `text.contains("니켈")`과 같습니다. `replace`의 첫째는 찾을 말, 둘째는 바꿀 말입니다. 빈 문자열로 바꾸면 지우는 셈입니다.
- **대소문자 무시하기:** `text.contains("lme", ignoreCase = true)`처럼 적습니다. `replace`와 `startsWith`도 같은 인자를 받습니다.
- **앞과 뒤 보기:** `startsWith("니켈")`, `endsWith("하락")`이 있습니다. 앞뒤에 붙은 말을 떼려면 `removePrefix`와 `removeSuffix`를 씁니다. 없으면 그대로 돌려줍니다.
- **첫 하나만:** `replaceFirst("니켈", "리튬")`입니다.
- **모양으로 바꾸기:** 첫째 자리에 `Regex`를 넘기면 모양에 맞는 곳을 모두 바꿉니다. 문자열로 넘긴 `"."`은 점 글자일 뿐입니다.

```kotlin
fun main() {
    val text = "LME 니켈 15,300"
    println(text.contains("lme", true))
    println(text.removePrefix("LME "))
    println(text.replace(",", ""))
    val digit = Regex("""\d""")
    println(text.replace(digit, "#"))
}
```

```text
true
니켈 15,300
LME 니켈 15300
LME 니켈 ##,###
```

## Go

```go
package main

import (
	"fmt"
	"strings"
)

func main() {
	s, old := "니켈 상승, 니켈 하락", "니켈"
	fmt.Println(strings.Contains(s, old))
	s = strings.ReplaceAll(s, old, "리튬")
	fmt.Println(s)
}
```

- 핵심: `s = strings.ReplaceAll(s, old, "리튬")`
- 가릴 곳: `ReplaceAll`

### 자세히

- **읽는 법:** `strings.Contains(s, old)`는 `s` 안에 `old`가 있는지 묻습니다. `strings.ReplaceAll(s, old, "리튬")`은 글, 찾을 말, 바꿀 말 차례입니다. 결과를 `s`에 다시 담습니다.
- **몇 개만 바꾸기:** `strings.Replace(s, old, new, 1)`은 앞에서부터 한 개만 바꿉니다. 마지막 숫자가 개수입니다. `-1`이면 모두입니다.
- **앞과 뒤만 보기:** `HasPrefix`, `HasSuffix`는 그 말로 시작하는지, 끝나는지 묻습니다. `TrimPrefix`, `TrimSuffix`는 있으면 떼고 없으면 그대로 둡니다.
- **여러 가지를 한꺼번에:** `strings.NewReplacer("니켈", "Ni", "리튬", "Li")`로 짝을 정해 두고 `.Replace(s)`를 부릅니다. 한 번에 훑으므로 바뀐 말이 또 바뀌지 않습니다.
- **대소문자:** 모두 정확히 같은 글자만 찾습니다. 대소문자를 가리지 않으려면 양쪽을 `strings.ToLower`로 맞춘 뒤 찾습니다.

```go
import "strings"

func main() {
	r := strings.NewReplacer(
		"니켈", "Ni", "리튬", "Li")
	fmt.Println(r.Replace("니켈과 리튬"))

	f, end := "price.csv", ".csv"
	fmt.Println(strings.HasSuffix(f, end))
	fmt.Println(strings.TrimSuffix(f, end))
}
```

```text
Ni과 Li
true
price
```

## Dart

```dart
void main() {
  final text = "니켈 상승, 니켈 하락";
  print(text.contains("니켈"));
  print(text.replaceAll("니켈", "리튬"));
}
```

- 핵심: `print(text.replaceAll("니켈", "리튬"));`
- 가릴 곳: `replaceAll`

### 자세히

- **읽는 법:** `contains`는 글이 들어 있는지를 참·거짓으로, `replaceAll`은 앞의 글을 모두 뒤의 글로 바꾼 새 문자열로 답합니다.
- **하나만 바꾸기:** `replaceFirst("니켈", "리튬")`은 처음 것만 바꿉니다. 셋째 인자로 찾기 시작할 자리를 줄 수 있습니다.
- **처음과 끝 보기:** `startsWith`와 `endsWith`가 있습니다. 자리를 알고 싶으면 `indexOf`이고, 없으면 `-1`입니다.
- **대소문자를 가립니다:** 가리지 않으려면 `RegExp("ni", caseSensitive: false)`를 넘기거나, 양쪽을 `toLowerCase()`로 맞춥니다.
- **찾은 글을 보고 바꾸기:** `replaceAllMapped`는 맞은 글을 함수로 넘겨줍니다. 숫자마다 단위를 붙이는 일에 씁니다.

```dart
void main() {
  final text = "Ni 98, ni 105";
  final ni = RegExp(
    "ni",
    caseSensitive: false,
  );
  print(text.replaceAll(ni, "니켈"));
  print(text.replaceFirst("98", "99"));
  print(text.replaceAllMapped(
    RegExp(r"\d+"),
    (m) => "${m[0]}달러",
  ));
}
```

```text
니켈 98, 니켈 105
Ni 99, ni 105
Ni 98달러, ni 105달러
```

## 눈여겨볼 차이

- **JavaScript의 `replace`:** 첫 번째 하나만 바꿉니다. 모두 바꾸려면 `replaceAll`입니다. Python과 Kotlin의 `replace`는 모두 바꿉니다.
- **원래 글은 그대로입니다:** 다섯 언어 모두 바뀐 새 글을 돌려줍니다. 결과를 담지 않으면 아무 일도 없던 것과 같습니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `replace`
- 보기: `replaceEvery`
- 보기: `swap`

### 빈칸 Dart

- 보기: `replaceFirst`
- 보기: `replace`
- 보기: `substitute`

### 출력 Python

```python
text = "니켈"
text.replace("니켈", "리튬")
print(text)
```

- 답: `니켈`
- 보기: `리튬`
- 보기: `None`
- 보기: `오류`
- 풀이: 문자열은 바뀌지 않습니다. `replace`가 돌려준 새 글을 담지 않았으므로 그대로입니다.
