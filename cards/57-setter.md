# 값을 넣을 때 검사하기

- 번호: 57
- 주제: 클래스와 상속
- 하는 일: 가격에 음수를 넣으면 0으로 바꿔 담습니다.

## 출력

```text
0
```

## Python

```python
class Item:
    _price = 15

    @property
    def price(self):
        return self._price

    @price.setter
    def price(self, value):
        self._price = max(value, 0)

item = Item()
item.price = -3
print(item.price)
```

- 핵심: `@price.setter`

### 자세히

- **읽는 법:** 위의 `@property`가 읽을 때, 아래의 `@price.setter`가 넣을 때 실행됩니다. 두 함수의 이름은 똑같이 `price`여야 합니다. `value`에는 `=` 오른쪽 값이 들어옵니다.
- **`_price`에 담는 까닭:** setter 안에서 `self.price = value`라고 쓰면 setter를 다시 부릅니다. 끝없이 이어지다 `RecursionError`가 납니다.
- **만들 때도 거치게:** `__init__`에서 `self.price = price`라고 적으면 만들 때도 같은 검사를 거칩니다. `self._price`에 바로 담으면 건너뜁니다.
- **고칠까, 막을까:** 조용히 0으로 바꾸면 잘못된 자료를 놓치기 쉽습니다. 자료를 다룰 때는 `raise ValueError`가 나은 경우가 많습니다.
- **검사가 없으면:** 만들지 않습니다. 그냥 `self.price`로 두고, 나중에 필요해지면 그때 바꿉니다.

```python
class Item:
    def __init__(self, price):
        self.price = price

    @property
    def price(self):
        return self._price

    @price.setter
    def price(self, value):
        if value < 0:
            raise ValueError("음수 가격")
        self._price = value

Item(-3)
```

```text
오류: 음수 가격
```

## JavaScript

```javascript
class Item {
  #price = 15;

  get price() {
    return this.#price;
  }

  set price(value) {
    this.#price = Math.max(value, 0);
  }
}

const item = new Item();
item.price = -3;
console.log(item.price);
```

- 핵심: `set price(value) {`
- 가릴 곳: `set price(value)`

### 자세히

- **읽는 법:** `set price(value)`는 `item.price = -3`이라고 적을 때 불리고, 오른쪽 값이 `value`로 들어옵니다. `Math.max(value, 0)`이 둘 중 큰 쪽을 골라 `#price`에 담습니다.
- **이름을 다르게:** 안에서 `this.price = value`라고 적으면 자기 자신을 다시 불러 `RangeError`로 멈춥니다. 그래서 실제 값은 `#price`에 둡니다.
- **`get`도 함께:** `set`만 만들면 읽을 때 `undefined`가 나옵니다. 둘을 짝으로 둡니다.
- **처음 값도 거치게:** 생성자에서 `this.price = price`라고 적으면 처음 넣는 값도 같은 검사를 거칩니다. 검사하는 코드를 한 곳에만 둘 수 있습니다.

```javascript
class Item {
  #price = 0;
  constructor(price) {
    this.price = price;
  }
  get price() {
    return this.#price;
  }
  set price(value) {
    this.#price = Math.max(value, 0);
  }
}

const item = new Item(-7);
item.price += 20;
console.log(item.price);
```

```text
20
```

## Kotlin

```kotlin
class Item {
    var price = 15
        set(value) {
            field = maxOf(value, 0)
        }
}

fun main() {
    val item = Item()
    item.price = -3
    println(item.price)
}
```

- 핵심: `field = maxOf(value, 0)`
- 가릴 곳: `field`

### 자세히

- **읽는 법:** `set(value)`는 속성에 값을 넣을 때 실행됩니다. 넣으려는 값이 `value`로 들어오고, `field = …`로 실제 자리에 담습니다. `maxOf(value, 0)`은 둘 가운데 큰 쪽이라 음수면 0이 됩니다.
- **`var`에만 있습니다:** `val`은 다시 넣을 수 없으니 `set`이 없습니다. `get`과 `set`을 함께 적을 수도 있습니다.
- **처음 값은 거치지 않습니다:** `var price = 15`에 적은 처음 값은 `set`을 지나지 않고 바로 담깁니다. 처음 값도 검사하려면 `init`에서 `require`를 씁니다.
- **조용히 고칠지, 막을지:** 0으로 바꾸면 실수를 모르고 지나갈 수 있습니다. 잘못을 알려야 하면 `set` 안에서 `require(value >= 0)`을 씁니다.
- **바뀔 때 할 일:** 새 값으로 화면을 고치는 일처럼, 넣을 때마다 따라올 일을 적기도 합니다.

```kotlin
class Item {
    var price = 15
        set(value) {
            require(value >= 0) { "음수" }
            println("$field > $value")
            field = value
        }
}

fun main() {
    val item = Item()
    item.price = 16
    item.price = 20
}
```

```text
15 > 16
16 > 20
```

## Go

