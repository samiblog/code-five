# 여러 줄 문자열

- 번호: 39
- 주제: 문자열 다루기
- 하는 일: 두 줄짜리 글을 코드에 그대로 적습니다.

## 출력

```text
철광석
원료탄
```

## Python

```python
text = """철광석
원료탄"""
print(text)
```

- 핵심: `text = """철광석`

## JavaScript

```javascript
const text = `철광석
원료탄`;
console.log(text);
```

- 핵심: `` const text = `철광석 ``
- 가릴 곳: `` `철광석 ``

## Kotlin

```kotlin
fun main() {
    val text = """
        철광석
        원료탄
    """.trimIndent()
    println(text)
}
```

- 핵심: `""".trimIndent()`
- 가릴 곳: `trimIndent()`

## Go

```go
package main

import "fmt"

func main() {
	text := `철광석
원료탄`
	fmt.Println(text)
}
```

- 핵심: `` text := `철광석 ``
- 가릴 곳: `` `철광석 ``

## Dart

```dart
void main() {
  final text = """철광석
원료탄""";
  print(text);
}
```

- 핵심: `final text = """철광석`
- 가릴 곳: `"""철광석`

## 눈여겨볼 차이

- **감싸는 기호:** Python, Kotlin, Dart는 따옴표 세 개, JavaScript와 Go는 백틱입니다.
- **들여쓰기도 글입니다:** 앞에 둔 빈칸까지 문자열에 들어갑니다. Kotlin은 `trimIndent()`로 공통 들여쓰기를 지웁니다.
- **Go의 백틱:** 안에서는 `\n`도 줄바꿈이 아니라 글자 두 개입니다. 값을 끼워 넣을 수도 없습니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `trim()`
- 보기: `strip()`
- 보기: `dedent()`

### 출력 Go

```go
func main() {
	fmt.Println(`a\nb`)
}
```

- 답: `a\nb`
- 보기: `ab`
- 보기: `a b`
- 보기: `오류`
- 풀이: 백틱 안의 `\n`은 줄바꿈이 되지 않고 글자 그대로 나옵니다.

### 출력 JavaScript

```javascript
const text = `a
  b`;
console.log(text.length);
```

- 답: `5`
- 보기: `4`
- 보기: `3`
- 보기: `오류`
- 풀이: 백틱 안의 줄바꿈과 앞 빈칸도 글자로 셉니다. a, 줄바꿈, 빈칸 둘, b까지 다섯입니다.
