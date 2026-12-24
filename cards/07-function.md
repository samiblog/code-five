# 함수 만들기

- 번호: 7
- 주제: 함수와 흐름
- 하는 일: 가격과 수량을 받아 곱한 값을 돌려줍니다.

## 출력

```text
315
```

## Python

```python
def total(price: int, count: int) -> int:
    return price * count

print(total(105, 3))
```

- 핵심: `def total(price: int, count: int) -> int:`

## JavaScript

```javascript
function total(price, count) {
  return price * count;
}

console.log(total(105, 3));
```

- 핵심: `function total(price, count) {`
- 가릴 곳: `function`

## Kotlin

```kotlin
fun total(price: Int, count: Int): Int {
    return price * count
}

fun main() {
    println(total(105, 3))
}
```

- 핵심: `fun total(price: Int, count: Int): Int {`
- 가릴 곳: `price: Int, count: Int`

## Go

```go
package main

import "fmt"

func total(price int, count int) int {
	return price * count
}

func main() {
	fmt.Println(total(105, 3))
}
```

- 핵심: `func total(price int, count int) int {`
- 가릴 곳: `price int, count int`

## Dart

```dart
int total(int price, int count) {
  return price * count;
}

void main() {
  print(total(105, 3));
}
```

- 핵심: `int total(int price, int count) {`
- 가릴 곳: `int price, int count`

## 눈여겨볼 차이

- **타입을 쓰는 자리:** Kotlin은 `이름: 타입`, Go는 `이름 타입`, Dart는 `타입 이름` 순서입니다. 돌려주는 타입은 Kotlin과 Go가 괄호 뒤에, Dart가 맨 앞에 씁니다.
- **Python의 타입:** 실행할 때 검사하지 않는 안내 표시입니다. `total("a", 3)`도 오류 없이 `aaa`를 돌려줍니다.
- **시작하는 곳:** Kotlin, Go, Dart는 `main` 함수에서 실행이 시작됩니다. Python과 JavaScript는 파일의 첫 줄부터 실행합니다.

## 퀴즈

### 빈칸 Dart

- 보기: `price: int, count: int`
- 보기: `price int, count int`
- 보기: `price: Int, count: Int`

### 빈칸 Go

- 보기: `int price, int count`
- 보기: `price: int, count: int`
- 보기: `price, count`

### 출력 Python

```python
def twice(a: int):
    return a * 2

print(twice("a"))
```

- 답: `aa`
- 보기: `오류`
- 보기: `a2`
- 보기: `NaN`
- 풀이: Python의 타입 표시는 실행을 막지 않습니다. 문자열에 2를 곱하면 두 번 이어집니다.
