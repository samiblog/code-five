# 계산해서 읽는 속성

- 번호: 56
- 주제: 클래스와 상속
- 하는 일: 넓이를 따로 저장하지 않고, 읽을 때마다 가로와 세로로 계산합니다.

## 출력

```text
12
```

## Python

```python
class Plate:
    def __init__(self, w, h):
        self.w, self.h = w, h

    @property
    def area(self):
        return self.w * self.h

print(Plate(3, 4).area)
```

- 핵심: `@property`

### 자세히

- **읽는 법:** 메서드 위에 `@property`를 붙이면 괄호 없이 값처럼 읽습니다. `Plate(3, 4).area`를 읽는 순간 `area` 함수가 불립니다.
- **괄호를 붙이면:** `plate.area()`는 나온 숫자 `12`를 다시 부르려는 것이라 `TypeError`가 납니다.
- **쓰기는 막힙니다:** setter를 만들지 않으면 `plate.area = 5`는 `AttributeError`입니다. 계산한 값과 원래 값이 어긋날 일이 없습니다.
- **한 번만 계산하기:** `functools`의 `cached_property`는 처음 읽을 때 계산해 기억합니다. 재료가 되는 값이 바뀌어도 다시 계산하지 않으니, 바뀌지 않는 객체에 씁니다.

```python
from functools import cached_property

class Prices:
    def __init__(self, nums):
        self.nums = nums

    @cached_property
    def mean(self):
        print("계산")
        n = len(self.nums)
        return sum(self.nums) / n

p = Prices([98, 110])
print(p.mean)
print(p.mean)
```

```text
계산
104.0
104.0
```

## JavaScript

```javascript
class Plate {
  constructor(w, h) {
    this.w = w;
    this.h = h;
  }

  get area() {
    return this.w * this.h;
  }
}

console.log(new Plate(3, 4).area);
```

- 핵심: `get area() {`
- 가릴 곳: `get area()`

### 자세히

- **읽는 법:** 메서드 앞에 `get`을 붙이면 읽을 때 괄호 없이 `.area`로 부릅니다. 점을 찍어 읽는 순간 `return this.w * this.h`가 실행됩니다.
- **값을 넣을 수 없습니다:** `get`만 있으면 읽기 전용입니다. 모듈 파일이나 클래스 안에서 `plate.area = 5`라고 적으면 `TypeError`가 납니다.
- **괄호를 붙이면:** `plate.area()`는 나온 숫자를 함수처럼 부르는 셈이라 `TypeError`가 납니다.
- **객체에도 씁니다:** 클래스 없이 `{ w: 3, get twice() { return this.w * 2; } }`처럼 적을 수 있습니다.
- **`JSON`에는 빠집니다:** 클래스에 적은 `get`은 객체가 직접 담은 값이 아니라서 `JSON.stringify` 결과에 나오지 않습니다.

```javascript
class Plate {
  w = 3;
  h = 4;
  get area() {
    return this.w * this.h;
  }
}

const p = new Plate();
p.w = 10;
console.log(p.area, JSON.stringify(p));
try {
  p.area = 5;
} catch (e) {
  console.log(e.name);
}
```

```text
40 {"w":10,"h":4}
TypeError
```

## Kotlin

```kotlin
class Plate(val w: Int, val h: Int) {
    val area get() = w * h
}

fun main() {
    println(Plate(3, 4).area)
}
```

- 핵심: `val area get() = w * h`
- 가릴 곳: `get()`

### 자세히

- **읽는 법:** `val area`는 속성이고, `get() = w * h`는 읽을 때 실행할 코드입니다. 처음 값을 적는 `=`가 없으므로 따로 저장하지 않습니다. 쓰는 쪽은 `Plate(3, 4).area`처럼 괄호 없이 읽습니다.
- **타입을 적은 꼴:** `val area: Int get() = w * h`라고 적기도 합니다. 여러 줄이면 `get() { … return … }`으로 씁니다. 보통은 `get()`을 다음 줄에 들여 적습니다.
- **함수와 고르는 기준:** 값의 성질처럼 읽히고, 빠르고, 불러도 아무것도 바뀌지 않으면 속성이 어울립니다. 인자가 필요하거나 시간이 걸리면 함수로 만듭니다.
- **처음 읽을 때 한 번만:** `val total by lazy { … }`는 처음 읽는 순간 계산하고 그 값을 담아 둡니다. 오래 걸리지만 안 쓸 수도 있는 값에 씁니다.

```kotlin
class Stock(var count: Int) {
    val worth: Int
        get() = 15 * count
    val report by lazy {
        println("한 번만")
        "단가 15"
    }
}

fun main() {
    val s = Stock(10)
    s.count = 20
    println(s.worth)
    println(s.report)
    println(s.report)
}
```

```text
300
한 번만
단가 15
단가 15
```

## Go

