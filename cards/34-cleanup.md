# 끝나면 꼭 정리하기

- 번호: 34
- 주제: 실패 다루기
- 하는 일: 중간에 돌아가도 정리하는 코드가 꼭 실행되게 합니다.

## 출력

```text
시작
정리
끝
```

## Python

```python
def work():
    try:
        print("시작")
        return
    finally:
        print("정리")

work()
print("끝")
```

- 핵심: `finally:`

## JavaScript

```javascript
function work() {
  try {
    console.log("시작");
    return;
  } finally {
    console.log("정리");
  }
}

work();
console.log("끝");
```

- 핵심: `} finally {`
- 가릴 곳: `finally`

## Kotlin

```kotlin
fun work() {
    try {
        println("시작")
        return
    } finally {
        println("정리")
    }
}

fun main() {
    work()
    println("끝")
}
```

- 핵심: `} finally {`
- 가릴 곳: `finally`

## Go

```go
package main

import "fmt"

func work() {
	defer fmt.Println("정리")
	fmt.Println("시작")
}

func main() {
	work()
	fmt.Println("끝")
}
```

- 핵심: `defer fmt.Println("정리")`
- 가릴 곳: `defer`
- 없음: `try`와 `finally`가 없습니다. `defer`를 붙인 줄이 함수가 끝날 때 실행됩니다.

## Dart

```dart
void work() {
  try {
    print("시작");
    return;
  } finally {
    print("정리");
  }
}

void main() {
  work();
  print("끝");
}
```

- 핵심: `} finally {`
- 가릴 곳: `finally`

## 눈여겨볼 차이

- **Go의 `defer`:** 정리하는 코드를 여는 코드 바로 옆에 적습니다. 여러 개면 나중에 적은 것부터 실행됩니다.
- **파일을 닫을 때:** Python은 `with`, Kotlin은 `use`가 끝나면 저절로 닫아 줍니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `catch`
- 보기: `defer`
- 보기: `ensure`

### 빈칸 Go

- 보기: `go`
- 보기: `finally`
- 보기: `return`

### 없는 언어

- 물음: `finally`가 없어 `defer`로 정리하는 언어는?

### 출력 Go

```go
func main() {
	defer fmt.Print(1)
	defer fmt.Print(2)
	defer fmt.Print(3)
}
```

- 답: `321`
- 보기: `123`
- 보기: `1`
- 보기: `3`
- 풀이: `defer`는 쌓였다가 나중에 적은 것부터 실행됩니다.
