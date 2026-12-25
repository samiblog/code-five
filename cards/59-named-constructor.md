# 다른 방법으로 만들기

- 번호: 59
- 주제: 클래스와 상속
- 하는 일: 생성자 말고도, `니켈:15` 같은 글에서 객체를 만드는 방법을 하나 더 둡니다.

## 출력

```text
니켈 15
```

## Python

```python
class Item:
    def __init__(self, name, price):
        self.name, self.price = name, price

    @classmethod
    def parse(cls, text):
        name, price = text.split(":")
        return cls(name, int(price))

item = Item.parse("니켈:15")
print(item.name, item.price)
```

- 핵심: `@classmethod`

### 자세히

- **읽는 법:** `@classmethod`가 붙은 함수는 객체 대신 클래스를 첫 인자 `cls`로 받습니다. `cls(name, int(price))`는 `Item(...)`과 같이 객체를 만들고, 그것을 돌려줍니다.
- **나누는 까닭:** `__init__`은 다 준비된 값만 받게 두고, 글이나 파일을 풀어 읽는 일은 따로 둡니다. 생성자가 단순해지고 시험하기도 쉽습니다.
- **이름 짓기:** `from_csv`, `from_dict`처럼 `from_`으로 시작하는 이름이 흔합니다. `date.fromisoformat`과 `dict.fromkeys`가 이런 것입니다.
- **기본값으로 될 일이면:** 인자만 조금 다르면 `__init__`의 기본값으로 충분합니다. 받는 자료의 모양이 다를 때 따로 만듭니다.
- **`@dataclass`에서도:** `@classmethod`를 똑같이 씁니다.

```python
from dataclasses import dataclass

@dataclass
class Item:
    name: str
    price: int

    @classmethod
    def from_dict(cls, d):
        price = int(d["가격"])
        return cls(d["품목"], price)

row = {"품목": "니켈", "가격": "15"}
print(Item.from_dict(row))
```

```text
Item(name='니켈', price=15)
```

## JavaScript

```javascript
class Item {
  constructor(name, price) {
    this.name = name;
    this.price = price;
  }

  static parse(text) {
    const [name, price] = text.split(":");
    return new Item(name, Number(price));
  }
}

const item = Item.parse("니켈:15");
console.log(item.name, item.price);
```

- 핵심: `static parse(text) {`
- 가릴 곳: `static`

### 자세히

- **읽는 법:** `static parse(text)`는 객체 없이 부르는 함수입니다. 글을 `:`에서 나눠 두 이름에 담고, `new Item(...)`으로 만든 객체를 돌려줍니다. 가격은 글이라서 `Number`로 바꿉니다.
- **이름 짓기:** `parse`, `from`, `of`, `create`처럼 무엇으로 만드는지 드러나는 이름을 씁니다. 언어에 든 `Array.from`이나 `Object.fromEntries`도 같은 방식입니다.
- **`new this(...)`:** `static` 안의 `this`는 부른 클래스입니다. `new this(...)`로 적으면 자식 클래스에서 불렀을 때 자식 객체가 나옵니다.
- **생성자는 기다리지 못합니다:** `constructor`에는 `async`를 붙일 수 없습니다. 파일이나 서버에서 읽어 만들어야 하면 `static async load()`를 두고 `await Item.load()`로 씁니다.

```javascript
class Item {
  constructor(name) {
    this.name = name;
  }
  static of(name) {
    return new this(name);
  }
}

class Metal extends Item {}

console.log(Item.of("석탄"));
console.log(Metal.of("니켈"));
```

```text
Item { name: '석탄' }
Metal { name: '니켈' }
```

## Kotlin

```kotlin
class Item(val name: String, val n: Int) {
    constructor(text: String) : this(
        text.substringBefore(":"),
        text.substringAfter(":").toInt(),
    )
}

fun main() {
    val item = Item("니켈:15")
    println("${item.name} ${item.n}")
}
```

- 핵심: `constructor(text: String) : this(`
- 가릴 곳: `constructor`

### 자세히

- **읽는 법:** `constructor(text: String)`은 글 하나로 만드는 두 번째 생성자입니다. `: this(…)`가 첫 생성자를 부르며, 쉼표로 나눈 두 값이 `name`과 `n`에 들어갑니다. `substringBefore(":")`는 쌍점 앞, `substringAfter(":")`는 뒤의 글입니다.
- **이름 있는 함수도 좋습니다:** `companion object` 안에 `fun parse(text: String)`을 두면 `Item.parse("니켈:15")`로 부릅니다. 무엇을 하는지 이름으로 보이고, 실패하면 `null`을 돌려줄 수도 있습니다. 생성자는 그럴 수 없습니다.
- **기본값으로 충분할 때:** 인자를 빼고 부르려는 것뿐이면 생성자를 더 만들지 말고 기본값을 둡니다. 두 번째 생성자가 필요한 일은 드뭅니다.
- **실행 순서:** `this(…)`로 부른 첫 생성자와 `init`이 먼저 끝나고, 그다음 두 번째 생성자의 몸통이 실행됩니다.

```kotlin
class Item(val name: String, val n: Int) {
    companion object {
        fun parse(text: String): Item? {
            val p = text.split(":")
            val n = p.last().toIntOrNull()
                ?: return null
            return Item(p[0], n)
        }
    }
}

fun main() {
    println(Item.parse("니켈:15")?.n)
    println(Item.parse("니켈")?.n)
}
```

