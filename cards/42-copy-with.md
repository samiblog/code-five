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

## JavaScript

```javascript
const a = { name: "니켈", price: 15 };
const b = { ...a, price: 16 };
console.log(a.price, b.price);
```

- 핵심: `const b = { ...a, price: 16 };`
- 가릴 곳: `{ ...a, price: 16 }`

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
