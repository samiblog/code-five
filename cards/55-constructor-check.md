# 만들 때 값 확인하기

- 번호: 55
- 주제: 클래스와 상속
- 하는 일: 가격이 음수면 객체를 만들지 못하게 막습니다.

## 출력

```text
음수 가격
```

## Python

```python
class Item:
    def __init__(self, price):
        if price < 0:
            raise ValueError("음수 가격")
        self.price = price

try:
    Item(-1)
except ValueError as e:
    print(e)
```

- 핵심: `raise ValueError("음수 가격")`

### 자세히

- **읽는 법:** `Item(-1)`을 부르면 `__init__`이 실행되다가 `raise`에서 멈춥니다. 객체는 변수에 담기지 않고 오류만 밖으로 나갑니다.
- **어디서 확인하나:** 담기 전에 맨 위에서 확인합니다. 그러면 이미 있는 객체는 늘 올바른 값을 가졌다고 믿을 수 있습니다.
- **나중에 바꾸는 값:** `__init__`의 검사는 만들 때 한 번뿐입니다. `item.price = -5`까지 막으려면 `@property`와 setter를 씁니다.
- **`@dataclass`에서는:** `__init__`을 직접 쓰지 않으므로 `__post_init__`에 검사를 적습니다. 값을 다 담은 뒤에 불립니다.
- **`assert`로 하지 않습니다:** `python -O`로 실행하면 `assert`는 건너뜁니다. 밖에서 들어온 값은 `if`와 `raise`로 확인합니다.

```python
from dataclasses import dataclass

@dataclass
class Item:
    name: str
    price: int

    def __post_init__(self):
        if self.price < 0:
            raise ValueError("음수 가격")

print(Item("니켈", 15).price)
try:
    Item("리튬", -1)
except ValueError as e:
    print(e)
```

```text
15
음수 가격
```

## JavaScript

```javascript
class Item {
  constructor(price) {
    if (price < 0) {
      throw new Error("음수 가격");
    }
    this.price = price;
  }
}

try {
  new Item(-1);
} catch (e) {
  console.log(e.message);
}
```

- 핵심: `constructor(price) {`
- 가릴 곳: `constructor`

### 자세히

- **읽는 법:** 생성자 첫머리에서 `price`를 살피고, 음수면 `throw`로 끝냅니다. 던지면 `new Item(-1)`은 객체를 돌려주지 않으므로 잘못된 객체가 남지 않습니다.
- **`NaN`은 빠져나갑니다:** `NaN < 0`은 거짓이고, 빠뜨린 값 `undefined < 0`도 거짓입니다. `if (!(price >= 0))`으로 뒤집어 적으면 둘 다 걸립니다.
- **알맞은 오류:** 타입이 틀리면 `TypeError`, 범위를 벗어나면 `RangeError`를 쓰면 이유가 이름에서 드러납니다. 둘 다 처음부터 있는 종류입니다.
- **만든 뒤에도 바뀔 수 있습니다:** 생성자는 만들 때만 봅니다. 나중에 `item.price = -1`로 바꾸는 것까지 막으려면 `#price`에 감추고 `set`에서 확인합니다.

```javascript
class Item {
  constructor(price) {
    if (!(price >= 0)) {
      throw new RangeError(`가격 ${price}`);
    }
    this.price = price;
  }
}

for (const v of [15, undefined, -1]) {
  try {
    console.log(new Item(v).price);
  } catch (e) {
    console.log(e.name, e.message);
  }
}
```

```text
15
RangeError 가격 undefined
RangeError 가격 -1
```

## Kotlin

```kotlin
class Item(val price: Int) {
    init {
        require(price >= 0) { "음수 가격" }
    }
}

fun main() {
    try {
        Item(-1)
    } catch (e: IllegalArgumentException) {
        println(e.message)
    }
}
```

- 핵심: `init {`
- 가릴 곳: `init`

### 자세히

- **읽는 법:** `init { … }`은 객체를 만들 때 저절로 실행되는 곳입니다. 주 생성자의 괄호에는 코드를 적을 수 없어서 따로 있습니다. `require`가 예외를 던지면 `Item(-1)`은 객체를 돌려주지 못하고 끝납니다.
- **적은 순서대로 실행합니다:** 속성의 처음 값과 `init`은 위에서 아래로 차례로 실행됩니다. `init`에서 쓰는 속성은 그보다 위에 있어야 합니다. `init`은 여러 개 두어도 됩니다.
- **막는 대신 `null`을 주기:** 잘못된 값이 흔히 들어온다면 예외보다, 만들어 주는 함수가 `null`을 돌려주는 편이 다루기 쉽습니다. `companion object` 안에 두고 `?:`로 받습니다.
- **`check`와 다릅니다:** `require`는 받은 값이 틀렸다는 뜻이고, `check`는 지금 상태에서 할 수 없는 일이라는 뜻입니다. 던지는 예외도 다릅니다.

```kotlin
class Item(price: Int) {
    val tax = price / 10

    init {
        println("세금 $tax")
    }

    val total = price + tax

    init {
        println("합계 $total")
    }
}

fun main() {
    Item(100)
}
```

```text
세금 10
합계 110
```

## Go

