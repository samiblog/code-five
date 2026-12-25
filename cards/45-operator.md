# 더하기 기호의 뜻 정하기

- 번호: 45
- 주제: 클래스와 구조체
- 하는 일: 금액 묶음끼리 `+`로 더할 수 있게 합니다.

## 출력

```text
24
```

## Python

```python
class Won:
    def __init__(self, n):
        self.n = n

    def __add__(self, o):
        return Won(self.n + o.n)

print((Won(15) + Won(9)).n)
```

- 핵심: `def __add__(self, o):`

### 자세히

- **읽는 법:** `Won(15) + Won(9)`를 만나면 Python이 `Won(15).__add__(Won(9))`를 부릅니다. `self`가 왼쪽, `o`가 오른쪽입니다. 새 `Won`을 만들어 돌려주고 원래 둘은 그대로 둡니다.
- **다른 기호:** `-`는 `__sub__`, `*`는 `__mul__`, `==`는 `__eq__`, `<`는 `__lt__`입니다. `__lt__`가 있으면 `sorted`로 줄을 세울 수 있습니다.
- **모르는 것이 오면:** 오류를 던지는 대신 `return NotImplemented`로 알립니다. Python이 반대쪽에 물어보고, 그래도 안 되면 `TypeError`를 냅니다.
- **`sum`에 쓰려면:** `sum`은 `0`부터 더하므로 `sum(목록, Won(0))`처럼 시작값을 넘깁니다.
- **언제 쓰나:** 금액, 벡터, 무게처럼 더한다는 뜻이 누구에게나 뻔할 때만 씁니다.

```python
class Won:
    def __init__(self, n):
        self.n = n

    def __add__(self, o):
        if not isinstance(o, Won):
            return NotImplemented
        return Won(self.n + o.n)

    def __lt__(self, o):
        return self.n < o.n

won = [Won(15), Won(9)]
print(sum(won, Won(0)).n, min(won).n)
```

```text
24 9
```

## JavaScript

```javascript
class Won {
  constructor(n) {
    this.n = n;
  }
  plus(o) {
    return new Won(this.n + o.n);
  }
}

console.log(new Won(15).plus(new Won(9)).n);
```

- 핵심: `plus(o) {`
- 가릴 곳: `plus(o)`
- 없음: 기호의 뜻을 새로 정할 수 없습니다. `plus` 같은 메서드를 만들어 부릅니다.

### 자세히

- **읽는 법:** `plus(o)`는 상대를 `o`로 받아 `this.n + o.n`을 담은 새 `Won`을 돌려줍니다. `this`는 점 앞의 금액입니다. 원래 두 금액은 바뀌지 않습니다.
- **이어 부르기:** 새 `Won`을 돌려주므로 `a.plus(b).plus(c)`처럼 계속 이어 쓸 수 있습니다.
- **그냥 `+`를 쓰면:** 오류가 나지 않고 객체가 글로 바뀌어 `[object Object][object Object]`가 됩니다. 이상한 글이 보이면 객체를 더한 것입니다.
- **`valueOf`:** 객체를 계산에 쓸 때 어떤 숫자로 볼지 정하는 메서드입니다. 이것이 있으면 `a > b`처럼 견주기가 됩니다. 다만 `a + b`는 `Won`이 아니라 숫자가 됩니다.

```javascript
class Won {
  constructor(n) {
    this.n = n;
  }
  valueOf() {
    return this.n;
  }
}

const a = new Won(15);
const b = new Won(9);
console.log(a > b, a + b);
console.log({} + {});
```

```text
true 24
[object Object][object Object]
```

## Kotlin

```kotlin
class Won(val n: Int) {
    operator fun plus(o: Won) = Won(n + o.n)
}

fun main() {
    println((Won(15) + Won(9)).n)
}
```

- 핵심: `operator fun plus(o: Won) = Won(n + o.n)`
- 가릴 곳: `operator fun plus`

### 자세히

- **읽는 법:** `operator fun plus(o: Won)`은 `+`를 만났을 때 부를 함수입니다. `Won(15) + Won(9)`는 `Won(15).plus(Won(9))`와 같습니다. `n`은 왼쪽, `o.n`은 오른쪽 값입니다.
- **다른 기호의 이름:** `-`는 `minus`, `*`는 `times`, `/`는 `div`, `[ ]`는 `get`, `in`은 `contains`입니다. `<`와 `>`는 `compareTo`를 만들면 함께 됩니다. 새 기호를 만들 수는 없습니다.
- **오른쪽 타입은 달라도 됩니다:** `operator fun times(k: Int) = Won(n * k)`를 만들면 `Won(15) * 3`을 쓸 수 있습니다. 거꾸로 `3 * Won(15)`는 따로 만들어야 합니다.
- **뜻이 분명할 때만 씁니다:** 금액, 무게, 좌표처럼 누구나 짐작하는 셈에 씁니다. `==`는 `equals`를 쓰므로 `data class`로 두면 됩니다.

