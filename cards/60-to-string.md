# 객체를 보기 좋게 출력하기

- 번호: 60
- 주제: 클래스와 상속
- 하는 일: 객체를 그대로 출력했을 때 나올 글을 정합니다.

## 출력

```text
니켈 15달러
```

## Python

```python
class Item:
    def __init__(self, price):
        self.price = price

    def __str__(self):
        return f"니켈 {self.price}달러"

print(Item(15))
```

- 핵심: `def __str__(self):`

### 자세히

- **읽는 법:** `print(Item(15))`는 객체의 `__str__`을 불러 그 글을 출력합니다. `str(item)`과 f-string에서도 이 글이 나옵니다. 꼭 글을 돌려줘야 합니다.
- **`__repr__`은 개발자용:** 다시 만들 수 있게 `Item(15)` 같은 모양으로 적는 것이 관례입니다. f-string에서는 `{item!r}`로 부릅니다.
- **하나만 만든다면 `__repr__`:** `__str__`이 없으면 `print`가 `__repr__`을 대신 씁니다. 거꾸로는 되지 않습니다.
- **둘 다 없으면:** `<__main__.Item object at 0x…>`처럼 종류와 주소만 나와 알아보기 어렵습니다.

```python
class Item:
    def __init__(self, price):
        self.price = price

    def __repr__(self):
        return f"Item({self.price!r})"

item = Item(15)
print(item)
print([item, Item("미정")])
```

```text
Item(15)
[Item(15), Item('미정')]
```

## JavaScript

```javascript
class Item {
  constructor(price) {
    this.price = price;
  }

  toString() {
    return `니켈 ${this.price}달러`;
  }
}

console.log(`${new Item(15)}`);
```

- 핵심: `toString() {`
- 가릴 곳: `toString()`

### 자세히

- **읽는 법:** `toString()`은 객체를 글로 바꿔야 할 때 언어가 스스로 부르는 이름입니다. `${}` 안에 객체를 넣으면 이 메서드의 결과가 끼워집니다.
- **만들지 않으면:** `[object Object]`라는 쓸모없는 글이 나옵니다. 화면에 이 글이 보이면 객체를 그대로 글에 넣은 것입니다.
- **불리는 곳:** `String(item)`, `"품목: " + item`, 배열의 `join`에서도 불립니다.
- **JSON은 따로입니다:** `JSON.stringify`는 `toString`이 아니라 `toJSON()`을 찾습니다. 저장할 모양을 바꾸고 싶으면 `toJSON`을 만듭니다.
- **살펴볼 때는 그대로:** 오류를 찾을 때는 `console.log(item)`처럼 객체만 넘기는 편이 안의 필드가 보여 낫습니다. `#`으로 감춘 필드는 나오지 않습니다.

```javascript
class Item {
  price = 15;
  toString() {
    return `니켈 ${this.price}`;
  }
  toJSON() {
    return { nickel: this.price };
  }
}

const item = new Item();
console.log([item, item].join(" / "));
console.log(JSON.stringify(item));
console.log(item);
```

```text
니켈 15 / 니켈 15
{"nickel":15}
Item { price: 15 }
```

## Kotlin

```kotlin
class Item(val price: Int) {
    override fun toString() =
        "니켈 ${price}달러"
}

fun main() {
    println(Item(15))
}
```

- 핵심: `override fun toString() =`
- 가릴 곳: `override fun toString()`

### 자세히

- **읽는 법:** `toString()`은 모든 객체에 이미 있는 메서드입니다. `override`로 내용을 바꿔 적으면 `println(객체)`나 `"$객체"`에서 그 글이 쓰입니다. 따로 부를 필요가 없습니다.
- **바꾸지 않으면:** 클래스 이름 뒤에 `@`와 뜻 모를 글자가 붙은 글이 나옵니다. 무엇이 들었는지 알 수 없으니, 출력해 볼 클래스라면 정해 둡니다.
- **목록 안에서도 됩니다:** `println(listOf(Item(15)))`처럼 목록을 출력해도 하나하나의 `toString()`을 씁니다.
- **누가 읽을 글인가:** `toString()`은 개발하며 들여다보는 글로 두는 편이 좋습니다. 화면에 보일 글은 `label()` 같은 이름으로 따로 만들면 서로 얽히지 않습니다.

```kotlin
data class Raw(val price: Int)

class Item(val price: Int) {
    override fun toString() = "${price}달러"
}

fun main() {
    println(listOf(Item(15), Item(9)))
    println("값: ${Item(15)}")
    println(Raw(15))
}
```

