# 이름을 붙여 넘기기

- 번호: 25
- 주제: 함수와 흐름
- 하는 일: 순서를 외우지 않아도 되게, 인자에 이름을 붙여 부릅니다.

## 출력

```text
니켈 15달러
```

## Python

```python
def show(name, price):
    print(f"{name} {price}달러")

show(price=15, name="니켈")
```

- 핵심: `show(price=15, name="니켈")`

### 자세히

- **읽는 법:** 부르는 쪽에서 `price=15`처럼 인자 이름을 적으면 순서와 상관없이 제자리에 들어갑니다. 여기서 `=`는 변수에 넣는 것이 아닙니다.
- **섞어 쓰기:** 순서로 넘기는 값이 먼저, 이름 붙인 값이 뒤입니다. `show("니켈", price=15)`는 되고 `show(name="니켈", 15)`는 오류입니다.
- **이름을 강제하기:** 인자 목록에 별표 `*`를 하나 두면 그 뒤는 꼭 이름을 붙여야 합니다. 참·거짓 인자나 뜻이 헷갈리는 숫자에 좋습니다.
- **순서만 받기:** 빗금 `/` 앞의 인자는 이름으로 넘길 수 없습니다. 내장 함수 설명에서 자주 보입니다.
- **조심할 것:** 이름으로 부르는 코드가 있으면 인자 이름을 바꿀 때 그 코드도 고쳐야 합니다.

```python
def ship(name, *, tons, urgent=False):
    print(name, tons, urgent)

ship("니켈", 30)
```

```text
오류: takes 1 positional argument
```

## JavaScript

```javascript
function show({ name, price }) {
  console.log(`${name} ${price}달러`);
}

show({ price: 15, name: "니켈" });
```

- 핵심: `show({ price: 15, name: "니켈" });`
- 가릴 곳: `{ price: 15, name: "니켈" }`
- 없음: 이름 붙인 인자가 없습니다. 객체 하나를 넘기고 함수가 `{ }`로 풀어서 받습니다.

### 자세히

- **읽는 법:** 부르는 쪽의 `{ price: 15, name: "니켈" }`은 객체 하나입니다. 받는 쪽의 `{ name, price }`는 그 객체에서 같은 이름의 값을 꺼내 변수로 만듭니다. 이름으로 꺼내니 순서는 상관없습니다.
- **기본값과 함께:** `{ price, unit = "톤" }`처럼 이름마다 기본값을 줍니다. 객체에 `unit`이 없거나 그 값이 `undefined`일 때 쓰입니다.
- **통째로 빠질 때:** 아무것도 넘기지 않으면 풀 객체가 없어 `TypeError`가 납니다. 모두 빼도 되는 함수라면 `({ unit = "톤" } = {})`로 빈 객체를 기본값으로 둡니다.
- **언제 쓰나:** 인자가 셋을 넘거나, 숫자와 참거짓이 섞여 헷갈릴 때 좋습니다. 꼭 필요한 한둘은 앞에 그냥 두고 나머지만 객체로 묶기도 합니다.

```javascript
function ship(name, { ton = 1, by } = {}) {
  console.log(name, ton, by ?? "배");
}

ship("니켈");
ship("구리", { by: "기차", ton: 3 });
```

```text
니켈 1 배
구리 3 기차
```

## Kotlin

```kotlin
fun show(name: String, price: Int) {
    println("$name ${price}달러")
}

fun main() {
    show(price = 15, name = "니켈")
}
```

- 핵심: `show(price = 15, name = "니켈")`
- 가릴 곳: `price = 15, name = "니켈"`

### 자세히

- **읽는 법:** `show(price = 15, name = "니켈")`의 왼쪽은 함수가 정한 인자 이름, 오른쪽은 넘길 값입니다. 이름으로 짝을 찾으니 적는 순서는 상관없습니다.
- **섞어 쓰기:** 앞의 몇 개는 순서대로 넘기고 뒤의 것만 이름을 붙여도 됩니다. `show("니켈", price = 15)`처럼 씁니다.
- **붙이면 좋은 때:** `true`, `0`, `null`처럼 값만 보고 뜻을 알기 어려울 때 붙입니다. 같은 타입의 인자가 나란히 있으면 순서를 바꿔 넣는 실수도 막아 줍니다.
- **자바 함수에는 안 됩니다:** 자바로 만든 함수를 부를 때는 이름을 붙일 수 없습니다. `LocalDate.of(2026, 12, 24)` 같은 것은 순서대로 넘깁니다.
- **이름도 약속입니다:** 인자 이름을 바꾸면 이름을 붙여 부르던 코드가 모두 깨집니다.

