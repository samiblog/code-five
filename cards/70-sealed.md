# 정해진 종류만 허용하기

- 번호: 70
- 주제: 클래스와 상속
- 하는 일: 결과를 성공과 실패 둘로만 정해 두고, 빠뜨린 경우가 없는지 확인받습니다.

## 출력

```text
가격 15
실패: 연결 끊김
```

## Python

```python
from dataclasses import dataclass

@dataclass
class Ok:
    price: int

@dataclass
class Fail:
    why: str

type Result = Ok | Fail

def show(r: Result):
    match r:
        case Ok(price):
            print("가격", price)
        case Fail(why):
            print("실패:", why)

show(Ok(15))
show(Fail("연결 끊김"))
```

- 핵심: `type Result = Ok | Fail`
- 없음: 실행을 막는 문법은 없습니다. 종류를 `|`로 묶어 두면 타입 검사 도구가 빠뜨린 경우를 알려 줄 수 있습니다.

### 자세히

- **읽는 법:** `type Result = Ok | Fail`은 ‘`Ok` 아니면 `Fail`’에 `Result`라는 이름을 붙입니다. `case Ok(price):`는 `Ok`인지 확인하면서 안의 값을 `price`에 꺼내 담습니다.
- **검사를 켜는 법:** `match` 끝에 `case _: assert_never(r)`를 둡니다. 종류를 늘리고 다루지 않으면 `mypy`나 `pyright`가 이 줄을 짚습니다. 실행 중에 닿으면 오류가 납니다.
- **꺼내는 순서:** `@dataclass`는 항목을 적은 차례대로 꺼냅니다. `case Ok(price=p):`처럼 이름으로 꺼낼 수도 있습니다.
- **빠뜨리면:** 맞는 `case`가 없으면 `match`는 아무 일도 하지 않고 지나갑니다. 조용히 `None`이 돌아오니 `case _`를 두는 버릇이 좋습니다.
- **버전:** `type` 문은 Python 3.12부터입니다. 그전에는 `Result = Ok | Fail`로 적습니다.

```python
from typing import assert_never

def unit(kind: bool | int) -> str:
    match kind:
        case bool():
            return "참·거짓"
        case int():
            return "숫자"
        case _:
            assert_never(kind)

print(unit(3))
unit("셋")
```

```text
오류: Expected code to be unreachable
```

## JavaScript

```javascript
const ok = { kind: "ok", price: 15 };
const fail = {
  kind: "fail",
  why: "연결 끊김",
};

function show(r) {
  switch (r.kind) {
    case "ok":
      return console.log("가격", r.price);
    case "fail":
      return console.log("실패:", r.why);
  }
}

show(ok);
show(fail);
```

- 핵심: `switch (r.kind) {`
- 가릴 곳: `r.kind`
- 없음: 종류를 묶어 두는 문법이 없습니다. 객체에 `kind` 같은 이름표를 넣어 나눕니다.

### 자세히

- **읽는 법:** 두 객체가 모두 `kind`라는 필드를 갖고, 그 값으로 종류를 구별합니다. `switch (r.kind)`가 이름표를 보고 갈라지며, 종류마다 다른 필드 `price`와 `why`를 읽습니다.
- **빠뜨림 잡기:** `default:`에서 `throw new Error(...)`를 던지게 합니다. 새 종류를 더하고 `switch`를 고치지 않았을 때 조용히 지나가지 않고 바로 드러납니다.
- **만드는 함수를 두기:** `const ok = (price) => ({ kind: "ok", price });`처럼 두면 `kind`를 손으로 적다가 생기는 오타가 줄어듭니다.
- **예외와 견주면:** 연결이 끊기는 일처럼 흔히 있을 실패는 이렇게 값으로 돌려주면 받는 쪽이 두 경우를 함께 보게 됩니다.

```javascript
function show(r) {
  switch (r.kind) {
    case "ok":
      return `가격 ${r.price}`;
    default:
      throw new Error(`모름: ${r.kind}`);
  }
}

console.log(show({ kind: "ok", price: 9 }));
try {
  show({ kind: "wait" });
} catch (e) {
  console.log(e.message);
}
```

```text
가격 9
모름: wait
```

## Kotlin

```kotlin
sealed interface Result
class Ok(val price: Int) : Result
class Fail(val why: String) : Result

fun text(r: Result): String = when (r) {
    is Ok -> "가격 ${r.price}"
    is Fail -> "실패: ${r.why}"
}

fun main() {
    println(text(Ok(15)))
    println(text(Fail("연결 끊김")))
}
```

- 핵심: `sealed interface Result`
- 가릴 곳: `sealed interface`

### 자세히

- **읽는 법:** `sealed interface Result`는 이 약속을 지키는 종류가 여기 적은 것뿐이라고 못박습니다. `is Ok ->` 안에서는 컴파일러가 `r`을 `Ok`로 보므로 `r.price`를, `is Fail ->` 안에서는 `r.why`를 읽습니다.
- **종류마다 다른 값을 담습니다:** `enum`은 모든 값이 같은 모양이지만, `sealed`는 성공에는 가격, 실패에는 이유처럼 담는 것이 달라도 됩니다.
- **담을 값이 없는 종류:** `data object Loading : Result`처럼 `object`로 만듭니다. 하나뿐이므로 `when`에서 `is` 없이 `Loading ->`이라고 적어도 됩니다.
- **`else`를 적지 않습니다:** `else`를 두면 새 종류를 더해도 조용히 그리로 빠집니다. 종류를 모두 적어야 빠진 곳을 알려 줍니다.
- **어디에 적나:** 같은 모듈, 같은 패키지 안에서만 종류를 더할 수 있습니다. 앱에서 화면 상태를 나타낼 때 많이 씁니다.

