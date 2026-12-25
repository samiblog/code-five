# 빈칸을 남긴 부모 클래스

- 번호: 65
- 주제: 클래스와 상속
- 하는 일: 부모는 보고하는 틀만 정하고, 가격은 자식이 꼭 채우게 합니다.

## 출력

```text
가격 15
```

## Python

```python
from abc import ABC, abstractmethod

class Material(ABC):
    @abstractmethod
    def price(self): ...

    def report(self):
        print("가격", self.price())

class Nickel(Material):
    def price(self):
        return 15

Nickel().report()
```

- 핵심: `@abstractmethod`

### 자세히

- **읽는 법:** `ABC`를 물려받은 클래스에서 `@abstractmethod`가 붙은 메서드는 자식이 꼭 채울 빈칸입니다. `report`는 그 빈칸을 `self.price()`로 부릅니다. 부르는 순간 자식의 `price`가 답합니다.
- **빈칸이 남으면:** 부모인 `Material()`이나, `price`를 빠뜨린 자식은 객체를 만들 때 `TypeError`가 납니다. 클래스를 적는 것만으로는 막지 않습니다.
- **`ABC`를 빼먹으면:** `@abstractmethod`만 적어서는 아무것도 막지 못합니다. 둘을 함께 씁니다.
- **속성도 됩니다:** `@property`를 위에, `@abstractmethod`를 바로 아래에 붙입니다.
- **언제 쓰나:** 일하는 순서는 같고 한두 단계만 다를 때 좋습니다. 약속만 필요하고 나눠 줄 코드가 없으면 `Protocol`이 가볍습니다.

```python
from abc import ABC, abstractmethod

class Material(ABC):
    @abstractmethod
    def price(self): ...

class Nickel(Material):
    pass

Nickel()
```

```text
오류: abstract
```

## JavaScript

```javascript
class Material {
  price() {
    throw new Error("price가 필요함");
  }

  report() {
    console.log("가격", this.price());
  }
}

class Nickel extends Material {
  price() {
    return 15;
  }
}

new Nickel().report();
```

- 핵심: `throw new Error("price가 필요함");`
- 가릴 곳: `throw new Error`
- 없음: 추상 클래스가 없습니다. 부모의 메서드가 오류를 던지게 해 두면, 자식이 빼먹었을 때 그 줄을 실행하는 순간 드러납니다.

### 자세히

- **읽는 법:** 부모의 `report`는 `this.price()`를 부르지만, 부모의 `price`는 오류만 던집니다. `Nickel`이 `price`를 새로 적어 채웠으므로 `15`가 나옵니다.
- **빼먹은 자식이 있으면:** 객체는 문제없이 만들어지고 `report()`를 부를 때에야 멈춥니다. 오류 글에 무엇을 채워야 하는지 적어 두면 바로 고칠 수 있습니다.
- **부모를 직접 만들지 못하게:** 생성자에서 `if (new.target === Material) throw ...`라고 적습니다. `new.target`은 `new` 뒤에 적은 클래스입니다.
- **함수로 받는 길:** 바꿀 것이 하나뿐이면 상속 대신 `report(price)`처럼 값이나 함수를 넘겨받는 편이 간단합니다.

```javascript
class Material {
  constructor() {
    if (new.target === Material) {
      throw new TypeError("자식을 쓰세요");
    }
  }
}
class Nickel extends Material {}

console.log(new Nickel());
try {
  new Material();
} catch (e) {
  console.log(e.message);
}
```

```text
Nickel {}
자식을 쓰세요
```

## Kotlin

```kotlin
abstract class Material {
    abstract fun price(): Int

    fun report() {
        println("가격 ${price()}")
    }
}

class Nickel : Material() {
    override fun price() = 15
}

fun main() {
    Nickel().report()
}
```

- 핵심: `abstract fun price(): Int`
- 가릴 곳: `abstract fun`

### 자세히

- **읽는 법:** `abstract class`는 그대로는 객체를 만들 수 없는 부모입니다. `abstract fun price(): Int`는 몸통이 없는 빈칸이라 `=`나 중괄호가 없습니다. 자식이 `override`로 채웁니다. `report()`는 아직 모르는 `price()`를 미리 불러 씁니다.
- **`open`을 적지 않습니다:** `abstract`가 붙은 클래스와 메서드는 이미 열려 있습니다. 빈칸이 아닌 메서드를 자식이 바꾸게 하려면 거기에는 `open`을 붙입니다.
- **속성도 비워 둘 수 있습니다:** `abstract val name: String`을 자식이 `override val name = "니켈"`로 채웁니다.
- **언제 쓰나:** 하는 순서는 같고 한두 군데만 다를 때 알맞습니다. 함께 쓸 코드나 담아 둘 값이 없고 약속만 필요하면 `interface`가 가볍습니다.

```kotlin
abstract class Material(val count: Int) {
    abstract val price: Int
    open fun unit() = "톤"
    fun report() {
        val sum = price * count
        println("$count${unit()} $sum")
    }
}

class Nickel(n: Int) : Material(n) {
    override val price = 15
}

fun main() {
    Nickel(3).report()
}
```

