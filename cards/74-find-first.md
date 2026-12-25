# 처음 맞는 것 찾기

- 번호: 74
- 주제: 목록과 사전
- 하는 일: 100보다 큰 첫 가격을 찾고, 없으면 없다고 합니다.

## 출력

```text
105
```

## Python

```python
prices = [98, 105, 110]
big = (p for p in prices if p > 100)
found = next(big, None)
print(found)
```

- 핵심: `found = next(big, None)`

### 자세히

- **읽는 법:** 괄호로 감싼 `(p for p in prices if p > 100)`은 아직 아무것도 찾지 않은 제너레이터입니다. `next`가 하나를 달라고 할 때 찾기 시작해, 첫 값을 돌려줍니다.
- **한 줄로:** `next((p for p in prices if p > 100), None)`처럼 씁니다. 둘째 인자가 있으면 안쪽 괄호를 뺄 수 없습니다.
- **자리가 필요하면:** 값을 알면 `prices.index(105)`입니다. 없으면 `ValueError`가 납니다. 조건으로 찾으려면 `enumerate`와 함께 씁니다.
- **풀어 쓰기:** 찾은 뒤에 할 일이 많으면 `for`와 `break`가 읽기 쉽습니다.
- **조심할 것:** 못 찾았는지는 `if found is None`으로 봅니다. `if not found`는 찾은 값이 `0`일 때도 참입니다.

```python
prices = [98, 105, 110]
at = next(
    (i for i, p in enumerate(prices)
     if p > 100),
    None,
)
print(at, prices.index(105))
print(next((p for p in prices if p > 200),
           "없음"))
```

```text
1 1
없음
```

## JavaScript

```javascript
const prices = [98, 105, 110];
const found = prices.find((p) => p > 100);
console.log(found);
```

- 핵심: `const found = prices.find((p) => p > 100);`
- 가릴 곳: `find`

### 자세히

- **읽는 법:** `find`는 앞에서부터 `(p) => p > 100`에 넣어 보고, 참이 나온 첫 값을 그대로 돌려줍니다. `98`은 거짓, `105`에서 참이라 거기서 끝납니다.
- **자리를 알고 싶으면:** `findIndex`가 번호를 돌려주고, 없으면 `-1`입니다. 뒤에서부터 찾을 때는 `findLast`를 씁니다.
- **없을 때를 챙기기:** `prices.find(...) ?? "없음"`으로 받거나, 객체를 찾는다면 `items.find(...)?.price`로 읽습니다.
- **찾은 값이 0일 수 있으면:** `if (found)`로 확인하면 찾은 `0`도 없는 것으로 칩니다. `found !== undefined`로 견줍니다.

```javascript
const items = [
  { name: "니켈", price: 15 },
  { name: "리튬", price: 9 },
];
const pick = (name) =>
  items.find((x) => x.name === name);
console.log(pick("리튬").price);
console.log(pick("구리")?.price ?? "없음");
console.log([5, 0].findIndex((n) => n < 1));
```

```text
9
없음
1
```

## Kotlin

```kotlin
fun main() {
    val prices = listOf(98, 105, 110)
    val found = prices.find { it > 100 }
    println(found)
}
```

- 핵심: `val found = prices.find { it > 100 }`
- 가릴 곳: `find`

### 자세히

- **읽는 법:** `prices.find { it > 100 }`은 앞에서부터 보다가 조건이 처음 참이 된 값을 돌려줍니다. 못 찾을 수도 있으므로 `found`의 타입은 `Int?`입니다. 쓰기 전에 `?:`나 `if`로 확인합니다.
- **`firstOrNull`과 같습니다:** 이름만 다르고 하는 일이 같습니다. `first { … }`는 못 찾으면 예외를 냅니다. 꼭 있어야 하는 값이면 `first`, 없을 수도 있으면 `find`입니다.
- **자리를 찾을 때:** `indexOfFirst { it > 100 }`은 번호를 주고, 없으면 `-1`입니다. 값이 정확히 같은 것의 자리는 `indexOf(105)`로 찾습니다.
- **뒤에서부터:** `findLast { … }`는 마지막으로 맞는 것을 줍니다.
- **키로 자주 찾는다면:** 매번 훑지 말고 `associateBy { it.name }`으로 사전을 만들어 둡니다.

```kotlin
fun main() {
    val nums = listOf(98, 105, 110)
    println(nums.find { it > 200 } ?: 0)
    println(nums.findLast { it > 100 })
    println(nums.indexOfFirst { it > 100 })
    println(nums.indexOf(7))
}
```

```text
0
110
1
-1
```

## Go