```text
15
null
```

## Go

```go
package main

import (
	"fmt"
	"strconv"
	"strings"
)

type Item struct {
	Name  string
	Price int
}

func ParseItem(text string) Item {
	a, b, _ := strings.Cut(text, ":")
	price, _ := strconv.Atoi(b)
	return Item{a, price}
}

func main() {
	item := ParseItem("니켈:15")
	fmt.Println(item.Name, item.Price)
}
```

- 핵심: `func ParseItem(text string) Item {`
- 가릴 곳: `ParseItem`

### 자세히

- **읽는 법:** `strings.Cut`이 `:` 앞을 `a`, 뒤를 `b`에 담습니다. `Atoi`로 가격을 정수로 바꿔 `Item{a, price}`를 돌려줍니다. 만드는 일도 보통 함수일 뿐입니다.
- **만드는 함수는 몇 개든:** `NewItem`, `ParseItem`, `ItemFromRow`처럼 이름만 다르면 됩니다. 이름만 봐도 무엇에서 만드는지 알 수 있습니다. 글에서 만들면 `Parse`를 붙이는 것이 흔합니다.
- **오류를 버리지 않기:** 카드는 짧게 하려고 `_`로 버렸습니다. 실제로는 `(Item, error)`를 돌려주고 `:`가 없거나 숫자가 아닌 경우를 알립니다. 안 그러면 `니켈:15원`이 가격 0으로 들어옵니다.
- **서로 부르기:** 검사하는 일은 `NewItem` 하나에 모으고, `ParseItem`은 글을 나눈 뒤 그것을 부르게 하면 규칙이 한 곳에만 남습니다.

```go
import (
	"errors"
	"strconv"
	"strings"
)

func parse(s string) (int, error) {
	_, b, ok := strings.Cut(s, ":")
	if !ok {
		return 0, errors.New("쌍점 없음")
	}
	return strconv.Atoi(b)
}

func main() {
	fmt.Println(parse("니켈:15"))
	fmt.Println(parse("니켈"))
}
```

```text
15 <nil>
0 쌍점 없음
```

## Dart

```dart
class Item {
  final String name;
  final int price;
  Item(this.name, this.price);

  factory Item.parse(String text) {
    final [a, b] = text.split(":");
    return Item(a, int.parse(b));
  }
}

void main() {
  final item = Item.parse("니켈:15");
  print("${item.name} ${item.price}");
}
```

- 핵심: `factory Item.parse(String text) {`
- 가릴 곳: `factory Item.parse`

### 자세히

- **읽는 법:** `Item.parse`는 이름이 붙은 생성자입니다. 앞의 `factory`는 객체를 직접 만들어 `return`하겠다는 뜻입니다. `final [a, b] = ...`는 값이 둘인 목록을 풀어 받습니다. 둘이 아니면 오류가 납니다.
- **`factory`가 필요 없는 꼴:** 값만 정해 주면 되는 경우 `Item.free(this.name) : price = 0;`처럼 콜론 뒤에서 필드를 채웁니다.
- **다른 생성자로 넘기기:** `Item.nickel() : this("니켈", 15);`는 본래 생성자를 그대로 부릅니다.
- **`factory`를 쓰는 때:** 만들기 전에 계산이 여러 줄이거나, 이미 만든 객체를 돌려주거나, 자식 클래스의 객체를 돌려줄 때 씁니다. 그 안에서는 `this`를 쓸 수 없습니다.
- **부르는 모양은 같습니다:** 쓰는 쪽은 `Item.parse(...)`가 `factory`인지 알 필요가 없습니다.

```dart
class Item {
  final String name;
  final int price;
  Item(this.name, this.price);
  Item.free(this.name) : price = 0;
  Item.nickel() : this("니켈", 15);
}

void main() {
  final a = Item.free("견본");
  final b = Item.nickel();
  print("${a.name} ${a.price}");
  print("${b.name} ${b.price}");
}
```

```text
견본 0
니켈 15
```

## 눈여겨볼 차이

- **이름을 못 겹치는 언어:** Python과 JavaScript, Dart는 이름이 같은 생성자를 둘 수 없습니다. 그래서 `Item.parse`처럼 이름을 하나 더 짓습니다.
- **Kotlin은 겹칠 수 있습니다:** 받는 인자가 다르면 생성자를 여러 개 둡니다. 둘째부터는 `constructor`로 적고 `this(...)`로 첫 생성자를 부릅니다.
- **Python의 `cls`:** 클래스 자신이 들어옵니다. 물려받은 클래스에서 부르면 그 클래스의 객체가 나옵니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `init`
- 보기: `fun constructor`
- 보기: `static fun`

### 빈칸 Dart

- 보기: `factory Item`
- 보기: `constructor Item.parse`
- 보기: `new Item.parse`

### 출력 JavaScript

```javascript
class Item {
  constructor() { this.n = 1; }
  constructor(n) { this.n = n; }
}
console.log(new Item(2).n);
```

- 답: `오류`
- 보기: `undefined`
- 보기: `1`
- 보기: `2`
- 풀이: 한 클래스에 `constructor`를 둘 적으면 실행도 하기 전에 문법 오류가 납니다.
