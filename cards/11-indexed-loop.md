# 번호와 함께 목록 돌기

- 번호: 11
- 주제: 함수와 흐름
- 하는 일: 품목마다 앞에 번호를 붙여 출력합니다.

## 출력

```text
0 철광석
1 니켈
```

## Python

```python
names = ["철광석", "니켈"]
for i, name in enumerate(names):
    print(i, name)
```

- 핵심: `for i, name in enumerate(names):`

### 자세히

- **읽는 법:** `enumerate(names)`가 번호와 값을 짝지어 하나씩 내놓습니다. `i, name`이 그 짝을 풀어 받습니다.
- **1부터 세기:** `enumerate(names, start=1)`이라고 적습니다. 번호만 달라지고 값은 처음 것부터 나옵니다.
- **짝을 풀지 않으면:** `for x in enumerate(names)`처럼 이름 하나로 받으면 `(0, '철광석')` 같은 튜플이 들어옵니다.
- **안에 튜플이 있을 때:** 괄호로 한 번 더 풉니다. `for i, (name, price) in enumerate(rows)`처럼 적습니다.

```python
rows = [("철광석", 105), ("니켈", 15)]
for i, (name, price) in enumerate(
    rows, start=1
):
    print(f"{i}. {name} {price}")
```

```text
1. 철광석 105
2. 니켈 15
```

## JavaScript

```javascript
const names = ["철광석", "니켈"];
names.forEach((name, i) => {
  console.log(i, name);
});
```

- 핵심: `names.forEach((name, i) => {`
- 가릴 곳: `(name, i)`

### 자세히

- **읽는 법:** `forEach`는 배열의 값마다 넘겨받은 함수를 한 번씩 부릅니다. 소괄호로 묶은 `(name, i)`가 그 함수가 받는 값이고, `=>` 뒤 중괄호가 할 일입니다.
- **`for`로 쓰기:** `for (const [i, name] of names.entries())`로도 돕니다. `entries()`가 번호와 값을 짝지어 줍니다.
- **중간에 멈추려면:** `forEach` 안에서는 `break`를 쓸 수 없고, `return`은 그 한 번만 끝냅니다. 멈출 일이 있으면 `for`를 씁니다.
- **기다리는 일에는 쓰지 않습니다:** `forEach`는 넘긴 함수 안의 `await`를 기다려 주지 않습니다. 이때도 `for`를 씁니다.

```javascript
const names = ["철광석", "니켈", "리튬"];
for (const [i, name] of names.entries()) {
  if (i === 2) break;
  console.log(i + 1, name);
}
```

```text
1 철광석
2 니켈
```

## Kotlin

```kotlin
fun main() {
    val names = listOf("철광석", "니켈")
    for ((i, name) in names.withIndex()) {
        println("$i $name")
    }
}
```

- 핵심: `for ((i, name) in names.withIndex()) {`
- 가릴 곳: `withIndex()`

### 자세히

- **읽는 법:** `names.withIndex()`는 값마다 번호를 묶어 줍니다. `(i, name)`은 그 묶음을 풀어 번호와 값을 받습니다. 안쪽 괄호가 빠지면 두 이름을 받을 수 없습니다.
- **번호만 돌기:** `for (i in names.indices)`는 0부터 마지막 번호까지 돕니다. 값은 `names[i]`로 꺼냅니다. 앞뒤 값을 함께 볼 때 알맞습니다.
- **함수로 돌기:** `names.forEachIndexed { i, name -> … }`도 같은 일을 합니다. 새 목록을 만들 때는 `mapIndexed`를 씁니다.
- **1부터 세려면:** 번호는 늘 0부터입니다. 보여 줄 때 `${i + 1}`로 더합니다.

```kotlin
fun main() {
    val p = listOf(98, 105, 102)
    for (i in p.indices) {
        if (i > 0) println(p[i] - p[i - 1])
    }
    val rows = p.mapIndexed { i, v ->
        "${i + 1}월 $v"
    }
    println(rows)
}
```

```text
7
-3
[1월 98, 2월 105, 3월 102]
```

## Go

