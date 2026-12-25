# 값에 따라 나누기

- 번호: 12
- 주제: 함수와 흐름
- 하는 일: 원소 기호를 품목 이름으로 바꾸고, 모르면 ‘모름’을 돌려줍니다.

## 출력

```text
니켈
모름
```

## Python

```python
def name_of(code):
    match code:
        case "Ni":
            return "니켈"
        case "Li":
            return "리튬"
        case _:
            return "모름"

print(name_of("Ni"))
print(name_of("Xx"))
```

- 핵심: `match code:`

### 자세히

- **읽는 법:** `match code:`가 살펴볼 값을 정하고, `case`를 위에서부터 견줍니다. 처음 맞는 하나만 실행합니다. `_`는 무엇이든 맞습니다.
- **여러 값과 조건:** `case "Ni" | "니켈":`처럼 `|`로 묶습니다. `case n if n > 100:`처럼 뒤에 조건을 달 수도 있습니다.
- **이름을 적으면 담깁니다:** `case limit:`은 `limit`과 견주는 것이 아니라, 값을 `limit`이라는 새 이름에 담으며 늘 맞습니다. 정해 둔 값과 견주려면 `Metal.NICKEL`처럼 점이 들어간 이름을 씁니다.
- **모양도 봅니다:** `case ("구매", n):`은 둘짜리 묶음이고 첫 값이 ‘구매’일 때 맞습니다. 이때 둘째 값을 `n`에 담습니다. `match`가 `if`보다 나은 것은 이런 경우입니다.
- **짧은 대안:** 값을 값으로 바꾸기만 하면 사전의 `get`이 더 짧습니다. `match`는 Python 3.10부터 씁니다.

```python
def read(order):
    match order:
        case ("구매" | "주문", n):
            return f"더하기 {n}"
        case ("판매", n) if n > 100:
            return "너무 많음"
        case _:
            return "모름"

print(read(("주문", 30)))
print(read(("판매", 500)))
```

```text
더하기 30
너무 많음
```

## JavaScript

```javascript
function nameOf(code) {
  switch (code) {
    case "Ni":
      return "니켈";
    case "Li":
      return "리튬";
    default:
      return "모름";
  }
}

console.log(nameOf("Ni"));
console.log(nameOf("Xx"));
```

- 핵심: `switch (code) {`
- 가릴 곳: `switch`

### 자세히

- **읽는 법:** `switch (code)`가 견줄 값, `case "Ni":`가 그 값과 같을 때 시작할 자리입니다. 맞는 `case`부터 아래로 실행합니다. 카드에서는 `return`이 함수를 끝내 주어 이어지지 않습니다.
- **`break`를 쓸 때:** 함수를 끝내지 않는 코드라면 `case`마다 끝에 `break;`를 적습니다. `case "A": case "B":`처럼 겹쳐 적으면 둘이 같은 일을 합니다.
- **엄격하게 견줍니다:** `===`와 같은 방식이라 `"1"`과 `1`은 다릅니다. 범위를 견줄 때는 `if`와 `else if`가 낫습니다.
- **표로 바꾸기:** 값만 짝지어 돌려준다면 객체나 `Map`에 넣어 두고 찾는 편이 짧습니다. 새 짝을 더할 때 한 줄이면 됩니다.

```javascript
const names = { Ni: "니켈", Li: "리튬" };
console.log(names["Ni"] ?? "모름");
console.log(names["Xx"] ?? "모름");

switch ("Li") {
  case "Ni":
  case "Li":
    console.log("전지 원료");
    break;
  default:
    console.log("그 밖");
}
```

```text
니켈
모름
전지 원료
```

## Kotlin

```kotlin
fun nameOf(code: String): String =
    when (code) {
        "Ni" -> "니켈"
        "Li" -> "리튬"
        else -> "모름"
    }

fun main() {
    println(nameOf("Ni"))
    println(nameOf("Xx"))
}
```

- 핵심: `when (code) {`
- 가릴 곳: `when`

### 자세히

- **읽는 법:** `when (code)`는 `code`를 위에서부터 차례로 견줍니다. 맞는 줄을 만나면 `->` 오른쪽 값을 내고 끝납니다. 그 값이 `=` 뒤에 있으니 함수가 돌려주는 값이 됩니다.
- **한 줄에 여러 조건:** `"Ni", "Co" ->`처럼 쉼표로 여러 값을 적습니다. `in 1..9 ->`는 범위, `is String ->`은 타입을 봅니다.
- **괄호 없는 `when`:** `when { price > 100 -> … }`처럼 쓰면 줄마다 조건을 따로 적습니다. 길게 이어지는 `else if`를 대신합니다.
- **`else`가 필요한 때:** 값으로 쓰면 모든 경우를 다뤄야 합니다. 문자열이나 숫자는 끝이 없으니 `else`가 꼭 있어야 합니다. 갈래가 여러 줄이면 `-> { … }`로 묶고, 마지막 줄이 값이 됩니다.

