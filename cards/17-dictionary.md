# 사전에 넣고 모두 읽기

- 번호: 17
- 주제: 목록과 사전
- 하는 일: 사전에 품목 하나를 더 넣고, 이름과 값을 모두 출력합니다.

## 출력

```text
니켈 15
리튬 9
```

## Python

```python
prices = {"니켈": 15}
prices["리튬"] = 9
for name, price in prices.items():
    print(name, price)
```

- 핵심: `for name, price in prices.items():`

### 자세히

- **읽는 법:** `{"니켈": 15}`에서 콜론 앞이 키, 뒤가 값입니다. `prices["리튬"] = 9`는 없는 키면 새로 넣고, 있으면 값을 바꿉니다.
- **무엇을 도나:** `items()`는 키와 값, `keys()`는 키, `values()`는 값을 내놓습니다. `for name in prices`처럼 그냥 돌면 키가 나옵니다.
- **읽을 때:** 없는 키를 `prices["구리"]`로 읽으면 `KeyError`가 납니다. 있는지는 `"구리" in prices`로 묻습니다. `in`은 값이 아니라 키를 찾습니다.
- **빼기와 합치기:** `del prices["니켈"]`이나 `prices.pop("니켈")`로 뺍니다. `a | b`는 둘을 합친 새 사전이고, 키가 겹치면 뒤의 값이 이깁니다.
- **도는 동안 넣거나 빼지 않습니다:** 크기가 바뀌면 `RuntimeError`가 납니다. `list(prices)`로 키를 먼저 복사해 돕니다.

```python
old = {"니켈": 15, "리튬": 9}
new = old | {"리튬": 10, "구리": 8}
print(new)
for name in list(new):
    if new[name] < 9:
        del new[name]
print(list(new))
```

```text
{'니켈': 15, '리튬': 10, '구리': 8}
['니켈', '리튬']
```

## JavaScript

```javascript
const prices = new Map([["니켈", 15]]);
prices.set("리튬", 9);
for (const [name, price] of prices) {
  console.log(name, price);
}
```

- 핵심: `for (const [name, price] of prices) {`
- 가릴 곳: `[name, price] of`

### 자세히

- **읽는 법:** `new Map([...])`은 키와 값을 짝지은 배열로 사전을 만듭니다. `set(키, 값)`으로 넣고, `for`에서는 한 쌍이 `[name, price]` 두 이름으로 풀려 나옵니다.
- **자주 쓰는 것:** `get`은 읽기, `has`는 있는지 묻기, `delete`는 빼기, `size`는 개수입니다. `keys()`와 `values()`로 한쪽만 돌 수 있습니다.
- **객체로도 합니다:** `{ 니켈: 15 }` 같은 객체도 사전처럼 씁니다. 필드가 정해진 자료는 객체, 키가 계속 늘고 줄면 `Map`이 맞습니다.
- **키의 타입:** `Map`은 숫자 `1`과 글자 `"1"`을 다른 키로 봅니다. 객체의 키는 글자로 바뀌어 둘이 같아집니다.
- **객체에서 만들기:** `new Map(Object.entries(obj))`로 바꾸고, `Object.fromEntries(map)`으로 되돌립니다.

```javascript
const obj = { 니켈: 15, 리튬: 9 };
const m = new Map(Object.entries(obj));
console.log(m.has("구리"), m.size);
m.delete("리튬");
console.log([...m.keys()]);
console.log(Object.fromEntries(m));
```

```text
false 2
[ '니켈' ]
{ '니켈': 15 }
```

## Kotlin

```kotlin
fun main() {
    val prices = mutableMapOf("니켈" to 15)
    prices["리튬"] = 9
    for ((name, price) in prices) {
        println("$name $price")
    }
}
```

- 핵심: `for ((name, price) in prices) {`
- 가릴 곳: `(name, price) in`

### 자세히

- **읽는 법:** `mutableMapOf("니켈" to 15)`는 바꿀 수 있는 사전을 만듭니다. `prices["리튬"] = 9`는 키가 없으면 넣고, 있으면 값을 바꿉니다. `for ((name, price) in prices)`는 한 쌍씩 꺼내 키와 값으로 풉니다.
- **읽으면 `null`일 수 있습니다:** `prices["구리"]`는 없는 키라서 `null`입니다. 그래서 꺼낸 값의 타입은 `Int`가 아니라 `Int?`입니다. `getValue("구리")`는 없으면 예외를 냅니다.
- **있는지 보고 빼기:** `"니켈" in prices`는 키가 있는지 봅니다. `prices.remove("니켈")`은 그 쌍을 뺍니다. `prices.keys`와 `prices.values`로 한쪽만 볼 수도 있습니다.
- **없으면 넣고 꺼내기:** `getOrPut("구리") { 0 }`은 키가 있으면 그 값을 줍니다. 없으면 중괄호의 값을 넣고 그것을 줍니다. 개수를 셀 때 편합니다.

