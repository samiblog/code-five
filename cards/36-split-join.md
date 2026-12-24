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

## JavaScript

```javascript
const parts = "니켈,리튬,구리".split(",");
console.log(parts.length);
console.log(parts.join(" / "));
```

- 핵심: `console.log(parts.join(" / "));`
- 가릴 곳: `.join(" / ")`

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