```kotlin
fun ship(
    from: String,
    to: String,
    urgent: Boolean = false,
) = println("$from > $to $urgent")

fun main() {
    ship(to = "포항", from = "호주")
    ship("칠레", "광양", urgent = true)
}
```

```text
호주 > 포항 false
칠레 > 광양 true
```

## Go

```go
package main

import "fmt"

type Item struct {
	Name  string
	Price int
}

func show(it Item) {
	fmt.Printf("%s %d달러\n",
		it.Name, it.Price)
}

func main() {
	show(Item{Price: 15, Name: "니켈"})
}
```

- 핵심: `show(Item{Price: 15, Name: "니켈"})`
- 가릴 곳: `Item{Price: 15, Name: "니켈"}`
- 없음: 이름 붙인 인자가 없습니다. 구조체를 하나 만들어 필드 이름을 적어 넘깁니다.

### 자세히

- **읽는 법:** `Item{Price: 15, Name: "니켈"}`은 필드 이름을 적어 구조체 값을 만듭니다. 이름이 있으니 순서는 상관없습니다. 그 값을 그대로 `show`에 넘깁니다.
- **빠뜨리면 제로 값:** `Item{Name: "니켈"}`이면 `Price`는 0입니다. 오류는 나지 않습니다. 꼭 있어야 하는 값이면 함수 안에서 확인해 오류로 돌려줍니다.
- **꼭 필요한 것은 따로 받기:** `show("니켈", Options{…})`처럼 꼭 필요한 값은 보통 인자로, 골라 쓰는 값은 구조체로 받으면 빠뜨릴 수 없습니다.
- **필드가 늘어도 안전합니다:** 이름을 적어 만들면 나중에 필드가 더 생겨도 부르는 코드를 고치지 않습니다. 이름 없이 차례로 적으면 개수가 안 맞아 오류가 납니다.

```go
type Options struct {
	Unit string
	Bold bool
}

func show(name string, o Options) {
	s := name + o.Unit
	if o.Bold {
		s = "**" + s + "**"
	}
	fmt.Println(s)
}

func main() {
	show("니켈", Options{Unit: " 톤"})
	show("리튬", Options{Bold: true})
}
```

```text
니켈 톤
**리튬**
```

## Dart

```dart
void show({
  required String name,
  required int price,
}) {
  print("$name $price달러");
}

void main() {
  show(price: 15, name: "니켈");
}
```

- 핵심: `show(price: 15, name: "니켈");`
- 가릴 곳: `price: 15, name: "니켈"`

### 자세히

- **읽는 법:** 인자 목록을 `{ }`로 묶었으니 이름을 붙여 넘깁니다. `required`가 있으면 빼먹은 코드를 실행 전에 막습니다. 부를 때 순서는 마음대로입니다.
- **섞어 쓰기:** 첫 인자는 그냥 받고 나머지만 이름을 붙이는 꼴이 흔합니다. `void show(String name, {required int price})`는 `show("니켈", price: 15)`로 부릅니다.
- **빼도 되는 인자:** `required`를 떼려면 기본값을 주거나 타입에 물음표를 붙여야 합니다. 둘 다 없으면 실행 전에 오류가 납니다.
- **언제 쓰나:** 참·거짓이나 숫자가 여럿이면 이름을 붙이는 편이 좋습니다. `send(true, false)`보다 `send(urgent: true, copy: false)`가 읽힙니다.

```dart
void order(
  String name, {
  required int count,
  bool urgent = false,
}) {
  final mark = urgent ? " 급함" : "";
  print("$name $count$mark");
}

void main() {
  order("니켈", count: 3);
  order("리튬", urgent: true, count: 5);
}
```

```text
니켈 3
리튬 5 급함
```

## 눈여겨볼 차이

- **붙이는 기호:** Python과 Kotlin은 `이름 = 값`, Dart는 `이름: 값`입니다.
- **Dart의 `required`:** `{ }`로 묶은 인자는 원래 빼도 되는 인자입니다. 꼭 받아야 하면 `required`를 붙입니다.
- **JavaScript는 빠져도 조용합니다:** 객체에 이름이 없으면 오류 대신 `undefined`가 들어갑니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `price: 15, name: "니켈"`
- 보기: `{price = 15, name = "니켈"}`
- 보기: `15, "니켈"`

### 빈칸 Dart

- 보기: `price = 15, name = "니켈"`
- 보기: `15, "니켈"`
- 보기: `{price: 15, name: "니켈"}`

### 출력 JavaScript

```javascript
const show = ({ price }) => price;
console.log(show({ name: "니켈" }));
```

- 답: `undefined`
- 보기: `null`
- 보기: `0`
- 보기: `오류`
- 풀이: 객체에 없는 이름은 오류 없이 `undefined`가 됩니다.
