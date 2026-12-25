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

### 자세히

- **읽는 법:** `lambda n: n * 2`는 `n`을 받아 `n * 2`를 돌려주는 함수입니다. `return`은 적지 않습니다. `apply`는 그 함수를 `f`로 받아 `f(n)`으로 부릅니다.
- **괄호가 있고 없고:** `f`는 함수 자체이고 `f(n)`은 부른 결과입니다. 넘길 때는 괄호를 붙이지 않습니다.
- **이미 있는 함수 넘기기:** `apply(-3, abs)`나 `key=len`처럼 이름만 적습니다. `lambda x: abs(x)`로 다시 감쌀 필요가 없습니다.
- **어디에 쓰나:** `sorted`, `max`, `min`의 `key`에 잠깐 쓸 때 어울립니다. 이름을 붙여 두고두고 쓸 함수는 `def`로 만듭니다.
- **함수를 담은 사전:** 함수도 값이라 사전에 담아 두고 골라 부를 수 있습니다.

```python
def won(n):
    return f"{n * 1300}원"

def dollar(n):
    return f"{n}달러"

show = {"원": won, "달러": dollar}
print(show["원"](15))
print(max(["구리", "철광석"], key=len))
```

```text
19500원
철광석
```

## JavaScript

```javascript
function apply(n, f) {
  return f(n);
}

console.log(apply(15, (n) => n * 2));
```

- 핵심: `console.log(apply(15, (n) => n * 2));`
- 가릴 곳: `(n) => n * 2`

### 자세히

- **읽는 법:** `apply`의 둘째 인자 `f`에는 숫자가 아니라 함수가 들어옵니다. `(n) => n * 2`가 그 함수이고, 안에서 `f(n)`이라고 괄호를 붙일 때 비로소 실행됩니다.
- **화살표 함수의 꼴:** 인자가 없으면 `() => 식`, 여럿이면 `(a, b) => 식`입니다. 여러 줄이면 중괄호로 감싸고 `return`을 적습니다.
- **이름만 넘깁니다:** 만들어 둔 함수를 넘길 때는 `apply(15, half)`처럼 괄호를 빼고 적습니다. `half()`라고 적으면 그 자리에서 실행한 결과가 넘어갑니다.
- **함수도 담깁니다:** 변수, 배열, 객체 어디에나 넣을 수 있습니다. 이름으로 골라 부르는 표를 만들 때 좋습니다.

```javascript
const half = (n) => n / 2;
const steps = [half, (n) => n + 1];
let v = 15;
for (const step of steps) {
  v = step(v);
}
console.log(v);
```

```text
8.5
```

## Kotlin

```kotlin
fun apply(n: Int, f: (Int) -> Int) = f(n)

fun main() {
    println(apply(15) { n -> n * 2 })
}
```

- 핵심: `println(apply(15) { n -> n * 2 })`
- 가릴 곳: `{ n -> n * 2 }`

### 자세히

- **읽는 법:** `f: (Int) -> Int`는 ‘정수를 받아 정수를 돌려주는 함수’라는 타입입니다. 안에서는 `f(n)`으로 부릅니다. `{ n -> n * 2 }`가 넘기는 함수이며, 이런 이름 없는 함수를 람다라고 합니다.
- **변수에 담기:** `val twice: (Int) -> Int = { it * 2 }`처럼 담아 두고 `twice(15)`로 부릅니다. 타입을 앞에 적지 않으면 `{ n: Int -> n * 2 }`처럼 안에 적습니다.
- **이미 있는 함수 넘기기:** 이름 앞에 `::`를 붙입니다. `fun half(n: Int) = n / 2`가 있으면 `apply(15, ::half)`로 넘깁니다. 괄호를 붙인 `half()`는 부르는 것이라 다릅니다.
- **타입 읽는 연습:** `() -> Unit`은 받는 것도 돌려주는 것도 없는 함수입니다. `(String, Int) -> Boolean`은 둘을 받아 참·거짓을 돌려줍니다.

```kotlin
fun half(n: Int) = n / 2

fun main() {
    val twice: (Int) -> Int = { it * 2 }
    println(twice(15))
    val nums = listOf(10, 20)
    println(nums.map(::half))
    println(nums.map(twice))
}
```

```text
30
[5, 10]
[20, 40]
```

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

### 자세히

- **읽는 법:** `func(n int) int { … }`는 이름 없는 함수입니다. 그것을 `double`에 담습니다. `apply`의 `f func(int) int`는 ‘정수를 받아 정수를 돌려주는 함수’를 받는다는 뜻입니다.
- **이미 있는 함수도 넘깁니다:** 이름 뒤에 괄호를 붙이지 않으면 부르지 않고 함수 자체를 넘깁니다. `apply(15, square)`처럼 씁니다. 메서드도 `item.Label`처럼 값으로 꺼낼 수 있습니다.
- **타입에 이름 붙이기:** 같은 모양이 자꾸 나오면 `type Rule func(int) int`로 이름을 붙입니다. 인자 목록이 짧아집니다.
- **타입은 정확히 맞아야 합니다:** 받는 값과 돌려주는 값이 하나라도 다르면 넘길 수 없습니다. 저절로 맞춰 주지 않습니다.
- **비어 있으면 멈춥니다:** 함수 변수의 제로 값은 `nil`입니다. 부르면 실행 중에 멈추므로 안 넘겨도 되는 함수라면 `if f != nil`로 확인합니다.

```go
type Rule func(int) int

func addFee(n int) int { return n + 3 }

func run(n int, rules ...Rule) int {
	for _, r := range rules {
		n = r(n)
	}
	return n
}

func main() {
	half := func(n int) int { return n / 2 }
	fmt.Println(run(15, addFee, half))
}
```

```text
9
```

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

### 자세히

- **읽는 법:** `int Function(int) f`는 정수를 받아 정수를 돌려주는 함수를 `f`라는 이름으로 받는다는 뜻입니다. `(n) => n * 2`가 넘기는 함수이고, 안에서 `f(n)`으로 부릅니다.
- **여러 줄이면:** 화살표 대신 `(n) { ... return 값; }`으로 적습니다. 중괄호를 쓰면 `return`을 직접 적어야 합니다.
- **이름으로 넘기기:** 이미 만든 함수는 괄호 없이 이름만 넘깁니다. `nums.forEach(print)`에서 `print`가 그렇습니다. `print()`라고 적으면 넘기지 않고 불러 버립니다.
- **타입에 이름 붙이기:** `typedef Rule = int Function(int);`로 적어 두면 긴 타입 대신 `Rule`을 씁니다.

```dart
typedef Rule = int Function(int);

int apply(int n, Rule f) => f(n);

int half(int n) => n ~/ 2;

void main() {
  print(apply(15, half));
  print(apply(15, (n) {
    final tax = n ~/ 10;
    return n + tax;
  }));
}
```

```text
7
16
```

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
