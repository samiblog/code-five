# 상속 대신 품어서 쓰기

- 번호: 68
- 주제: 클래스와 상속
- 하는 일: 창고가 계산기를 물려받지 않고, 안에 하나 두고 일을 맡깁니다.

## 출력

```text
합계 150
```

## Python

```python
class Calculator:
    def total(self, items):
        return sum(items)

class Warehouse:
    def __init__(self, calc):
        self.calc = calc

    def report(self):
        total = self.calc.total([100, 50])
        print("합계", total)

Warehouse(Calculator()).report()
```

- 핵심: `total = self.calc.total([100, 50])`

### 자세히

- **읽는 법:** `Warehouse`는 만들 때 계산기를 받아 `self.calc`에 둡니다. `self.calc.total(...)`은 ‘내가 가진 계산기의 `total`’입니다. 점을 왼쪽부터 하나씩 읽습니다.
- **밖에서 넣기와 안에서 만들기:** 생성자에서 받으면 다른 것으로 바꿔 넣기 쉽습니다. 늘 같은 것이면 `__init__` 안에서 `Calculator()`로 만들어도 됩니다.
- **필요한 것만 열어 둡니다:** 물려받으면 부모의 메서드가 모두 따라옵니다. 품으면 밖에 보일 메서드만 골라 적습니다.
- **목록을 물려받지 않습니다:** `class Stock(list)`보다 `self.items = []`로 품는 편이 다루기 쉽습니다. 목록의 수십 가지 메서드가 내 규칙을 비껴갈 수 있기 때문입니다.
- **함수도 품을 수 있습니다:** 메서드가 하나뿐인 부품은 클래스 대신 함수를 넣으면 됩니다.

```python
class Warehouse:
    def __init__(self, calc):
        self.calc = calc

    def report(self, items):
        print(self.calc(items))

Warehouse(sum).report([100, 50])
Warehouse(max).report([100, 50])
```

```text
150
100
```

## JavaScript

```javascript
class Calculator {
  total(items) {
    return items.reduce((a, b) => a + b, 0);
  }
}

class Warehouse {
  constructor(calc) {
    this.calc = calc;
  }

  report() {
    const sum = this.calc.total([100, 50]);
    console.log("합계", sum);
  }
}

new Warehouse(new Calculator()).report();
```

- 핵심: `const sum = this.calc.total([100, 50]);`
- 가릴 곳: `this.calc`

### 자세히

- **읽는 법:** `new Calculator()`를 `Warehouse`의 생성자에 넘기면 `this.calc`에 담깁니다. 창고는 합계가 필요할 때 `this.calc.total(...)`을 불러 일을 맡깁니다.
- **기본값으로 두기:** `constructor(calc = new Calculator())`라고 적으면 평소에는 그냥 만들고, 바꿔 끼울 때만 넘깁니다.
- **클래스가 아니어도 됩니다:** `total` 메서드가 있는 `{ total: () => 0 }` 같은 객체면 통합니다. 할 일이 하나면 함수만 넘겨도 됩니다.
- **감추기:** 밖에서 계산기를 직접 만지지 않게 하려면 `#calc`에 담습니다.

```javascript
class Warehouse {
  #fee;
  constructor(fee = (ton) => ton * 10) {
    this.#fee = fee;
  }
  bill(ton) {
    return this.#fee(ton);
  }
}

console.log(new Warehouse().bill(3));
const sale = new Warehouse((t) => t * 7);
console.log(sale.bill(3));
```

```text
30
21
```

## Kotlin

```kotlin
class Calculator {
    fun total(all: List<Int>) = all.sum()
}

class Warehouse(val calc: Calculator) {
    fun report() {
        val all = listOf(100, 50)
        println("합계 ${calc.total(all)}")
    }
}

fun main() {
    Warehouse(Calculator()).report()
}
```

- 핵심: `class Warehouse(val calc: Calculator) {`
- 가릴 곳: `val calc: Calculator`

### 자세히

- **읽는 법:** `Warehouse(val calc: Calculator)`는 만들 때 계산기를 받아 속성으로 둡니다. `calc.total(all)`이 일을 맡기는 부분입니다. `Warehouse(Calculator())`는 계산기를 만들어 곧바로 넘긴 것입니다.
- **약속으로 받으면 더 좋습니다:** `Calculator`를 인터페이스로 두면 계산 방법을 갈아 끼우기 쉽습니다. 창고는 어떤 계산기인지 몰라도 됩니다.
- **안에서만 쓸 것은 `private`:** `class Warehouse(private val calc: Calculator)`라고 적으면 밖에서 `calc`를 건드리지 못합니다.
- **`by`로 통째로 맡기기:** `class Warehouse(c: Calculator) : Calculator by c`라고 적으면, 약속한 메서드를 모두 `c`에게 넘기는 코드를 컴파일러가 만들어 줍니다. 필요한 것만 `override`로 바꿉니다. `by` 앞은 인터페이스여야 합니다.

```kotlin
interface Calculator {
    fun total(all: List<Int>): Int
}

class Plain : Calculator {
    override fun total(all: List<Int>) =
        all.sum()
}

class Warehouse(c: Calculator) :
    Calculator by c

fun main() {
    val w = Warehouse(Plain())
    println(w.total(listOf(100, 50)))
}
```

