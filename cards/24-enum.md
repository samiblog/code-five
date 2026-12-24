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
