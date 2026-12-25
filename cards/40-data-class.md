# 자료 묶음 만들기

- 번호: 40
- 주제: 클래스와 구조체
- 하는 일: 이름과 가격을 한 묶음으로 만들고 두 값을 꺼냅니다.

## 출력

```text
니켈 15
```

## Python

```python
from dataclasses import dataclass

@dataclass
class Item:
    name: str
    price: int

item = Item("니켈", 15)
print(item.name, item.price)
```

- 핵심: `@dataclass`

### 자세히

- **읽는 법:** 클래스 위의 `@dataclass`가 아래에 적은 `name: str`, `price: int`를 보고 `__init__`을 만들어 줍니다. 그래서 `Item("니켈", 15)`로 바로 만듭니다. 타입 표시가 있는 줄만 항목이 됩니다.
- **기본값:** `price: int = 0`처럼 적습니다. 기본값이 있는 항목은 없는 항목 뒤에 둡니다.
- **목록이 기본값일 때:** `field(default_factory=list)`로 적습니다. `= []`는 여러 객체가 나눠 쓰게 되므로 클래스를 만들 때 `ValueError`로 막아 줍니다.
- **바꾸지 못하게:** `@dataclass(frozen=True)`로 만들면 나중에 `item.price = 16`을 막습니다. 항목이 모두 글이나 숫자처럼 바뀌지 않는 값이면 집합이나 사전의 키로도 쓸 수 있습니다.
- **타입은 검사하지 않습니다:** `Item(15, "니켈")`도 만들어집니다.

```python
from dataclasses import dataclass, field

@dataclass
class Item:
    name: str
    price: int = 0
    tags: list[str] = field(
        default_factory=list)

a = Item("니켈")
a.tags.append("배터리")
print(a.tags)
print(Item("리튬"))
```

```text
['배터리']
Item(name='리튬', price=0, tags=[])
```

## JavaScript

```javascript
const item = { name: "니켈", price: 15 };
console.log(item.name, item.price);
```

- 핵심: `const item = { name: "니켈", price: 15 };`
- 가릴 곳: `{ name: "니켈", price: 15 }`
- 없음: 자료만 담는 클래스 문법이 없습니다. 객체를 바로 적어서 씁니다.

### 자세히

- **읽는 법:** 중괄호 안에 `이름: 값`을 쉼표로 이어 적으면 객체가 바로 생깁니다. 클래스를 먼저 만들지 않아도 됩니다. `item.name`처럼 점으로 꺼냅니다.
- **대괄호로도 꺼냅니다:** `item["price"]`는 `item.price`와 같습니다. 필드 이름이 변수에 들어 있으면 `item[key]`로 씁니다. 이때 점을 쓰면 `key`라는 필드를 찾습니다.
- **짧게 적기:** 변수 이름과 필드 이름이 같으면 `{ name, price }`로 줄입니다.
- **없는 필드:** `item.prise`처럼 잘못 적어도 오류 없이 `undefined`입니다. 반대로 `item.unit = "톤"`이라고 적으면 새 필드가 그 자리에서 생깁니다.
- **같은 모양을 여럿 만들 때:** `const makeItem = (name, price) => ({ name, price });` 같은 함수를 두면 필드를 빼먹지 않습니다.

```javascript
const makeItem = (name, price) => ({
  name,
  price,
});
const item = makeItem("니켈", 15);
item.unit = "톤";
const key = "price";
console.log(item[key], item.key);
console.log(item);
```

```text
15 undefined
{ name: '니켈', price: 15, unit: '톤' }
```

## Kotlin

```kotlin
data class Item(
    val name: String,
    val price: Int,
)

fun main() {
    val item = Item("니켈", 15)
    println("${item.name} ${item.price}")
}
```

- 핵심: `data class Item(`
- 가릴 곳: `data class`

### 자세히

- **읽는 법:** `class` 앞의 `data`는 ‘자료를 담는 클래스’라는 표시입니다. 괄호 안의 `val name: String`은 받을 값이면서 동시에 속성이 됩니다. `Item("니켈", 15)`로 만들고 `item.name`으로 읽습니다.
- **그대로 출력하기:** `println(item)`만 해도 `Item(name=니켈, price=15)`가 나옵니다. 무엇이 들었는지 보며 고칠 때 편합니다.
- **풀어서 받기:** `val (name, price) = item`처럼 괄호 순서대로 풉니다. 이름이 아니라 순서로 짝을 맞춥니다. Kotlin 2.5부터는 `(val price, val name) = item`처럼 `val`을 괄호 안에 적으면 이름으로 맞춥니다.
- **괄호 안의 것만 봅니다:** 출력, 비교, 복사에는 괄호 안에 적은 속성만 들어갑니다. 몸통에 적은 속성은 빠집니다.
- **`val`로 둡니다:** `var`도 되지만, 집합이나 사전의 키로 넣은 뒤에 값이 바뀌면 다시 찾지 못합니다.

