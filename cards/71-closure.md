# 값을 기억하는 함수

- 번호: 71
- 주제: 함수와 흐름
- 하는 일: 부를 때마다 하나씩 커지는 번호표 함수를 만들어 돌려줍니다.

## 출력

```text
1
2
```

## Python

```python
def make_counter():
    count = 0
    def next_number():
        nonlocal count
        count += 1
        return count
    return next_number

ticket = make_counter()
print(ticket())
print(ticket())
```

- 핵심: `nonlocal count`

### 자세히

- **읽는 법:** `make_counter`는 안에서 만든 `next_number`를 괄호 없이 돌려줍니다. `ticket()`을 부를 때마다 `next_number`가 실행되고, 바깥의 `count`를 1 늘립니다.
- **`nonlocal`이 없으면:** `count += 1`은 `count`를 안쪽 변수로 봅니다. 아직 값이 없어 `UnboundLocalError`가 납니다. 파일 맨 바깥의 변수를 바꿀 때는 `global`을 씁니다.
- **설정을 품은 함수:** 한 번 정한 값을 기억하는 함수를 만들 때 좋습니다. 아래의 `exchanger(1300)`은 환율을 기억한 함수를 돌려줍니다.
- **반복 안에서 만들 때:** 안쪽 함수는 값이 아니라 변수를 기억합니다. 반복이 끝난 뒤 부르면 모두 마지막 값을 봅니다. `lambda i=i: i`처럼 기본값으로 붙잡아 둡니다.
- **클래스와 고르기:** 기억할 값이 둘을 넘거나 하는 일이 여럿이면 클래스가 읽기 쉽습니다.

```python
def exchanger(rate):
    def convert(n):
        return n * rate
    return convert

won = exchanger(1300)
yen = exchanger(150)
print(won(15), yen(15))

late = [lambda: i for i in range(3)]
kept = [lambda i=i: i for i in range(3)]
print([f() for f in late])
print([f() for f in kept])
```

```text
19500 2250
[2, 2, 2]
[0, 1, 2]
```

## JavaScript

```javascript
function makeCounter() {
  let count = 0;
  return () => {
    count += 1;
    return count;
  };
}

const ticket = makeCounter();
console.log(ticket());
console.log(ticket());
```

- 핵심: `return () => {`
- 가릴 곳: `() =>`

### 자세히

- **읽는 법:** `makeCounter()`는 숫자가 아니라 `() => { ... }`라는 함수를 돌려줍니다. 그 함수는 바깥의 `count`를 쓰므로, `ticket()`을 부를 때마다 같은 `count`가 1씩 커집니다.
- **값이 아니라 변수를 붙듭니다:** 만들 때의 값을 베껴 두는 것이 아닙니다. 바깥 변수가 나중에 바뀌면 함수가 읽는 값도 바뀝니다.
- **감추는 효과:** `count`는 밖에서 직접 읽거나 고칠 수 없습니다. 클래스 없이 상태를 감출 때 씁니다.
- **설정을 기억시키기:** `const times = (k) => (n) => n * k;`처럼 값을 하나 기억한 함수를 만들어 `map`에 넘기는 일이 흔합니다.
- **반복문에서:** `for (let i ...)`는 돌 때마다 새 `i`를 만들어, 안에서 만든 함수가 저마다 제 번호를 기억합니다.

```javascript
const times = (k) => (n) => n * k;
console.log([15, 9].map(times(2)));

let rate = 1300;
const won = (n) => n * rate;
rate = 1400;
console.log(won(1));

const jobs = [];
for (let i = 0; i < 3; i++) {
  jobs.push(() => i);
}
console.log(jobs.map((f) => f()));
```

```text
[ 30, 18 ]
1400
[ 0, 1, 2 ]
```

## Kotlin

```kotlin
fun makeCounter(): () -> Int {
    var count = 0
    return {
        count += 1
        count
    }
}

fun main() {
    val ticket = makeCounter()
    println(ticket())
    println(ticket())
}
```

- 핵심: `fun makeCounter(): () -> Int {`
- 가릴 곳: `() -> Int`

### 자세히

- **읽는 법:** `() -> Int`는 받는 것 없이 정수를 돌려주는 함수 타입입니다. `return { … }`는 중괄호를 실행하는 것이 아니라 함수 자체를 돌려줍니다. `ticket()`이라고 불러야 안이 실행되고, 마지막 줄의 `count`가 결과입니다.
- **함께 쓰는 변수입니다:** 람다는 `count`의 값을 베껴 두는 것이 아니라 변수를 그대로 붙듭니다. 그래서 바깥에서 바꾸면 안에서도 바뀌어 보입니다.
- **`forEach`에서도 같은 일이 있습니다:** `var sum = 0`을 두고 `forEach { sum += it }`이라고 쓰면 바깥 변수가 바뀝니다.
- **설정을 담은 함수:** 바뀌는 값이 아니라 고정된 값을 기억하는 함수도 자주 만듭니다. 예제의 `rate`가 그렇습니다. 기억할 것이 여럿이면 클래스가 읽기 쉽습니다.

