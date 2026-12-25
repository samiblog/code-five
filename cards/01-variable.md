# 변수 만들고 바꾸기

- 번호: 1
- 주제: 변수, 타입, 빈 값
- 하는 일: 가격을 100으로 두었다가 5를 더합니다.

## 출력

```text
100
105
```

## Python

```python
price = 100
print(price)
price = price + 5
print(price)
```

- 핵심: `price = 100`

### 자세히

- **읽는 법:** `price = 100`은 오른쪽 값을 만들어 왼쪽 이름에 붙입니다. `=`는 ‘같다’가 아니라 ‘붙인다’입니다. 같은지 물을 때는 `==`를 씁니다.
- **다시 넣기:** `price = price + 5`는 오른쪽을 먼저 계산하고, 나온 값을 같은 이름에 다시 붙입니다. `price += 5`로 줄여 쓸 수 있습니다. `-=`, `*=`, `/=`도 있습니다. `++`는 없습니다.
- **타입은 값에 있습니다:** 이름에는 타입이 없어서 숫자를 붙였다가 글을 붙여도 됩니다. 지금 담긴 값의 타입은 `type(price)`로 봅니다.
- **이름 짓기:** 소문자와 밑줄로 `base_price`처럼 짓는 것이 관례입니다. `list`, `sum`, `max` 같은 이름에 값을 붙이면 그 뒤로 원래 함수를 부르지 못합니다.
- **조심할 것:** 다시 넣을 때 이름을 잘못 적으면 오류 없이 새 변수가 하나 더 생깁니다.

```python
price = 100
price *= 2
print(price, type(price).__name__)
price = "미정"
print(price, type(price).__name__)
```

```text
200 int
미정 str
```

## JavaScript

```javascript
let price = 100;
console.log(price);
price = price + 5;
console.log(price);
```

- 핵심: `let price = 100;`
- 가릴 곳: `let`

### 자세히

- **읽는 법:** `let`은 새 변수를 만들겠다는 말, `price`는 이름, `=` 오른쪽이 처음 값입니다. 셋째 줄에는 `let`이 없습니다. 이미 있는 변수에 새 값을 담을 때는 이름만 적습니다.
- **짧게 쓰기:** `price = price + 5`는 `price += 5`로 줄여 씁니다. `-=`, `*=`, `/=`도 있고, 1씩 바꿀 때는 `price++`, `price--`를 씁니다.
- **두 번 만들 수 없습니다:** 같은 중괄호 안에서 `let price`를 두 번 적으면 파일 전체가 실행되지 않습니다. 값을 바꿀 때 습관처럼 `let`을 다시 붙이지 않습니다.
- **처음 값이 없으면:** `let price;`처럼 이름만 만들면 `undefined`가 담깁니다. 아직 아무것도 넣지 않았다는 값입니다.
- **옛 코드의 `var`:** 예전에 변수를 만들던 말입니다. 중괄호를 넘어 함수 전체에서 보이고 두 번 만들어도 막지 않아서, 지금은 쓰지 않습니다.

```javascript
let price;
console.log(price);
price = 100;
price += 5;
price++;
console.log(price);
```

```text
undefined
106
```

## Kotlin

```kotlin
fun main() {
    var price = 100
    println(price)
    price = price + 5
    println(price)
}
```

- 핵심: `var price = 100`
- 가릴 곳: `var`

### 자세히

- **읽는 법:** `var`는 ‘바꿀 수 있는 이름을 만든다’는 말입니다. `price`가 이름, `100`이 처음 값입니다. 바꿀 때는 `var`를 빼고 `price = price + 5`처럼 적습니다. 오른쪽을 먼저 계산해 다시 담습니다.
- **타입을 직접 적기:** `var price: Int = 100`처럼 이름 뒤에 `: 타입`을 붙입니다. 처음 값이 있으면 보통 뺍니다. 처음 값을 나중에 넣으려면 `var price: Int`처럼 타입을 꼭 적어야 합니다.
- **줄여 쓰기:** `price += 5`는 `price = price + 5`와 같고, `price++`는 1을 더합니다.
- **`var`는 두 번째 선택입니다:** 먼저 `val`로 만들고, 정말 바꿔야 할 때만 `var`로 고칩니다. 바뀌지 않는 이름이 많을수록 코드를 읽기 쉽습니다.

```kotlin
fun main() {
    var stock: Int
    stock = 100
    stock += 30
    stock++
    println(stock)
}
```

```text
131
```

## Go

