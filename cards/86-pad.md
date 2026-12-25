# 자리 맞춰 쓰기

- 번호: 86
- 주제: 문자열 다루기
- 하는 일: 번호를 세 자리로 맞추고, 빈자리를 0으로 채웁니다.

## 출력

```text
007
```

## Python

```python
n = 7
print(f"{n:03}")
```

- 핵심: `print(f"{n:03}")`

### 자세히

- **읽는 법:** 콜론 뒤 `03`에서 `3`은 전체 너비, 앞의 `0`은 빈자리를 채울 글자입니다. 결과는 글입니다.
- **왼쪽, 오른쪽, 가운데:** `<`, `>`, `^`로 정합니다. 숫자는 오른쪽, 글은 왼쪽이 기본입니다. `{n:*>5}`처럼 화살표 앞에 채울 글자를 적습니다.
- **소수와 함께:** `{p:8.2f}`는 전체 여덟 칸, 소수 둘째 자리입니다. 소수점도 한 칸으로 셉니다.
- **글로 된 번호:** `"7".zfill(3)`은 이미 글인 번호의 앞을 0으로 채웁니다. `rjust`와 `ljust`도 있습니다.
- **한글은 어긋납니다:** 너비를 글자 수로 세므로, 두 칸을 차지하는 한글이 섞이면 줄이 맞지 않습니다.

```python
for name, p in [("Ni", 15.5), ("Fe", 105)]:
    print(f"{name:<4}|{p:>8.2f}|")
print("7".zfill(3), f"{7:*>5}")
```

```text
Ni  |   15.50|
Fe  |  105.00|
007 ****7
```

## JavaScript

```javascript
const n = 7;
console.log(String(n).padStart(3, "0"));
```

- 핵심: `console.log(String(n).padStart(3, "0"));`
- 가릴 곳: `padStart(3, "0")`

### 자세히

- **읽는 법:** 숫자에는 `padStart`가 없어서 `String(n)`으로 글로 바꿉니다. `padStart(3, "0")`은 전체가 세 글자가 될 때까지 앞에 `"0"`을 채웁니다.
- **첫 숫자는 전체 길이:** 채울 개수가 아니라 다 채운 뒤의 길이입니다. 둘째를 빼면 빈칸으로 채웁니다.
- **숫자는 오른쪽에 맞추기:** 표를 찍을 때 이름은 `padEnd`로 왼쪽에, 숫자는 `padStart`로 오른쪽에 맞추면 자릿수가 나란해집니다.
- **한글은 어긋납니다:** 글자 수만 셉니다. 한글은 화면에서 영문의 두 배쯤 넓어, 한글과 영문이 섞이면 줄이 맞지 않습니다. 화면에 보일 표라면 `console.table`이나 HTML 표를 씁니다.

```javascript
const rows = [["Ni", 15.5], ["Cu", 105]];
for (const [name, price] of rows) {
  const left = name.padEnd(5, ".");
  const num = price.toFixed(1).padStart(7);
  console.log(left + num);
}
```

```text
Ni...   15.5
Cu...  105.0
```

## Kotlin

```kotlin
fun main() {
    val n = 7
    println(n.toString().padStart(3, '0'))
}
```

- 핵심: `println(n.toString().padStart(3, '0'))`
- 가릴 곳: `padStart(3, '0')`

### 자세히

- **읽는 법:** `n.toString()`이 숫자를 글로 바꾸고, `padStart(3, '0')`이 모두 세 글자가 되도록 앞을 `'0'`으로 채웁니다. 첫 숫자는 채울 개수가 아니라 채운 뒤의 전체 길이입니다.
- **빈칸으로 채우기:** 둘째 인자를 빼면 빈칸을 씁니다. 숫자를 오른쪽에 맞춰 줄 세울 때 `padStart(6)`, 이름을 왼쪽에 맞출 때 `padEnd(6)`입니다.
- **한글은 줄이 어긋날 수 있습니다:** 글자 수로 세므로, 한 글자가 두 칸을 차지하는 한글과 영어를 섞으면 화면에서 줄이 맞지 않습니다.
- **숫자만이라면:** `"%03d".format(n)`도 같은 결과입니다. 소수 자리까지 맞출 때는 이쪽이 편합니다.

```kotlin
fun main() {
    val rows = listOf(
        "Ni" to 15300, "Li" to 980,
    )
    for ((name, p) in rows) {
        val left = name.padEnd(4, '.')
        val right = p.toString().padStart(6)
        println(left + right)
    }
    println("%03d".format(7))
}
```

