# 공백과 대소문자 다듬기

- 번호: 80
- 주제: 문자열 다루기
- 하는 일: 사용자가 적은 앞뒤 공백을 없애고 대문자로 맞춥니다.

## 출력

```text
[LME]
```

## Python

```python
text = "  lme "
clean = text.strip().upper()
print(f"[{clean}]")
```

- 핵심: `clean = text.strip().upper()`

### 자세히

- **읽는 법:** `text.strip()`이 앞뒤 공백을 뗀 새 글을 주고, 그 글에 바로 `.upper()`를 불러 대문자로 바꿉니다. 왼쪽부터 차례로 읽습니다.
- **공백 말고도:** `strip("[]")`처럼 뗄 글자를 넘깁니다. 이 글은 한 덩어리가 아니라 글자의 모음입니다. 그래서 `"cost.csv".strip(".csv")`는 앞의 `c`까지 떼어 `ost`가 됩니다. 덩어리를 뗄 때는 `removesuffix`를 씁니다.
- **줄바꿈도 뗍니다:** 파일에서 읽은 줄 끝의 `\n`도 `strip()`으로 없어집니다.
- **대소문자 없이 견주기:** 양쪽을 `lower()`로 맞춘 뒤 견줍니다. 여러 나라 글자에는 `casefold()`가 더 확실합니다.
- **안쪽 공백까지:** `" ".join(text.split())`은 이어진 공백을 하나로 줄입니다.

```python
print("[LME]\n".strip().strip("[]"))
print("cost.csv".strip(".csv"))
print("cost.csv".removesuffix(".csv"))
print(" ".join("  니켈   현물 ".split()))
print("LME".lower() == "lme")
```

```text
LME
ost
cost
니켈 현물
True
```

## JavaScript

```javascript
const text = "  lme ";
const clean = text.trim().toUpperCase();
console.log(`[${clean}]`);
```

- 핵심: `const clean = text.trim().toUpperCase();`
- 가릴 곳: `trim().toUpperCase()`

### 자세히

- **읽는 법:** `text.trim()`이 앞뒤 빈칸을 뗀 새 글을 돌려주고, 거기에 바로 점을 찍어 `toUpperCase()`를 부릅니다. 왼쪽에서 오른쪽으로 차례로 일어납니다.
- **소문자로 견주기:** 대소문자를 가리지 않고 견줄 때는 양쪽을 `toLowerCase()`로 맞춘 뒤 `===`로 봅니다.
- **줄바꿈도 지웁니다:** `trim`은 빈칸뿐 아니라 탭과 줄바꿈도 앞뒤에서 없앱니다. 파일에서 읽은 줄을 다듬기에 좋습니다.
- **가운데 빈칸 줄이기:** `replace(/\s+/g, " ")`으로 이어진 빈칸을 하나로 줄입니다.
- **첫 글자만 대문자로:** 그런 메서드는 없어서 `s[0].toUpperCase() + s.slice(1)`로 만듭니다. 빈 글이면 `s[0]`이 `undefined`라 먼저 확인합니다.

```javascript
const raw = "\t nickel   ore \n";
const s = raw.trim().replace(/\s+/g, " ");
console.log(`[${s}]`);
const first = s[0].toUpperCase();
console.log(first + s.slice(1));
console.log("LME".toLowerCase() === "lme");
```

```text
[nickel ore]
Nickel ore
true
```

## Kotlin

```kotlin
fun main() {
    val text = "  lme "
    val clean = text.trim().uppercase()
    println("[$clean]")
}
```

- 핵심: `val clean = text.trim().uppercase()`
- 가릴 곳: `trim().uppercase()`

### 자세히

- **읽는 법:** `text.trim()`이 앞뒤 공백을 뺀 새 글을 만들고, 그 글에 다시 `uppercase()`를 부릅니다. 왼쪽부터 차례로 읽습니다. `text` 자체는 바뀌지 않으므로 결과를 `clean`에 담았습니다.
- **줄바꿈과 탭도 뺍니다:** `trim()`은 빈칸뿐 아니라 줄바꿈과 탭도 공백으로 봅니다. 다른 글자를 떼려면 `trim('[', ']')`처럼 넘깁니다.
- **소문자와 첫 글자:** `lowercase()`가 짝입니다. 첫 글자만 크게 하려면 `replaceFirstChar { it.uppercase() }`를 씁니다. 오래된 코드의 `toUpperCase()`는 이제 쓰지 않습니다.
- **견줄 때:** 대소문자를 무시하고 같은지만 보려면 바꾸지 않고 `a.equals(b, ignoreCase = true)`를 씁니다.
- **가운데 공백까지:** `replace(" ", "")`로 모두 없앱니다.

```kotlin
fun main() {
    println("[lme]".trim('[', ']'))
    val s = "nickel"
    val t = s.replaceFirstChar {
        it.uppercase()
    }
    println(t)
    println(t.equals(s, ignoreCase = true))
    println("1 050 원\n".trim().length)
}
```

