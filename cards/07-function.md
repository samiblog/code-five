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

### 자세히

- **읽는 법:** `def`가 함수를 만든다는 말이고 `total`이 이름입니다. `price: int`는 인자와 그 타입 힌트, `-> int`는 돌려주는 타입입니다. 콜론 뒤에 들여 쓴 줄이 몸통입니다.
- **`return`:** 값을 돌려주고 함수를 그 자리에서 끝냅니다. `print`는 화면에 보일 뿐 값을 돌려주지 않습니다. 계산하는 함수는 `return`으로 끝냅니다.
- **이름은 안에만:** 함수 안에서 만든 변수는 밖에서 보이지 않습니다. 밖의 변수를 읽을 수는 있지만, 필요한 값은 인자로 받는 편이 알아보기 쉽습니다.
- **설명 붙이기:** 몸통 첫 줄에 문자열을 적으면 함수 설명이 됩니다. `help(total)`과 편집기가 보여 줍니다.
- **순서:** 함수는 부르기 전에 만들어져 있어야 합니다. 파일 위쪽에 만들고 아래에서 부릅니다.

```python
def total(price, count):
    """가격과 수량을 곱합니다."""
    return price * count

print(total.__doc__)
print(total(98, 2) + 4)
```

```text
가격과 수량을 곱합니다.
200
```

## JavaScript

```javascript
function total(price, count) {
  return price * count;
}

console.log(total(105, 3));
```

- 핵심: `function total(price, count) {`
- 가릴 곳: `function`

### 자세히

- **읽는 법:** `function` 뒤의 `total`이 함수 이름, 소괄호 안이 받을 값의 이름입니다. 중괄호 안이 할 일이고, `return` 뒤의 값이 부른 자리로 돌아갑니다.
- **`return`이 없으면:** 함수는 `undefined`를 돌려줍니다. 또 `return` 바로 뒤에서 줄을 바꾸면 그 자리에서 끝난 것으로 읽어, 다음 줄의 값이 버려집니다.
- **개수를 검사하지 않습니다:** 적게 넘기면 빠진 자리에 `undefined`가 들어가고, 많이 넘기면 남는 것은 버립니다. `total(105)`는 오류 대신 `NaN`이 됩니다.
- **부르는 자리:** `function`으로 만든 함수는 만든 곳보다 위에서도 부를 수 있습니다. `const`에 담은 함수는 그 줄이 지난 뒤에만 부를 수 있습니다.

```javascript
console.log(total(105, 3));
console.log(total(105));

function total(price, count) {
  return price * count;
}
```

```text
315
NaN
```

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

### 자세히

- **읽는 법:** `fun`은 함수를 만드는 말이고 `total`이 이름입니다. `price: Int`는 ‘정수를 받아 `price`라 부른다’는 뜻이고, 괄호 뒤의 `: Int`는 돌려주는 타입입니다. 값은 `return`으로 돌려줍니다.
- **한 줄 함수:** 몸통이 식 하나면 `= 식`으로 적습니다. `fun total(price: Int, count: Int) = price * count`가 카드의 함수와 같습니다. 이때는 돌려주는 타입을 빼도 컴파일러가 알아냅니다.
- **돌려줄 값이 없을 때:** 중괄호 몸통에 돌려주는 타입을 적지 않으면 `Unit`이 됩니다. ‘쓸 값이 없다’는 뜻의 타입입니다. 그래서 중괄호 몸통에서 값을 돌려주려면 타입을 꼭 적어야 합니다.
- **받은 값은 바꿀 수 없습니다:** 인자는 `val`과 같아서 함수 안에서 `price = 0`이라고 쓸 수 없습니다. 바꾼 값이 필요하면 새 이름을 만듭니다.

```kotlin
fun total(price: Int, count: Int) =
    price * count

fun report(name: String, count: Int) {
    val sum = total(105, count)
    println("$name $sum")
}

fun main() {
    report("철광석", 3)
}
```

```text
철광석 315
```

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

### 자세히

- **읽는 법:** `func` 뒤에 이름, 괄호 안에 받는 값, 괄호 뒤에 돌려주는 타입이 옵니다. `price int`는 ‘정수 `price`’라는 뜻입니다. 마지막 `int`가 돌려주는 타입입니다.
- **같은 타입은 한 번만:** 이어진 인자의 타입이 같으면 `func total(price, count int) int`처럼 뒤에 한 번만 적습니다.
- **돌려줄 것이 없으면:** 괄호 뒤를 비웁니다. 중간에 끝내고 싶으면 `return`만 적습니다.
- **빠진 `return`은 오류:** 돌려주는 타입을 적었는데 어떤 길에서든 `return` 없이 끝나면 `missing return` 오류가 납니다.
- **첫 글자:** `total`처럼 소문자로 시작하면 같은 꾸러미 안에서만 부릅니다. 다른 꾸러미에 내놓으려면 `Total`로 짓습니다. 함수끼리의 순서는 상관없어서 `main` 아래에 적어도 됩니다.

```go
func main() {
	report("니켈", 15, 3)
	report("리튬", 9, 0)
}

func report(name string, price, tons int) {
	if tons == 0 {
		fmt.Println(name, "재고 없음")
		return
	}
	fmt.Println(name, price*tons)
}
```

```text
니켈 45
리튬 재고 없음
```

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

### 자세히

- **읽는 법:** 맨 앞 `int`는 돌려주는 값의 타입, `total`은 이름입니다. 괄호 안에는 받을 값을 `타입 이름`으로 적습니다. `return` 뒤의 값이 부른 자리로 돌아갑니다.
- **돌려줄 것이 없으면 `void`:** 출력만 하는 함수는 앞에 `void`를 적습니다. 그 결과를 변수에 담아 쓰려고 하면 실행 전에 막습니다.
- **한 줄이면 화살표:** `int total(int p, int c) => p * c;`처럼 `=>` 뒤에 식 하나를 적으면 그 값을 돌려줍니다. `return`과 중괄호를 쓰지 않습니다.
- **빠뜨린 `return`:** 어떤 길로 가도 값을 돌려주어야 합니다. `if` 안에서만 `return`하고 끝나면 실행 전에 오류가 납니다.
- **순서는 상관없습니다:** 함수를 `main` 아래에 적어도 부를 수 있습니다. 함수 안에 함수를 만들 수도 있는데, 이때는 부르기 전에 적어야 합니다.

```dart
void main() {
  show(total(105, 3));
}

int total(int p, int c) => p * c;

void show(int won) {
  print("합계 $won");
}
```

```text
합계 315
```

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