```text
3톤 45
```

## Go

```go
package main

import "fmt"

type Material interface{ Price() int }

func Report(m Material) {
	fmt.Println("가격", m.Price())
}

type Nickel struct{}

func (Nickel) Price() int { return 15 }

func main() {
	Report(Nickel{})
}
```

- 핵심: `func Report(m Material) {`
- 가릴 곳: `m Material`
- 없음: 추상 클래스가 없습니다. 빠진 부분은 인터페이스로 받고, 틀은 보통 함수로 만듭니다.

### 자세히

- **읽는 법:** `Material`은 ‘`Price()`가 있는 것’이라는 약속입니다. `Report`는 그 약속만 보고 틀을 채웁니다. `Nickel`은 가격만 알려 주면 됩니다.
- **빼먹으면 언제 알리나:** `Nickel`에 `Price`가 없으면 `Report(Nickel{})`이라고 넘기는 줄에서 실행 전에 오류가 납니다. 타입을 적은 자리가 아니라 쓰는 자리입니다.
- **미리 확인하는 한 줄:** `var _ Material = Nickel{}`을 함수 밖에 적어 두면, 약속을 지키지 못할 때 바로 그 줄에서 오류가 납니다. 이름이 `_`라서 만들고 버리는 셈입니다.
- **함께 쓰는 값이 있으면:** 공통 필드는 작은 구조체로 만들어 품고, 틀은 함수로 두고, 빈칸은 인터페이스로 받습니다. 추상 클래스 하나가 하던 일을 셋으로 나눈 것입니다.
- **함수 하나면 더 가볍게:** 빈칸이 한 개뿐이면 `func Report(price func() int)`처럼 함수를 넘겨받는 것으로 충분합니다.

```go
type Pricer interface{ Price() int }

type Base struct{ Name string }

type Nickel struct{ Base }

func (Nickel) Price() int { return 15 }

var _ Pricer = Nickel{}

func Report(name string, p Pricer) {
	fmt.Println(name, "가격", p.Price())
}

func main() {
	n := Nickel{Base{"니켈"}}
	Report(n.Name, n)
}
```

```text
니켈 가격 15
```

## Dart

```dart
abstract class Material {
  int price();

  void report() => print("가격 ${price()}");
}

class Nickel extends Material {
  @override
  int price() => 15;
}

void main() {
  Nickel().report();
}
```

- 핵심: `abstract class Material {`
- 가릴 곳: `abstract class`

### 자세히

- **읽는 법:** `abstract class`는 그대로는 객체를 만들 수 없는 클래스입니다. `int price();`는 몸통이 없는 빈칸이고, `report()`는 그 빈칸을 이미 쓰고 있습니다. 자식이 `price`를 채우면 `report`가 돌아갑니다.
- **바로 만들면 막힙니다:** `Material()`이라고 적으면 실행 전에 오류가 납니다. 빈칸이 하나도 없어도 `abstract`가 붙어 있으면 똑같이 막힙니다.
- **빈칸은 게터도 됩니다:** `String get name;`처럼 값을 읽는 자리도 비워 둘 수 있습니다. 자식은 게터로도, `final` 필드로도 채울 수 있습니다.
- **생성자를 둘 수 있습니다:** 객체는 못 만들어도 자식이 `super`로 부를 생성자는 둘 수 있습니다.
- **언제 쓰나:** 순서는 같고 몇 군데만 다를 때 좋습니다. 공통으로 줄 코드가 없으면 약속만 적는 클래스로 충분합니다.

```dart
abstract class Material {
  String get name;
  int price();
  void show() => print("$name ${price()}");
}

class Nickel extends Material {
  @override
  final String name = "니켈";
  @override
  int price() => 15;
}

void main() {
  Nickel().show();
}
```

```text
니켈 15
```

## 눈여겨볼 차이

- **언제 막히나:** Kotlin과 Dart는 자식이 빼먹으면 실행 전에 막습니다. Python은 그 자식의 객체를 만들 때 막습니다.
- **인터페이스와 다른 점:** 추상 클래스는 값을 담고 다 만든 메서드도 줄 수 있습니다. 대신 하나만 물려받습니다. Python은 여럿도 됩니다.
- **Dart:** 추상 클래스 안에서는 몸통 없이 `int price();`로만 적으면 빈칸이 됩니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `open fun`
- 보기: `override fun`
- 보기: `fun`

### 빈칸 Dart

- 보기: `class`
- 보기: `interface class`
- 보기: `final class`

### 출력 Python

```python
from abc import ABC, abstractmethod

class Material(ABC):
    @abstractmethod
    def price(self): ...

class Nickel(Material):
    pass

print(Nickel().price())
```

- 답: `오류`
- 보기: `None`
- 보기: `0`
- 보기: `Nickel`
- 풀이: 빈칸을 채우지 않은 클래스는 객체를 만들 때 `TypeError`가 납니다.
