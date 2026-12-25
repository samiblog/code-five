# 가장 비싼 것 고르기

- 번호: 76
- 주제: 목록과 사전
- 하는 일: 이름과 가격이 함께 있는 목록에서 가격이 가장 높은 것의 이름을 찾습니다.

## 출력

```text
리튬
```

## Python

```python
items = [("니켈", 15), ("리튬", 20)]
top = max(items, key=lambda i: i[1])
print(top[0])
```

- 핵심: `top = max(items, key=lambda i: i[1])`

### 자세히

- **읽는 법:** `max`는 `items`에서 하나를 골라 통째로 돌려줍니다. `key`에 넘긴 함수가 무엇으로 견줄지 정합니다. `i[1]`은 묶음의 둘째 값인 가격입니다. 그래서 `top`은 숫자가 아니라 `("리튬", 20)`입니다.
- **객체와 사전:** 객체면 `key=lambda i: i.price`입니다. 이름과 가격의 사전이면 `max(prices, key=prices.get)`이 가장 비싼 품목의 이름을 줍니다.
- **`key`를 빼면:** 묶음은 첫 값부터 견줍니다. 이름의 글자 순서로 골라 엉뚱한 답이 나옵니다.
- **여러 개 고르기:** 위에서 둘을 뽑을 때는 `sorted(..., reverse=True)[:2]`를 씁니다. 자료가 아주 많으면 `heapq.nlargest`가 있습니다.
- **가장 싼 것:** `min`도 똑같이 `key`를 받습니다.

```python
prices = {"니켈": 15, "리튬": 20, "구리": 9}
print(max(prices, key=prices.get))
rows = sorted(prices.items(),
              key=lambda r: r[1])
print(rows[:2])
```

```text
리튬
[('구리', 9), ('니켈', 15)]
```

## JavaScript

```javascript
const items = [["니켈", 15], ["리튬", 20]];
const top = items.reduce((a, b) =>
  b[1] > a[1] ? b : a,
);
console.log(top[0]);
```

- 핵심: `const top = items.reduce((a, b) =>`
- 가릴 곳: `reduce`
- 없음: 기준을 주고 고르는 함수가 없습니다. `reduce`로 둘씩 견주며 큰 쪽을 남깁니다. `Math.max`는 숫자만 다룹니다.

### 자세히

- **읽는 법:** 시작값이 없는 `reduce`라서 첫 항목이 `a`로 시작합니다. `b[1] > a[1] ? b : a`가 가격이 큰 쪽을 남기고, 끝까지 남은 항목이 `top`입니다. `top[0]`이 이름입니다.
- **빈 배열이면 오류:** 시작값이 없어 `TypeError`가 납니다. 비어 있을 수 있으면 먼저 `length`를 확인합니다.
- **숫자만 필요하면:** `Math.max(...items.map((x) => x[1]))`로 가장 큰 가격만 얻습니다. 빈 배열이면 `-Infinity`가 나옵니다.
- **정렬해서 첫째:** `toSorted((a, b) => b[1] - a[1])[0]`도 됩니다. 위에서 셋처럼 여럿이 필요할 때 이 방법이 낫습니다.

```javascript
const items = [
  ["니켈", 15],
  ["리튬", 20],
  ["구리", 9],
];
const nums = items.map((x) => x[1]);
console.log(Math.max(...nums));
const two = items
  .toSorted((a, b) => b[1] - a[1])
  .slice(0, 2);
console.log(two.map((x) => x[0]));
console.log(Math.max());
```

```text
20
[ '리튬', '니켈' ]
-Infinity
```

## Kotlin

```kotlin
fun main() {
    val items =
        listOf("니켈" to 15, "리튬" to 20)
    val top = items.maxBy { it.second }
    println(top.first)
}
```

- 핵심: `val top = items.maxBy { it.second }`
- 가릴 곳: `maxBy`

### 자세히

- **읽는 법:** `maxBy { it.second }`는 중괄호의 값으로 견줘 가장 큰 것을 고릅니다. 돌려주는 것은 견준 값이 아니라 원래의 `Pair`입니다. 그래서 `top.first`로 이름을 꺼냅니다.
- **값만 필요하면 `maxOf`:** `items.maxOf { it.second }`는 가장 큰 가격 `20`만 줍니다. `maxBy`는 누구인지, `maxOf`는 얼마인지입니다.
- **가장 작은 것:** `minBy`와 `minOf`가 짝입니다. 숫자 목록이면 `max()`와 `min()`이면 됩니다.
- **비어 있을 수 있으면:** `maxByOrNull { … }`이 `null`을 돌려줍니다. 이어서 `?.first ?: "없음"`으로 받습니다.
- **위에서 셋:** `sortedByDescending { it.second }.take(3)`처럼 정렬해서 자릅니다.

```kotlin
fun main() {
    val items = listOf(
        "니켈" to 15, "리튬" to 20,
    )
    println(items.maxOf { it.second })
    println(items.minBy { it.second }.first)
    val top = items
        .filter { it.second > 99 }
        .maxByOrNull { it.second }
    println(top?.first ?: "없음")
}
```

