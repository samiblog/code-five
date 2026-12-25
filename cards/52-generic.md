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

### 자세히

- **읽는 법:** 이름 뒤의 `[T]`는 ‘어떤 타입을 `T`라고 부르겠다’는 말입니다. `list[T]`를 받아 `T`를 돌려주므로, 정수 목록을 넘기면 결과도 정수라고 검사 도구가 압니다.
- **`Any`와 다른 점:** `Any`는 타입을 따지지 말라는 뜻입니다. `T`는 들어온 타입과 나가는 타입을 이어 줍니다.
- **타입을 좁히기:** `[T: (int, float)]`는 둘 가운데 하나, `[T: Item]`은 `Item`과 그 자식만 된다는 뜻입니다.
- **클래스에도:** `class Box[T]:`처럼 적습니다. `Box[int]`처럼 담을 타입을 밝혀 씁니다.
- **버전:** 이 문법은 Python 3.12부터 됩니다. 그전 코드는 `T = TypeVar("T")`를 먼저 적고 씁니다.

```python
class Box[T]:
    def __init__(self, items: list[T]):
        self.items = items

    def first(self) -> T | None:
        if self.items:
            return self.items[0]
        return None

print(Box([105, 98]).first())
empty: Box[str] = Box([])
print(empty.first())
```

```text
105
None
```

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

### 자세히

- **읽는 법:** `items`에 타입을 적지 않으므로 숫자 배열도 글자 배열도 들어옵니다. `at(-1)`이 되는 값이면 무엇이든 통합니다. 문자열을 넘겨도 마지막 글자가 나옵니다.
- **스스로 확인하기:** 배열만 받아야 하면 `Array.isArray(items)`로 확인하고, 아니면 `TypeError`를 던집니다. 잘못이 난 자리와 드러나는 자리가 가까워집니다.
- **주석으로 타입 적기:** 함수 위 주석에 `@param {number[]} items`처럼 적으면 VS Code 같은 편집기가 읽고 도와줍니다. 실행에는 영향이 없습니다.
- **타입이 꼭 필요하면:** TypeScript에서는 `function last<T>(items: T[])`처럼 타입 인자를 적습니다. 검사를 마치면 타입을 지운 JavaScript로 실행합니다.

```javascript
/** @param {unknown[]} items */
function last(items) {
  if (!Array.isArray(items)) {
    throw new TypeError("배열이 필요함");
  }
  return items.at(-1);
}

console.log(last(["철광석", "니켈"]));
try {
  last("니켈");
} catch (e) {
  console.log(e.message);
}
```

```text
니켈
배열이 필요함
```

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

### 자세히

- **읽는 법:** `fun <T>`는 ‘아직 정하지 않은 타입을 `T`라 부르겠다’는 말입니다. `List<T>`를 받아 `T`를 돌려주므로, 정수 목록을 넘기면 정수가, 문자열 목록을 넘기면 문자열이 나옵니다. 컴파일러가 부를 때마다 `T`를 알아냅니다.
- **`Any`로 받는 것과 다릅니다:** `List<Any>`를 받아 `Any`를 돌려주면 결과가 무슨 타입인지 잊힙니다. `T`를 쓰면 `last(listOf(105)) + 1`처럼 바로 계산할 수 있습니다.
- **조건 붙이기:** `fun <T : Comparable<T>> biggest(…)`는 서로 견줄 수 있는 타입만 받습니다. 조건이 없으면 `T`에는 `null`도 올 수 있고, 막으려면 `<T : Any>`라고 적습니다.
- **클래스에도 씁니다:** `class Box<T>(val value: T)`로 만들고 `Box(15)`라고 부르면 `Box<Int>`가 됩니다.

```kotlin
class Box<T>(val value: T)

fun <T : Comparable<T>> big(a: T, b: T): T =
    if (a > b) a else b

fun main() {
    println(big(98, 105))
    println(big("니켈", "리튬"))
    println(Box(15).value + 1)
}
```

```text
105
리튬
16
```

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

### 자세히

- **읽는 법:** `[T any]`는 ‘아직 정하지 않은 타입 `T`를 쓰겠다’는 말입니다. `items []T`는 `T`의 목록, 끝의 `T`는 돌려주는 타입입니다. 부를 때 넣은 값을 보고 `T`가 정해집니다.
- **조건 달기:** `any`면 담고 돌려주는 일만 됩니다. `==`로 견주려면 `comparable`, `<`로 견주려면 `cmp.Ordered`, 더하려면 `int | float64`처럼 조건을 적습니다.
- **타입에도 씁니다:** `type Stack[T any] struct { items []T }`로 만들면 `Stack[int]`, `Stack[string]`으로 씁니다. 메서드는 `func (s *Stack[T]) Push(x T)`로 적습니다. 메서드가 자기만의 타입 인자를 더 받는 것은 Go 1.27부터 됩니다.
- **비어 있는 `T`:** 돌려줄 값이 없을 때는 `var zero T`로 제로 값을 만들어 돌려줍니다. 보통 `ok`를 함께 줍니다.
- **언제 쓰나:** 타입만 다르고 코드가 똑같을 때입니다. 타입마다 하는 일이 다르면 인터페이스가 맞습니다. Go 1.18부터 있습니다.

```go
type Stack[T any] struct{ items []T }

func (s *Stack[T]) Push(x T) {
	s.items = append(s.items, x)
}
func (s *Stack[T]) Top() (T, bool) {
	var zero T
	if len(s.items) == 0 {
		return zero, false
	}
	return s.items[len(s.items)-1], true
}

func main() {
	var s Stack[string]
	s.Push("니켈")
	fmt.Println(s.Top())
}
```

```text
니켈 true
```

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

### 자세히

- **읽는 법:** 이름 뒤의 `<T>`가 ‘타입 하나를 `T`라고 부르겠다’는 선언입니다. `List<T>`를 받아 `T`를 돌려주니, 정수 목록을 넘기면 정수가 나온다고 압니다.
- **적지 않아도 됩니다:** 부를 때 `last<int>([105])`라고 적을 수도 있지만, 넘긴 값을 보고 알아서 정합니다.
- **조건 붙이기:** `<T extends num>`은 숫자 종류만 받습니다. 그래야 안에서 더하기나 비교를 할 수 있습니다.
- **클래스에도:** `class Box<T> { }`처럼 적으면 담을 타입을 만들 때 정하는 상자가 됩니다. `List<int>`도 이런 클래스입니다.
- **`dynamic`과의 차이:** 아무거나 받기만 하면 `dynamic`도 되지만 나온 값의 타입을 잃습니다. `T`는 넣은 타입을 끝까지 기억합니다.

```dart
class Box<T> {
  final T value;
  Box(this.value);
}

T bigger<T extends num>(T a, T b) =>
    a > b ? a : b;

void main() {
  print(bigger(105, 98));
  print(bigger(1.5, 2.5));
  final box = Box("니켈");
  print(box.value.length);
}
```

```text
105
2.5
2
```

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
