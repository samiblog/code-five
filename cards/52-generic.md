# 어떤 타입이든 받는 함수

- 번호: 52
- 주제: 함수와 흐름
- 하는 일: 목록의 마지막 값을 돌려주는 함수를 숫자와 문자열에 함께 씁니다.

## 출력

```text
98
니켈
```

## Python

```python
def last[T](items: list[T]) -> T:
    return items[-1]

print(last([105, 98]))
print(last(["철광석", "니켈"]))
```

- 핵심: `def last[T](items: list[T]) -> T:`

## JavaScript

```javascript
function last(items) {
  return items.at(-1);
}

console.log(last([105, 98]));
console.log(last(["철광석", "니켈"]));
```

- 핵심: `function last(items) {`
- 가릴 곳: `(items)`
- 없음: 타입을 적는 문법이 없습니다. 그냥 적어도 어떤 값이든 받고, 잘못된 값은 실행해 봐야 드러납니다.

## Kotlin

```kotlin
fun <T> last(items: List<T>): T {
    return items[items.size - 1]
}

fun main() {
    println(last(listOf(105, 98)))
    println(last(listOf("철광석", "니켈")))
}
```

- 핵심: `fun <T> last(items: List<T>): T {`
- 가릴 곳: `fun <T> last`

## Go

```go
package main

import "fmt"

func last[T any](items []T) T {
	return items[len(items)-1]
}

func main() {
	fmt.Println(last([]int{105, 98}))
	names := []string{"철광석", "니켈"}
	fmt.Println(last(names))
}
```

- 핵심: `func last[T any](items []T) T {`
- 가릴 곳: `[T any]`

## Dart

```dart
T last<T>(List<T> items) {
  return items[items.length - 1];
}

void main() {
  print(last([105, 98]));
  print(last(["철광석", "니켈"]));
}
```

- 핵심: `T last<T>(List<T> items) {`
- 가릴 곳: `last<T>`

## 눈여겨볼 차이

- **`T`를 적는 자리:** Kotlin은 이름 앞에 `<T>`, Dart는 이름 뒤에 `<T>`, Python과 Go는 이름 뒤에 `[T]`입니다.
- **Go의 `any`:** 어떤 타입이든 된다는 조건입니다. Go에서는 조건을 빼고 `[T]`만 적을 수 없습니다.
- **Python은 실행할 때 막지 않습니다:** `list[T]`는 타입 검사 도구가 읽는 표시라서, 다른 값을 넘겨도 그대로 실행됩니다.

## 퀴즈

### 빈칸 Go

- 보기: `[T]`
- 보기: `<T any>`
- 보기: `<T>`

### 빈칸 Kotlin

- 보기: `fun last<T>`
- 보기: `fun [T] last`
- 보기: `<T> fun last`

### 없는 언어

- 물음: 함수에 `T` 같은 타입 이름을 적는 문법이 없는 언어는?

### 출력 Python

```python
def last[T](items: list[T]) -> T:
    return items[-1]

print(last("니켈"))
```

- 답: `켈`
- 보기: `니켈`
- 보기: `니`
- 보기: `오류`
- 풀이: 타입 표시는 실행을 막지 않습니다. 문자열도 `[-1]`로 마지막 글자를 꺼낼 수 있어 그대로 돌아갑니다.
