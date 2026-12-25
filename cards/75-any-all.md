# 하나라도, 모두

- 번호: 75
- 주제: 목록과 사전
- 하는 일: 100을 넘는 가격이 하나라도 있는지, 모두 0보다 큰지 봅니다.

## 출력

```text
true true
```

## Python

```python
prices = [98, 105, 110]
over = any(p > 100 for p in prices)
plus = all(p > 0 for p in prices)
print(str(over).lower(), str(plus).lower())
```

- 핵심: `over = any(p > 100 for p in prices)`

### 자세히

- **읽는 법:** `p > 100 for p in prices`가 참·거짓을 하나씩 내놓고, `any`는 하나라도 참이면 `True`를 줍니다. `all`은 모두 참일 때만 `True`입니다.
- **대괄호를 빼는 까닭:** `any([...])`도 되지만 목록을 끝까지 만든 뒤 봅니다. 대괄호가 없으면 답이 정해진 자리에서 멈춥니다.
- **목록을 바로 넘기기:** `any(["", "니켈"])`처럼 값을 바로 넘기면 참으로 보는지를 따집니다. `all(row)`는 빈칸이 없는 줄인지 볼 때 씁니다. 다만 `0`도 빈칸으로 봅니다.
- **‘하나도 없다’:** `not any(...)`로 적습니다. 있는지만 묻는 일은 `105 in prices`로 충분합니다.

```python
rows = [["니켈", "15"], ["리튬", ""]]
for row in rows:
    print(row[0], all(row))
names = ["니켈", "리튬"]
print(not any(n == "석탄" for n in names))
```

```text
니켈 True
리튬 False
True
```

## JavaScript

```javascript
const prices = [98, 105, 110];
const over = prices.some((p) => p > 100);
const plus = prices.every((p) => p > 0);
console.log(over, plus);
```

- 핵심: `const over = prices.some((p) => p > 100);`
- 가릴 곳: `some`

### 자세히

- **읽는 법:** `some`은 넘긴 함수가 한 번이라도 참을 돌려주면 `true`, `every`는 모두 참일 때만 `true`입니다. 결과가 참거짓이라 `if`에 바로 넣습니다.
- **값 하나가 있는지:** 딱 그 값이 있는지만 보면 `prices.includes(105)`가 짧습니다. 객체가 든 배열에서는 `some((x) => x.name === "니켈")`을 씁니다.
- **아무도 아니다:** ‘하나도 없음’은 `!prices.some(...)`으로 적습니다.
- **빈 배열 조심:** 자료를 못 받아 빈 배열이면 `every`가 참이 됩니다. 확인할 때 `prices.length > 0 &&`을 앞에 붙입니다.

```javascript
const none = [];
const ok = (p) => p > 0;
console.log(none.every(ok));
const safe =
  none.length > 0 && none.every(ok);
console.log(safe);

const items = [{ ton: 30 }, { ton: 0 }];
console.log(items.some((x) => x.ton === 0));
console.log([105, 98].includes(98));
```

```text
true
false
true
true
```

## Kotlin

```kotlin
fun main() {
    val prices = listOf(98, 105, 110)
    val over = prices.any { it > 100 }
    val plus = prices.all { it > 0 }
    println("$over $plus")
}
```

- 핵심: `val over = prices.any { it > 100 }`
- 가릴 곳: `any`

### 자세히

- **읽는 법:** `any { it > 100 }`은 중괄호가 한 번이라도 참이면 `true`, `all { it > 0 }`은 모두 참이어야 `true`입니다. 결과는 `Boolean`이라 `if`에 바로 넣습니다.
- **하나도 없는지:** `none { it < 0 }`은 맞는 것이 없으면 `true`입니다. `!prices.any { … }`보다 뜻이 바로 보입니다.
- **중괄호 없이:** `prices.any()`는 값이 하나라도 있는지, `prices.none()`은 비었는지 봅니다. 보통은 `isNotEmpty()`와 `isEmpty()`가 더 읽기 쉽습니다.
- **같은 값이 있는지만 볼 때:** `105 in prices`나 `prices.contains(105)`면 됩니다.
- **글자에도 됩니다:** 문자열에도 `any`와 `all`이 있어 `text.all { it.isDigit() }`으로 숫자뿐인지 봅니다. 빈 문자열이면 참이 되니 `isNotEmpty()`도 함께 봅니다.

```kotlin
fun main() {
    val prices = listOf(98, 105, 110)
    println(prices.none { it < 0 })
    println(105 in prices)
    println("105원".all { it.isDigit() })
    println("".all { it.isDigit() })
}
```

