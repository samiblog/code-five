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