```go
package main

import "fmt"

func main() {
	names := []string{"철광석", "니켈"}
	for i, name := range names {
		fmt.Println(i, name)
	}
}
```

- 핵심: `for i, name := range names {`
- 가릴 곳: `i, name := range`

### 자세히

- **읽는 법:** `range names`가 한 바퀴마다 번호와 값을 줍니다. 앞의 `i`가 번호, 뒤의 `name`이 값입니다.
- **번호만 받기:** `for i := range names`처럼 하나만 받으면 값이 아니라 번호입니다. 값이 나올 거라 생각하고 자주 틀립니다.
- **값은 복사본입니다:** `name`을 바꿔도 목록은 그대로입니다. 목록을 고치려면 `names[i] = …`처럼 번호로 넣습니다. 구조체가 든 목록에서 특히 많이 놓칩니다.
- **1부터 매기기:** 시작 번호를 정하는 기능은 없습니다. 보여 줄 때 `i+1`로 적습니다.
- **다른 것도 돕니다:** 사전에 쓰면 키와 값이, 문자열에 쓰면 바이트 자리와 글자가 나옵니다. 채널에 쓰면 받은 값이 하나씩 나옵니다.

```go
func main() {
	prices := []int{105, 98}
	for _, p := range prices {
		p += 10
	}
	fmt.Println(prices)

	for i := range prices {
		prices[i] += 10
	}
	fmt.Println(prices)
}
```

```text
[105 98]
[115 108]
```

## Dart

```dart
void main() {
  final names = ["철광석", "니켈"];
  for (final (i, name) in names.indexed) {
    print("$i $name");
  }
}
```

- 핵심: `for (final (i, name) in names.indexed) {`
- 가릴 곳: `indexed`

### 자세히

- **읽는 법:** `names.indexed`는 `(번호, 값)` 묶음을 하나씩 줍니다. `final (i, name)`이 그 묶음을 풀어 이름 두 개에 담습니다. `in` 뒤가 돌 대상입니다.
- **괄호가 없으면:** `indexed`는 함수가 아니라 속성입니다. `indexed()`라고 적으면 오류입니다.
- **1부터 세기:** 번호는 늘 0부터 나옵니다. 사람에게 보일 때는 `${i + 1}`로 적습니다.
- **다른 방법:** `for (var i = 0; i < names.length; i++)`로 돌며 `names[i]`를 읽어도 됩니다. 목록의 그 자리 값을 바꿔야 할 때는 이 방법을 씁니다.
- **버전:** `indexed`는 Dart 3.0부터 있습니다. 오래된 글에서는 `asMap().forEach`로 번호를 얻는 코드가 보입니다.

```dart
void main() {
  final prices = [105, 98];
  for (final (i, p) in prices.indexed) {
    print("${i + 1}위 $p");
  }
  for (var i = 0; i < prices.length; i++) {
    prices[i] += 1;
  }
  print(prices);
}
```

```text
1위 105
2위 98
[106, 99]
```

## 눈여겨볼 차이

- **순서가 반대인 JavaScript:** `forEach`는 값을 먼저, 번호를 나중에 줍니다. 나머지 넷은 번호가 먼저입니다.
- **Go의 `range`:** 목록에 쓰면 늘 번호가 먼저 나옵니다. 값만 필요하면 `for _, name := range names`처럼 번호를 버립니다.
- **Kotlin과 Dart:** `withIndex()`와 `indexed`가 번호와 값을 한 묶음으로 만들어 주고, 괄호로 나눠 받습니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `indexed`
- 보기: `enumerate()`
- 보기: `indices`

### 빈칸 Go

- 보기: `name, i := range`
- 보기: `i, name in range`
- 보기: `(i, name) := range`

### 출력 JavaScript

```javascript
for (const i in ["니켈"]) {
  console.log(typeof i);
}
```

- 답: `string`
- 보기: `number`
- 보기: `object`
- 보기: `undefined`
- 풀이: `for … in`이 주는 번호는 숫자가 아니라 문자열입니다. 값을 돌 때는 `for … of`를 씁니다.
