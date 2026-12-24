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
