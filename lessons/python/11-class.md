# 클래스와 self

- 하는 일: 자료와 그 자료로 하는 일을 한데 묶고, 출력과 비교를 정합니다.
- 견줄 카드: class-create, method-state, constructor-check, getter, to-string

## 틀을 만들고 객체를 찍습니다

품목마다 이름, 가격, 재고가 따로 놀면 넘길 것이 많아집니다. **클래스**는 이것들을 묶는 틀이고, 그 틀로 만든 하나하나가 **객체**입니다.

`Item("니켈", 15)`를 부르면 `__init__`이 실행됩니다. 받은 값을 `self`에 붙여 두면 객체가 기억합니다.

```python
class Item:
    def __init__(self, name, price):
        self.name = name
        self.price = price

    def cost(self, tons):
        return self.price * tons

a = Item("니켈", 15)
b = Item("철광석", 105)
print(a.name, a.cost(10))
print(b.name, b.cost(10))
```

```text
니켈 150
철광석 1050
```

## self는 지금 그 객체입니다

`a.cost(10)`은 `Item.cost(a, 10)`과 같습니다. 점 앞의 `a`가 첫 인자 `self`로 들어갑니다. 그래서 만들 때는 `self`를 적고, 부를 때는 적지 않습니다.

`self.`을 붙이지 않은 이름은 그 함수 안에서만 삽니다. 객체에 남기려면 꼭 `self.`을 붙입니다.

```python
class Stock:
    def __init__(self, count):
        self.count = count

    def take(self, n):
        if n > self.count:
            raise ValueError("재고 부족")
        self.count -= n

s = Stock(100)
s.take(30)
Stock.take(s, 20)
print(s.count)
```

```text
50
```

값을 바꾸는 길을 메서드로 모으면 규칙도 한곳에 둘 수 있습니다. 여기서는 재고보다 많이 꺼내지 못합니다.

## 보기 좋게 출력하기

객체를 그대로 출력하면 종류와 주소만 나옵니다. 앞뒤에 밑줄 두 개가 붙은 **특별한 메서드**를 만들면 Python이 알맞은 때에 불러 줍니다. `__repr__`은 출력할 때, `__eq__`는 `==`로 견줄 때, `__len__`은 `len`에 넘겼을 때 불립니다.

```python
class Item:
    def __init__(self, name, price):
        self.name = name
        self.price = price

    def __repr__(self):
        name = repr(self.name)
        return f"Item({name}, {self.price})"

    def __eq__(self, o):
        if not isinstance(o, Item):
            return NotImplemented
        return (self.name, self.price) == (
            o.name, o.price)

print([Item("니켈", 15)])
print(Item("니켈", 15) == Item("니켈", 15))
```

```text
[Item('니켈', 15)]
True
```

`repr`은 글에 따옴표를 붙여 보여 줍니다. `isinstance(o, Item)`은 `o`가 `Item`인지 묻고, `NotImplemented`는 ‘이것과는 견줄 줄 모른다’는 답입니다. 이런 코드를 매번 쓰지 않는 방법을 다음 편에서 배웁니다.

## 계산해서 읽는 값

`@property`를 붙인 메서드는 괄호 없이 읽습니다. 다른 값에서 나오는 것은 따로 저장하지 않고 이렇게 계산합니다. 저장해 두면 한쪽만 고쳐 어긋나기 쉽습니다.

이름 앞의 밑줄 `_lots`는 밖에서 건드리지 말라는 약속입니다. 막아 주지는 않습니다.

```python
class Cargo:
    def __init__(self, price):
        self.price = price
        self._lots = []

    def add(self, tons):
        self._lots.append(tons)

    @property
    def value(self):
        return self.price * sum(self._lots)

c = Cargo(105)
c.add(3)
c.add(2)
print(c.value)
```

```text
525
```

## 확인 문제

### 출력

```python
class Box:
    def __init__(self, n):
        n = n + 1
        self.n = n

b = Box(3)
b.n += 1
print(b.n)
```

- 답: `5`
- 보기: `4`
- 보기: `3`
- 보기: `오류`
- 풀이: 만들 때 4를 담고, 밖에서 1을 더했습니다.

### 출력

```python
class Item:
    def __init__(self, name):
        name = name

print(Item("니켈").name)
```

- 답: `오류`
- 보기: `니켈`
- 보기: `None`
- 보기: `name`
- 풀이: `self.name`에 담지 않아 객체에는 `name`이 없습니다. `AttributeError`가 납니다.

### 고르기

- 물음: `s.take(30)`을 부를 때 `self`에 들어가는 것은?
- 답: `s`
- 보기: `30`
- 보기: `Stock`
- 보기: `take`
- 풀이: 점 앞의 객체가 첫 인자로 들어갑니다. `30`은 둘째 인자입니다.