```go
package main

import "fmt"

func main() {
	price := 100
	fmt.Println(price)
	price = price + 5
	fmt.Println(price)
}
```

- 핵심: `price := 100`
- 가릴 곳: `:=`

### 자세히

- **읽는 법:** `price := 100`은 `price`라는 변수를 만들고 100을 담습니다. 타입은 적지 않았지만 값이 정수라서 `int`로 정해집니다. 아래의 `price = price + 5`는 이미 있는 변수에 새 값을 담습니다.
- **`var`로 만들기:** `var price int = 100`이 온전한 꼴입니다. 처음 값이 아직 없거나 타입을 꼭 짚어야 할 때 씁니다. `var price float64 = 100`처럼 쓰면 소수 타입이 됩니다.
- **비어 있지 않습니다:** `var count int`처럼 값을 주지 않으면 0이 들어갑니다. 문자열은 빈 문자열, 참·거짓은 `false`입니다. 이것을 제로 값이라고 합니다.
- **만들고 쓰지 않으면 오류:** 함수 안의 변수를 만들기만 하고 읽지 않으면 `declared and not used`라는 오류로 실행되지 않습니다. 이름을 잘못 적은 실수를 일찍 찾게 해 줍니다.
- **안쪽에서 새로 만드는 실수:** `if`나 `for`의 중괄호 안에서 `:=`를 쓰면 같은 이름의 새 변수가 생깁니다. 바깥 변수는 그대로입니다. 바꾸려면 `=`를 씁니다.

```go
func main() {
	var count int
	var name string
	fmt.Printf("%d [%s]\n", count, name)

	price := 100
	if count == 0 {
		price := 200
		fmt.Println("안쪽", price)
	}
	fmt.Println("바깥", price)
}
```

```text
0 []
안쪽 200
바깥 100
```

## Dart

```dart
void main() {
  var price = 100;
  print(price);
  price = price + 5;
  print(price);
}
```

- 핵심: `var price = 100;`
- 가릴 곳: `var`

### 자세히

- **읽는 법:** `var`는 새 변수를 만든다는 말입니다. `price`가 이름, `100`이 처음 값입니다. 다음 줄부터는 `var` 없이 이름만 적고 `=`로 바꿉니다. 문장은 세미콜론 `;`으로 끝냅니다.
- **타입은 처음 값에서 정해집니다:** `var price = 100;`은 `int price = 100;`과 같습니다. 정수가 아니라 소수도 담을 변수라면 처음부터 `double price = 100;`처럼 타입을 적습니다.
- **값 없이 만들 때:** `int count;`처럼 타입만 적고 나중에 넣어도 됩니다. 값을 넣기 전에 읽는 코드는 실행 전에 막습니다.
- **타입을 풀고 싶을 때:** `dynamic`으로 만들면 아무 값이나 담깁니다. 대신 없는 메서드를 불러도 실행할 때에야 오류가 나므로 꼭 필요할 때만 씁니다.
- **짧게 바꾸기:** `price += 5`는 `price = price + 5`와 같습니다. 1만 더할 때는 `price++`를 씁니다.

```dart
void main() {
  double price = 100;
  price += 0.5;
  price++;
  print(price);
}
```

```text
101.5
```

## 눈여겨볼 차이

- **선언하는 말:** Python은 이름에 값을 넣으면 변수가 생깁니다. 나머지는 처음 만들 때 `let`, `var`, `:=`로 표시합니다.
- **Go의 `:=`:** 새로 만들 때는 `:=`, 이미 있는 변수를 바꿀 때는 `=`입니다. `:=`는 함수 안에서만 씁니다.
- **타입:** Kotlin, Go, Dart는 처음 넣은 값으로 타입이 정해집니다. 숫자 변수에 문자열을 넣으면 실행 전에 오류가 납니다. Python과 JavaScript는 그대로 들어갑니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `const`
- 보기: `:=`
- 보기: `val`

### 빈칸 Go

- 보기: `=`
- 보기: `var`
- 보기: `==`

### 출력 Python

```python
a = 1
a = "둘"
print(a)
```

- 답: `둘`
- 보기: `1`
- 보기: `오류`
- 보기: `None`
- 풀이: Python의 이름에는 어떤 타입의 값이든 다시 넣을 수 있습니다.

### 출력 Go

```go
func main() {
	a, b := 1, 2
	fmt.Println(a)
}
```

- 답: `오류`
- 보기: `1`
- 보기: `2`
- 보기: `0`
- 풀이: Go는 만들고 쓰지 않은 변수가 있으면 실행하지 않습니다.
