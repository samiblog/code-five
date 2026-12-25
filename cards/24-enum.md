# 정해진 값만 쓰는 타입

- 번호: 24
- 주제: 변수, 타입, 빈 값
- 하는 일: 품목을 두 가지로 정해 두고 이름표를 차례로 출력합니다.

## 출력

```text
니켈
리튬
```

## Python

```python
from enum import Enum

class Metal(Enum):
    NICKEL = "니켈"
    LITHIUM = "리튬"

for m in Metal:
    print(m.value)
```

- 핵심: `class Metal(Enum):`

### 자세히

- **읽는 법:** `class Metal(Enum):`은 `Enum`을 물려받아 정해진 값의 모음을 만듭니다. `NICKEL`이 이름, `"니켈"`이 값입니다. `m.name`과 `m.value`로 각각 읽습니다.
- **값으로 찾기:** `Metal("니켈")`은 값으로, `Metal["NICKEL"]`은 이름으로 찾습니다. 정하지 않은 값이면 `ValueError`가 나서 잘못된 입력을 거를 수 있습니다.
- **견주기:** `m is Metal.NICKEL`이나 `==`로 견줍니다. `m == "니켈"`은 거짓입니다. 글과 바로 견주고 싶으면 `StrEnum`을 씁니다. Python 3.11부터 있습니다.
- **값이 중요하지 않을 때:** `auto()`를 적으면 1부터 차례로 붙습니다.

```python
from enum import Enum, StrEnum

class Metal(Enum):
    NICKEL = "니켈"

class Port(StrEnum):
    BUSAN = "부산"

m = Metal("니켈")
print(m.name, m == "니켈")
print(Port.BUSAN == "부산", Port.BUSAN)
```

```text
NICKEL False
True 부산
```

## JavaScript

```javascript
const Metal = Object.freeze({
  NICKEL: "니켈",
  LITHIUM: "리튬",
});

for (const label of Object.values(Metal)) {
  console.log(label);
}
```

- 핵심: `const Metal = Object.freeze({`
- 가릴 곳: `Object.freeze`
- 없음: `enum`이 없습니다. 값을 담은 객체를 `Object.freeze`로 굳혀서 씁니다.

### 자세히

- **읽는 법:** 중괄호가 이름과 값을 짝지은 객체이고, `Object.freeze`가 그 객체를 바꾸지 못하게 굳힙니다. `Object.values(Metal)`은 값만 모은 배열을 줍니다.
- **쓰는 법:** 코드에서는 `"니켈"` 대신 `Metal.NICKEL`이라고 적습니다. 글자를 여기저기 적지 않으니 고칠 곳이 한 군데입니다.
- **오타가 조용합니다:** `Metal.NIKEL`처럼 잘못 적으면 오류 없이 `undefined`가 나옵니다. 받는 함수에서 `Object.values(Metal).includes(x)`로 확인하면 막을 수 있습니다.
- **굳힌 객체를 고치면:** 모듈 파일(`.mjs`)에서는 `TypeError`가 납니다. 한 겹만 굳으므로 안에 든 배열이나 객체는 따로 굳혀야 합니다.

```javascript
const Metal = Object.freeze({
  NICKEL: "니켈",
  LITHIUM: "리튬",
});
const known = Object.values(Metal);
console.log(known.includes("석탄"));
console.log(Metal.NIKEL);
try {
  Metal.NICKEL = "구리";
} catch (e) {
  console.log(e.name);
}
```

```text
false
undefined
TypeError
```

## Kotlin

```kotlin
enum class Metal(val label: String) {
    NICKEL("니켈"),
    LITHIUM("리튬"),
}

fun main() {
    for (m in Metal.entries) {
        println(m.label)
    }
}
```

- 핵심: `enum class Metal(val label: String) {`
- 가릴 곳: `enum class`

### 자세히

- **읽는 법:** `enum class Metal`은 정해 둔 값만 있는 타입을 만듭니다. `NICKEL("니켈")`이 값 하나이고, 괄호 안의 글은 `label`에 담깁니다. `Metal.entries`는 적은 순서대로 모든 값을 담은 목록입니다.
- **저절로 있는 것:** `name`은 코드에 적은 이름 그대로 `"NICKEL"`이고, `ordinal`은 0부터 센 자리입니다. 순서를 바꾸면 `ordinal`도 바뀌니 파일에는 `name`을 저장합니다.
- **글에서 찾기:** `Metal.valueOf("NICKEL")`은 이름이 같은 값을 줍니다. 없으면 예외가 납니다. 멈추지 않게 찾으려면 `entries.find { it.name == text }`를 씁니다.
- **`when`과 짝입니다:** 모든 값을 다루면 `else`가 필요 없습니다. 나중에 값을 더하면 빠진 곳을 컴파일러가 알려 줍니다.

```kotlin
enum class Metal { NICKEL, LITHIUM }

fun unit(m: Metal) = when (m) {
    Metal.NICKEL -> "톤"
    Metal.LITHIUM -> "킬로그램"
}

fun main() {
    val m = Metal.valueOf("LITHIUM")
    println("${m.name} ${m.ordinal}")
    println(unit(m))
    println(Metal.entries.size)
}
```