```kotlin
data class Won(val n: Int) {
    operator fun times(k: Int) = Won(n * k)
    operator fun compareTo(o: Won) = n - o.n
}

fun main() {
    println(Won(15) * 3)
    println(Won(15) > Won(9))
}
```

```text
Won(n=45)
true
```

## Go

```go
package main

import "fmt"

type Won struct{ N int }

func (w Won) Add(o Won) Won {
	return Won{w.N + o.N}
}

func main() {
	fmt.Println(Won{15}.Add(Won{9}).N)
}
```

- 핵심: `func (w Won) Add(o Won) Won {`
- 가릴 곳: `Add(o Won)`
- 없음: 기호의 뜻을 새로 정할 수 없습니다. `Add` 같은 메서드를 만들어 부릅니다.

### 자세히

- **읽는 법:** `Add`는 `w`에 `o`를 더한 새 `Won`을 돌려줍니다. `Won{15}.Add(Won{9}).N`은 왼쪽부터 읽습니다. 더한 결과에서 `N`을 꺼냅니다.
- **새 값을 돌려줍니다:** 받는 이가 `(w Won)`이라 원래 값은 그대로입니다. 결과를 담지 않으면 사라집니다. 표준 라이브러리의 `time.Time`도 `t.Add(…)`가 새 시각을 돌려줍니다.
- **숫자 하나뿐이면 더 쉬운 길:** `type Won int`로 만들면 `+`와 `<`가 그대로 됩니다. 필드가 여럿일 때만 메서드를 만듭니다.
- **견주기:** 구조체에는 `==`만 있고 `<`는 없습니다. `a.Less(b)`나 음수, 0, 양수를 돌려주는 `a.Compare(b)`를 만듭니다. `Won.Compare`라고 적으면 정렬 함수에 그대로 넘길 수 있습니다.
- **왜 막았을까:** `+`가 보이면 숫자를 더하거나 문자열을 잇는 일이라고 믿을 수 있습니다. 뒤에서 다른 함수가 불리지 않습니다.

```go
type Won int

func main() {
	a, b := Won(15), Won(9)
	fmt.Println(a+b, a > b)

	total := Won(0)
	for _, w := range []Won{a, b, 6} {
		total += w
	}
	fmt.Println(total)
}
```

```text
24 true
30
```

## Dart

```dart
class Won {
  final int n;
  Won(this.n);
  Won operator +(Won o) => Won(n + o.n);
}

void main() {
  print((Won(15) + Won(9)).n);
}
```

- 핵심: `Won operator +(Won o) => Won(n + o.n);`
- 가릴 곳: `operator +`

### 자세히

- **읽는 법:** `Won operator +(Won o)`는 `Won` 하나를 받아 새 `Won`을 돌려주는 메서드이고, 이름이 `+`입니다. `a + b`는 `a`에게 `b`를 넘겨 부르는 것과 같습니다.
- **정할 수 있는 기호:** `+ - * / ~/ % < > <= >= == []`와 `[]=` 등이 있습니다. `&&`, `||`, `??`는 정할 수 없습니다.
- **`+=`는 따라옵니다:** `+`를 만들면 `a += b`도 됩니다. `a = a + b`로 풀어서 실행합니다.
- **두 개짜리와 한 개짜리:** 부호를 뒤집는 `-a`는 `operator -()`로 인자 없이 적습니다. 빼기 `a - b`와 따로 만듭니다.
- **뜻이 분명할 때만:** 금액, 무게, 기간처럼 더한다는 뜻이 뻔한 것에만 씁니다. 애매하면 이름 있는 메서드가 낫습니다.

```dart
class Won {
  final int n;
  Won(this.n);
  Won operator +(Won o) => Won(n + o.n);
  Won operator -() => Won(-n);
  bool operator >(Won o) => n > o.n;
}

void main() {
  var sum = Won(15);
  sum += Won(9);
  print(sum.n);
  print((-sum).n);
  print(sum > Won(20));
}
```

```text
24
-24
true
```

## 눈여겨볼 차이

- **정하는 이름:** Python은 `__add__`, Kotlin은 `operator fun plus`처럼 정해진 이름을 씁니다. Dart는 기호를 그대로 적습니다.
- **Kotlin의 `operator`:** 이름이 `plus`여도 `operator`를 붙이지 않으면 `+`로 쓸 수 없습니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `fun plus`
- 보기: `operator fun add`
- 보기: `operator fun +`

### 빈칸 Dart

- 보기: `operator plus`
- 보기: `plus`
- 보기: `__add__`

### 출력 JavaScript

```javascript
console.log({ n: 1 } + 1);
```

- 답: `[object Object]1`
- 보기: `NaN`
- 보기: `2`
- 보기: `오류`
- 풀이: 객체는 숫자로 바꿀 수 없으면 문자열로 바뀌어 이어 붙습니다.
