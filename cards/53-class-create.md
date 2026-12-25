# 클래스 만들고 객체 쓰기

- 번호: 53
- 주제: 클래스와 상속
- 하는 일: 이름과 가격을 담고 스스로 소개하는 클래스를 만들어, 객체 하나를 씁니다.

## 출력

```text
니켈 15
```

## Python

```python
class Item:
    def __init__(self, name, price):
        self.name = name
        self.price = price

    def label(self):
        return f"{self.name} {self.price}"

item = Item("니켈", 15)
print(item.label())
```

- 핵심: `item = Item("니켈", 15)`

### 자세히

- **읽는 법:** `class Item:`이 틀이고 `Item("니켈", 15)`가 객체 하나를 만듭니다. 만들 때 `__init__`이 불려, 받은 값을 `self.name`과 `self.price`에 담습니다.
- **`self`:** 지금 다루는 객체입니다. `item.label()`이라고 부르면 `item`이 `self`로 들어옵니다. 만들 때는 적고, 부를 때는 적지 않습니다.
- **`self.`을 빼먹으면:** `name = name`은 `__init__` 안에서만 쓰는 변수를 만들 뿐입니다. 나중에 `item.name`을 읽으면 `AttributeError`가 납니다.
- **클래스에 바로 적은 값:** `class` 바로 아래에 둔 값은 모든 객체가 함께 씁니다. 특히 목록을 두면 한 객체에서 더한 것이 다른 객체에서도 보입니다.
- **값만 담는다면:** `@dataclass`가 더 짧습니다. 하는 일이 없고 함수 하나로 될 일이면 클래스를 만들지 않습니다.

```python
class Bad:
    tags = []

class Good:
    def __init__(self):
        self.tags = []

a, b = Bad(), Bad()
a.tags.append("니켈")
print(b.tags)
c, d = Good(), Good()
c.tags.append("니켈")
print(d.tags)
```

```text
['니켈']
[]
```

## JavaScript

```javascript
class Item {
  constructor(name, price) {
    this.name = name;
    this.price = price;
  }

  label() {
    return `${this.name} ${this.price}`;
  }
}

const item = new Item("니켈", 15);
console.log(item.label());
```

- 핵심: `const item = new Item("니켈", 15);`
- 가릴 곳: `new Item`

### 자세히

- **읽는 법:** `class Item`이 틀이고, `constructor`는 객체를 만들 때 불리는 함수입니다. `this`는 지금 만들고 있는 객체입니다. `new Item("니켈", 15)`이 빈 객체를 만들어 `constructor`에 맡깁니다.
- **메서드:** `label()`처럼 `function` 없이 이름만 적습니다. 메서드 사이에 쉼표를 넣지 않습니다.
- **`new`를 빼면:** `Item("니켈", 15)`은 `TypeError`로 멈춥니다. 클래스는 함수처럼 부를 수 없습니다.
- **필드 줄:** 처음 값이 정해져 있으면 클래스 몸통에 `unit = "톤";`처럼 적습니다. 받는 값에 따라 달라지는 것만 생성자에 둡니다.
- **언제 만드나:** 자료만 있으면 `{ }` 객체로 충분합니다. 자료와 그것을 다루는 메서드를 함께 두고 여러 개 만들 때 클래스가 쓸모 있습니다.

```javascript
class Item {
  unit = "톤";
  constructor(name) {
    this.name = name;
  }
}

console.log(new Item("니켈"));
try {
  Item("니켈");
} catch (e) {
  console.log(e.name);
}
```

```text
Item { unit: '톤', name: '니켈' }
TypeError
```

## Kotlin

```kotlin
class Item(
    val name: String,
    val price: Int,
) {
    fun label() = "$name $price"
}

fun main() {
    val item = Item("니켈", 15)
    println(item.label())
}
```

- 핵심: `val item = Item("니켈", 15)`
- 가릴 곳: `Item`

### 자세히

- **읽는 법:** `class Item(…)`의 괄호가 만들 때 받을 값입니다. 이것을 주 생성자라고 합니다. `val name: String`처럼 `val`을 붙이면 받은 값이 그대로 속성이 되어 `item.name`으로 읽습니다. `Item("니켈", 15)`가 객체를 만듭니다.
- **`val`을 빼면:** 속성이 되지 않습니다. 만들 때 계산에만 쓰고 사라지므로, 메서드 안에서는 읽을 수 없습니다. 담아 둘 값에는 `val`이나 `var`를 붙입니다.
- **몸통:** 중괄호 안에 메서드와 더 필요한 속성을 적습니다. 메서드 안에서는 `name`처럼 이름만 적으면 자기 속성입니다. 인자와 이름이 겹칠 때만 `this.name`으로 가립니다.
- **기본값과 이름:** 생성자도 함수처럼 `val price: Int = 0`을 두고 `Item(name = "니켈")`로 부를 수 있습니다. 자료만 담는 클래스라면 앞에 `data`를 붙입니다.

```kotlin
class Item(
    name: String,
    val price: Int = 0,
) {
    val label = "[$name]"
}

fun main() {
    val a = Item("니켈", 15)
    println("${a.label} ${a.price}")
    val b = Item(name = "리튬")
    println("${b.label} ${b.price}")
}
```

