# 정해진 횟수 반복하기

- 번호: 10
- 주제: 함수와 흐름
- 하는 일: 0부터 2까지 세 번 출력합니다.

## 출력

```text
0
1
2
```

## Python

```python
for i in range(3):
    print(i)
```

- 핵심: `for i in range(3):`

## JavaScript

```javascript
for (let i = 0; i < 3; i++) {
  console.log(i);
}
```

- 핵심: `for (let i = 0; i < 3; i++) {`
- 가릴 곳: `let i = 0; i < 3; i++`
- 없음: 숫자 범위를 바로 도는 문법이 없습니다. 시작, 조건, 늘리기를 모두 적습니다.

## Kotlin

```kotlin
fun main() {
    for (i in 0..<3) {
        println(i)
    }
}
```

- 핵심: `for (i in 0..<3) {`
- 가릴 곳: `0..<3`

## Go

```go
package main

import "fmt"

func main() {
	for i := range 3 {
		fmt.Println(i)
	}
}
```

- 핵심: `for i := range 3 {`
- 가릴 곳: `range 3`

## Dart

```dart
void main() {
  for (var i = 0; i < 3; i++) {
    print(i);
  }
}
```

- 핵심: `for (var i = 0; i < 3; i++) {`
- 가릴 곳: `var i = 0; i < 3; i++`
- 없음: 숫자 범위를 바로 도는 문법이 없습니다. 시작, 조건, 늘리기를 모두 적습니다.

## 눈여겨볼 차이

- **끝을 넣는지:** Kotlin의 `0..<3`은 3을 빼고, `0..3`은 3까지 넣어 네 번 돕니다.
- **Go의 `range 3`:** Go 1.22부터 숫자에 바로 쓸 수 있습니다. 오래된 코드에서는 `for i := 0; i < 3; i++`로 씁니다.
- **Go의 반복문은 하나:** Go에는 `while`이 없습니다. `for 조건`이 다른 언어의 `while` 역할을 합니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `0..3`
- 보기: `0:3`
- 보기: `range(3)`

### 빈칸 Go

- 보기: `0..3`
- 보기: `in 3`
- 보기: `range 4`

### 출력 Kotlin

```kotlin
fun main() {
    println((0..3).count())
}
```

- 답: `4`
- 보기: `3`
- 보기: `2`
- 보기: `오류`
- 풀이: `0..3`은 3까지 넣어 네 개입니다. 3을 빼려면 `0..<3`을 씁니다.
