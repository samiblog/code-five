# 없을 수도 있는 값

- 번호: 6
- 주제: 변수, 타입, 빈 값
- 하는 일: 가격표에 있는 품목은 가격을, 없는 품목은 ‘자료 없음’을 보여 줍니다.

## 출력

```text
105.5달러
자료 없음
```

## Python

```python
def label(price: float | None) -> str:
    if price is None:
        return "자료 없음"
    return f"{price:.1f}달러"

prices = {"철광석": 105.5}
for name in ["철광석", "리튬"]:
    print(label(prices.get(name)))
```

- 핵심: `if price is None:`

### 자세히

- **읽는 법:** `float | None`은 ‘소수이거나 없음’이라는 타입 힌트입니다. 안에서는 `price is None`으로 먼저 거르고, 아래에서 숫자로 씁니다.
- **`is None`을 쓰는 까닭:** `None`은 프로그램에 하나뿐인 값입니다. 그래서 내용이 같은지 보는 `==` 대신 바로 그것인지 보는 `is`를 씁니다. 반대는 `is not None`입니다.
- **`if not price`와 다릅니다:** 이렇게 쓰면 가격이 `0`일 때도 없는 것으로 봅니다. 숫자는 꼭 `is None`으로 확인합니다.
- **돌려주는 값이 없는 함수:** `return`이 없는 함수는 `None`을 돌려줍니다. `nums = nums.sort()`처럼 쓰면 `nums`가 `None`이 됩니다.
- **옛 표기:** 오래된 코드의 `Optional[float]`는 `float | None`과 같은 뜻입니다. `|`는 Python 3.10부터 씁니다.

```python
def label(price: float | None) -> str:
    if price is None:
        return "자료 없음"
    return f"{price}달러"

print(label(0))
nums = [3, 1]
print(nums.sort())
```

```text
0달러
None
```

## JavaScript

```javascript
const label = (price) =>
  price == null
    ? "자료 없음"
    : `${price.toFixed(1)}달러`;

const prices = new Map([["철광석", 105.5]]);
for (const name of ["철광석", "리튬"]) {
  console.log(label(prices.get(name)));
}
```

- 핵심: `price == null`
- 가릴 곳: `== null`

### 자세히

- **읽는 법:** `price == null ? 가 : 나`는 가격이 없으면 ‘가’, 있으면 ‘나’를 고릅니다. `Map`의 `get`은 없는 키에 `undefined`를 돌려주므로, 리튬에서 앞쪽이 골라집니다.
- **두 가지 빈 값:** `undefined`는 값이 정해진 적이 없을 때 언어가 넣어 주는 값, `null`은 사람이 비었다고 일부러 넣는 값입니다.
- **비었을 때 멈추는 곳:** 빈 값에 점을 찍어 안을 읽으면 `TypeError`가 납니다. 오류 글 `Cannot read properties of undefined`는 점 앞의 값이 비었다는 뜻입니다.
- **`?.`로 건너뛰기:** `item?.price`는 `item`이 비어 있으면 멈추지 않고 `undefined`를 돌려줍니다. 뒤에 `??`를 붙여 대신 쓸 값을 정합니다.

```javascript
const items = new Map([
  ["니켈", { price: 15 }],
]);
const li = items.get("리튬");
console.log(li?.price);
console.log(li?.price ?? "자료 없음");
console.log(items.get("니켈")?.price);
```

```text
undefined
자료 없음
15
```

## Kotlin

```kotlin
fun label(price: Double?): String =
    price?.let { "%.1f달러".format(it) }
        ?: "자료 없음"

fun main() {
    val prices = mapOf("철광석" to 105.5)
    for (name in listOf("철광석", "리튬")) {
        println(label(prices[name]))
    }
}
```

- 핵심: `price?.let { "%.1f달러".format(it) }`
- 가릴 곳: `?.let`

### 자세히

- **읽는 법:** `price?.let { … }`는 `price`가 `null`이 아니면 중괄호를 실행합니다. 안의 `it`은 `null`이 아닌 가격입니다. `null`이면 중괄호를 건너뛰고 전체가 `null`이 되어, 뒤의 `?:`가 대신 쓸 글을 고릅니다.
- **`if`로 확인하기:** `if (price != null)` 안에서는 컴파일러가 `price`를 `Double`로 봅니다. 확인한 뒤 타입이 좁혀지는 이 일을 스마트 캐스트라고 합니다. 값이 짧게 한 번 쓰이면 `?.let`, 여러 줄이면 `if`가 읽기 쉽습니다.
- **`?`가 없는 타입:** `Double`에는 `null`을 넣을 수 없습니다. 그래서 `?`가 없는 값은 확인하지 않고 써도 됩니다. `?`는 꼭 필요한 곳에만 붙입니다.
- **`!!`는 아껴 씁니다:** `price!!`는 ‘절대 `null`이 아니다’라고 우기는 표시입니다. 틀리면 `NullPointerException`이 나며 멈춥니다.

```kotlin
fun twice(price: Double?): Double {
    if (price == null) {
        return 0.0
    }
    return price * 2
}

fun main() {
    println(twice(105.5))
    println(twice(null))
    val text: String? = null
    println(text?.length)
}
```

```text
211.0
0.0
null
```

## Go

