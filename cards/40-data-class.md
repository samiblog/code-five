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

## JavaScript

```javascript
const item = { name: "니켈", price: 15 };
console.log(item.name, item.price);
```

- 핵심: `const item = { name: "니켈", price: 15 };`
- 가릴 곳: `{ name: "니켈", price: 15 }`
- 없음: 자료만 담는 클래스 문법이 없습니다. 객체를 바로 적어서 씁니다.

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
- 없음: 자료만 담는 클래스 문법이 없습니다. 보통 클래스에 `this.이름`으로 받아 담습니다.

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
