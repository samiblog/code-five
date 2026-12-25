# 두 목록 나란히 돌기

- 번호: 33
- 주제: 목록과 사전
- 하는 일: 이름 목록과 가격 목록을 짝지어 출력합니다.

## 출력

```text
니켈 15
리튬 9
```

## Python

```python
names = ["니켈", "리튬"]
prices = [15, 9]
for n, p in zip(names, prices):
    print(n, p)
```

- 핵심: `for n, p in zip(names, prices):`

### 자세히

- **읽는 법:** `zip(names, prices)`는 두 목록에서 하나씩 꺼내 짝을 만듭니다. 첫 짝은 `("니켈", 15)`이고 `n, p`가 풀어 받습니다. 셋 이상도 묶을 수 있습니다.
- **길이를 확인하기:** `zip(names, prices, strict=True)`로 적으면 길이가 다를 때 `ValueError`가 납니다. Python 3.10부터 됩니다. 자료를 짝지을 때는 이쪽이 안전합니다.
- **사전 만들기:** `dict(zip(names, prices))` 한 줄이면 이름과 가격의 사전이 됩니다.
- **한 번만 씁니다:** `zip`의 결과는 목록이 아니라 하나씩 내놓는 것입니다. 한 번 돌고 나면 비어 있습니다. 여러 번 쓰려면 `list(zip(...))`로 담습니다.
- **앞뒤 값 견주기:** `zip(p, p[1:])`은 이웃한 값끼리 짝짓습니다. 가격이 얼마나 변했는지 볼 때 씁니다.

```python
print(dict(zip(["니켈", "리튬"], [15, 9])))
p = [98, 105, 102]
print([b - a for a, b in zip(p, p[1:])])
pairs = zip([1, 2], [3, 4])
print(list(pairs), list(pairs))
```

```text
{'니켈': 15, '리튬': 9}
[7, -3]
[(1, 3), (2, 4)] []
```

## JavaScript

```javascript
const names = ["니켈", "리튬"];
const prices = [15, 9];
names.forEach((n, i) => {
  console.log(n, prices[i]);
});
```

- 핵심: `console.log(n, prices[i]);`
- 가릴 곳: `prices[i]`
- 없음: `zip`이 없습니다. 한 목록을 돌면서 번호로 다른 목록을 읽습니다.

### 자세히

- **읽는 법:** `names`를 돌면서 값은 `n`, 번호는 `i`로 받습니다. `prices[i]`는 같은 번호에 있는 가격입니다. 두 배열의 순서가 맞아야 짝이 맞습니다.
- **짝을 배열로 만들기:** `names.map((n, i) => [n, prices[i]])`로 짝지은 배열을 만듭니다. 그대로 `new Map(...)`에 넣으면 이름으로 찾는 사전이 됩니다.
- **길이 확인:** 한쪽이 짧을 수 있으면 `Math.min(names.length, prices.length)`만큼만 돌거나, 먼저 길이가 같은지 확인합니다.
- **애초에 묶어 두기:** 따로 떨어진 배열은 한쪽만 정렬해도 어긋납니다. 가능하면 `{ name, price }` 객체의 배열 하나로 둡니다.

```javascript
const names = ["니켈", "리튬"];
const prices = [15, 9];
const pairs = names.map((n, i) => [
  n, prices[i],
]);
const table = new Map(pairs);
console.log(table.get("리튬"));
```

```text
9
```

## Kotlin

```kotlin
fun main() {
    val names = listOf("니켈", "리튬")
    val prices = listOf(15, 9)
    for ((n, p) in names.zip(prices)) {
        println("$n $p")
    }
}
```

- 핵심: `for ((n, p) in names.zip(prices)) {`
- 가릴 곳: `zip(prices)`

### 자세히

- **읽는 법:** `names.zip(prices)`는 같은 자리의 값끼리 `Pair`로 묶은 목록을 만듭니다. `for ((n, p) in …)`가 묶음을 하나씩 꺼내 이름과 가격으로 풉니다.
- **묶으면서 계산하기:** `a.zip(b) { x, y -> x * y }`처럼 중괄호를 붙이면 `Pair` 대신 계산한 값의 목록이 나옵니다. 가격과 수량을 곱할 때 씁니다.
- **사전으로 만들기:** `names.zip(prices).toMap()`은 이름을 키로 하는 사전이 됩니다.
- **이웃끼리 견주기:** `prices.zipWithNext { a, b -> b - a }`는 앞뒤 값을 묶습니다. 전월 대비 변화를 구할 때 좋고, 결과는 하나 적습니다.

