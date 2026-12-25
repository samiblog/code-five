# 상속과 dataclass

- 하는 일: 있는 클래스에 덧붙여 새 클래스를 만들고, 자료 묶음을 짧게 적습니다.
- 견줄 카드: inherit, super-constructor, override, data-class, composition

## 물려받고 바꾸기

`class Metal(Material):`은 `Material`이 가진 것을 모두 물려받습니다. 같은 이름의 메서드를 다시 적으면 자식의 것이 쓰입니다. 적지 않은 것은 부모의 것을 그대로 씁니다.

```python
class Material:
    def unit(self):
        return "톤"

    def label(self, n):
        return f"{n}{self.unit()}"

class Lithium(Material):
    def unit(self):
        return "킬로그램"

print(Material().label(30))
print(Lithium().label(30))
```

```text
30톤
30킬로그램
```

`label`은 부모에만 있습니다. 그런데도 `Lithium`에서는 자식의 `unit`을 불렀습니다. `self`가 `Lithium` 객체이고, 찾기는 늘 자식부터 시작하기 때문입니다.

## super로 부모에게 맡기기

자식에 `__init__`을 새로 적으면 부모의 것은 저절로 불리지 않습니다. `super().__init__(...)`로 부모가 담을 것을 맡기고, 자식은 새로 생긴 것만 담습니다.

```python
class Material:
    def __init__(self, name, price):
        self.name = name
        self.price = price

    def label(self):
        return f"{self.name} {self.price}"

class Metal(Material):
    def __init__(self, name, price, purity):
        super().__init__(name, price)
        self.purity = purity

    def label(self):
        base = super().label()
        return f"{base}, {self.purity}%"

print(Metal("니켈", 15, 99).label())
```

```text
니켈 15, 99%
```

## dataclass로 짧게

값을 담는 클래스는 `__init__`, `__repr__`, `__eq__`가 늘 비슷합니다. `@dataclass`를 붙이고 항목과 타입만 적으면 셋을 만들어 줍니다. 앞 편에서 길게 쓴 코드가 네 줄이 됩니다.

메서드도 그대로 넣을 수 있습니다. 물려받으면 부모의 항목 뒤에 자식의 항목이 이어집니다.

```python
from dataclasses import dataclass

@dataclass
class Item:
    name: str
    price: float
    tons: int = 0

    def value(self):
        return self.price * self.tons

a = Item("니켈", 15.5, 20)
print(a)
print(a.value())
print(Item("리튬", 9) == Item("리튬", 9))
```

```text
Item(name='니켈', price=15.5, tons=20)
310.0
True
```

## 바꾸지 않는 묶음

`frozen=True`를 넘기면 만든 뒤 바꿀 수 없습니다. 여러 곳에서 함께 써도 안심할 수 있고, 사전의 키로도 쓸 수 있습니다. 일부만 다른 것이 필요하면 `replace`로 새로 만듭니다.

```python
from dataclasses import dataclass, replace

@dataclass(frozen=True)
class Quote:
    name: str
    price: float

old = Quote("니켈", 15.0)
new = replace(old, price=16.0)
print(old.price, new.price)
stock = {old: 20}
print(stock[Quote("니켈", 15.0)])
```

```text
15.0 16.0
20
```

## 상속은 아껴 씁니다

‘니켈은 원료의 한 종류다’가 자연스러우면 상속입니다. ‘창고가 품목을 가진다’면 물려받지 말고 안에 담습니다. Python은 메서드 이름만 맞으면 어떤 객체든 받으므로, 함께 쓰려고 억지로 같은 부모를 둘 필요도 없습니다.

```python
class Warehouse:
    def __init__(self):
        self.items = {}

    def add(self, name, tons):
        now = self.items.get(name, 0)
        self.items[name] = now + tons

w = Warehouse()
w.add("니켈", 20)
w.add("니켈", 5)
print(w.items)
```

```text
{'니켈': 25}
```

## 확인 문제

### 출력

```python
class A:
    def name(self):
        return "A"
    def show(self):
        return self.name() + "!"

class B(A):
    def name(self):
        return "B"

print(B().show())
```

- 답: `B!`
- 보기: `A!`
- 보기: `AB!`
- 보기: `오류`
- 풀이: `show`는 부모의 것이지만 `self`는 `B` 객체입니다. `name`은 `B`부터 찾습니다.

### 출력

```python
class A:
    def __init__(self):
        self.x = 1

class B(A):
    def __init__(self):
        self.y = 2

print(B().x)
```

- 답: `오류`
- 보기: `1`
- 보기: `2`
- 보기: `None`
- 풀이: `super().__init__()`을 부르지 않아 `x`가 담기지 않았습니다. `AttributeError`가 납니다.

### 고르기

- 물음: `@dataclass`가 저절로 만들어 주지 않는 것은?
- 답: 타입이 맞는지 하는 검사
- 보기: 값을 받아 담는 `__init__`
- 보기: 보기 좋은 출력
- 보기: 내용으로 견주는 `==`
- 풀이: 타입은 표시일 뿐입니다. 검사하려면 `__post_init__`에 직접 적습니다.