```go
package main

import "fmt"

func main() {
	prices := map[string]float64{
		"철광석": 105.5,
	}
	names := []string{"철광석", "리튬"}
	for _, name := range names {
		price, ok := prices[name]
		if !ok {
			fmt.Println("자료 없음")
			continue
		}
		fmt.Printf("%.1f달러\n", price)
	}
}
```

- 핵심: `price, ok := prices[name]`
- 가릴 곳: `, ok`
- 없음: `float64`에는 빈 값을 담을 수 없습니다. 있었는지를 두 번째 값 `ok`로 따로 받습니다.

### 자세히

- **읽는 법:** `prices[name]`을 두 이름으로 받으면 첫째는 값, 둘째는 키가 있었는지를 알리는 참·거짓입니다. `!ok`는 ‘없었다면’입니다. `continue`는 다음 품목으로 넘어갑니다.
- **한 줄로 줄이기:** `if price, ok := prices[name]; ok { … }`처럼 `if`의 조건 앞에 붙여 쓰는 꼴이 흔합니다. 이때 `price`와 `ok`는 그 `if` 안에서만 삽니다.
- **빈 값이 있는 타입:** 포인터, 목록, 사전, 함수, 채널, 인터페이스에는 `nil`을 담을 수 있습니다. 숫자, 문자열, 참·거짓, 구조체에는 담을 수 없습니다.
- **필드가 비어 있을 수 있을 때:** 0과 ‘자료 없음’을 나눠야 하면 `*float64`처럼 포인터로 두고 `nil`을 없음으로 씁니다. 또는 `HasPrice bool`을 나란히 둡니다.
- **포인터는 확인하고 읽기:** `nil`인 포인터에서 `*p`로 값을 읽으면 실행 중에 멈춥니다. 컴파일러가 막아 주지 않으므로 `if p != nil`로 먼저 확인합니다.

```go
type Quote struct {
	Name  string
	Price *float64
}

func main() {
	p := 105.5
	a := Quote{Name: "철광석", Price: &p}
	b := Quote{Name: "리튬"}
	for _, q := range []Quote{a, b} {
		if q.Price == nil {
			fmt.Println(q.Name, "자료 없음")
			continue
		}
		fmt.Println(q.Name, *q.Price)
	}
}
```

```text
철광석 105.5
리튬 자료 없음
```

## Dart

```dart
String label(double? price) =>
    price == null
        ? "자료 없음"
        : "${price.toStringAsFixed(1)}달러";

void main() {
  final prices = {"철광석": 105.5};
  for (final name in ["철광석", "리튬"]) {
    print(label(prices[name]));
  }
}
```

- 핵심: `price == null`
- 가릴 곳: `== null`

### 자세히

- **읽는 법:** `double? price`는 소수이거나 `null`인 값입니다. 물음표가 없는 `double`에는 `null`이 들어갈 수 없습니다. `price == null`로 비었는지 보고 `?`와 `:`로 둘 중 하나를 고릅니다.
- **확인하면 풀립니다:** `price == null`이 아닌 쪽에서는 `price`를 그냥 `double`로 다룹니다. 그래서 `price.toStringAsFixed(1)`을 바로 부를 수 있습니다.
- **맵은 늘 물음표입니다:** `prices[name]`은 키가 없을 수 있으므로 타입이 `double?`입니다. 맵을 만들 때 물음표를 적지 않았어도 그렇습니다.
- **짧은 기호 셋:** `price?.round()`는 `null`이면 부르지 않고 `null`을 줍니다. `price ?? 0`은 비었을 때 0을 씁니다. `price!`는 ‘비어 있지 않다’고 장담하는 말이고, 틀리면 실행 중에 오류가 납니다.
- **조심할 것:** 오류를 없애려고 `!`를 붙이는 버릇은 좋지 않습니다. 비었을 때 할 일을 정하는 쪽이 안전합니다.

```dart
void main() {
  final prices = {"철광석": 105.5};
  final a = prices["철광석"];
  final b = prices["리튬"];
  print(a?.round());
  print(b?.round());
  print(b ?? 0);
}
```

```text
106
null
0
```

## 눈여겨볼 차이

- **타입의 물음표:** Kotlin의 `Double?`와 Dart의 `double?`는 빈 값이 올 수 있다는 표시입니다. 확인하지 않고 쓰면 실행 전에 오류로 잡힙니다.
- **Go의 `ok`:** 없는 품목을 읽어도 오류 없이 `0`이 나옵니다. 정말 있었는지는 두 번째 값 `ok`로 확인합니다.
- **JavaScript의 `== null`:** `null`과 `undefined`를 한 번에 거릅니다. `Map`에 없는 키를 읽으면 `undefined`가 나옵니다.
- **Kotlin의 `?.`와 `?:`:** `?.let`은 값이 있을 때만 이어 가고, `?:`는 비어 있을 때 대신 쓸 값을 정합니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `.let`
- 보기: `!!.let`
- 보기: `??.let`

### 빈칸 Go

- 보기: `?`
- 보기: `, err`
- 보기: `, null`

### 출력 JavaScript

```javascript
console.log(undefined == null, 0 == null);
```

- 답: `true false`
- 보기: `true true`
- 보기: `false false`
- 보기: `false true`
- 풀이: `== null`은 `null`과 `undefined`만 거릅니다. `0`은 빈 값이 아닙니다.
