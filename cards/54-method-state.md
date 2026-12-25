# 메서드로 안의 값 바꾸기

- 번호: 54
- 주제: 클래스와 상속
- 하는 일: 재고를 담은 객체에 메서드로 두 번 더하고 결과를 봅니다.

## 출력

```text
150
```

## Python

```python
class Stock:
    def __init__(self):
        self.count = 100

    def add(self, n):
        self.count += n

stock = Stock()
stock.add(30)
stock.add(20)
print(stock.count)
```

- 핵심: `self.count += n`

### 자세히

- **읽는 법:** `self.count += n`은 이 객체에 담긴 `count`를 읽어 `n`을 더하고 다시 담습니다. `stock.add(30)`에서 `stock`이 `self`, `30`이 `n`입니다.
- **함께 가리키면:** `other = stock`은 복사가 아닙니다. `other.add(10)`을 부르면 `stock.count`도 늘어납니다.
- **돌려줄지 말지:** 안의 값을 바꾸는 메서드는 보통 아무것도 돌려주지 않습니다. `append`와 `sort`도 그렇습니다. 바꾼 것과 새로 만든 것을 헷갈리지 않게 하려는 관례입니다.
- **밖에서 만든 이름:** `stock.conut = 5`처럼 잘못 적어도 새 값이 조용히 생깁니다. 값은 메서드로만 바꾸고, 담을 이름은 `__init__`에 모두 적어 둡니다.

```python
class Stock:
    def __init__(self, count=100):
        self.count = count

    def add(self, n):
        self.count += n

a = Stock()
b = a
b.add(10)
print(a.count, a is b)
print(Stock(5).count)
```

```text
110 True
5
```

## JavaScript

```javascript
class Stock {
  count = 100;

  add(n) {
    this.count += n;
  }
}

const stock = new Stock();
stock.add(30);
stock.add(20);
console.log(stock.count);
```

- 핵심: `this.count += n;`
- 가릴 곳: `this.count`

### 자세히

- **읽는 법:** 클래스 몸통의 `count = 100;`은 객체마다 갖는 필드와 그 처음 값입니다. `add(n)` 안의 `this.count += n`은 점 앞에 있는 그 객체의 필드를 바꿉니다.
- **객체마다 따로:** `new Stock()`을 두 번 하면 `count`도 둘입니다. 한쪽에 더해도 다른 쪽은 그대로입니다.
- **이어 부르기:** 메서드 끝에서 `return this;`를 하면 `stock.add(30).add(20)`처럼 이어 쓸 수 있습니다.
- **메서드만 떼면 `this`를 잃습니다:** `const f = stock.add;`로 담아 `f(30)`을 부르면 점 앞의 객체가 없어 `TypeError`가 납니다. `(n) => stock.add(n)`으로 감싸서 넘깁니다.

```javascript
class Stock {
  count = 100;
  add(n) {
    this.count += n;
    return this;
  }
}

const stock = new Stock();
stock.add(30).add(20);
[5, 5].forEach((n) => stock.add(n));
console.log(stock.count);
console.log(new Stock().count);
```

```text
160
100
```

## Kotlin

```kotlin
class Stock {
    var count = 100

    fun add(n: Int) {
        count += n
    }
}

fun main() {
    val stock = Stock()
    stock.add(30)
    stock.add(20)
    println(stock.count)
}
```

- 핵심: `var count = 100`
- 가릴 곳: `var`

### 자세히

- **읽는 법:** `var count = 100`은 객체마다 따로 갖는 값입니다. `add` 안의 `count += n`은 자기 객체의 `count`를 바꿉니다. `stock.add(30)`에서 점 앞의 `stock`이 바뀌는 객체입니다.
- **객체마다 따로입니다:** `Stock()`을 두 번 부르면 `count`도 둘입니다. 하지만 `val b = a`라고 적으면 새 객체가 아니라 같은 객체에 이름이 하나 더 붙습니다.
- **처음 값이 꼭 있어야 합니다:** 몸통의 속성은 만들 때 값이 정해져야 합니다. 처음 값을 밖에서 받으려면 `class Stock(var count: Int)`로 괄호에 적습니다.
- **메서드로 바꾸는 까닭:** 밖에서 `stock.count = -5`라고 바로 바꿀 수 있으면 잘못된 값을 막기 어렵습니다. `private set`을 붙여 메서드로만 바꾸게 하면 검사할 곳이 한 군데가 됩니다.

```kotlin
class Stock(var count: Int) {
    fun add(n: Int) {
        count += n
    }
}

fun main() {
    val a = Stock(100)
    val b = a
    val c = Stock(100)
    b.add(30)
    println("${a.count} ${c.count}")
}
```

```text
130 100
```

## Go

