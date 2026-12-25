# 이미 있는 타입에 기능 더하기

- 번호: 44
- 주제: 클래스와 구조체
- 하는 일: 정수에 ‘원’을 붙이는 기능을 만들어 씁니다.

## 출력

```text
15원
```

## Python

```python
def won(n):
    return f"{n}원"

print(won(15))
```

- 핵심: `print(won(15))`
- 없음: 정수 같은 기본 타입에는 메서드를 더할 수 없습니다. 보통 함수로 만듭니다.

### 자세히

- **읽는 법:** 점 앞에 두는 대신 값을 인자로 받는 함수입니다. `won(15)`는 `15`를 `n`으로 받아 글로 바꿔 돌려줍니다. 부르는 모양만 다를 뿐 하는 일은 같습니다.
- **모아 두기:** 이런 함수가 늘면 `money.py` 같은 파일 하나에 모으고 `import money`로 불러 `money.won(15)`처럼 씁니다.
- **내 타입을 만들기:** 기능이 여럿이면 `class Won(int):`처럼 물려받아 메서드를 더할 수 있습니다. 다만 `Won(15) + 1`의 결과는 다시 보통 `int`입니다.
- **내가 만든 클래스에는 됩니다:** `Item.label = 함수`처럼 밖에서 메서드를 붙일 수 있습니다. 어디서 붙였는지 찾기 어려우니 되도록 클래스 안에 적습니다.

```python
class Won(int):
    def label(self):
        return f"{self:,}원"

w = Won(15000)
print(w.label())
print(type(w + 1).__name__)
```

```text
15,000원
int
```

## JavaScript

```javascript
const won = (n) => `${n}원`;

console.log(won(15));
```

- 핵심: `console.log(won(15));`
- 가릴 곳: `won(15)`
- 없음: 안전하게 더하는 문법이 없습니다. `prototype`을 고치면 되지만 모든 코드에 영향을 주므로, 보통 함수로 만듭니다.

### 자세히

- **읽는 법:** `won`은 숫자를 받아 뒤에 ‘원’을 붙인 글을 돌려주는 함수입니다. 숫자에 메서드를 붙이는 대신 숫자를 함수에 넘깁니다.
- **모아 두기:** 관련된 함수를 파일 하나에 모아 `export`하고, 쓰는 곳에서 `import`합니다. 어디서 온 기능인지 파일 첫머리에 드러납니다.
- **`prototype`이 하는 일:** 모든 숫자는 `Number.prototype`에 있는 메서드를 함께 씁니다. 여기에 `won`을 더하면 프로그램의 모든 숫자에 생깁니다. 다른 라이브러리나 나중에 생길 기능과 이름이 겹칠 수 있어 피합니다.
- **이어 쓰고 싶을 때:** 함수를 겹쳐 부르면 안쪽부터 읽어야 합니다. 중간 값을 변수에 담으면 위에서 아래로 읽힙니다.

```javascript
const comma = (n) =>
  n.toLocaleString("ko-KR");
const won = (text) => `${text}원`;

const text = comma(1500000);
console.log(won(text));
console.log("won" in Number.prototype);
```

```text
1,500,000원
false
```

## Kotlin

```kotlin
fun Int.won() = "${this}원"

fun main() {
    println(15.won())
}
```

- 핵심: `fun Int.won() = "${this}원"`
- 가릴 곳: `Int.won()`

### 자세히

- **읽는 법:** `fun Int.won()`의 `Int.`은 ‘정수에 붙일 함수’라는 뜻입니다. 만든 뒤에는 `15.won()`처럼 원래 있던 메서드같이 부릅니다. `this` 뒤에 한글이 붙으므로 중괄호로 감쌌습니다.
- **속성처럼 만들기:** 확장 속성도 됩니다. `val String.initial get() = take(1)`이라고 적으면 `"니켈".initial`로 읽습니다. `this.`은 빼도 됩니다.
- **`null`에도 붙일 수 있습니다:** `fun Int?.orZero() = this ?: 0`처럼 타입에 `?`를 붙이면 `null`에서도 부를 수 있습니다.
- **할 수 없는 일:** 클래스 안에 감춘 `private` 값은 읽지 못합니다. 이름과 인자가 같은 메서드가 이미 있으면 원래 메서드가 이깁니다.
- **이미 많이 쓰고 있습니다:** `filter`, `trim`, `toInt` 같은 함수가 모두 확장 함수입니다.