```text
20
니켈
없음
```

## Go

```go
package main

import (
	"cmp"
	"fmt"
	"slices"
)

type Item struct {
	Name  string
	Price int
}

func byPrice(a, b Item) int {
	return cmp.Compare(a.Price, b.Price)
}

func main() {
	items := []Item{
		{"니켈", 15}, {"리튬", 20},
	}
	top := slices.MaxFunc(items, byPrice)
	fmt.Println(top.Name)
}
```

- 핵심: `top := slices.MaxFunc(items, byPrice)`
- 가릴 곳: `MaxFunc`

### 자세히

- **읽는 법:** `byPrice`는 두 품목을 견줘 정수를 돌려줍니다. `a`가 작으면 음수, 같으면 0, 크면 양수입니다. `slices.MaxFunc`는 이 기준으로 가장 큰 것을 통째로 돌려줍니다.
- **가장 싼 것:** 같은 `byPrice`를 `slices.MinFunc`에 넘깁니다. 정렬할 때도 `slices.SortFunc(items, byPrice)`로 다시 씁니다. 견주는 함수를 한 번 만들어 두면 세 곳에서 씁니다.
- **빈 목록이면 멈춥니다:** 가장 큰 것을 정할 수 없어 실행 중에 멈춥니다. 먼저 `len(items) == 0`을 봅니다.
- **기준이 둘일 때:** `cmp.Or(cmp.Compare(a.Price, b.Price), cmp.Compare(a.Name, b.Name))`처럼 이으면 가격이 같을 때 이름으로 정합니다. 0이 아닌 첫 결과를 고르는 것입니다.
- **숫자 목록이면:** 그냥 `slices.Max(prices)`면 됩니다. 두세 값이면 `max(a, b, c)`입니다.

```go
import "cmp"
import "slices"

type Item struct {
	Name  string
	Price int
}

func by(a, b Item) int {
	return cmp.Or(
		cmp.Compare(a.Price, b.Price),
		cmp.Compare(a.Name, b.Name))
}

func main() {
	items := []Item{{"Zn", 9}, {"Li", 9}}
	fmt.Println(slices.MinFunc(items, by))
}
```

```text
{Li 9}
```

## Dart

```dart
void main() {
  final items = [
    ("니켈", 15),
    ("리튬", 20),
  ];
  final top = items.reduce(
    (a, b) => b.$2 > a.$2 ? b : a,
  );
  print(top.$1);
}
```

- 핵심: `final top = items.reduce(`
- 가릴 곳: `reduce`
- 없음: 기본 목록에는 없습니다. `reduce`로 견줍니다. `collection` 꾸러미를 더하면 `maxBy`가 있습니다.

### 자세히

- **읽는 법:** `reduce`는 값 둘을 받아 하나를 남기는 일을 끝까지 되풀이합니다. `b.$2 > a.$2 ? b : a`는 가격이 큰 쪽을 남깁니다. `top.$1`이 마지막에 남은 묶음의 이름입니다.
- **번호 대신 이름:** `$1`, `$2`가 헷갈리면 `(name: "니켈", price: 15)`처럼 칸에 이름을 붙입니다.
- **숫자만 있으면:** `import "dart:math";`를 적으면 `max` 함수를 쓸 수 있습니다. 값 둘을 받는 함수라서 `nums.reduce(max)`로 넘깁니다.
- **빈 목록:** `reduce`는 값이 하나도 없으면 오류를 던집니다. 비었을 수 있으면 먼저 `isEmpty`로 봅니다.
- **순위가 필요하면:** 가장 큰 것 몇 개가 필요하면 복사해서 정렬한 뒤 `take`로 자르는 편이 간단합니다.

```dart
import "dart:math";

void main() {
  print([15, 20, 9].reduce(max));
  final items = [
    (name: "니켈", price: 15),
    (name: "리튬", price: 20),
  ];
  final low = items.reduce(
    (a, b) => b.price < a.price ? b : a,
  );
  print(low.name);
}
```

```text
20
니켈
```

## 눈여겨볼 차이

- **빈 목록:** Python의 `max`와 Kotlin의 `maxBy`는 오류를 냅니다. Python은 `default=None`, Kotlin은 `maxByOrNull`로 막습니다.
- **같은 값이 둘이면:** Python, Kotlin, Go는 앞에 있는 것을 돌려줍니다. 이 카드의 `reduce`도 `>`로 견주므로 앞의 것이 남습니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `max`
- 보기: `sortedBy`
- 보기: `minBy`

### 빈칸 Go

- 보기: `Max`
- 보기: `SortFunc`
- 보기: `MinFunc`

### 출력 Python

```python
print(max([]))
```

- 답: `오류`
- 보기: `None`
- 보기: `0`
- 보기: `[]`
- 풀이: 고를 것이 없으면 `ValueError`가 납니다. `max([], default=None)`으로 막습니다.