```go
package main

import "fmt"

type Stock struct{ Count int }

func (s *Stock) Add(n int) {
	s.Count += n
}

func main() {
	stock := Stock{100}
	stock.Add(30)
	stock.Add(20)
	fmt.Println(stock.Count)
}
```

- 핵심: `func (s *Stock) Add(n int) {`
- 가릴 곳: `*Stock`

### 자세히

- **읽는 법:** `(s *Stock)`의 별표는 `Stock`이 있는 자리(포인터)를 받는다는 뜻입니다. 그래서 `s.Count += n`이 원본의 재고를 바꿉니다.
- **부르는 쪽은 그대로:** `stock`은 포인터가 아니지만 `stock.Add(30)`이라고 쓰면 Go가 `(&stock).Add(30)`으로 바꿔 줍니다. 안에서도 `(*s).Count` 대신 `s.Count`로 씁니다.
- **언제 별표를 붙이나:** 값을 바꾸거나, 구조체가 크거나, 복사하면 안 되는 것(잠금 등)이 들었을 때입니다. 작고 바뀌지 않는 값이면 별표 없이 둡니다.
- **한 타입에서는 통일합니다:** 메서드 하나라도 별표가 필요하면 나머지도 별표로 맞추는 것이 관례입니다. 섞이면 인터페이스에 맞는지 헷갈립니다.
- **목록을 돌 때:** `for _, s := range stocks { s.Add(1) }`은 복사본을 바꿉니다. `stocks[i].Add(1)`로 부르거나 `[]*Stock`으로 담습니다.

```go
type Stock struct{ Count int }

func (s *Stock) Add(n int) { s.Count += n }

func main() {
	stocks := []Stock{{100}, {50}}
	for _, s := range stocks {
		s.Add(1)
	}
	fmt.Println(stocks)
	for i := range stocks {
		stocks[i].Add(1)
	}
	fmt.Println(stocks)
}
```

```text
[{100} {50}]
[{101} {51}]
```

## Dart

```dart
class Stock {
  int count = 100;

  void add(int n) {
    count += n;
  }
}

void main() {
  final stock = Stock();
  stock.add(30);
  stock.add(20);
  print(stock.count);
}
```

- 핵심: `int count = 100;`
- 가릴 곳: `int count`

### 자세히

- **읽는 법:** `int count = 100;`은 객체마다 하나씩 갖는 필드이고 처음 값은 100입니다. `add` 안의 `count += n`은 부른 객체의 `count`를 바꿉니다. `void`라서 돌려주는 값은 없습니다.
- **객체마다 따로:** `Stock()`을 두 번 부르면 재고도 둘입니다. 하나를 바꿔도 다른 쪽은 그대로입니다.
- **밖에서도 바꿀 수 있습니다:** 지금은 `stock.count = 0`도 됩니다. 메서드로만 바꾸게 하려면 필드를 `_count`로 감춥니다.
- **이어 부르기 `..`:** 점 두 개를 쓰면 메서드가 값을 돌려주지 않아도 같은 객체에 여러 번 시킬 수 있습니다. `Stock()..add(30)..add(20)`의 결과는 그 객체입니다.
- **바꿀 까닭이 없으면 `final`:** 변하는 필드는 꼭 필요한 것만 둡니다. 나머지는 `final`로 두면 실수가 줄어듭니다.

```dart
class Stock {
  int count = 100;
  void add(int n) => count += n;
}

void main() {
  final a = Stock()
    ..add(30)
    ..add(20);
  final b = Stock();
  print("${a.count} ${b.count}");
}
```

```text
150 100
```

## 눈여겨볼 차이

- **Go의 별표:** `*Stock`으로 받아야 원본이 바뀝니다. 별표를 빼면 복사본만 바뀌고, 오류 없이 100이 그대로 남습니다.
- **`val`과 `final`:** 변수에 다른 객체를 못 넣을 뿐, 객체 안의 값은 바뀝니다. 그래서 `val stock`이어도 재고가 늘어납니다.
- **JavaScript의 `this`:** 빼면 바깥의 `count`를 찾다가 오류가 납니다.

## 퀴즈

### 빈칸 Go

- 보기: `Stock`
- 보기: `&Stock`
- 보기: `this Stock`

### 빈칸 Kotlin

- 보기: `val`
- 보기: `const val`
- 보기: `let`

### 출력 Go

```go
type Stock struct{ Count int }

func (s Stock) Add(n int) { s.Count += n }

func main() {
	stock := Stock{100}
	stock.Add(30)
	fmt.Println(stock.Count)
}
```

- 답: `100`
- 보기: `130`
- 보기: `30`
- 보기: `오류`
- 풀이: 별표 없이 받으면 메서드는 복사본을 바꿉니다. 원래 재고는 그대로입니다.