```go
package main

import (
	"errors"
	"fmt"
)

type Item struct{ price int }

func NewItem(p int) (*Item, error) {
	if p < 0 {
		return nil, errors.New("음수 가격")
	}
	return &Item{p}, nil
}

func main() {
	_, err := NewItem(-1)
	fmt.Println(err)
}
```

- 핵심: `func NewItem(p int) (*Item, error) {`
- 가릴 곳: `(*Item, error)`
- 없음: 생성자가 없습니다. `New`로 시작하는 함수를 따로 만들어, 객체와 오류를 함께 돌려줍니다.

### 자세히

- **읽는 법:** `(*Item, error)`는 `Item`의 포인터와 오류를 돌려줍니다. 잘못된 값이면 `nil`과 이유를, 괜찮으면 `&Item{p}`와 `nil`을 줍니다. `&Item{p}`는 만들면서 바로 그 주소를 얻는 꼴입니다.
- **이름 짓기:** 타입이 하나뿐인 꾸러미면 그냥 `New`라고 합니다. 부르는 쪽이 `item.New(15)`로 읽기 때문입니다. 여럿이면 `NewItem`처럼 타입 이름을 붙입니다.
- **포인터로 줄까 값으로 줄까:** 메서드가 별표로 받거나 여러 곳에서 함께 볼 것이면 포인터, 작고 바뀌지 않는 자료면 값으로 돌려줍니다.
- **지나칠 수 없게 하려면:** 구조체를 다른 꾸러미에 두고 필드를 소문자로 하면 밖에서 `price`를 직접 채울 수 없습니다. 그래도 빈 `Item{}`은 만들어지므로, 제로 값이어도 탈이 없게 짓는 것이 좋습니다.
- **만들 때 꼭 성공해야 하면:** 프로그램 첫머리의 설정처럼 실패하면 계속할 수 없는 것은 `MustNew`라는 이름으로 두고 `panic`을 냅니다.

```go
import "errors"

type Item struct{ price int }

func New(p int) (*Item, error) {
	if p < 0 {
		return nil, errors.New("음수 가격")
	}
	return &Item{price: p}, nil
}

func main() {
	item, err := New(15)
	fmt.Println(item.price, err)
	item, err = New(-1)
	fmt.Println(item == nil, err)
}
```

```text
15 <nil>
true 음수 가격
```

## Dart

```dart
class Item {
  final int price;

  Item(this.price) {
    if (price < 0) {
      throw ArgumentError("음수 가격");
    }
  }
}

void main() {
  try {
    Item(-1);
  } on ArgumentError catch (e) {
    print(e.message);
  }
}
```

- 핵심: `Item(this.price) {`
- 가릴 곳: `this.price`

### 자세히

- **읽는 법:** 생성자 뒤에 `{ }`를 붙이면 필드를 채운 다음 실행할 코드가 됩니다. 여기서 `throw`하면 객체가 만들어지지 않고 부른 쪽으로 오류가 갑니다.
- **`assert`:** `Item(this.price) : assert(price >= 0);`처럼 콜론 뒤에 적을 수도 있습니다. 개발할 때 실수를 찾는 용도이고, 배포한 앱에서는 검사하지 않습니다. `dart run`으로 돌릴 때도 `--enable-asserts`를 붙여야 봅니다.
- **콜론 뒤의 자리:** 생성자의 `:` 뒤는 몸통보다 먼저 필드를 채우는 곳입니다. 받은 값을 계산해 `final` 필드에 넣을 때 씁니다.
- **무엇을 던질까:** 잘못 넘긴 값이면 `ArgumentError`가 맞습니다. `ArgumentError.value(price, "price")`는 어떤 인자가 무슨 값이었는지 함께 적어 줍니다.
- **`const` 생성자:** 몸통을 가질 수 없습니다. 검사가 필요하면 `assert`만 쓸 수 있습니다.

```dart
class Plate {
  final int w, h;
  final int area;
  Plate(this.w, this.h) : area = w * h {
    if (area < 1) {
      throw ArgumentError("좁음");
    }
  }
}

void main() {
  print(Plate(3, 4).area);
  try {
    Plate(0, 4);
  } on ArgumentError catch (e) {
    print(e.message);
  }
}
```

```text
12
좁음
```

## 눈여겨볼 차이

- **Kotlin의 `init`:** 괄호 안에서 값을 받는 일과, 만들 때 할 일을 적는 곳이 나뉘어 있습니다.
- **`require`:** Kotlin에서 조건이 거짓이면 `IllegalArgumentException`을 던지는 함수입니다.
- **Go는 막지 못합니다:** 같은 꾸러미 안에서는 `Item{-1}`로 바로 만들 수 있습니다. `NewItem`을 쓰는 것은 약속입니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `function`
- 보기: `init`
- 보기: `__init__`

### 빈칸 Kotlin

- 보기: `constructor`
- 보기: `fun init`
- 보기: `this`

### 없는 언어

- 물음: 생성자가 없어 `New`로 시작하는 함수로 대신하는 언어는?

### 출력 Kotlin

```kotlin
class Item {
    init { print("A") }
    fun show() = println("B")
}

fun main() {
    Item().show()
}
```

- 답: `AB`
- 보기: `BA`
- 보기: `A`
- 보기: `B`
- 풀이: `init`은 객체를 만드는 동안 실행됩니다. 메서드는 그다음에 부를 수 있습니다.
