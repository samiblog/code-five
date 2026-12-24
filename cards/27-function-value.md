# 함수를 값으로 넘기기

- 번호: 27
- 주제: 함수와 흐름
- 하는 일: 두 배로 만드는 이름 없는 함수를 넘겨서 15에 씁니다.

## 출력

```text
30
```

## Python

```python
def apply(n, f):
    return f(n)

print(apply(15, lambda n: n * 2))
```

- 핵심: `print(apply(15, lambda n: n * 2))`

## JavaScript

```javascript
function apply(n, f) {
  return f(n);
}

console.log(apply(15, (n) => n * 2));
```

- 핵심: `console.log(apply(15, (n) => n * 2));`
- 가릴 곳: `(n) => n * 2`

## Kotlin

```kotlin
fun apply(n: Int, f: (Int) -> Int) = f(n)

fun main() {
    println(apply(15) { n -> n * 2 })
}
```

- 핵심: `println(apply(15) { n -> n * 2 })`
- 가릴 곳: `{ n -> n * 2 }`

## Go

```go
package main

import "fmt"

func apply(n int, f func(int) int) int {
	return f(n)
}

func main() {
	double := func(n int) int {
		return n * 2
	}
	fmt.Println(apply(15, double))
}
```

- 핵심: `double := func(n int) int {`
- 가릴 곳: `func(n int) int`
- 없음: `=>` 같은 짧은 문법이 없습니다. `func`에 받는 타입과 돌려주는 타입을 모두 적습니다.

## Dart

```dart
int apply(int n, int Function(int) f) =>
    f(n);

void main() {
  print(apply(15, (n) => n * 2));
}
```

- 핵심: `print(apply(15, (n) => n * 2));`
- 가릴 곳: `(n) => n * 2`

## 눈여겨볼 차이

- **모양:** Python은 `lambda n: 식`, JavaScript와 Dart는 `(n) => 식`, Kotlin은 `{ n -> 식 }`입니다.
- **Kotlin의 괄호 밖 함수:** 마지막 인자가 함수면 소괄호 밖으로 빼서 적을 수 있습니다.
- **Python의 `lambda`:** 식 하나만 담습니다. 여러 줄이 필요하면 `def`로 이름을 붙여 만듭니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `(n) -> n * 2`
- 보기: `lambda n: n * 2`
- 보기: `{ n -> n * 2 }`

### 빈칸 Kotlin

- 보기: `(n) => n * 2`
- 보기: `{ n => n * 2 }`
- 보기: `(n) -> n * 2`

### 없는 언어

- 물음: 이름 없는 함수를 짧게 적는 문법이 없는 언어는?

### 출력 JavaScript

```javascript
const twice = (n) => { n * 2 };
console.log(twice(1));
```

- 답: `undefined`
- 보기: `2`
- 보기: `1`
- 보기: `오류`
- 풀이: 화살표 뒤에 `{ }`를 쓰면 `return`이 있어야 값을 돌려줍니다.