```text
true
true
false
true
```

## Go

```go
package main

import (
	"fmt"
	"slices"
)

func big(p int) bool { return p > 100 }
func bad(p int) bool { return p <= 0 }

func main() {
	prices := []int{98, 105, 110}
	over := slices.ContainsFunc(prices, big)
	low := slices.ContainsFunc(prices, bad)
	fmt.Println(over, !low)
}
```

- 핵심: `over := slices.ContainsFunc(prices, big)`
- 가릴 곳: `ContainsFunc`
- 없음: ‘모두’를 묻는 함수가 없습니다. 어긋나는 것이 하나도 없는지를 `!slices.ContainsFunc`로 묻습니다.

### 자세히

- **읽는 법:** `ContainsFunc(prices, big)`은 `big`이 참인 것이 하나라도 있으면 `true`입니다. `low`는 ‘0 이하인 것이 있다’이므로 `!low`는 ‘모두 0보다 크다’가 됩니다.
- **조건을 뒤집는 법:** ‘모두 0보다 크다’는 ‘0 이하인 것이 없다’와 같습니다. 이때 `>`를 뒤집으면 `<`가 아니라 `<=`입니다. 같은 경우를 빠뜨리지 않게 조심합니다.
- **반복문으로 쓰기:** 뒤집기가 헷갈리면 함수를 만들어 어긋나는 것을 만나면 `return false`, 끝까지 가면 `return true`로 적습니다. 이름을 `allPositive`로 지으면 부르는 줄이 말처럼 읽힙니다.
- **값 하나를 찾을 때:** `slices.Contains(prices, 105)`면 됩니다. 함수를 만들 필요가 없습니다.
- **사전에서는:** `slices` 함수는 목록만 받습니다. 사전은 `for … range`로 돌며 확인합니다.

```go
import "slices"

func allOver(prices []int, limit int) bool {
	for _, p := range prices {
		if p <= limit {
			return false
		}
	}
	return true
}

func main() {
	prices := []int{98, 105, 110}
	fmt.Println(allOver(prices, 90))
	fmt.Println(allOver(prices, 98))
	fmt.Println(slices.Contains(prices, 98))
}
```

```text
true
false
true
```

## Dart

```dart
void main() {
  final prices = [98, 105, 110];
  final over = prices.any((p) => p > 100);
  final plus = prices.every((p) => p > 0);
  print("$over $plus");
}
```

- 핵심: `final over = prices.any((p) => p > 100);`
- 가릴 곳: `any`

### 자세히

- **읽는 법:** `any`는 함수가 참을 주는 값이 하나라도 있으면 참입니다. `every`는 모든 값에서 참이어야 참입니다. 둘 다 결과는 `bool`이라 `if`에 바로 넣습니다.
- **하나도 없음:** `none`이라는 이름은 기본에 없습니다. `!prices.any(...)`로 적습니다.
- **값이 있는지만 보면:** 같은 값이 들어 있는지 볼 때는 `prices.contains(105)`가 짧습니다.
- **몇 개인지:** 개수가 필요하면 `prices.where((p) => p > 100).length`로 셉니다.
- **맵에는:** 맵에 바로 쓰지 못합니다. `prices.values.any(...)`처럼 값이나 키를 꺼내 씁니다.

```dart
void main() {
  final prices = {"니켈": 98, "구리": 105};
  final v = prices.values;
  print(v.any((p) => p > 100));
  print(!v.any((p) => p < 0));
  print(v.where((p) => p > 90).length);
  print(v.contains(98));
}
```

```text
true
true
2
true
```

## 눈여겨볼 차이

- **이름이 다릅니다:** ‘하나라도’는 JavaScript만 `some`이고, ‘모두’는 Python과 Kotlin이 `all`, JavaScript와 Dart가 `every`입니다.
- **빈 목록:** ‘하나라도’는 거짓, ‘모두’는 참입니다. 어긋나는 것이 없기 때문입니다.
- **일찍 멈춥니다:** 답이 정해지면 나머지는 보지 않습니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `any`
- 보기: `every`
- 보기: `includes`

### 빈칸 Kotlin

- 보기: `some`
- 보기: `none`
- 보기: `contains`

### 없는 언어

- 물음: ‘모두 맞는지’를 바로 묻는 함수가 없는 언어는?

### 출력 Dart

```dart
void main() {
  final empty = <int>[];
  print(empty.every((p) => p > 100));
}
```

- 답: `true`
- 보기: `false`
- 보기: `null`
- 보기: `오류`
- 풀이: 빈 목록에는 어긋나는 것이 없으므로 `every`는 참입니다.