```go
package main

import "fmt"

type Item struct{ price int }

func (i *Item) SetPrice(value int) {
	i.price = max(value, 0)
}

func main() {
	item := Item{15}
	item.SetPrice(-3)
	fmt.Println(item.price)
}
```

- 핵심: `item.SetPrice(-3)`
- 가릴 곳: `SetPrice(-3)`
- 없음: `=`로 넣을 때 끼어드는 문법이 없습니다. `SetPrice` 같은 메서드를 만들어 부릅니다.

### 자세히

- **읽는 법:** `SetPrice`는 별표로 받아 원본을 바꿉니다. `max(value, 0)`은 둘 중 큰 값이라 음수면 0이 됩니다. 넣는 쪽은 `item.SetPrice(-3)`이라고 부릅니다.
- **이름 짓기:** 넣는 메서드에는 `Set`을 붙이고, 읽는 메서드에는 아무것도 붙이지 않습니다. `SetPrice`와 `Price`가 짝입니다.
- **조용히 고치지 말고 알리기:** 실제 자료라면 0으로 바꾸기보다 `func (i *Item) SetPrice(v int) error`로 두고 잘못된 값을 오류로 알리는 편이 낫습니다. 잘못된 자료가 숨지 않습니다.
- **꼭 필요한가 먼저 묻기:** 검사할 것이 없으면 필드를 대문자로 내놓고 `item.Price = 15`로 바로 넣습니다. 모든 필드에 메서드를 짝지어 만드는 것은 Go의 습관이 아닙니다.
- **`=`가 하는 일은 하나입니다:** `item.price = -3`은 정말로 -3을 넣습니다. 같은 꾸러미 안에서는 막을 길이 없으니 스스로 메서드를 쓰기로 합니다.

```go
import "errors"

type Item struct{ price int }

func (i *Item) SetPrice(v int) error {
	if v < 0 {
		return errors.New("음수 가격")
	}
	i.price = v
	return nil
}

func main() {
	item := Item{15}
	err := item.SetPrice(-3)
	fmt.Println(item.price, err)
}
```

```text
15 음수 가격
```

## Dart

```dart
class Item {
  int _price = 15;

  int get price => _price;

  set price(int value) {
    _price = value < 0 ? 0 : value;
  }
}

void main() {
  final item = Item();
  item.price = -3;
  print(item.price);
}
```

- 핵심: `set price(int value) {`
- 가릴 곳: `set price(int value)`

### 자세히

- **읽는 법:** `set price(int value)`는 `item.price = -3`이라고 적을 때 실행됩니다. 오른쪽 값이 `value`로 들어옵니다. 실제 값은 `_price`에 담고, `get price`가 그것을 읽어 줍니다.
- **돌려주는 타입이 없습니다:** 세터 앞에는 `void`도 적지 않습니다. 값을 하나만 받습니다.
- **검사할 것이 없으면 만들지 않습니다:** 그냥 `int price = 15;`면 읽기와 쓰기가 이미 됩니다. 나중에 세터로 바꿔도 쓰는 쪽 코드는 그대로입니다.
- **고칠까 던질까:** 이 예처럼 조용히 0으로 바꾸면 실수를 놓치기 쉽습니다. 잘못된 값이라면 `ArgumentError`를 던지는 편이 찾기 쉽습니다.
- **`+=`도 거칩니다:** `item.price += 5`는 게터로 읽고 세터로 넣습니다.

```dart
class Item {
  int _price = 15;
  int get price => _price;
  set price(int v) {
    if (v < 0) throw ArgumentError("음수");
    _price = v;
  }
}

void main() {
  final item = Item()..price += 5;
  print(item.price);
  try {
    item.price = -3;
  } on ArgumentError {
    print("그대로 ${item.price}");
  }
}
```

```text
20
그대로 20
```

## 눈여겨볼 차이

- **넣는 쪽은 그대로입니다:** `item.price = -3`이라고 적어도 검사하는 코드가 실행됩니다.
- **Kotlin의 `field`:** 이 속성이 실제로 담고 있는 값입니다. 여기에 `price`를 적으면 자기 자신을 끝없이 부릅니다.
- **값은 다른 이름에:** Python, JavaScript, Dart는 `_price`나 `#price`에 따로 담아 둡니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `price`
- 보기: `this.price`
- 보기: `value`

### 빈칸 Dart

- 보기: `set price int value`
- 보기: `setPrice(int value)`
- 보기: `price(int value)`

### 없는 언어

- 물음: `=`로 값을 넣을 때 검사하는 코드를 끼워 넣을 수 없는 언어는?

### 출력 JavaScript

```javascript
const item = {
  get price() { return 15; },
  set price(value) {},
};
item.price = 99;
console.log(item.price);
```

- 답: `15`
- 보기: `99`
- 보기: `undefined`
- 보기: `오류`
- 풀이: 여기서는 `set`이 받은 값을 쓰지 않습니다. 읽을 때는 `get`이 돌려주는 값이 나옵니다.
