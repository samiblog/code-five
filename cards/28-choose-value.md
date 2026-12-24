# 조건에 따라 값 하나 고르기

- 번호: 28
- 주제: 함수와 흐름
- 하는 일: 100보다 크면 ‘높음’, 아니면 ‘낮음’을 고릅니다.

## 출력

```text
높음
```

## Python

```python
p = 105
s = "높음" if p > 100 else "낮음"
print(s)
```

- 핵심: `s = "높음" if p > 100 else "낮음"`

## JavaScript

```javascript
const p = 105;
const s = p > 100 ? "높음" : "낮음";
console.log(s);
```

- 핵심: `const s = p > 100 ? "높음" : "낮음";`
- 가릴 곳: `? "높음" : "낮음"`

## Kotlin

```kotlin
fun main() {
    val p = 105
    val s = if (p > 100) "높음" else "낮음"
    println(s)
}
```

- 핵심: `val s = if (p > 100) "높음" else "낮음"`
- 가릴 곳: `if (p > 100) "높음" else "낮음"`
- 없음: `? :`가 없습니다. `if … else`가 그대로 값이 되어 같은 일을 합니다.

## Go

```go
package main

import "fmt"

func main() {
	p := 105
	s := "낮음"
	if p > 100 {
		s = "높음"
	}
	fmt.Println(s)
}
```

- 핵심: `s = "높음"`
- 가릴 곳: `s = "높음"`
- 없음: `? :`가 없고 `if`도 값이 되지 않습니다. 먼저 한 값을 넣어 두고 조건이 맞으면 바꿉니다.

## Dart

```dart
void main() {
  final p = 105;
  final s = p > 100 ? "높음" : "낮음";
  print(s);
}
```

- 핵심: `final s = p > 100 ? "높음" : "낮음";`
- 가릴 곳: `? "높음" : "낮음"`

## 눈여겨볼 차이

- **순서:** Python은 고를 값이 먼저 오고 조건이 가운데에 옵니다. JavaScript와 Dart는 조건이 먼저입니다.
- **Kotlin의 `else`:** `if`를 값으로 쓸 때는 `else`를 뺄 수 없습니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `p > 100 ? "높음" : "낮음"`
- 보기: `"높음" if p > 100 else "낮음"`
- 보기: `if p > 100: "높음" else "낮음"`

### 빈칸 Dart

- 보기: `?: "높음", "낮음"`
- 보기: `if "높음" else "낮음"`
- 보기: `?? "높음" : "낮음"`

### 출력 Kotlin

```kotlin
fun main() {
    val x = if (3 > 5) "A" else "B"
    println(x)
}
```

- 답: `B`
- 보기: `A`
- 보기: `null`
- 보기: `오류`
- 풀이: Kotlin의 `if`는 고른 쪽의 값을 돌려줍니다.
