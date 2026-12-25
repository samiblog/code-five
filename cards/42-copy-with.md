# 일부만 바꿔 복사하기

- 번호: 42
- 주제: 클래스와 구조체
- 하는 일: 원래 묶음은 두고 가격만 바꾼 새 묶음을 만듭니다.

## 출력

```text
15 16
```

## Python

```python
from dataclasses import dataclass, replace

@dataclass
class Item:
    name: str
    price: int

a = Item("니켈", 15)
b = replace(a, price=16)
print(a.price, b.price)
```

- 핵심: `b = replace(a, price=16)`

### 자세히

- **읽는 법:** `replace(a, price=16)`은 `a`와 같은 묶음을 새로 만들되 `price`만 16으로 넣습니다. `a`는 바뀌지 않습니다.
- **생성자를 다시 거칩니다:** 새 객체를 만들 때 `__post_init__`의 검사도 다시 실행됩니다. 없는 이름을 적으면 `TypeError`가 납니다.
- **얕은 복사입니다:** 안에 든 목록까지 새로 만들지는 않습니다. 원래 묶음과 새 묶음이 같은 목록을 가리킵니다.
- **안쪽까지 복사:** `copy.deepcopy(a)`가 속에 든 것까지 모두 새로 만듭니다.
- **다른 타입에도:** Python 3.13부터 `copy.replace`가 있어 날짜나 `NamedTuple`에도 같은 방식으로 씁니다. 사전은 `a | {"price": 16}`으로 만듭니다.

```python
from copy import deepcopy

a = {"name": "니켈", "tags": ["배터리"]}
b = a | {"name": "리튬"}
c = deepcopy(a)
b["tags"].append("중국")
print(a["name"], a["tags"])
print(c["tags"])
```

```text
니켈 ['배터리', '중국']
['배터리']
```

## JavaScript

```javascript
const a = { name: "니켈", price: 15 };
const b = { ...a, price: 16 };
console.log(a.price, b.price);
```

- 핵심: `const b = { ...a, price: 16 };`
- 가릴 곳: `{ ...a, price: 16 }`

### 자세히

- **읽는 법:** `{ ...a, price: 16 }`은 새 객체를 만들고 `a`의 필드를 모두 풀어 넣은 다음, `price`만 `16`으로 덮습니다. `a`는 그대로입니다.
- **빼고 복사하기:** `const { price, ...rest } = a;`라고 적으면 `rest`에 가격을 뺀 나머지가 담긴 새 객체가 생깁니다.
- **한 겹만 복사합니다:** 안에 배열이나 객체가 있으면 원본과 복사본이 같은 것을 가리킵니다. 안쪽을 바꾸면 양쪽이 함께 바뀝니다.
- **모두 새로 만들기:** `structuredClone(a)`는 안쪽까지 통째로 복사합니다. 다만 함수가 들어 있으면 오류가 납니다.

```javascript
const a = { name: "니켈", ports: ["부산"] };
const thin = { ...a };
const deep = structuredClone(a);
a.ports.push("포항");
console.log(thin.ports.length);
console.log(deep.ports.length);
const { ports, ...rest } = a;
console.log(rest);
```

```text
2
1
{ name: '니켈' }
```

## Kotlin

```kotlin
data class Item(
    val name: String,
    val price: Int,
)

fun main() {
    val a = Item("니켈", 15)
    val b = a.copy(price = 16)
    println("${a.price} ${b.price}")
}
```

- 핵심: `val b = a.copy(price = 16)`
- 가릴 곳: `a.copy(price = 16)`

### 자세히

- **읽는 법:** `copy`는 `data class`가 저절로 만들어 주는 메서드입니다. `price = 16`처럼 바꿀 속성만 이름을 붙여 적고, 적지 않은 속성은 `a`의 값을 그대로 씁니다. `a`는 바뀌지 않습니다.
- **왜 이렇게 쓰나:** 속성을 `val`로 두고 바꿀 때마다 새 객체를 만들면, 다른 곳에서 들고 있는 값이 몰래 바뀌는 일이 없습니다. 상태를 다루는 앱 코드에서 많이 봅니다.
- **속까지 복사하지는 않습니다:** 속성이 바꿀 수 있는 목록이면 원래 것과 복사본이 같은 목록을 가리킵니다. 속성에는 `listOf`로 만든 읽기 전용 목록을 두는 것이 안전합니다.
- **목록 안의 하나만 바꾸기:** `items.map { if (it.name == "니켈") it.copy(price = 16) else it }`처럼 `map`과 함께 씁니다.

```kotlin
data class Port(
    val name: String,
    val ships: MutableList<String>,
)

fun main() {
    val a = Port("광양", mutableListOf("A"))
    val b = a.copy(name = "포항")
    b.ships.add("B")
    println(a.name)
    println(a.ships)
}
```