```text
150
```

## Go

```go
package main

import "fmt"

type Calculator struct{}

func (Calculator) Total(a, b int) int {
	return a + b
}

type Warehouse struct {
	calc Calculator
}

func (w Warehouse) Report() {
	sum := w.calc.Total(100, 50)
	fmt.Println("합계", sum)
}

func main() {
	Warehouse{Calculator{}}.Report()
}
```

- 핵심: `calc Calculator`
- 가릴 곳: `calc Calculator`

### 자세히

- **읽는 법:** `calc Calculator`는 이름이 `calc`인 보통 필드입니다. `Warehouse{Calculator{}}`로 창고를 만들며 계산기를 넣어 주고, `w.calc.Total(…)`로 일을 시킵니다.
- **Go에서 먼저 고르는 방법:** 상속이 없으니 큰 것은 작은 것을 필드로 모아 만듭니다. 이름 붙은 필드로 시작하고, 바깥에서도 그 메서드를 그대로 쓰게 하고 싶을 때만 이름을 빼고 품습니다.
- **인터페이스로 두면 갈아 끼웁니다:** 필드의 타입을 `Calculator`가 아니라 ‘`Total`이 있는 것’이라는 약속으로 두면, 다른 계산기나 시험용 가짜를 넣을 수 있습니다.
- **소문자 필드:** `calc`는 밖에서 보이지 않습니다. 창고가 계산기를 쓴다는 것은 속사정으로 남고, 나중에 바꿔도 쓰는 쪽은 모릅니다.
- **만드는 함수에서 넣기:** 다른 꾸러미에서 쓰는 타입이면 `NewWarehouse(calc)`로 넣어 줍니다. 필요한 것이 한눈에 보입니다.

```go
type Adder interface{ Total(a, b int) int }

type Fake struct{}

func (Fake) Total(a, b int) int { return 1 }

type Warehouse struct{ calc Adder }

func (w Warehouse) Report() {
	n := w.calc.Total(100, 50)
	fmt.Println("합계", n)
}

func main() {
	Warehouse{calc: Fake{}}.Report()
}
```

```text
합계 1
```

## Dart

```dart
class Calculator {
  int total(List<int> items) =>
      items.fold(0, (a, b) => a + b);
}

class Warehouse {
  final Calculator calc;
  Warehouse(this.calc);

  void report() {
    print("합계 ${calc.total([100, 50])}");
  }
}

void main() {
  Warehouse(Calculator()).report();
}
```

- 핵심: `final Calculator calc;`
- 가릴 곳: `final Calculator calc`

### 자세히

- **읽는 법:** `Warehouse`는 필드 `calc`에 계산기를 들고 있습니다. 생성자에서 받아 담고, `report`에서 `calc.total(...)`로 일을 맡깁니다. `Warehouse(Calculator())`가 계산기를 만들어 넘기는 자리입니다.
- **감추어 두기:** 밖에서 계산기를 직접 만지지 않게 하려면 `_calc`로 둡니다. 창고가 무엇으로 셈하는지 감추면 나중에 바꾸기 쉽습니다.
- **약속으로 받기:** 필드의 타입을 약속만 적은 클래스로 두면, 그 약속을 지키는 어떤 것이든 넣을 수 있습니다.
- **함수 하나면 함수로:** 맡길 일이 하나뿐이면 클래스 대신 `int Function(List<int>)`를 받아도 됩니다.
- **모두 넘겨주기:** 품은 것의 메서드를 저절로 내보내는 문법은 없습니다. 필요한 메서드만 한 줄로 다시 적습니다.

```dart
class Warehouse {
  final int Function(List<int>) _rule;
  Warehouse(this._rule);

  void report() =>
      print("결과 ${_rule([100, 50])}");
}

void main() {
  Warehouse((p) => p[0] + p[1]).report();
  Warehouse((p) => p.length).report();
}
```

```text
결과 150
결과 2
```

## 눈여겨볼 차이

- **무엇을 고를까:** ‘니켈은 원료의 한 종류다’처럼 말이 되면 상속, ‘창고가 계산기를 쓴다’면 품는 쪽이 맞습니다.
- **갈아 끼우기 쉽습니다:** 밖에서 넣어 주므로, 시험할 때 가짜 계산기를 넣을 수 있습니다.
- **Go에서 이름을 적으면:** `calc Calculator`처럼 이름을 붙이면 `w.calc.Total`로만 부릅니다. 이름 없이 품으면 `w.Total`로도 부를 수 있습니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `calc: Calculator`
- 보기: `val Calculator`
- 보기: `calc = Calculator`

### 빈칸 JavaScript

- 보기: `calc`
- 보기: `super`
- 보기: `this`

### 출력 Go

```go
type Calc struct{}

func (Calc) Week() int { return 7 }

type House struct{ Calc }

func main() {
	fmt.Println(House{}.Week())
}
```

- 답: `7`
- 보기: `0`
- 보기: `오류`
- 보기: `14`
- 풀이: 이름 없이 품었으므로 안에 든 것의 메서드를 바로 부를 수 있습니다.