```kotlin
fun main() {
    val prices = listOf(98, 105, 102)
    val counts = listOf(2, 1, 3)
    val cost = prices.zip(counts) { p, c ->
        p * c
    }
    println(cost)
    println(prices.zipWithNext { a, b ->
        b - a
    })
    val names = listOf("니켈", "리튬")
    println(names.zip(prices).toMap())
}
```

```text
[196, 105, 306]
[7, -3]
{니켈=98, 리튬=105}
```

## Go

```go
package main

import "fmt"

func main() {
	names := []string{"니켈", "리튬"}
	prices := []int{15, 9}
	for i, n := range names {
		fmt.Println(n, prices[i])
	}
}
```

- 핵심: `fmt.Println(n, prices[i])`
- 가릴 곳: `prices[i]`
- 없음: `zip`이 없습니다. `range`가 주는 번호로 다른 목록을 읽습니다.

### 자세히

- **읽는 법:** `i`는 번호, `n`은 이름입니다. 같은 번호로 `prices[i]`를 읽어 짝을 맞춥니다.
- **길이를 먼저 보기:** 짧은 쪽에서 멈추고 싶으면 `for i := range min(len(names), len(prices))`로 돕니다. 길이가 다른 것 자체가 잘못이라면 오류로 알리는 편이 낫습니다.
- **처음부터 묶어 두기:** 이름과 가격이 늘 같이 다니면 `[]Item`처럼 구조체 목록으로 만듭니다. 정렬하거나 하나를 빼도 짝이 어긋나지 않습니다. 목록 둘을 따로 정렬하면 짝이 깨집니다.
- **사전으로 묶기:** 이름으로 찾아 쓸 거라면 돌면서 `m[n] = prices[i]`로 사전을 만듭니다.

```go
type Item struct {
	Name  string
	Price int
}

func main() {
	names := []string{"니켈", "리튬", "Cu"}
	prices := []int{15, 9}
	var items []Item
	n := min(len(names), len(prices))
	for i := range n {
		it := Item{names[i], prices[i]}
		items = append(items, it)
	}
	fmt.Println(items)
}
```

```text
[{니켈 15} {리튬 9}]
```

## Dart

```dart
void main() {
  final names = ["니켈", "리튬"];
  final prices = [15, 9];
  for (final (i, n) in names.indexed) {
    print("$n ${prices[i]}");
  }
}
```

- 핵심: `print("$n ${prices[i]}");`
- 가릴 곳: `${prices[i]}`
- 없음: 기본 목록에는 `zip`이 없습니다. `indexed`가 주는 번호로 다른 목록을 읽습니다.

### 자세히

- **읽는 법:** `names.indexed`가 번호와 이름을 함께 줍니다. 그 번호로 `prices[i]`를 읽으면 같은 자리의 가격입니다. 두 목록의 길이가 같다는 전제입니다.
- **맵으로 묶기:** 이름으로 가격을 찾을 일이라면 `Map.fromIterables(names, prices)`가 짧습니다. 길이가 다르면 오류를 던집니다.
- **길이가 다를 수 있으면:** 짧은 쪽까지만 돌거나 `prices.elementAtOrNull(i)`로 읽습니다. 이 메서드는 번호가 넘치면 `null`을 줍니다.
- **처음부터 묶어 두기:** 늘 함께 쓰는 값이면 목록을 둘로 나누지 말고, 레코드나 클래스로 묶은 목록 하나를 만드는 편이 낫습니다.
- **꾸러미:** `collection` 꾸러미의 `IterableZip`도 있습니다.

```dart
void main() {
  final names = ["니켈", "리튬"];
  final p = [15, 9];
  final m = Map.fromIterables(names, p);
  print(m["리튬"]);
  final short = [15];
  for (final (i, n) in names.indexed) {
    print("$n ${short.elementAtOrNull(i)}");
  }
}
```

```text
9
니켈 15
리튬 null
```

## 눈여겨볼 차이

- **길이가 다르면:** Python과 Kotlin의 `zip`은 짧은 쪽에서 조용히 멈춥니다.
- **번호로 읽을 때:** 두 번째 목록이 짧으면 JavaScript는 `undefined`가 나오고, Go와 Dart는 실행 중에 오류가 납니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `zip prices`
- 보기: `pair(prices)`
- 보기: `with(prices)`

### 빈칸 Dart

- 보기: `$prices[i]`
- 보기: `{prices[i]}`
- 보기: `$(prices[i])`

### 출력 Python

```python
pairs = list(zip([1, 2, 3], ["a"]))
print(len(pairs))
```

- 답: `1`
- 보기: `2`
- 보기: `3`
- 보기: `오류`
- 풀이: `zip`은 짧은 목록이 끝나면 멈춥니다.