```text
[니켈] 15
[리튬] 0
```

## Go

```go
package main

import "fmt"

type Item struct {
	Name  string
	Price int
}

func (i Item) Label() string {
	return fmt.Sprint(i.Name, " ", i.Price)
}

func main() {
	item := Item{"니켈", 15}
	fmt.Println(item.Label())
}
```

- 핵심: `item := Item{"니켈", 15}`
- 가릴 곳: `Item{`
- 없음: `class`가 없습니다. `struct`로 값을 묶고, 메서드는 `func (i Item)`처럼 밖에서 붙입니다.

### 자세히

- **읽는 법:** `type Item struct`가 담을 값을 정합니다. `func (i Item) Label() string`은 `Item`에 다는 메서드입니다. `item.Label()`로 부르면 `item`이 `i`로 들어갑니다.
- **메서드는 받는 이가 있는 함수입니다:** `Label(i Item)`이라는 함수에서 인자 하나를 앞으로 뺀 것과 같습니다. 숨은 `this`가 없어서 `i.Name`처럼 늘 적습니다. 이름은 타입의 첫 글자를 소문자로 짧게 짓습니다.
- **어디에 적나:** 같은 꾸러미 안이면 다른 파일에 적어도 됩니다. 남의 꾸러미 타입이나 `int`에는 달 수 없습니다.
- **만드는 문법이 하나입니다:** 객체를 만드는 함수가 따로 불리지 않습니다. 필드를 채우면 끝입니다. 만들 때 할 일이 있으면 `NewItem` 같은 보통 함수를 둡니다.
- **왜 `class`가 없을까:** 자료(구조체), 할 일(메서드), 약속(인터페이스)을 따로 두고 필요한 것만 붙이게 하려는 것입니다. 그래서 메서드가 필요 없는 자료에는 함수만 써도 자연스럽습니다.

```go
type Item struct {
	Name        string
	Price, Tons int
}

func (i Item) Total() int {
	return i.Price * i.Tons
}

func main() {
	items := []Item{
		{"니켈", 15, 3},
		{"리튬", 9, 2},
	}
	for _, it := range items {
		fmt.Println(it.Name, it.Total())
	}
}
```

```text
니켈 45
리튬 18
```

## Dart

```dart
class Item {
  final String name;
  final int price;
  Item(this.name, this.price);

  String label() => "$name $price";
}

void main() {
  final item = Item("니켈", 15);
  print(item.label());
}
```

- 핵심: `final item = Item("니켈", 15);`
- 가릴 곳: `Item`

### 자세히

- **읽는 법:** `class Item { }` 안에 필드 둘, 생성자 하나, 메서드 하나가 있습니다. `Item(this.name, this.price);`가 생성자이고, `Item("니켈", 15)`라고 부르면 객체 하나가 나옵니다. `item.label()`은 그 객체에게 일을 시킵니다.
- **필드는 꼭 채웁니다:** `null`이 될 수 없는 필드에 값을 넣지 않으면 실행 전에 막습니다. 선언할 때 값을 주거나 생성자에서 받습니다.
- **이름 붙여 받기:** 필드가 많으면 `Item({required this.name, required this.price});`로 적고 `Item(name: "니켈", price: 15)`로 만듭니다. Dart 코드에서 아주 흔한 꼴입니다.
- **같은 객체를 가리킵니다:** `final b = item;`은 복사가 아닙니다. 두 이름이 객체 하나를 함께 가리킵니다.
- **이름 짓기:** 클래스는 `Item`처럼 대문자로, 변수와 메서드는 `unitPrice`처럼 소문자로 시작합니다.

```dart
class Item {
  final String name;
  final int price;
  Item({
    required this.name,
    this.price = 0,
  });

  bool get isFree => price == 0;
}

void main() {
  final item = Item(name: "견본");
  print(item.name);
  print(item.isFree);
}
```

```text
견본
true
```

## 눈여겨볼 차이

- **`new`:** JavaScript는 꼭 적어야 합니다. Python과 Kotlin에는 없고, Dart는 적어도 되지만 보통 뺍니다.
- **자기 자신을 부르는 이름:** Python은 `self`를 인자로 직접 적습니다. JavaScript는 `this.`을 꼭 붙이고, Kotlin과 Dart는 헷갈리지 않으면 뺍니다.
- **Go의 받는 이:** `(i Item)`의 `i`가 다른 언어의 `this` 자리입니다. 이름은 마음대로 짓습니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `Item`
- 보기: `Item.new`
- 보기: `create Item`

### 빈칸 Kotlin

- 보기: `new Item`
- 보기: `Item.new`
- 보기: `class Item`

### 없는 언어

- 물음: `class`라는 문법이 없는 언어는?

### 출력 Python

```python
class Item:
    def price():
        return 15

print(Item().price())
```

- 답: `오류`
- 보기: `15`
- 보기: `None`
- 보기: `니켈`
- 풀이: 메서드의 첫 인자로 `self`를 적지 않으면, 객체에서 부를 때 인자 수가 맞지 않아 오류가 납니다.
