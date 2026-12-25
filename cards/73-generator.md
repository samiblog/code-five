# 하나씩 만들어 내기

- 번호: 73
- 주제: 함수와 흐름
- 하는 일: 목록을 다 만들어 두지 않고, 달라고 할 때마다 다음 값을 만듭니다. 세 개만 받고 멈춥니다.

## 출력

```text
1
2
4
```

## Python

```python
def doubles():
    n = 1
    while True:
        yield n
        n *= 2

for n in doubles():
    if n > 4:
        break
    print(n)
```

- 핵심: `yield n`

### 자세히

- **읽는 법:** `yield`가 있는 함수는 부르기만 해서는 실행되지 않습니다. `for`가 값을 달라고 할 때마다 `yield`까지 움직입니다. `n *= 2`는 다음 값을 달라고 할 때 실행됩니다.
- **하나만 받기:** `next(g)`로 다음 값을 받습니다. 더 없으면 `StopIteration`이 납니다. `next(g, None)`은 대신 `None`을 줍니다.
- **한 번 쓰면 끝:** 다 꺼낸 제너레이터는 다시 돌아도 비어 있습니다. 다시 쓰려면 함수를 한 번 더 부릅니다.
- **짧게 쓰기:** `(n * 2 for n in nums)`처럼 괄호로 감싼 식도 제너레이터입니다. `sum`이나 `max`에 넘길 때는 괄호를 겹쳐 적지 않아도 됩니다.
- **몇 개만 받기:** `itertools`의 `islice(g, 3)`은 앞의 셋만 받습니다. 다른 제너레이터의 값을 그대로 내보낼 때는 `yield from`을 씁니다.

```python
from itertools import islice

def doubles():
    n = 1
    while True:
        yield n
        n *= 2

g = doubles()
print(next(g), next(g))
print(list(islice(g, 3)))
```

```text
1 2
[4, 8, 16]
```

## JavaScript

```javascript
function* doubles() {
  let n = 1;
  while (true) {
    yield n;
    n *= 2;
  }
}

for (const n of doubles()) {
  if (n > 4) break;
  console.log(n);
}
```

- 핵심: `function* doubles() {`
- 가릴 곳: `function*`

### 자세히

- **읽는 법:** `function` 뒤의 `*`가 하나씩 내주는 함수라는 표시입니다. 이런 함수를 제너레이터라고 합니다. `yield n`에서 값을 건네고 멈췄다가, `for`가 다음 값을 달라고 하면 `n *= 2`부터 이어 갑니다.
- **부른다고 시작하지 않습니다:** `doubles()`는 준비된 객체만 돌려줍니다. 첫 값을 달라고 할 때 비로소 몸통이 실행됩니다.
- **직접 하나씩:** `next()`를 부르면 `{ value: 1, done: false }`처럼 값과 끝났는지를 함께 줍니다.
- **앞의 몇 개만:** Node 22부터 `doubles().take(3).toArray()`로 셋만 배열에 담을 수 있습니다. `map`과 `filter`도 붙습니다.
- **끝없는 것을 펼치지 않기:** `[...doubles()]`는 끝나지 않아 프로그램이 멈춘 듯 보이다가 메모리가 바닥납니다.

```javascript
function* doubles() {
  let n = 1;
  while (true) {
    yield n;
    n *= 2;
  }
}

const g = doubles();
console.log(g.next());
console.log(g.next().value);
console.log(doubles().take(4).toArray());
```

```text
{ value: 1, done: false }
2
[ 1, 2, 4, 8 ]
```

## Kotlin

```kotlin
val doubles = sequence {
    var n = 1
    while (true) {
        yield(n)
        n *= 2
    }
}

fun main() {
    for (n in doubles) {
        if (n > 4) break
        println(n)
    }
}
```

- 핵심: `val doubles = sequence {`
- 가릴 곳: `sequence`

### 자세히

- **읽는 법:** `sequence { … }`는 값을 차례로 내주는 물건을 만듭니다. 타입은 `Sequence<Int>`입니다. 만드는 순간에는 안이 실행되지 않고, `for`가 값을 달라고 할 때마다 `yield`까지 나아갑니다.
- **몇 개만 받기:** `doubles.take(3).toList()`는 앞의 셋을 목록으로 만듭니다. 끝이 없는 것에 `take` 없이 `toList()`를 부르면 끝나지 않습니다.
- **앞의 값으로 다음을 만들 때:** `generateSequence(1) { it * 2 }`가 같은 일을 한 줄로 합니다. 중괄호가 `null`을 내면 거기서 끝납니다.
- **큰 목록을 다룰 때:** `list.asSequence().filter { }.map { }.first()`는 중간 목록을 만들지 않고 값 하나씩 끝까지 보냅니다. 필요한 만큼만 계산합니다. 작은 목록이면 그냥 이어 불러도 충분합니다.

```kotlin
fun main() {
    val up = generateSequence(1) { it * 2 }
    println(up.take(5).toList())
    val hit = listOf(98, 105, 110)
        .asSequence()
        .map {
            println("계산 $it")
            it * 2
        }
        .first { it > 200 }
    println(hit)
}
```

