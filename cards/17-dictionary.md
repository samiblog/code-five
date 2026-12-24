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