```go
package main

import (
	"fmt"
	"slices"
)

func big(p int) bool { return p > 100 }

func main() {
	prices := []int{98, 105, 110}
	i := slices.IndexFunc(prices, big)
	if i >= 0 {
		fmt.Println(prices[i])
	}
}
```

- 핵심: `i := slices.IndexFunc(prices, big)`
- 가릴 곳: `IndexFunc`

### 자세히

- **읽는 법:** `slices.IndexFunc(prices, big)`은 앞에서부터 `big`에 넣어 처음 참이 되는 자리를 줍니다. 자리이므로 `prices[i]`로 값을 꺼냅니다.
- **확인을 빼면:** 못 찾으면 `-1`이라 `prices[-1]`이 되어 실행이 멈춥니다. `if i >= 0`을 버릇처럼 붙입니다.
- **바깥 값을 쓰는 조건:** 기준이 변수라면 이름 없는 함수를 그 자리에 적습니다. `func(p int) bool { return p > limit }`처럼 바깥의 `limit`를 볼 수 있습니다.
- **값으로 찾기:** 조건이 아니라 같은 값을 찾을 때는 `slices.Index(prices, 105)`, 있는지만 볼 때는 `slices.Contains`입니다.
- **정렬돼 있으면:** `slices.BinarySearch`가 훨씬 빠릅니다. 자리와 찾았는지를 함께 줍니다. 정렬되지 않은 목록에 쓰면 틀린 답이 나옵니다.

```go
import "slices"

func main() {
	limit := 100
	prices := []int{98, 105, 110}
	over := func(p int) bool {
		return p > limit
	}
	i := slices.IndexFunc(prices, over)
	fmt.Println(i)
	fmt.Println(slices.Index(prices, 99))

	i, ok := slices.BinarySearch(prices, 98)
	fmt.Println(i, ok)
}
```

```text
1
-1
0 true
```

## Dart

```dart
void main() {
  final prices = [98, 105, 110];
  final big = prices.where((p) => p > 100);
  final found = big.firstOrNull;
  print(found);
}
```

- 핵심: `final found = big.firstOrNull;`
- 가릴 곳: `firstOrNull`

### 자세히

- **읽는 법:** `where`가 맞는 값의 줄을 만들고, `firstOrNull`이 그 첫 값을 꺼냅니다. 하나도 없으면 `null`이라서 `found`의 타입은 `int?`입니다. 괄호 없이 읽습니다.
- **`firstWhere`:** `prices.firstWhere((p) => p > 100)`도 있습니다. 없으면 오류를 던지므로, 대신 쓸 값을 `orElse: () => -1`로 넘깁니다.
- **자리를 찾을 때:** `indexWhere((p) => p > 100)`은 번호를 줍니다. 없으면 `-1`입니다. 값 자체의 자리는 `indexOf(105)`입니다.
- **뒤에서 찾기:** `lastWhere`와 `lastIndexWhere`가 있습니다.
- **버전:** `firstOrNull`은 Dart 3.0부터 기본에 들어왔습니다. 그전에는 `collection` 꾸러미가 필요했습니다.

```dart
void main() {
  final prices = [98, 105, 110];
  print(prices.firstWhere(
    (p) => p > 200,
    orElse: () => -1,
  ));
  print(prices.indexWhere((p) => p > 100));
  print(prices.lastWhere((p) => p > 100));
}
```

```text
-1
1
110
```

## 눈여겨볼 차이

- **없을 때:** Python은 적어 둔 `None`, JavaScript는 `undefined`, Kotlin과 Dart는 `null`이 나옵니다. Go의 `IndexFunc`는 값이 아니라 자리를 주고, 없으면 `-1`입니다.
- **Python의 `next`:** 둘째 인자 `None`을 빼면, 못 찾았을 때 오류가 납니다.
- **끝까지 보지 않습니다:** 다섯 언어 모두 처음 맞는 것에서 멈춥니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `filter`
- 보기: `findIndex`
- 보기: `first`

### 빈칸 Kotlin

- 보기: `filter`
- 보기: `findLast`
- 보기: `indexOf`

### 빈칸 Go

- 보기: `Index`
- 보기: `FindFunc`
- 보기: `ContainsFunc`

### 출력 JavaScript

```javascript
const prices = [98, 105];
console.log(prices.find((p) => p > 200));
```

- 답: `undefined`
- 보기: `null`
- 보기: `-1`
- 보기: `오류`
- 풀이: `find`는 못 찾으면 `undefined`를 돌려줍니다. `-1`은 `findIndex`나 `indexOf`가 돌려주는 값입니다.