```text
lme
Nickel
true
7
```

## Go

```go
package main

import (
	"fmt"
	"strings"
)

func main() {
	text := "  lme "
	clean := strings.TrimSpace(text)
	clean = strings.ToUpper(clean)
	fmt.Printf("[%s]\n", clean)
}
```

- 핵심: `clean := strings.TrimSpace(text)`
- 가릴 곳: `TrimSpace`

### 자세히

- **읽는 법:** `strings.TrimSpace(text)`는 앞뒤의 빈칸, 탭, 줄바꿈을 없앤 새 글을 줍니다. 그것을 `strings.ToUpper`로 대문자로 만듭니다. `[%s]`는 글의 앞뒤가 어디인지 보려고 대괄호를 두른 것입니다.
- **겹쳐 부르기:** `strings.ToUpper(strings.TrimSpace(text))`처럼 한 줄로 쓸 수 있습니다. 안쪽이 먼저 실행됩니다. 두 개까지는 읽을 만하고, 더 길면 줄을 나눕니다.
- **다른 글자 떼기:** `strings.Trim(s, "[]")`의 둘째 인자는 ‘이 글자들 가운데 아무거나’라는 뜻입니다. 말 하나를 통째로 뗄 때는 `TrimPrefix`와 `TrimSuffix`를 씁니다.
- **자주 틀리는 곳:** `strings.TrimRight("vcs.csv", ".csv")`는 끝에서부터 점, `c`, `s`, `v`를 보이는 대로 뗍니다. 그래서 앞의 이름까지 모두 사라지고 빈 글이 남습니다. 확장자를 뗄 때는 `TrimSuffix`입니다.
- **대소문자 없이 견주기:** `strings.EqualFold("LME", "lme")`는 참입니다. 바꾸지 않고 바로 견줍니다.

```go
import "strings"

func main() {
	fmt.Println(strings.Trim("[LME]", "[]"))
	f := "vcs.csv"
	bad := strings.TrimRight(f, ".csv")
	good := strings.TrimSuffix(f, ".csv")
	fmt.Printf("%q %q\n", bad, good)
}
```

```text
LME
"" "vcs"
```

## Dart

```dart
void main() {
  final text = "  lme ";
  final clean = text.trim().toUpperCase();
  print("[$clean]");
}
```

- 핵심: `final clean = text.trim().toUpperCase();`
- 가릴 곳: `trim().toUpperCase()`

### 자세히

- **읽는 법:** `text.trim()`이 앞뒤 공백을 뗀 새 글을 주고, 그 결과에 이어서 `.toUpperCase()`를 부릅니다. 왼쪽부터 차례로 실행됩니다.
- **줄바꿈과 탭도 뗍니다:** `trim`은 빈칸뿐 아니라 줄바꿈과 탭도 없앱니다. 파일에서 읽은 줄을 다듬을 때 씁니다.
- **가운데 공백 줄이기:** `replaceAll(RegExp(r"\s+"), " ")`으로 여러 칸을 한 칸으로 만듭니다.
- **견줄 때는 한쪽으로:** 대소문자가 섞인 글은 양쪽 모두 `toLowerCase()`를 한 뒤 `==`로 봅니다. 그런 비교를 따로 해 주는 메서드는 없습니다.
- **첫 글자만 크게:** 기본 메서드가 없습니다. `s[0].toUpperCase() + s.substring(1)`로 만들고, 빈 글이면 오류가 나니 먼저 확인합니다.

```dart
void main() {
  final raw = "\tnickel   ore \n";
  final s = raw
      .trim()
      .replaceAll(RegExp(r"\s+"), " ");
  print("[$s]");
  final first = s[0].toUpperCase();
  print(first + s.substring(1));
  print("LME".toLowerCase() == "lme");
}
```

```text
[nickel ore]
Nickel ore
true
```

## 눈여겨볼 차이

- **Python만 `strip`:** 나머지는 `trim`입니다. 한쪽만 다듬을 때는 Python `lstrip`, JavaScript `trimStart`, Kotlin `trimStart`, Dart `trimLeft`, Go `strings.TrimLeft`입니다.
- **가운데 공백은 남습니다:** 앞뒤만 다듬습니다.
- **이어 부르기:** Go는 문자열에 메서드가 없어서 점으로 이어 부르지 못하고, 함수를 차례로 부릅니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `strip().upper()`
- 보기: `trim().upper()`
- 보기: `trim.uppercase`

### 빈칸 Go

- 보기: `Trim`
- 보기: `Strip`
- 보기: `TrimLeft`

### 출력 Kotlin

```kotlin
fun main() {
    println(" ab cd ".trim().length)
}
```

- 답: `5`
- 보기: `3`
- 보기: `7`
- 보기: `4`
- 풀이: 앞뒤 공백 두 칸이 사라지고, 가운데 공백은 남아 다섯 글자입니다.
