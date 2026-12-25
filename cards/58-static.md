# 클래스에 딸린 값과 함수

- 번호: 58
- 주제: 클래스와 상속
- 하는 일: 객체를 만들지 않고, 클래스 이름으로 환율과 바꾸는 함수를 씁니다.

## 출력

```text
19500
```

## Python

```python
class Money:
    RATE = 1300

    @staticmethod
    def to_won(dollar):
        return dollar * Money.RATE

print(Money.to_won(15))
```

- 핵심: `@staticmethod`

### 자세히

- **읽는 법:** `RATE`는 클래스에 하나만 있는 값입니다. `@staticmethod`가 붙은 함수는 `self`를 받지 않아 `Money.to_won(15)`처럼 클래스 이름으로 부릅니다.
- **`@classmethod`와 고르기:** 클래스에 딸린 값을 읽는다면 `cls`를 받는 `@classmethod`가 낫습니다. `Money.RATE`처럼 이름을 박지 않아, 물려받은 클래스가 바꾼 값을 씁니다.
- **객체로 읽고 쓰기:** `m.RATE`로 읽으면 클래스의 값이 보입니다. 하지만 `m.RATE = 1400`은 그 객체에만 새 값을 만듭니다. 모두 바꾸려면 `Money.RATE = 1400`입니다.
- **무엇을 둘까:** 환율이나 한도처럼 모든 객체가 함께 쓰는 값을 둡니다. 객체마다 다른 값은 `__init__`에서 `self`에 담습니다.

```python
class Money:
    RATE = 1300

    @classmethod
    def to_won(cls, dollar):
        return dollar * cls.RATE

class Euro(Money):
    RATE = 1500

print(Money.to_won(10), Euro.to_won(10))
m = Money()
m.RATE = 1400
print(m.RATE, Money.RATE)
```

```text
13000 15000
1400 1300
```

## JavaScript

```javascript
class Money {
  static RATE = 1300;

  static toWon(dollar) {
    return dollar * Money.RATE;
  }
}

console.log(Money.toWon(15));
```

- 핵심: `static toWon(dollar) {`
- 가릴 곳: `static`

### 자세히

- **읽는 법:** `static`을 붙인 값과 함수는 객체가 아니라 클래스 이름에 딸립니다. 그래서 `new` 없이 `Money.RATE`, `Money.toWon(15)`로 씁니다.
- **객체로는 못 부릅니다:** `new Money().toWon(15)`는 `TypeError`입니다. 객체에는 `static` 메서드가 보이지 않습니다.
- **안에서 부르기:** `static` 함수 안의 `this`는 클래스 자신입니다. `this.RATE`라고 써도 되지만, 함수만 떼어 넘기면 깨지므로 `Money.RATE`가 안전합니다.
- **값은 바뀔 수 있습니다:** `static RATE = 1300;`은 밖에서 `Money.RATE = 1400`으로 바꿀 수 있습니다. 고정된 값이면 클래스 밖 `const`가 더 단단합니다.
- **개수 세기에도:** 만들어진 객체 수처럼 모든 객체가 함께 쓰는 값을 둘 때 알맞습니다.

```javascript
class Ship {
  static count = 0;
  constructor() {
    Ship.count += 1;
  }
}

new Ship();
const ship = new Ship();
console.log(Ship.count);
console.log(ship.count);
```

```text
2
undefined
```

## Kotlin

```kotlin
class Money {
    companion object {
        const val RATE = 1300

        fun toWon(dollar: Int) =
            dollar * RATE
    }
}

fun main() {
    println(Money.toWon(15))
}
```

- 핵심: `companion object {`
- 가릴 곳: `companion object`
- 없음: `static`이 없습니다. `companion object` 안에 적으면 클래스 이름으로 바로 부를 수 있습니다.

### 자세히

- **읽는 법:** `companion object { … }`는 `Money`에 딸린 하나뿐인 객체입니다. 이름을 따로 적지 않아도 `Money.toWon(15)`처럼 클래스 이름으로 씁니다. `const val RATE`는 컴파일할 때 정해지는 상수입니다.
- **무엇을 넣나:** 상수, 그리고 `Item.parse(…)`처럼 객체를 만들어 주는 함수를 주로 넣습니다. 클래스 안의 코드이므로 `private` 생성자도 부를 수 있습니다.
- **파일에 바로 적어도 됩니다:** 클래스와 뜻이 깊지 않은 함수나 상수는 파일 맨 바깥에 적는 것이 Kotlin에서 흔한 방식입니다.
- **객체가 하나면 `object`:** 클래스 없이 `object Rates { … }`라고 적으면, 프로그램에 하나만 있는 객체가 됩니다. `Rates.usd`처럼 바로 씁니다.