```text
[1, 2, 4, 8, 16]
계산 98
계산 105
210
```

## Go

```go
package main

import "fmt"

func doubles(yield func(int) bool) {
	n := 1
	for yield(n) {
		n *= 2
	}
}

func main() {
	for n := range doubles {
		if n > 4 {
			break
		}
		fmt.Println(n)
	}
}
```

- 핵심: `func doubles(yield func(int) bool) {`
- 가릴 곳: `yield func(int) bool`

### 자세히

- **읽는 법:** `doubles`는 `yield`라는 함수를 받습니다. `yield(n)`을 부르면 `for`의 몸통이 `n`으로 한 바퀴 돌고, 계속하면 `true`가 돌아옵니다. `range doubles`에서 괄호 없이 함수 자체를 넘깁니다.
- **`false` 뒤에 부르면 안 됩니다:** 받는 쪽이 `break`했는데 다시 `yield`를 부르면 실행 중에 멈춥니다. `if !yield(n) { return }`이 안전한 꼴입니다.
- **받을 값이 있으면:** 함수를 돌려주는 함수로 만듭니다. 돌려주는 타입은 `iter.Seq[int]`라고 적습니다. `func(yield func(int) bool)`에 붙인 이름입니다. 두 값씩 주는 것은 `iter.Seq2`입니다.
- **이미 쓰고 있습니다:** `maps.Keys`, `slices.Values`, `strings.SplitSeq`가 이런 함수를 돌려줍니다. 목록으로 모으려면 `slices.Collect`로 감쌉니다.
- **언제 만드나:** 자료가 크거나 끝이 없거나, 안의 구조를 감춘 채 하나씩 주고 싶을 때입니다. 작은 자료면 목록을 돌려주는 편이 단순합니다.

```go
import (
	"iter"
	"slices"
)

func down(from int) iter.Seq[int] {
	return func(yield func(int) bool) {
		for n := from; n > 0; n-- {
			if !yield(n) {
				return
			}
		}
	}
}

func main() {
	fmt.Println(slices.Collect(down(3)))
}
```

```text
[3 2 1]
```

## Dart

```dart
Iterable<int> doubles() sync* {
  var n = 1;
  while (true) {
    yield n;
    n *= 2;
  }
}

void main() {
  for (final n in doubles()) {
    if (n > 4) break;
    print(n);
  }
}
```

- 핵심: `Iterable<int> doubles() sync* {`
- 가릴 곳: `sync*`

### 자세히

- **읽는 법:** `sync*`가 붙은 함수는 값을 하나씩 내놓습니다. 돌려주는 타입은 `Iterable<int>`이고, 값을 내놓는 말은 `return`이 아니라 `yield`입니다. `sync`와 별표는 붙여 적습니다.
- **부르기만 하면 안 돕니다:** `doubles()`를 불러도 안의 코드는 아직 실행되지 않습니다. 첫 값을 꺼낼 때 시작합니다.
- **`take`로 끊기:** `doubles().take(3)`이면 `break` 없이 셋만 받습니다. 끝이 없는 것에 `.toList()`나 `length`를 쓰면 끝나지 않습니다.
- **다른 줄을 이어 붙이기:** `yield* 다른줄;`은 그 안의 값을 하나씩 내놓습니다.
- **돌 때마다 처음부터:** 같은 결과를 두 번 돌면 함수 안의 코드도 처음부터 다시 실행됩니다. 비싼 계산이면 목록으로 굳혀 둡니다.

```dart
Iterable<int> range(int a, int b) sync* {
  for (var i = a; i < b; i++) {
    yield i;
  }
}

Iterable<int> both() sync* {
  yield* range(1, 3);
  yield* range(8, 10);
}

void main() {
  print(both().toList());
  print(range(0, 100).take(3).toList());
}
```

```text
[1, 2, 8, 9]
[0, 1, 2]
```

## 눈여겨볼 차이

- **`yield`:** 값을 하나 건네고 그 자리에서 멈춥니다. 다음 값을 달라고 하면 바로 아래부터 이어 갑니다.
- **끝이 없어도 됩니다:** 받는 쪽이 멈추면 더 만들지 않으므로, `while (true)`로 적어도 괜찮습니다.
- **Go의 `yield`:** 문법이 아니라 인자로 받은 함수의 이름입니다. 받는 쪽이 `break`하면 `false`를 돌려주니, 그때 끝내야 합니다. Go 1.23부터 됩니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `function`
- 보기: `async function`
- 보기: `yield function`

### 빈칸 Dart

- 보기: `async`
- 보기: `yield`
- 보기: `sync`

### 출력 Python

```python
def gen():
    yield 1
    yield 2
    return 3

print(list(gen()))
```

- 답: `[1, 2]`
- 보기: `3`
- 보기: `[1, 2, 3]`
- 보기: `[3]`
- 풀이: `return`을 만나면 거기서 끝나고, 그 값은 목록에 들어가지 않습니다.