```text
LITHIUM 1
킬로그램
2
```

## Go

```go
package main

import "fmt"

type Metal int

const (
	Nickel Metal = iota
	Lithium
)

var labels = []string{"니켈", "리튬"}

func main() {
	for m := Nickel; m <= Lithium; m++ {
		fmt.Println(labels[m])
	}
}
```

- 핵심: `Nickel Metal = iota`
- 가릴 곳: `iota`
- 없음: `enum`이 없습니다. 새 정수 타입을 만들고 `iota`로 0부터 차례로 번호를 매깁니다.

### 자세히

- **읽는 법:** `type Metal int`는 정수를 바탕으로 한 새 타입입니다. `const` 묶음에서 `iota`는 첫 줄이 0이고 한 줄마다 1씩 커집니다. `Lithium`처럼 뒤를 비우면 윗줄의 식을 그대로 이어받아 1이 됩니다.
- **왜 새 타입을 만드나:** `Metal`을 받는 함수에 `int` 변수를 넘기면 오류가 납니다. 뜻이 다른 정수가 섞이는 것을 막아 줍니다. 다만 코드에 바로 적은 숫자 `1`은 그대로 들어갑니다.
- **이름으로 출력하기:** `String()` 메서드를 달면 `fmt.Println(m)`이 번호 대신 그 글을 보여 줍니다. 배열을 따로 찾는 것보다 자주 쓰는 방법입니다.
- **0을 비워 두기:** 값을 주지 않은 변수는 0입니다. 카드처럼 `Nickel`이 0이면 ‘정하지 않음’이 니켈로 보입니다. `iota + 1`로 1부터 시작하거나 첫 자리를 `Unknown`으로 둡니다.
- **문자열로 만들기:** `type Metal string`에 `const Nickel Metal = "니켈"`로 적어도 됩니다. 파일이나 JSON에 그대로 적기 좋습니다.

```go
type Metal int

const (
	Unknown Metal = iota
	Nickel
	Lithium
)

func (m Metal) String() string {
	return [...]string{"모름", "니켈",
		"리튬"}[m]
}

func main() {
	var m Metal
	fmt.Println(m, Lithium, int(Lithium))
}
```

```text
모름 리튬 2
```

## Dart

```dart
enum Metal {
  nickel("니켈"),
  lithium("리튬");

  final String label;
  const Metal(this.label);
}

void main() {
  for (final m in Metal.values) {
    print(m.label);
  }
}
```

- 핵심: `enum Metal {`
- 가릴 곳: `enum`

### 자세히

- **읽는 법:** `nickel("니켈")`은 값의 이름이 `nickel`이고 이름표가 `"니켈"`이라는 뜻입니다. 괄호 안의 글은 아래 생성자 `Metal(this.label)`로 들어갑니다. 값의 줄은 세미콜론으로 끝냅니다.
- **이름만 필요하면:** `enum Metal { nickel, lithium }`으로 끝납니다. 딸린 값이 있을 때만 필드와 `const` 생성자를 적습니다. 필드는 모두 `final`이어야 합니다.
- **거저 있는 것:** `Metal.nickel.name`은 글 `nickel`, `index`는 0부터 센 자리입니다. 글에서 값을 찾을 때는 `Metal.values.byName("nickel")`을 쓰고, 없는 이름이면 오류가 납니다.
- **`switch`와 잘 맞습니다:** 식으로 쓴 `switch`에서 값 하나를 빠뜨리면 실행 전에 막아 줍니다. 그래서 `_`를 두지 않는 편이 좋습니다.
- **짧게 적기:** 타입이 이미 정해진 자리에서는 `Metal.nickel`을 `.nickel`로 줄일 수 있습니다. Dart 3.10부터 됩니다.

```dart
enum Metal { nickel, lithium }

String unit(Metal m) => switch (m) {
  .nickel => "톤",
  .lithium => "킬로그램",
};

void main() {
  print(unit(.lithium));
  print(Metal.nickel.name);
  final m = Metal.values.byName("lithium");
  print(m.index);
}
```

```text
킬로그램
nickel
1
```

## 눈여겨볼 차이

- **모두 꺼내기:** Python은 그대로 돌고, Kotlin은 `entries`, Dart는 `values`로 꺼냅니다.
- **Go는 막아 주지 않습니다:** `Metal`은 이름을 붙인 정수라서 `Metal(9)`처럼 정하지 않은 값도 만들어집니다.
- **TypeScript와 다릅니다:** `enum`은 JavaScript가 아니라 TypeScript의 문법입니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `enum`
- 보기: `sealed enum`
- 보기: `class enum`

### 빈칸 Go

- 보기: `0`
- 보기: `1`
- 보기: `auto()`

### 출력 Go

```go
const (
	A = iota
	B
	C
)

func main() {
	fmt.Println(C)
}
```

- 답: `2`
- 보기: `0`
- 보기: `1`
- 보기: `오류`
- 풀이: `iota`는 0부터 시작해 한 줄마다 1씩 커집니다.