```kotlin
object Rates {
    var usd = 1300
}

class Money private constructor(
    val won: Int,
) {
    companion object {
        fun ofDollar(n: Int) =
            Money(n * Rates.usd)
    }
}

fun main() {
    println(Money.ofDollar(2).won)
    Rates.usd = 1400
    println(Money.ofDollar(2).won)
}
```

```text
2600
2800
```

## Go

```go
package main

import "fmt"

const Rate = 1300

func ToWon(dollar int) int {
	return dollar * Rate
}

func main() {
	fmt.Println(ToWon(15))
}
```

- 핵심: `func ToWon(dollar int) int {`
- 가릴 곳: `func`
- 없음: 타입에 딸린 값이나 함수가 없습니다. 꾸러미에 바로 적고, 다른 꾸러미에서는 꾸러미 이름을 붙여 부릅니다.

### 자세히

- **읽는 법:** `const Rate`와 `func ToWon`을 타입 밖, 꾸러미의 맨 바깥에 적었습니다. 같은 꾸러미에서는 이름만으로 부릅니다.
- **꾸러미가 묶는 단위입니다:** `strings.Split`, `math.Round`처럼 밖에서는 꾸러미 이름이 앞에 붙습니다. 다른 언어에서 클래스에 모아 둘 함수를 Go는 꾸러미에 모읍니다. 그래서 `price.ToWon(15)`처럼 읽히게 이름을 짓습니다.
- **함께 쓰는 변수:** `var count int`를 함수 밖에 두면 꾸러미 전체가 함께 씁니다. 아무 데서나 바뀌고, 여러 고루틴이 함께 쓰면 값이 틀어집니다. 되도록 구조체의 필드로 옮깁니다.
- **타입 이름을 붙여 뜻을 드러내기:** `NewItem`, `ParseItem`, `MaxItemPrice`처럼 이름에 타입을 넣으면 무엇에 딸린 것인지 알 수 있습니다.
- **함수 밖에서는 `:=`를 못 씁니다:** `package`와 `import` 아래의 맨 바깥에는 `var`, `const`, `func`, `type`으로 시작하는 선언만 올 수 있습니다.

```go
type Item struct{ Dollar int }

const Rate = 1300

var DefaultItem = Item{Dollar: 10}

func (i Item) Won() int {
	return i.Dollar * Rate
}

func main() {
	fmt.Println(DefaultItem.Won())
	fmt.Println(Item{15}.Won())
}
```

```text
13000
19500
```

## Dart

```dart
class Money {
  static const rate = 1300;

  static int toWon(int dollar) {
    return dollar * rate;
  }
}

void main() {
  print(Money.toWon(15));
}
```

- 핵심: `static int toWon(int dollar) {`
- 가릴 곳: `static`

### 자세히

- **읽는 법:** `static`이 붙으면 객체가 아니라 클래스에 하나만 있습니다. `static const rate = 1300;`은 굳은 값, `toWon`은 객체 없이 부르는 함수입니다. `Money.toWon(15)`처럼 클래스 이름으로 부릅니다.
- **객체로는 못 부릅니다:** `Money().toWon(15)`는 실행 전에 막힙니다. 클래스 안에서는 이름만으로 부를 수 있습니다.
- **`static`과 `const`:** 바뀌지 않는 값이면 `static const`, 실행해야 아는 값이면 `static final`을 씁니다. `static final`은 처음 읽을 때 계산합니다.
- **개수 세기:** `static int made = 0;`을 두고 생성자에서 1씩 더하면 만든 객체 수를 셀 수 있습니다. 모두가 함께 쓰는 값이라 어디서 바뀌는지 놓치기 쉽습니다.
- **함수만 모은 클래스:** 관련 없는 함수를 묶으려고 클래스를 만들지 않습니다. 파일 맨 위에 함수로 두는 것이 Dart답습니다.

```dart
class Item {
  static int made = 0;
  final String name;
  Item(this.name) {
    made++;
  }
}

void main() {
  Item("니켈");
  Item("리튬");
  print(Item.made);
}
```

```text
2
```

## 눈여겨볼 차이

- **꼭 클래스 안일 필요는 없습니다:** Python, JavaScript, Kotlin, Dart도 함수를 클래스 밖에 바로 적을 수 있습니다. 그 클래스와 뜻이 이어질 때만 안에 둡니다.
- **객체를 모릅니다:** 이런 함수 안에서는 어느 객체의 이름이나 가격을 읽을 수 없습니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `class`
- 보기: `const`
- 보기: `shared`

### 빈칸 Kotlin

- 보기: `static`
- 보기: `static object`
- 보기: `companion class`

### 출력 Dart

```dart
class Item {
  static int count = 0;
  Item() {
    count++;
  }
}

void main() {
  Item();
  Item();
  print(Item.count);
}
```

- 답: `2`
- 보기: `1`
- 보기: `0`
- 보기: `오류`
- 풀이: `static` 값은 클래스에 하나뿐이라, 객체 둘이 같은 값을 늘립니다.