```kotlin
fun main() {
    val prices = mutableMapOf("니켈" to 15)
    println(prices["구리"])
    println(prices.getOrPut("구리") { 9 })
    println(prices)
    prices.remove("니켈")
    println("니켈" in prices)
}
```

```text
null
9
{니켈=15, 구리=9}
false
```

## Go

```go
package main

import (
	"fmt"
	"maps"
	"slices"
)

func main() {
	prices := map[string]int{"니켈": 15}
	prices["리튬"] = 9
	keys := maps.Keys(prices)
	for _, k := range slices.Sorted(keys) {
		fmt.Println(k, prices[k])
	}
}
```

- 핵심: `for _, k := range slices.Sorted(keys) {`
- 가릴 곳: `slices.Sorted(keys)`

### 자세히

- **읽는 법:** `map[string]int`는 문자열로 정수를 찾는 사전입니다. `maps.Keys`는 키를 하나씩 내놓고, `slices.Sorted`가 그것을 모아 정렬한 목록으로 만듭니다. Go 1.23부터 이렇게 씁니다.
- **만드는 법 둘:** 처음 값이 있으면 `map[string]int{"니켈": 15}`, 비어 있으면 `make(map[string]int)`나 `map[string]int{}`입니다.
- **`nil` 사전:** `var m map[string]int`로만 두면 읽기는 되지만 값을 넣는 순간 멈춥니다. 꼭 만들어 둔 뒤 넣습니다.
- **지우기:** `delete(prices, "니켈")`입니다. 없는 키를 지워도 아무 일이 없습니다. 모두 비우려면 `clear(prices)`를 씁니다.
- **사전은 복사되지 않습니다:** `b := prices`는 같은 사전에 이름을 하나 더 붙입니다. `b`에 넣으면 `prices`도 바뀝니다. 따로 두려면 `maps.Clone`을 씁니다.

```go
import "maps"

func main() {
	a := map[string]int{"니켈": 15}
	same := a
	other := maps.Clone(a)
	same["리튬"] = 9
	delete(a, "구리")
	fmt.Println(len(a), len(other))
}
```

```text
2 1
```

## Dart

```dart
void main() {
  final prices = {"니켈": 15};
  prices["리튬"] = 9;
  for (final e in prices.entries) {
    print("${e.key} ${e.value}");
  }
}
```

- 핵심: `for (final e in prices.entries) {`
- 가릴 곳: `prices.entries`

### 자세히

- **읽는 법:** `prices.entries`는 키와 값의 쌍을 차례로 줍니다. 쌍 `e`에서 `e.key`가 키, `e.value`가 값입니다. `{"니켈": 15}`는 콜론 앞이 키, 뒤가 값입니다.
- **넣기와 바꾸기가 같습니다:** `prices["리튬"] = 9`는 없으면 넣고, 있으면 바꿉니다. 없을 때만 넣으려면 `putIfAbsent`를 씁니다.
- **한쪽만 돌기:** 키만 필요하면 `prices.keys`, 값만 필요하면 `prices.values`를 돕니다.
- **빈 맵:** `<String, int>{}`처럼 타입을 앞에 적습니다. 타입 없이 `{}`만 적으면 무엇이든 담는 맵이 됩니다.
- **있는지, 빼기:** `containsKey("니켈")`로 묻고 `remove("니켈")`로 뺍니다. `remove`는 빠진 값을 돌려주고, 없던 키면 `null`을 줍니다.

```dart
void main() {
  final stock = <String, int>{};
  stock["니켈"] = 30;
  stock.putIfAbsent("니켈", () => 0);
  stock.putIfAbsent("리튬", () => 5);
  print(stock);
  print(stock.containsKey("구리"));
  print(stock.remove("리튬"));
}
```

```text
{니켈: 30, 리튬: 5}
false
5
```

## 눈여겨볼 차이

- **Go는 순서가 없습니다:** 사전을 그냥 돌면 순서가 정해져 있지 않아 실행마다 달라질 수 있습니다. 그래서 키를 정렬한 뒤 읽습니다. 나머지 넷은 여기서 넣은 순서대로 나옵니다.
- **JavaScript의 `Map`:** `prices["리튬"] = 9`가 아니라 `set`과 `get`으로 다룹니다. 대괄호로 넣으면 오류는 없지만 사전에 들어가지 않습니다.
- **Kotlin의 `to`:** `"니켈" to 15`가 키와 값 한 쌍을 만듭니다. 나중에 값을 넣으려면 `mutableMapOf`로 만듭니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `name, price in`
- 보기: `[name, price] of`
- 보기: `(name, price) of`

### 빈칸 Dart

- 보기: `prices`
- 보기: `prices.items()`
- 보기: `prices.pairs`

### 출력 JavaScript

```javascript
const m = new Map();
m["니켈"] = 15;
console.log(m.size);
```

- 답: `0`
- 보기: `1`
- 보기: `undefined`
- 보기: `오류`
- 풀이: 대괄호로 넣은 값은 `Map`에 들어가지 않습니다. `set`으로 넣어야 합니다.