```kotlin
sealed interface State
data object Loading : State
data class Ready(val n: Int) : State

fun text(s: State) = when (s) {
    Loading -> "읽는 중"
    is Ready -> "${s.n}건"
}

fun main() {
    println(text(Loading))
    println(text(Ready(3)))
    println(Loading)
}
```

```text
읽는 중
3건
Loading
```

## Go

```go
package main

import "fmt"

type Result interface{ isResult() }
type Ok struct{ Price int }
type Fail struct{ Why string }

func (Ok) isResult()   {}
func (Fail) isResult() {}

func show(r Result) {
	switch r := r.(type) {
	case Ok:
		fmt.Println("가격", r.Price)
	case Fail:
		fmt.Println("실패:", r.Why)
	}
}

func main() {
	show(Ok{15})
	show(Fail{"연결 끊김"})
}
```

- 핵심: `type Result interface{ isResult() }`
- 가릴 곳: `isResult()`
- 없음: 종류를 닫아 두는 문법이 없습니다. 소문자로 시작하는 메서드를 약속에 넣으면 다른 꾸러미에서 새 종류를 못 만들지만, 빠뜨린 경우를 알려 주지는 않습니다.

### 자세히

- **읽는 법:** `isResult()`는 아무 일도 하지 않는 표시용 메서드입니다. 이것을 단 `Ok`와 `Fail`만 `Result`에 들어갑니다. `r.(type)`으로 어느 쪽인지 나누면 `r.Price`나 `r.Why`를 쓸 수 있습니다.
- **`default`를 꼭 두기:** 나중에 `Wait`를 더해도 알려 주는 것이 없습니다. `default`에서 `panic`을 내거나 모르는 종류라고 출력하면 빠뜨린 것이 금방 드러납니다.
- **성공과 실패뿐이면 `(값, error)`:** 이 모양을 직접 만들 일은 많지 않습니다. 둘뿐이라면 값과 오류를 함께 돌려주는 것이 Go의 방식입니다. 종류가 셋 이상이고 담는 값이 다를 때 씁니다.
- **`nil`도 들어옵니다:** `var r Result`는 어느 종류도 아닌 `nil`입니다. `switch`의 어떤 `case`에도 걸리지 않고 지나가므로 `default`가 이것도 잡아 줍니다.
- **담는 값이 없으면:** 종류 이름만 필요하면 `iota`로 만든 상수가 더 가볍습니다.

```go
type Event interface{ isEvent() }
type Delay struct{ Days int }
type Cancel struct{}

func (Delay) isEvent()  {}
func (Cancel) isEvent() {}

func main() {
	all := []Event{Delay{3}, Cancel{}}
	for _, e := range all {
		switch e := e.(type) {
		case Delay:
			fmt.Println("늦음", e.Days)
		default:
			fmt.Printf("모름 %T\n", e)
		}
	}
}
```

```text
늦음 3
모름 main.Cancel
```

## Dart

```dart
sealed class Result {}

class Ok extends Result {
  final int price;
  Ok(this.price);
}

class Fail extends Result {
  final String why;
  Fail(this.why);
}

String text(Result r) => switch (r) {
  Ok(:final price) => "가격 $price",
  Fail(:final why) => "실패: $why",
};

void main() {
  print(text(Ok(15)));
  print(text(Fail("연결 끊김")));
}
```

- 핵심: `sealed class Result {}`
- 가릴 곳: `sealed class`

### 자세히

- **읽는 법:** `sealed class Result {}`는 자식을 같은 파일에만 둘 수 있는 부모입니다. `Ok(:final price)`는 `Ok`인지 보고 그 안의 `price`를 꺼내 이름을 붙이는 모양입니다. `price: final price`의 줄임입니다.
- **`_`를 두지 않습니다:** 나머지를 받는 줄이 있으면 종류를 새로 더해도 컴파일러가 알려 주지 못합니다. 종류를 모두 적는 것이 요령입니다.
- **객체를 못 만듭니다:** `sealed`는 `abstract`를 겸합니다. `Result()`는 실행 전에 막힙니다.
- **언제 쓰나:** 종류마다 담는 값이 다를 때 좋습니다. 딸린 값의 모양이 모두 같으면 `enum`이 간단합니다.
- **짝 맞추기를 `if`로:** 한 종류만 볼 때는 `if (r case Ok(:final price))`로 적습니다. Dart 3.0부터 됩니다.

```dart
sealed class Result {}

class Ok extends Result {
  final int price;
  Ok(this.price);
}

class Fail extends Result {}

void main() {
  Result r = Ok(15);
  if (r case Ok(:final price)) {
    print("가격 $price");
  }
  r = Fail();
  print(r is Ok);
}
```

```text
가격 15
false
```

## 눈여겨볼 차이

- **빠뜨리면 막습니다:** Kotlin의 `when`과 Dart의 `switch`를 값으로 쓰면, 모든 종류를 다루지 않은 코드는 실행 전에 오류가 납니다.
- **종류를 더할 때 편합니다:** `Wait`를 새로 만들면, 고쳐야 할 곳을 컴파일러가 모두 짚어 줍니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `interface`
- 보기: `open class`
- 보기: `enum class`

### 빈칸 Dart

- 보기: `class`
- 보기: `final sealed`
- 보기: `enum`

### 출력 Kotlin

```kotlin
sealed interface R
object A : R
object B : R

fun name(r: R): String = when (r) {
    is A -> "A"
}

fun main() = println(name(A))
```

- 답: `오류`
- 보기: `A`
- 보기: `B`
- 보기: `null`
- 풀이: `B`를 다루지 않았으므로 실행하기 전에 오류가 납니다. `sealed`라서 빠진 것을 알 수 있습니다.