```text
광양
[A, B]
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
	a := Item{"니켈", 15}
	b := a
	b.Price = 16
	fmt.Println(a.Price, b.Price)
}
```

- 핵심: `b := a`
- 가릴 곳: `a`
- 없음: 바꿀 값만 적어 복사하는 문법이 없습니다. 구조체는 대입하면 복사되므로, 복사한 뒤 필드를 바꿉니다.

### 자세히

- **읽는 법:** `b := a`가 필드를 모두 복사한 새 값을 만듭니다. 그 뒤 `b.Price = 16`은 `b`만 바꿉니다.
- **함수에 넘길 때도 복사됩니다:** 그래서 값을 받아 바꾸고 돌려주는 함수를 만들면 원본은 안전합니다. `WithPrice(p int) Item` 같은 메서드로 만들어 두면 부르는 쪽이 한 줄이 됩니다.
- **목록과 사전 필드는 함께 씁니다:** 구조체 안에 목록이 있으면 목록의 내용은 복사되지 않습니다. 두 구조체가 같은 배열을 봅니다. 따로 두려면 `b.Tags = slices.Clone(a.Tags)`를 더합니다.
- **포인터로 받으면 복사가 아닙니다:** `p := &a`는 같은 것을 가리킵니다. `p.Price = 16`은 `a`를 바꿉니다. 복사하려면 `b := *p`로 적습니다.

```go
type Item struct {
	Price int
	Tags  []string
}

func (i Item) WithPrice(p int) Item {
	i.Price = p
	return i
}

func main() {
	a := Item{15, []string{"수입"}}
	b := a.WithPrice(16)
	b.Tags[0] = "국산"
	fmt.Println(a, b)
}
```

```text
{15 [국산]} {16 [국산]}
```

## Dart

```dart
class Item {
  final String name;
  final int price;
  Item(this.name, this.price);

  Item copyWith({int? price}) =>
      Item(name, price ?? this.price);
}

void main() {
  final a = Item("니켈", 15);
  final b = a.copyWith(price: 16);
  print("${a.price} ${b.price}");
}
```

- 핵심: `Item(name, price ?? this.price);`
- 가릴 곳: `price ?? this.price`
- 없음: 복사하는 메서드를 만들어 주지 않습니다. `copyWith`라는 이름으로 직접 만드는 것이 관례입니다.

### 자세히

- **읽는 법:** `copyWith({int? price})`는 바꿀 값만 이름을 붙여 받습니다. 넘기지 않으면 `null`이 들어오므로 `price ?? this.price`가 원래 가격을 씁니다. `this.price`는 필드, 그냥 `price`는 받은 인자입니다.
- **필드가 늘면:** 필드마다 `이름 ?? this.이름`을 한 줄씩 더합니다. 빠뜨리면 그 필드는 `copyWith`로 바꿀 수 없으니, 필드를 더할 때 함께 고칩니다.
- **빈 값으로 바꾸기:** 이 꼴로는 필드를 `null`로 되돌릴 수 없습니다. ‘넘기지 않음’과 ‘비움’이 똑같이 `null`이기 때문입니다. 비울 일이 있으면 메서드를 따로 만듭니다.
- **왜 복사하나:** 필드를 `final`로 두면 한 번 만든 객체가 변하지 않습니다. 다른 곳에서 몰래 바뀔 걱정이 없어서, 고치는 대신 새로 만듭니다.

```dart
class Item {
  final String name;
  final int price;
  Item(this.name, {this.price = 0});

  Item copyWith({String? name, int? price})
      =>
      Item(
        name ?? this.name,
        price: price ?? this.price,
      );
}

void main() {
  final a = Item("니켈", price: 15);
  final b = a.copyWith(name: "리튬");
  print("${b.name} ${b.price}");
}
```

```text
리튬 15
```

## 눈여겨볼 차이

- **대입이 복사인 언어는 Go뿐입니다:** 나머지 넷에서 `b = a`라고 쓰면 둘이 같은 묶음을 가리킵니다.
- **JavaScript의 순서:** 뒤에 적은 값이 이깁니다. `{ price: 16, ...a }`라고 쓰면 가격이 원래대로 돌아갑니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `{ price: 16, ...a }`
- 보기: `a.copy({ price: 16 })`
- 보기: `a with { price: 16 }`

### 빈칸 Kotlin

- 보기: `a.copy(price: 16)`
- 보기: `copy(a, price = 16)`
- 보기: `{ ...a, price = 16 }`

### 출력 Python

```python
a = [1, 2]
b = a
b[0] = 9
print(a[0])
```

- 답: `9`
- 보기: `1`
- 보기: `오류`
- 보기: `None`
- 풀이: `b = a`는 복사가 아니라 같은 목록에 이름을 하나 더 붙입니다.
