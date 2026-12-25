# 메서드 약속 정하기

- 번호: 43
- 주제: 클래스와 구조체
- 하는 일: 가격을 알려 주는 메서드가 있는 것이면 무엇이든 받습니다.

## 출력

```text
15
```

## Python

```python
from typing import Protocol

class Priced(Protocol):
    def price(self) -> int: ...

class Nickel:
    def price(self):
        return 15

def show(x: Priced):
    print(x.price())

show(Nickel())
```

- 핵심: `class Priced(Protocol):`

### 자세히

- **읽는 법:** `class Priced(Protocol)`은 ‘`price` 메서드가 있는 것’이라는 약속입니다. `...`은 몸통을 비워 둔다는 뜻입니다. `x: Priced`는 그런 것을 받겠다는 표시입니다.
- **모양만 맞으면 됩니다:** `Nickel`은 `Priced`를 적지 않았습니다. 메서드 이름, 인자, 돌려주는 타입이 맞으면 검사 도구가 통과시킵니다. 남이 만든 클래스에도 쓸 수 있습니다.
- **검사 도구:** `mypy`나 `pyright`를 따로 돌리거나 편집기에서 켭니다. 돌리지 않으면 틀린 것을 넘겨도 실행할 때 `AttributeError`로 알게 됩니다.
- **`isinstance`로 묻기:** 약속 위에 `@runtime_checkable`을 붙이면 실행 중에도 물을 수 있습니다. 메서드 이름이 있는지만 보고 인자는 보지 않습니다.
- **이미 있는 약속:** ‘돌 수 있는 것’은 `collections.abc`의 `Iterable`, ‘부를 수 있는 것’은 `Callable`을 씁니다.

```python
from typing import Protocol
from typing import runtime_checkable

@runtime_checkable
class Priced(Protocol):
    def price(self) -> int: ...

class Nickel:
    def price(self):
        return 15

print(isinstance(Nickel(), Priced))
print(isinstance("니켈", Priced))
```

```text
True
False
```

## JavaScript

```javascript
class Nickel {
  price() {
    return 15;
  }
}

function show(x) {
  console.log(x.price());
}

show(new Nickel());
```

- 핵심: `console.log(x.price());`
- 가릴 곳: `x.price()`
- 없음: 약속을 적는 문법이 없습니다. 메서드가 없으면 그 줄을 실행할 때에야 오류가 납니다.

### 자세히

- **읽는 법:** `show`는 `x`가 무엇인지 묻지 않고 `x.price()`를 부릅니다. `Nickel`이 아니어도 `price` 메서드만 있으면 됩니다. 이런 방식을 흔히 덕 타이핑이라고 합니다.
- **객체를 바로 넘겨도 됩니다:** 클래스 없이 `show({ price: () => 9 })`라고 적어도 통합니다.
- **미리 확인하기:** `typeof x.price === "function"`으로 메서드가 있는지 봅니다. 밖에서 들어온 값을 받는 함수 첫머리에 두면 알기 쉬운 오류를 낼 수 있습니다.
- **약속을 글로 남기기:** 어떤 메서드가 필요한지 함수 위에 주석으로 적습니다. 실행 전에 확인까지 받으려면 JavaScript에 타입을 더한 TypeScript를 씁니다.

```javascript
// x에는 price() 메서드가 있어야 함
function show(x) {
  if (typeof x.price !== "function") {
    console.log("가격을 모름");
    return;
  }
  console.log(x.price());
}

show({ price: () => 9 });
show({ name: "석탄" });
```

```text
9
가격을 모름
```

## Kotlin

```kotlin
interface Priced {
    fun price(): Int
}

class Nickel : Priced {
    override fun price() = 15
}

fun show(x: Priced) = println(x.price())

fun main() {
    show(Nickel())
}
```

- 핵심: `class Nickel : Priced {`
- 가릴 곳: `: Priced`

### 자세히

- **읽는 법:** `interface Priced`는 ‘`price()`라는 함수가 있어야 한다’는 약속입니다. `class Nickel : Priced`가 약속을 지키겠다는 말이고, `override fun price()`가 실제 내용입니다. `show`는 약속만 보고 받습니다.
- **괄호가 없습니다:** 클래스를 물려받을 때는 `: Material()`처럼 괄호를 붙입니다. 인터페이스에는 부를 생성자가 없으니 이름만 적습니다. 쉼표로 여러 개를 이어도 됩니다.
- **속성도 약속합니다:** `val name: String`을 적으면 지키는 쪽이 `override val name = "니켈"`로 채웁니다.
- **그 자리에서 만들기:** 한 번만 쓸 객체는 클래스를 짓지 않고 `object : Priced { … }`로 바로 만듭니다.
- **함수 하나뿐이면:** `fun interface`로 만들면 `Priced { 15 }`처럼 람다로 짧게 만들 수 있습니다.