```kotlin
fun toWon(rate: Int): (Int) -> Int =
    { dollar -> dollar * rate }

fun main() {
    val usd = toWon(1300)
    println(usd(2))
    var bonus = 0
    val add = { n: Int -> n + bonus }
    bonus = 5
    println(add(10))
}
```

```text
2600
15
```

## Go

```go
package main

import "fmt"

func makeCounter() func() int {
	count := 0
	return func() int {
		count++
		return count
	}
}

func main() {
	ticket := makeCounter()
	fmt.Println(ticket())
	fmt.Println(ticket())
}
```

- 핵심: `func makeCounter() func() int {`
- 가릴 곳: `func() int`

### 자세히

- **읽는 법:** 돌려주는 타입이 `func() int`, 곧 ‘아무것도 받지 않고 정수를 주는 함수’입니다. `return func() int { … }`로 이름 없는 함수를 만들어 돌려줍니다. 그 함수가 바깥의 `count`를 계속 씁니다.
- **값이 아니라 변수를 붙듭니다:** 만들 때의 값을 베끼는 것이 아닙니다. 함수를 만든 뒤 바깥에서 변수를 바꾸면 안에서도 바뀐 값이 보입니다.
- **반복문 안에서 만들기:** Go 1.22부터는 한 바퀴마다 `i`가 새로 생겨서 함수마다 자기 번호를 기억합니다. 그전에는 모두 마지막 값을 보았습니다. 옛 코드의 `i := i`는 그것을 피하려던 줄입니다.
- **쓰는 자리:** 설정을 미리 넣어 둔 함수를 만들 때 좋습니다. `makeFee(3)`이 ‘3을 더하는 함수’를 돌려주는 식입니다.
- **구조체와 고르기:** 기억할 값이 여럿이거나 할 일이 둘 이상이면 필드와 메서드가 있는 구조체가 읽기 쉽습니다.

```go
func makeFee(fee int) func(int) int {
	return func(price int) int {
		return price + fee
	}
}

func main() {
	addFee := makeFee(3)
	fmt.Println(addFee(15))

	n := 1
	show := func() { fmt.Println(n) }
	n = 5
	show()
}
```

```text
18
5
```

## Dart

```dart
int Function() makeCounter() {
  var count = 0;
  return () {
    count += 1;
    return count;
  };
}

void main() {
  final ticket = makeCounter();
  print(ticket());
  print(ticket());
}
```

- 핵심: `int Function() makeCounter() {`
- 가릴 곳: `int Function()`

### 자세히

- **읽는 법:** `int Function()`은 받는 것 없이 정수를 돌려주는 함수의 타입입니다. `makeCounter`가 그런 함수를 돌려줍니다. `return () { ... };`가 이름 없는 함수를 만들어 내보내는 자리입니다.
- **값이 아니라 변수를 붙듭니다:** 안의 함수는 `count`의 그때 값이 아니라 변수를 기억합니다. 밖에서 바꾸면 안에서도 바뀐 값이 보입니다.
- **반복문에서:** `for`에서 만든 함수는 차례마다 제 `i`를 기억합니다. 나중에 불러도 모두 마지막 값이 되는 일이 없습니다.
- **어디에 쓰나:** `where`나 `map`에 넘기는 함수가 바깥의 기준값을 읽는 것도 이것입니다. 상태가 많아지면 클래스로 옮기는 편이 읽기 쉽습니다.

```dart
void main() {
  var limit = 100;
  bool over(int n) => n > limit;
  print(over(105));
  limit = 110;
  print(over(105));

  final jobs = <int Function()>[];
  for (var i = 0; i < 3; i++) {
    jobs.add(() => i);
  }
  print(jobs.map((f) => f()).toList());
}
```

```text
true
false
[0, 1, 2]
```

## 눈여겨볼 차이

- **Python의 `nonlocal`:** 바깥 함수의 변수를 바꾸려면 적어야 합니다. 읽기만 할 때는 필요 없습니다.
- **변수가 살아남습니다:** `makeCounter`가 끝나도 `count`는 사라지지 않습니다. 돌려받은 함수가 붙들고 있기 때문입니다.
- **함수마다 따로:** `makeCounter()`를 한 번 더 부르면 0부터 세는 새 번호표가 나옵니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `Int`
- 보기: `() -> Unit`
- 보기: `fun(): Int`

### 빈칸 Go

- 보기: `int`
- 보기: `func()`
- 보기: `func int`

### 출력 JavaScript

```javascript
const make = () => {
  let n = 0;
  return () => ++n;
};
const a = make();
const b = make();
console.log(a(), b());
```

- 답: `1 1`
- 보기: `1 2`
- 보기: `2 2`
- 보기: `오류`
- 풀이: 부를 때마다 새 `n`이 생기므로, 두 함수는 서로 다른 값을 셉니다.