```text
Ni.. 15300
Li..   980
007
```

## Go

```go
package main

import "fmt"

func main() {
	n := 7
	fmt.Printf("%03d\n", n)
}
```

- 핵심: `fmt.Printf("%03d\n", n)`
- 가릴 곳: `%03d`

### 자세히

- **읽는 법:** `%03d`에서 `d`는 정수, `3`은 적어도 세 칸, `0`은 빈칸을 0으로 채우라는 뜻입니다. 0을 빼고 `%3d`로 적으면 빈칸으로 채웁니다.
- **왼쪽에 붙이기:** `%-6s`처럼 빼기 기호를 넣으면 글을 왼쪽에 붙이고 뒤를 채웁니다. 표를 찍을 때 이름은 `%-6s`, 숫자는 `%6d`로 짝지으면 줄이 맞습니다.
- **소수에도:** `%08.2f`는 점과 소수까지 합쳐 여덟 칸입니다. 앞자리만의 칸 수가 아닙니다.
- **칸 수를 변수로:** `%*d`에 칸 수와 값을 차례로 넘깁니다. `fmt.Printf("%*d", width, n)`입니다.
- **한글은 어긋나 보입니다:** 글자 수로 칸을 셉니다. 한글은 화면에서 두 칸을 차지하므로 영문과 섞이면 줄이 맞지 않습니다. 다른 글자로 채우려면 `strings.Repeat`으로 만들어 붙입니다.

```go
import "strings"

func main() {
	fmt.Printf("%-4s|%5d\n", "Ni", 15)
	fmt.Printf("%-4s|%5d\n", "Coal", 105)
	fmt.Printf("%08.2f\n", 15.5)

	s := "7"
	pad := strings.Repeat("*", 3-len(s))
	fmt.Println(pad + s)
}
```

```text
Ni  |   15
Coal|  105
00015.50
**7
```

## Dart

```dart
void main() {
  final n = 7;
  print(n.toString().padLeft(3, "0"));
}
```

- 핵심: `print(n.toString().padLeft(3, "0"));`
- 가릴 곳: `padLeft(3, "0")`

### 자세히

- **읽는 법:** `n.toString()`으로 글을 만든 다음 `padLeft(3, "0")`을 부릅니다. 전체 길이가 3이 되도록 왼쪽을 `"0"`으로 채웁니다.
- **채울 글자를 빼면:** 빈칸으로 채웁니다. 표처럼 줄을 맞출 때 숫자는 `padLeft`, 이름은 `padRight`를 씁니다.
- **한글은 칸이 다릅니다:** `padRight`는 글자 수로 셉니다. 한글은 화면에서 두 칸쯤 차지하므로 영문과 섞으면 줄이 어긋납니다.
- **소수와 함께:** `price.toStringAsFixed(1).padLeft(6)`처럼 자릿수를 먼저 맞추고 채웁니다.
- **날짜 만들기:** `d.month.toString().padLeft(2, "0")`이 `01` 같은 달을 만듭니다. 날짜를 직접 적을 때 자주 씁니다.

```dart
void main() {
  final items = [
    ("Ni", 15.5),
    ("Li", 120.0),
  ];
  for (final (name, price) in items) {
    final n = name.padRight(4);
    final p = price.toStringAsFixed(1);
    print("$n|${p.padLeft(6)}");
  }
}
```

```text
Ni  |  15.5
Li  | 120.0
```

## 눈여겨볼 차이

- **이름:** 앞을 채우는 메서드가 JavaScript와 Kotlin은 `padStart`, Dart는 `padLeft`입니다. 뒤를 채우려면 `padEnd`, `padRight`를 씁니다.
- **넘치면 그대로:** 이미 세 자리보다 길면 자르지 않습니다. `1234`는 `1234`입니다.
- **Kotlin의 따옴표:** 채울 글자는 문자 하나라서 작은따옴표 `'0'`으로 적습니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `padStart(3, "0")`
- 보기: `padLeft(3, '0')`
- 보기: `padEnd(3, '0')`

### 빈칸 Go

- 보기: `%3d`
- 보기: `%d03`
- 보기: `%.3f`

### 출력 JavaScript

```javascript
console.log("1234".padStart(3, "0"));
```

- 답: `1234`
- 보기: `123`
- 보기: `234`
- 보기: `01234`
- 풀이: 이미 정한 길이보다 길면 자르지 않고 그대로 둡니다.