```kotlin
fun interface Priced {
    fun price(): Int
}

fun show(x: Priced) = println(x.price())

fun main() {
    show(Priced { 15 })
    show(object : Priced {
        override fun price() = 9
    })
}
```

```text
15
9
```

## Go

```go
package main

import "fmt"

type Priced interface {
	Price() int
}

type Nickel struct{}

func (Nickel) Price() int { return 15 }

func show(x Priced) {
	fmt.Println(x.Price())
}

func main() {
	show(Nickel{})
}
```

- 핵심: `type Priced interface {`
- 가릴 곳: `interface`

### 자세히

- **읽는 법:** `Priced`는 ‘`Price()`를 부르면 정수를 주는 것’이라는 약속입니다. `func (Nickel) Price() int`가 그 메서드를 `Nickel`에 답니다. 안에서 쓰지 않으면 받는 이의 이름은 빼도 됩니다.
- **쓰는 쪽이 정합니다:** 약속은 타입을 만든 쪽이 아니라 그것을 받는 함수 옆에 적는 것이 관례입니다. 필요한 메서드만 적습니다. 남이 만든 타입도 메서드만 맞으면 받을 수 있습니다.
- **작게 만듭니다:** 메서드가 하나나 둘인 약속이 많습니다. 하나면 `Reader`, `Stringer`처럼 `-er`로 이름을 짓습니다. 클수록 맞는 타입이 줄어듭니다.
- **포인터로 받은 메서드:** `func (n *Nickel) Price()`로 만들었다면 `Nickel{}`이 아니라 `&Nickel{}`을 넘겨야 합니다. 값을 넘기면 `method Price has pointer receiver` 오류가 납니다.
- **미리 만들지 않기:** 구현이 하나뿐이면 구조체를 바로 쓰고, 둘째 것이 생기거나 시험용 가짜가 필요할 때 약속을 만듭니다.

```go
type Priced interface{ Price() int }
type Stock struct{ price int }

func (s *Stock) Price() int {
	return s.price
}

func sum(items ...Priced) int {
	total := 0
	for _, x := range items {
		total += x.Price()
	}
	return total
}

func main() {
	fmt.Println(sum(&Stock{15}, &Stock{9}))
}
```

```text
24
```

## Dart

```dart
abstract interface class Priced {
  int price();
}

class Nickel implements Priced {
  int price() => 15;
}

void show(Priced x) => print(x.price());

void main() {
  show(Nickel());
}
```

- 핵심: `class Nickel implements Priced {`
- 가릴 곳: `implements Priced`

### 자세히

- **읽는 법:** `abstract interface class`는 약속만 적는 클래스입니다. `int price();`는 몸통이 없는 메서드입니다. `implements Priced`를 적은 클래스는 그 메서드를 꼭 만들어야 합니다.
- **앞의 두 낱말:** `abstract`는 객체를 바로 만들지 못하게 하고, `interface`는 다른 파일에서 물려받지 말고 약속으로만 쓰라는 뜻입니다. `interface`는 Dart 3.0부터 있습니다.
- **모든 클래스가 약속이 됩니다:** 보통 클래스도 `implements` 뒤에 적을 수 있습니다. 이때는 몸통을 물려받지 않으므로 메서드와 필드를 모두 새로 만들어야 합니다.
- **여러 약속:** `implements A, B`처럼 쉼표로 여러 개를 지킬 수 있습니다.
- **`@override`를 붙이면:** 약속한 메서드 위에 적어 두면 이름을 잘못 썼을 때 편집기가 알려 줍니다.

```dart
class Clock {
  String now() => "09:00";
}

class FakeClock implements Clock {
  @override
  String now() => "00:00";
}

void show(Clock c) => print(c.now());

void main() {
  show(Clock());
  show(FakeClock());
}
```

```text
09:00
00:00
```

## 눈여겨볼 차이

- **밝혀 적는 언어:** Kotlin은 `: Priced`, Dart는 `implements Priced`로 약속을 지킨다고 적습니다.
- **적지 않아도 되는 언어:** Go는 메서드만 갖추면 저절로 맞는 것으로 봅니다. Python의 `Protocol`도 같지만, 실행이 아니라 타입 검사 도구가 확인합니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `implements Priced`
- 보기: `: Priced()`
- 보기: `extends Priced`

### 빈칸 Go

- 보기: `protocol`
- 보기: `struct`
- 보기: `abstract`

### 없는 언어

- 물음: 메서드 약속을 코드로 적어 둘 문법이 없는 언어는?

### 출력 JavaScript

```javascript
const show = (x) => x.price();
console.log(show({}));
```

- 답: `오류`
- 보기: `undefined`
- 보기: `null`
- 보기: `0`
- 풀이: 없는 메서드를 부르면 실행할 때 `TypeError`가 납니다.