```kotlin
fun Int?.orZero() = this ?: 0

val String.initial get() = take(1)

fun List<Int>.spread() = max() - min()

fun main() {
    println("니켈".initial)
    println(null.orZero())
    println(listOf(105, 98, 110).spread())
}
```

```text
니
0
12
```

## Go

```go
package main

import "fmt"

type Won int

func (w Won) Text() string {
	return fmt.Sprintf("%d원", int(w))
}

func main() {
	fmt.Println(Won(15).Text())
}
```

- 핵심: `func (w Won) Text() string {`
- 가릴 곳: `(w Won) Text()`
- 없음: 남이 만든 타입에는 메서드를 더할 수 없습니다. 새 이름의 타입을 만들어 거기에 붙입니다.

### 자세히

- **읽는 법:** `type Won int`는 정수를 바탕으로 한 새 타입입니다. `func (w Won) Text()`가 거기에 메서드를 답니다. `Won(15)`는 15를 `Won`으로 바꾼 값입니다.
- **서로 다른 타입입니다:** `Won`과 `int`는 바로 더할 수 없습니다. `int(w)`나 `Won(n)`으로 바꿔 맞춥니다. 번거롭지만 원과 달러를 섞는 실수를 막아 줍니다.
- **기본 기능은 남습니다:** 바탕이 정수라서 `+`, `<`, 반복이 그대로 됩니다. 목록을 바탕으로 만들면 `len`과 `range`도 됩니다. 다만 바탕 타입에 달린 메서드는 따라오지 않습니다.
- **목록에 메서드 달기:** `type Prices []int`로 이름을 붙이면 `prices.Sum()` 같은 메서드를 만들 수 있습니다. 가장 쓸모 있는 꼴입니다.
- **그냥 함수로도 충분합니다:** 메서드 모양이 꼭 필요하지 않으면 `func wonText(n int) string`이 더 단순합니다. 표준 라이브러리의 `strings`도 이렇게 함수로 되어 있습니다.

```go
type Prices []int

func (p Prices) Sum() int {
	total := 0
	for _, n := range p {
		total += n
	}
	return total
}

func main() {
	p := Prices{105, 98}
	p = append(p, 110)
	fmt.Println(p.Sum(), len(p))
}
```

```text
313 3
```

## Dart

```dart
extension Won on int {
  String won() => "$this원";
}

void main() {
  print(15.won());
}
```

- 핵심: `extension Won on int {`
- 가릴 곳: `on int`

### 자세히

- **읽는 법:** `extension Won on int`는 `int`에 기능을 더하는 묶음이고 이름은 `Won`입니다. 안에 적은 `won()`을 모든 정수에서 부를 수 있습니다.
- **게터도 됩니다:** `String get won => ...`으로 적으면 괄호 없이 `15.won`으로 읽습니다. 필드는 더할 수 없습니다.
- **목록에도 붙입니다:** `on List<int>`나 `on Iterable<num>`처럼 적으면 그 타입의 목록에만 생깁니다. 없는 `sum`을 이렇게 만들 수 있습니다.
- **원래 메서드가 이깁니다:** 타입에 같은 이름의 메서드가 이미 있으면 확장은 쓰이지 않습니다.
- **정해진 타입에만:** 타입을 풀어 놓은 `dynamic` 값에서는 확장을 찾지 못해 실행 중에 오류가 납니다.

```dart
extension Sum on Iterable<num> {
  num get sum {
    num total = 0;
    for (final n in this) {
      total += n;
    }
    return total;
  }
}

void main() {
  print([105, 98].sum);
  print([1.5, 2.5].sum);
}
```

```text
203
4.0
```

## 눈여겨볼 차이

- **Kotlin과 Dart의 확장:** 원래 타입은 바뀌지 않습니다. 확장을 불러온 파일에서만 메서드처럼 쓸 수 있습니다.
- **`this`:** 확장 안에서 `this`는 점 앞에 있는 값, 여기서는 `15`입니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `won(this Int)`
- 보기: `extend Int.won()`
- 보기: `won.Int()`

### 빈칸 Dart

- 보기: `for int`
- 보기: `of int`
- 보기: `: int`

### 출력 Python

```python
int.won = lambda n: f"{n}원"
print((15).won())
```

- 답: `오류`
- 보기: `15`
- 보기: `None`
- 보기: `15원`
- 풀이: 기본 타입 `int`에는 새 메서드를 넣을 수 없어 `TypeError`가 납니다.
