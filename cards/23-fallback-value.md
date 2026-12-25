# 비었을 때 대신 쓸 값

- 번호: 23
- 주제: 변수, 타입, 빈 값
- 하는 일: 가격표에 없는 품목은 -1로 보여 줍니다.

## 출력

```text
105
-1
```

## Python

```python
prices = {"철광석": 105}
print(prices.get("철광석", -1))
print(prices.get("리튬", -1))
```

- 핵심: `print(prices.get("리튬", -1))`

### 자세히

- **읽는 법:** `get`의 첫 값은 찾을 키, 둘째 값은 없을 때 돌려줄 값입니다. 둘째를 빼면 `None`이 나옵니다. 사전에 새로 넣지는 않습니다.
- **`None`이 들어 있으면:** 키가 있고 값이 `None`이면 `get`은 `None`을 돌려줍니다. 대신 쓸 값은 키가 아예 없을 때만 나옵니다.
- **사전이 아닐 때:** 변수가 비었는지는 `x if x is not None else -1`로 씁니다. 길지만 `0`을 잃지 않습니다.
- **`or`를 써도 되는 때:** 빈 글과 `None`을 똑같이 볼 때는 `name or "이름 없음"`이 짧고 좋습니다.

```python
prices = {"니켈": None, "리튬": 0}
print(prices.get("니켈", -1))
x = prices["리튬"]
print(x or -1)
print(x if x is not None else -1)
print("" or "이름 없음")
```

```text
None
-1
0
이름 없음
```

## JavaScript

```javascript
const prices = new Map([["철광석", 105]]);
console.log(prices.get("철광석") ?? -1);
console.log(prices.get("리튬") ?? -1);
```

- 핵심: `console.log(prices.get("리튬") ?? -1);`
- 가릴 곳: `??`

### 자세히

- **읽는 법:** `왼쪽 ?? 오른쪽`은 왼쪽이 `null`이나 `undefined`일 때만 오른쪽을 씁니다. 리튬은 `get`이 `undefined`를 돌려주므로 `-1`이 나옵니다.
- **비었을 때만 넣기:** `opt.unit ??= "톤"`은 `unit`이 비어 있을 때만 값을 담습니다. 이미 있으면 그대로 둡니다.
- **`?.`와 짝:** `order?.price ?? 0`처럼 이어 쓰면, 주문이 없을 때도 가격이 없을 때도 `0`이 됩니다.
- **섞어 쓸 때는 괄호:** `a || b ?? c`처럼 `||`나 `&&`와 바로 섞으면 문법 오류입니다. `(a || b) ?? c`로 묶습니다.

```javascript
const opt = { price: 0, unit: null };
console.log(opt.price ?? 99);
console.log(opt.price || 99);
opt.unit ??= "톤";
opt.unit ??= "킬로그램";
console.log(opt.unit);
```

```text
0
99
톤
```

## Kotlin

```kotlin
fun main() {
    val prices = mapOf("철광석" to 105)
    println(prices["철광석"] ?: -1)
    println(prices["리튬"] ?: -1)
}
```

- 핵심: `println(prices["리튬"] ?: -1)`
- 가릴 곳: `?:`

### 자세히

- **읽는 법:** `prices["리튬"]`은 키가 없으면 `null`을 줍니다. `?:`는 왼쪽이 `null`이 아니면 왼쪽을, `null`이면 오른쪽을 고릅니다. 옆으로 눕히면 머리 모양 같다고 해서 엘비스 연산자라고 부릅니다.
- **오른쪽은 필요할 때만 계산합니다:** 왼쪽에 값이 있으면 오른쪽은 실행하지 않습니다. 그래서 `?: loadPrice()`처럼 오래 걸리는 함수를 두어도 됩니다.
- **돌아가거나 던지기:** 오른쪽에 `return`이나 `throw`를 적을 수 있습니다. `val p = prices[name] ?: return`은 없으면 함수를 끝내고, 있으면 `null`이 아닌 `p`로 이어 갑니다.
- **점을 찍어 들어갈 때:** `?.`와 함께 자주 씁니다. `text?.length ?: 0`은 `text`가 `null`일 때 0이 됩니다.
- **대신할 값을 고를 때:** `-1` 같은 값은 진짜 자료와 섞이기 쉽습니다. 계산에 다시 쓸 값이라면 `null`을 그대로 돌려주는 편이 안전합니다.

```kotlin
val prices = mapOf("철광석" to 105)

fun show(name: String) {
    val p = prices[name]
        ?: return println("$name 자료 없음")
    println("$name ${p + 1}")
}

fun main() {
    show("철광석")
    show("리튬")
}
```

```text
철광석 106
리튬 자료 없음
```