```kotlin
fun grade(price: Int): String = when {
    price > 110 -> "높음"
    price in 90..110 -> "보통"
    else -> "낮음"
}

fun main() {
    println(grade(120))
    println(grade(90))
    println(grade(15))
}
```

```text
높음
보통
낮음
```

## Go

```go
package main

import "fmt"

func nameOf(code string) string {
	switch code {
	case "Ni":
		return "니켈"
	case "Li":
		return "리튬"
	default:
		return "모름"
	}
}

func main() {
	fmt.Println(nameOf("Ni"))
	fmt.Println(nameOf("Xx"))
}
```

- 핵심: `switch code {`
- 가릴 곳: `switch code`

### 자세히

- **읽는 법:** `switch code`는 `code`를 위에서부터 `case`의 값과 견줍니다. 맞는 곳의 코드만 실행합니다. 맞는 것이 없으면 `default`로 갑니다.
- **여러 값을 한 번에:** `case "Ni", "Li":`처럼 쉼표로 이으면 어느 하나만 맞아도 됩니다.
- **조건을 적는 꼴:** `switch` 뒤를 비우면 `case price > 100:`처럼 참·거짓을 적습니다. 길게 이어진 `if`와 `else if`를 바꿔 쓰기 좋습니다. 위에서부터 처음 맞는 하나만 실행합니다.
- **다음으로 이어 가려면:** 드물게 다음 `case`까지 실행하고 싶으면 끝에 `fallthrough`를 적습니다. 다음 `case`의 조건은 보지 않고 들어갑니다.
- **반복문 안에서:** `switch` 안의 `break`는 반복이 아니라 `switch`를 끝냅니다. 바깥 반복을 끝내려면 이름표를 붙인 `break`를 씁니다.

```go
func grade(price int) string {
	switch {
	case price >= 110:
		return "높음"
	case price >= 100:
		return "보통"
	}
	return "낮음"
}

func main() {
	fmt.Println(grade(120), grade(105))
	fmt.Println(grade(90))
}
```

```text
높음 보통
낮음
```

## Dart

```dart
String nameOf(String code) =>
    switch (code) {
      "Ni" => "니켈",
      "Li" => "리튬",
      _ => "모름",
    };

void main() {
  print(nameOf("Ni"));
  print(nameOf("Xx"));
}
```

- 핵심: `switch (code) {`
- 가릴 곳: `switch`

### 자세히

- **읽는 법:** `switch (code)`가 `code`를 위에서부터 견줍니다. `"Ni" => "니켈"`은 맞으면 화살표 뒤의 값을 준다는 뜻입니다. 줄 끝은 쉼표이고, `_`는 무엇이든 받습니다.
- **여러 값을 한 줄로:** `"Ni" || "Li" => "전지 원료"`처럼 `||`로 묶습니다.
- **크기로 나누기:** 숫자는 `> 100 => "높음"`처럼 비교를 그대로 적습니다. 더 복잡한 조건은 뒤에 `when`을 붙입니다.
- **일을 시킬 때는 문장 꼴:** 값을 고르는 것이 아니라 할 일을 나눌 때는 `case "Ni":` 아래에 문장을 적습니다. 문장이 있는 `case`는 저절로 끝나서 `break`가 없어도 됩니다.
- **빠진 경우:** 식으로 쓴 `switch`는 모든 값을 다뤄야 합니다. 문자열이나 숫자는 끝이 없으므로 `_`를 꼭 둡니다.

```dart
String level(int price) => switch (price) {
  > 120 => "높음",
  > 90 && <= 120 => "보통",
  _ => "낮음",
};

void main() {
  print(level(105));
  switch ("Li") {
    case "Ni" || "Li":
      print("전지 원료");
    default:
      print("그 밖");
  }
}
```

```text
보통
전지 원료
```

## 눈여겨볼 차이

- **값이 되는 문법:** Kotlin의 `when`과 Dart의 `switch`는 그 자체가 값이라서 `=`나 `=>` 뒤에 바로 놓을 수 있습니다.
- **나머지를 받는 말:** Python은 `case _`, JavaScript와 Go는 `default`, Kotlin은 `else`, Dart는 `_`입니다.
- **멈추는 방식:** JavaScript는 `break`나 `return`이 없으면 다음 `case`까지 이어서 실행합니다. Go는 한 `case`만 실행하고 끝납니다.

## 퀴즈

### 빈칸 Dart

- 보기: `when`
- 보기: `match`
- 보기: `case`

### 빈칸 Kotlin

- 보기: `switch`
- 보기: `match`
- 보기: `case`

### 출력 JavaScript

```javascript
let s = "";
switch (1) {
  case 1: s += "a";
  case 2: s += "b";
}
console.log(s);
```

- 답: `ab`
- 보기: `a`
- 보기: `b`
- 보기: `오류`
- 풀이: `break`가 없으면 다음 `case`까지 이어서 실행합니다.