```text
[15달러, 9달러]
값: 15달러
Raw(price=15)
```

## Go

```go
package main

import "fmt"

type Item struct{ Price int }

func (i Item) String() string {
	s := "니켈 %d달러"
	return fmt.Sprintf(s, i.Price)
}

func main() {
	fmt.Println(Item{15})
}
```

- 핵심: `func (i Item) String() string {`
- 가릴 곳: `String() string`

### 자세히

- **읽는 법:** `String() string` 메서드를 달면 `fmt.Println`이 그것을 찾아 부릅니다. 이 모양은 `fmt.Stringer`라는 인터페이스입니다. 이름과 타입이 정확히 같아야 합니다.
- **어디에서 불리나:** `Println`, `%v`, `%s`에서 쓰입니다. 목록이나 사전에 담긴 채로 출력해도 불립니다. `%d`나 `%#v`는 부르지 않습니다.
- **별표로 받으면:** `func (i *Item) String()`으로 만들면 `Println(item)`은 부르지 않고 `Println(&item)`만 부릅니다. 보기 좋은 글을 만드는 메서드는 별표 없이 두는 편이 편합니다.
- **자기 자신을 부르는 실수:** 안에서 `fmt.Sprintf("%v", i)`라고 적으면 다시 `String`을 불러 끝나지 않습니다. 필드를 꺼내 적습니다.
- **살펴볼 때만이라면:** 메서드 없이도 `%+v`가 필드 이름과 값을 보여 줍니다. `String`은 사람에게 보일 정해진 모양이 있을 때 만듭니다.

```go
type Item struct{ Price int }

func (i *Item) String() string {
	return fmt.Sprintf("%d달러", i.Price)
}

func main() {
	item := Item{15}
	fmt.Println(item)
	fmt.Println(&item)
	fmt.Printf("%+v\n", item)
}
```

```text
{15}
15달러
{Price:15}
```

## Dart

```dart
class Item {
  final int price;
  Item(this.price);

  @override
  String toString() => "니켈 $price달러";
}

void main() {
  print(Item(15));
}
```

- 핵심: `String toString() => "니켈 $price달러";`
- 가릴 곳: `toString()`

### 자세히

- **읽는 법:** `String toString()`은 모든 객체가 이미 가진 메서드입니다. `@override`는 그것을 바꿔 쓴다는 표시입니다. `print(Item(15))`가 이 메서드를 불러 나온 글을 찍습니다.
- **끼워 넣을 때도 씁니다:** `"$item"`처럼 문자열에 넣어도, 목록을 출력해도 같은 `toString`이 불립니다.
- **만들지 않으면:** `Instance of 'Item'`이라고만 나옵니다. 값을 보며 고칠 때 불편하니 자료를 담는 클래스에는 만들어 둡니다.
- **화면에 보일 글은 따로:** `toString`은 개발하며 확인하는 용도로 두고, 사용자에게 보일 글은 `label` 같은 이름으로 따로 만드는 편이 좋습니다.
- **비밀은 넣지 않기:** 기록에 그대로 남으므로 암호 같은 값은 적지 않습니다.

```dart
class Item {
  final String name;
  final int price;
  Item(this.name, this.price);

  @override
  String toString() => "$name($price)";
}

void main() {
  print([Item("Ni", 15), Item("Li", 9)]);
  print("고른 것: ${Item("Ni", 15)}");
}
```

```text
[Ni(15), Li(9)]
고른 것: Ni(15)
```

## 눈여겨볼 차이

- **JavaScript는 조금 다릅니다:** `console.log(item)`은 `toString`을 쓰지 않고 안의 값을 펼쳐 보여 줍니다. 백틱 문자열에 넣어야 씁니다.
- **Python의 `__repr__`:** 목록 안에 든 객체를 출력할 때는 `__str__`이 아니라 `__repr__`을 씁니다.
- **자료 묶음은 거저 줍니다:** Python의 `@dataclass`와 Kotlin의 `data class`는 보기 좋은 글을 저절로 만들어 줍니다.

## 퀴즈

### 빈칸 Go

- 보기: `ToString() string`
- 보기: `string() string`
- 보기: `Str() string`

### 빈칸 Kotlin

- 보기: `fun str()`
- 보기: `override fun str()`
- 보기: `fun print()`

### 출력 Python

```python
class Item:
    def __str__(self):
        return "A"

    def __repr__(self):
        return "B"

print([Item()])
```

- 답: `[B]`
- 보기: `[A]`
- 보기: `A`
- 보기: `오류`
- 풀이: 목록은 안에 든 것을 `__repr__`로 보여 줍니다.