## Go

```go
package main

import "fmt"

func priceOf(name string) int {
	prices := map[string]int{"철광석": 105}
	price, ok := prices[name]
	if !ok {
		return -1
	}
	return price
}

func main() {
	fmt.Println(priceOf("철광석"))
	fmt.Println(priceOf("리튬"))
}
```

- 핵심: `if !ok {`
- 가릴 곳: `!ok`
- 없음: 비었을 때 대신 쓸 값을 정하는 기호가 없습니다. 있었는지 확인하고 `if`로 정합니다.

### 자세히

- **읽는 법:** 값과 `ok`를 함께 받고, `!ok`이면 바로 `-1`을 돌려줍니다. 여기까지 왔으면 값이 있다는 뜻이라 아래에서는 그냥 `price`를 씁니다.
- **제로 값이 곧 기본값이면:** 없을 때 0이어도 되면 `prices[name]`만 읽으면 됩니다. 확인하는 코드가 필요 없습니다. 개수 세기가 그런 경우입니다.
- **`cmp.Or`:** 여러 값 가운데 제로 값이 아닌 첫 값을 돌려줍니다. `cmp.Or(unit, "달러")`는 `unit`이 비었으면 ‘달러’가 됩니다. Go 1.22부터 있습니다. 진짜 0과 없음을 나누지 못하니 가격에는 쓰지 않습니다.
- **`-1` 같은 약속의 위험:** 돌려받은 쪽이 `-1`을 그대로 더해 버릴 수 있습니다. 밖에 내놓는 함수라면 `(int, bool)`로 있는지까지 돌려주는 편이 안전합니다.

```go
import "cmp"

func main() {
	unit := ""
	fmt.Println(cmp.Or(unit, "달러"))
	unit = "원"
	fmt.Println(cmp.Or(unit, "달러"))

	price := 0
	fmt.Println(cmp.Or(price, -1))
}
```

```text
달러
원
-1
```

## Dart

```dart
void main() {
  final prices = {"철광석": 105};
  print(prices["철광석"] ?? -1);
  print(prices["리튬"] ?? -1);
}
```

- 핵심: `print(prices["리튬"] ?? -1);`
- 가릴 곳: `??`

### 자세히

- **읽는 법:** `A ?? B`는 `A`가 `null`이 아니면 `A`, `null`이면 `B`입니다. `prices["리튬"]`은 키가 없어 `null`이므로 `-1`이 나옵니다.
- **이어 쓰기:** `a ?? b ?? 0`처럼 여러 개를 이으면 앞에서부터 처음으로 비지 않은 값을 고릅니다.
- **비었을 때만 넣기:** `memo ??= "없음"`은 `memo`가 `null`일 때만 값을 넣습니다. 이미 값이 있으면 그대로 둡니다.
- **0과 빈 글은 비지 않았습니다:** `??`는 `null`만 봅니다. 가격이 0이거나 글이 `""`이면 그 값이 그대로 나옵니다.
- **순서 조심:** `prices["니켈"] ?? 0 + 5`는 `0 + 5`를 먼저 계산합니다. 값을 정한 뒤 더하려면 `(prices["니켈"] ?? 0) + 5`로 묶습니다.

```dart
void main() {
  final prices = {"니켈": 15, "석탄": 0};
  print((prices["니켈"] ?? 0) + 5);
  print(prices["석탄"] ?? -1);
  String? memo;
  memo ??= "없음";
  print(memo);
}
```

```text
20
0
없음
```

## 눈여겨볼 차이

- **기호:** JavaScript와 Dart는 `??`, Kotlin은 `?:`입니다. Python은 사전의 `get`에 두 번째 값으로 넘깁니다.
- **JavaScript의 `||`와 다릅니다:** `||`는 `0`이나 빈 문자열도 비었다고 봅니다. 가격이 `0`일 수 있으면 `??`를 씁니다.
- **Python의 `or`도 같습니다:** `price or -1`은 가격이 `0`일 때도 `-1`이 됩니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `?:`
- 보기: `&&`
- 보기: `!!`

### 빈칸 Kotlin

- 보기: `??`
- 보기: `||`
- 보기: `!!`

### 없는 언어

- 물음: 비었을 때 대신 쓸 값을 정하는 기호나 메서드가 따로 없는 언어는?

### 출력 JavaScript

```javascript
console.log(0 || 5, 0 ?? 5);
```

- 답: `5 0`
- 보기: `0 0`
- 보기: `5 5`
- 보기: `0 5`
- 풀이: `||`는 `0`을 거짓으로 보고 `5`를 고르지만, `??`는 `null`과 `undefined`일 때만 바꿉니다.