```kotlin
data class Item(
    val name: String,
    val price: Int = 0,
)

fun main() {
    println(Item("리튬"))
    val item = Item("니켈", 15)
    val (a, b) = item
    println("$a $b")
    (val price, val name) = item
    println("$name $price")
}
```

```text
Item(name=리튬, price=0)
니켈 15
니켈 15
```

## Go

```go
package main

import "fmt"

type Item struct {
	Name  string
	Price int
}

func main() {
	item := Item{"니켈", 15}
	fmt.Println(item.Name, item.Price)
}
```

- 핵심: `type Item struct {`
- 가릴 곳: `struct`

### 자세히

- **읽는 법:** `type Item struct { … }`는 이름과 가격을 묶은 새 타입입니다. `Item{"니켈", 15}`는 적힌 차례대로 채워 값을 하나 만듭니다. 점을 찍어 `item.Name`으로 꺼냅니다.
- **이름을 적어 만들기:** `Item{Name: "니켈", Price: 15}`가 더 안전합니다. 필드 차례가 바뀌거나 늘어도 그대로 됩니다. 차례대로 적는 꼴은 필드가 두셋인 작은 구조체에만 씁니다.
- **빈 구조체도 쓸 수 있습니다:** `var item Item`이면 이름은 빈 문자열, 가격은 0입니다. 따로 만들지 않아도 바로 필드에 넣을 수 있습니다.
- **출력해 보기:** `Println`은 `{니켈 15}`로 보여 줍니다. 필드 이름까지 보려면 `%+v`를 씁니다.
- **한 번만 쓸 묶음:** 이름을 짓기 아까우면 `struct{ Name string; Price int }{"니켈", 15}`처럼 그 자리에서 만들 수도 있습니다. 시험용 자료 표에 자주 씁니다.

```go
type Item struct {
	Name  string
	Price int
}

func main() {
	var empty Item
	fmt.Printf("%+v\n", empty)

	items := []Item{
		{Name: "니켈", Price: 15},
		{Name: "리튬"},
	}
	fmt.Println(items)
}
```

```text
{Name: Price:0}
[{니켈 15} {리튬 0}]
```

## Dart

```dart
class Item {
  final String name;
  final int price;
  Item(this.name, this.price);
}

void main() {
  final item = Item("니켈", 15);
  print("${item.name} ${item.price}");
}
```

- 핵심: `Item(this.name, this.price);`
- 가릴 곳: `this.name, this.price`
- 없음: 내용 비교와 보기 좋은 출력을 만들어 주는 자료 클래스가 없습니다. 보통 클래스에 `this.이름`으로 받아 담습니다.

### 자세히

- **읽는 법:** `final String name;`은 객체마다 갖는 값, 곧 필드입니다. `Item(this.name, this.price);`는 받은 값을 같은 이름의 필드에 바로 담는 생성자입니다. 몸통이 없어 세미콜론으로 끝냅니다.
- **한 줄로 줄이기:** Dart 3.13부터는 `class Item(final String name, final int price);`로 필드와 생성자를 함께 적습니다. 클래스 이름 옆의 괄호가 생성자입니다. 비교와 출력은 여전히 만들어 주지 않습니다.
- **비교까지 필요하면:** `==`와 `hashCode`를 직접 만들거나, 코드를 만들어 주는 꾸러미를 씁니다. 작은 묶음은 레코드면 충분합니다.
- **`const`로 만들기:** 필드가 모두 `final`이면 생성자 앞에 `const`를 붙일 수 있습니다. 그러면 `const Item("니켈", 15)`처럼 굳은 값으로 쓸 수 있습니다.

```dart
class Item(
  final String name,
  final int price,
);

void main() {
  final item = Item("니켈", 15);
  print("${item.name} ${item.price}");
  final small = (name: "리튬", price: 9);
  print(small);
}
```

```text
니켈 15
(name: 리튬, price: 9)
```

## 눈여겨볼 차이

- **덤으로 주는 것:** Python의 `@dataclass`와 Kotlin의 `data class`는 보기 좋은 출력과 내용 비교를 함께 만들어 줍니다.
- **Go의 대문자:** `Name`처럼 대문자로 시작해야 다른 꾸러미에서 보입니다.
- **Dart의 레코드:** 이름을 지을 만큼 크지 않은 묶음은 `(name: "니켈", price: 15)`로 바로 만듭니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `dataclass`
- 보기: `record class`
- 보기: `struct`

### 빈칸 Go

- 보기: `class`
- 보기: `record`
- 보기: `interface`

### 출력 Kotlin

```kotlin
data class Item(val price: Int)

fun main() {
    println(Item(15))
}
```

- 답: `Item(price=15)`
- 보기: `15`
- 보기: `Item`
- 보기: `오류`
- 풀이: `data class`는 이름과 값이 보이는 출력을 만들어 줍니다.