```go
package main

import "fmt"

type Plate struct{ W, H int }

func (p Plate) Area() int {
	return p.W * p.H
}

func main() {
	p := Plate{3, 4}
	fmt.Println(p.Area())
}
```

- 핵심: `fmt.Println(p.Area())`
- 가릴 곳: `Area()`
- 없음: 계산하는 속성이 없습니다. 메서드로 만들고 `Area()`처럼 괄호를 붙여 부릅니다.

### 자세히

- **읽는 법:** `Area`는 `Plate`에 단 메서드입니다. 부를 때마다 `W`와 `H`를 곱합니다. `struct{ W, H int }`는 같은 타입의 두 필드를 한 번에 적은 것입니다.
- **이름에 `Get`을 붙이지 않습니다:** 값을 읽어 주는 메서드는 `Area()`, `Name()`처럼 이름만 씁니다. 표준 라이브러리도 `t.Year()`처럼 씁니다.
- **필드와 이름이 겹치면 안 됩니다:** 한 타입에 `Area` 필드와 `Area` 메서드를 함께 둘 수 없습니다. 감춘 필드는 `area`, 읽는 메서드는 `Area`로 첫 글자만 달리하는 것이 흔한 짝입니다.
- **필드로 시작했다가 바꾸면:** 필드를 메서드로 바꾸면 부르는 곳마다 괄호를 붙여야 합니다. 밖에 내놓는 타입에서 나중에 계산이 들어갈 것 같으면 처음부터 메서드로 둡니다.
- **괄호가 주는 신호:** 괄호가 있으면 계산이 일어난다는 것이 보입니다. 반복문 안에서 여러 번 쓸 거라면 변수에 한 번 담아 둡니다.

```go
type Stock struct {
	in, out int
}

func (s Stock) Left() int {
	return s.in - s.out
}

func (s Stock) Empty() bool {
	return s.Left() == 0
}

func main() {
	s := Stock{in: 100, out: 70}
	fmt.Println(s.Left(), s.Empty())
	s.out = 100
	fmt.Println(s.Left(), s.Empty())
}
```

```text
30 false
0 true
```

## Dart

```dart
class Plate {
  final int w, h;
  Plate(this.w, this.h);

  int get area => w * h;
}

void main() {
  print(Plate(3, 4).area);
}
```

- 핵심: `int get area => w * h;`
- 가릴 곳: `get area`

### 자세히

- **읽는 법:** `get`은 읽을 때 실행되는 메서드를 만듭니다. 이름 `area` 뒤에 괄호가 없고, `=>` 뒤의 계산이 읽은 값입니다. `final int w, h;`는 같은 타입의 필드 둘을 한 줄에 적은 것입니다.
- **여러 줄이면:** `int get area { ... return 값; }`처럼 중괄호를 씁니다.
- **한 번만 계산하기:** `late final area = w * h;`로 적으면 처음 읽을 때 한 번 계산하고 담아 둡니다. 오래 걸리고 결과가 변하지 않을 때 씁니다.
- **게터인가 메서드인가:** 금방 끝나고 객체를 바꾸지 않으면 게터, 오래 걸리거나 무언가를 바꾸면 괄호가 있는 메서드로 만듭니다.
- **클래스 밖에서도:** 파일 맨 위에 `int get today => ...`처럼 적을 수 있습니다.

```dart
class Plate {
  final int w, h;
  Plate(this.w, this.h);

  late final int area = _calc();

  int _calc() {
    print("계산");
    return w * h;
  }
}

void main() {
  final p = Plate(3, 4);
  print(p.area);
  print(p.area);
}
```

```text
계산
12
12
```

## 눈여겨볼 차이

- **괄호가 없습니다:** 쓰는 쪽에서는 저장한 값과 똑같이 `area`로 읽습니다. 나중에 계산으로 바꿔도 쓰는 코드를 고치지 않아도 됩니다.
- **Kotlin의 함정:** `val area = w * h`는 만들 때 한 번만 계산합니다. `get()`을 붙여야 읽을 때마다 계산합니다.
- **읽을 때마다 계산합니다:** 오래 걸리는 일은 속성에 숨기지 않는 편이 좋습니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `area()`
- 보기: `property area()`
- 보기: `function area()`

### 빈칸 Dart

- 보기: `area`
- 보기: `get area()`
- 보기: `property area`

### 없는 언어

- 물음: 괄호 없이 읽는 계산 속성을 만들 수 없는 언어는?

### 출력 Python

```python
class Plate:
    @property
    def area(self):
        return 12

print(Plate().area())
```

- 답: `오류`
- 보기: `12`
- 보기: `None`
- 보기: `0`
- 풀이: `@property`를 붙인 것은 값처럼 읽습니다. 괄호를 붙이면 돌려받은 숫자를 함수처럼 부르는 셈이라 오류가 납니다.
