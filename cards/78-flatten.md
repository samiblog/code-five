# 겹친 목록 펴기

- 번호: 78
- 주제: 목록과 사전
- 하는 일: 월마다 나뉜 가격 목록을 하나로 폅니다.

## 출력

```text
98 105 110
```

## Python

```python
months = [[98, 105], [110]]
flat = [p for m in months for p in m]
print(*flat)
```

- 핵심: `flat = [p for m in months for p in m]`

### 자세히

- **읽는 법:** 앞의 `p`가 담을 값입니다. `for m in months`로 달을 꺼내고, `for p in m`으로 그달의 가격을 꺼냅니다. 풀어 쓴 두 겹 `for`를 한 줄에 놓은 것입니다.
- **조건 붙이기:** 맨 뒤에 `if p > 100`을 더하면 골라내며 폅니다.
- **3.15의 짧은 꼴:** Python 3.15부터는 `[*m for m in months]`로도 폅니다. 그전 버전에서는 문법 오류입니다.
- **`chain`:** `itertools`의 `chain.from_iterable(months)`는 목록을 새로 만들지 않고 하나씩 이어서 내놓습니다.
- **`sum`은 쓰지 않습니다:** `sum(months, [])`도 되지만 더할 때마다 새 목록을 만들어, 길면 아주 느립니다.

```python
from itertools import chain

months = [[98, 105], [110, 90]]
print([p for m in months for p in m
       if p > 100])
print(max(chain.from_iterable(months)))
```

```text
[105, 110]
110
```

## JavaScript

```javascript
const months = [[98, 105], [110]];
const flat = months.flat();
console.log(...flat);
```

- 핵심: `const flat = months.flat();`
- 가릴 곳: `flat()`

### 자세히

- **읽는 법:** `flat()`은 안쪽 배열의 껍질을 한 겹 벗겨 새 배열을 만듭니다. `console.log(...flat)`은 배열을 풀어 값 셋을 따로 넘기므로 대괄호 없이 나옵니다.
- **바꾸면서 펴기:** `flatMap`은 `map`을 한 뒤 한 겹 폅니다. 하나에서 여러 값이 나올 때 씁니다. 빈 배열을 돌려주면 그 값은 사라집니다.
- **끝까지 펴기:** 몇 겹인지 모르면 `flat(Infinity)`를 씁니다.
- **두 배열 잇기:** 겹친 것이 아니라 배열 둘을 잇는 일이면 `[...a, ...b]`나 `a.concat(b)`로 충분합니다.

```javascript
const lines = ["니켈 리튬", "", "구리"];
const words = lines.flatMap((s) =>
  s === "" ? [] : s.split(" "),
);
console.log(words);
const deep = [1, [2, [3, [4]]]];
console.log(deep.flat());
console.log(deep.flat(Infinity));
```

```text
[ '니켈', '리튬', '구리' ]
[ 1, 2, [ 3, [ 4 ] ] ]
[ 1, 2, 3, 4 ]
```

## Kotlin

```kotlin
fun main() {
    val months =
        listOf(listOf(98, 105), listOf(110))
    val flat = months.flatten()
    println(flat.joinToString(" "))
}
```

- 핵심: `val flat = months.flatten()`
- 가릴 곳: `flatten()`

### 자세히

- **읽는 법:** `months`는 목록을 담은 목록이고 타입은 `List<List<Int>>`입니다. `flatten()`은 안쪽 목록의 값을 차례로 꺼내 한 목록으로 만듭니다. 한 겹만 펴므로 세 겹이면 두 번 부릅니다.
- **꺼내면서 펴기:** 객체마다 목록을 하나씩 갖고 있으면 `ports.flatMap { it.ships }`를 씁니다. `map`으로 목록들을 꺼낸 다음 `flatten()`을 부른 것과 같습니다. 실제로는 이쪽을 더 많이 씁니다.
- **나누면서 펴기:** 줄마다 쉼표로 나뉜 글이면 `lines.flatMap { it.split(",") }`로 모든 칸을 한 목록에 모읍니다.
- **더해서 붙이기:** 두 목록을 잇기만 할 때는 `a + b`면 됩니다.

```kotlin
class Port(val ships: List<String>)

fun main() {
    val ports = listOf(
        Port(listOf("A", "B")),
        Port(listOf("C")),
    )
    println(ports.flatMap { it.ships })
    val lines = listOf("98,105", "110")
    println(lines.flatMap { it.split(",") }
        .sumOf { it.toInt() })
}
```

```text
[A, B, C]
313
```

## Go

```go
package main

import (
	"fmt"
	"slices"
)

func main() {
	months := [][]int{{98, 105}, {110}}
	flat := slices.Concat(months...)
	for i, p := range flat {
		if i > 0 {
			fmt.Print(" ")
		}
		fmt.Print(p)
	}
	fmt.Println()
}
```

- 핵심: `flat := slices.Concat(months...)`
- 가릴 곳: `Concat`

### 자세히

- **읽는 법:** `[][]int`는 정수 목록의 목록입니다. `slices.Concat`은 목록을 몇 개든 받아 하나로 잇습니다. `months...`가 안쪽 목록들을 따로따로 넘깁니다. Go 1.22부터 있습니다.
- **늘 새 목록입니다:** 결과는 새 배열이라 고쳐도 원래 목록이 바뀌지 않습니다. 두 목록만 이을 때도 `slices.Concat(a, b)`가 `append(a, b...)`보다 안전합니다.
- **펴면서 고르기:** 조건이나 계산이 함께 있으면 반복문을 겹칩니다. 바깥에서 달을, 안에서 가격을 돌며 `append`합니다.
- **안쪽 목록째 붙이기:** `flat = append(flat, row...)`를 바깥 반복 한 겹에 두어도 됩니다. 점 세 개를 빼면 `[]int`를 정수 자리에 넣는 셈이라 오류가 납니다.
- **길이는 제각각이어도 됩니다:** 안쪽 목록은 서로 길이가 달라도 됩니다. 표가 아니라 목록을 담은 목록이기 때문입니다.

```go
func main() {
	months := [][]int{{98, 105}, nil, {110}}
	var high []int
	for _, row := range months {
		for _, p := range row {
			if p > 100 {
				high = append(high, p)
			}
		}
	}
	fmt.Println(high, len(months))
}
```

```text
[105 110] 3
```

## Dart

```dart
void main() {
  final months = [[98, 105], [110]];
  final flat = [
    for (final m in months) ...m,
  ];
  print(flat.join(" "));
}
```

- 핵심: `for (final m in months) ...m,`
- 가릴 곳: `...m`

### 자세히

- **읽는 법:** 대괄호 안의 `for (final m in months)`가 달마다 목록 `m`을 꺼내고, `...m`이 그 안의 값을 펼쳐 새 목록에 넣습니다. 중괄호 없이 한 줄로 적습니다.
- **메서드로 하기:** `months.expand((m) => m).toList()`도 같은 일을 합니다. 바꾸면서 펼 때는 `expand((m) => m.map(...))`처럼 씁니다.
- **조건 넣기:** `for` 뒤에 `if`를 붙여 거를 수 있습니다. 겹친 `for`도 됩니다.
- **비었을 수 있는 목록:** `null`일 수 있는 목록은 `...?m`으로 펼칩니다. `null`이면 건너뜁니다.
- **더 깊은 목록:** 한 번에 한 겹만 펴집니다. 깊이가 정해지지 않은 자료는 자기를 다시 부르는 함수로 폅니다.

```dart
void main() {
  final months = [[98, 105], null, [110]];
  final flat = [
    for (final m in months) ...?m,
  ];
  print(flat);
  final big = [
    for (final m in months)
      for (final p in m ?? [])
        if (p > 100) p,
  ];
  print(big);
}
```

```text
[98, 105, 110]
[105, 110]
```

## 눈여겨볼 차이

- **Python에서 읽는 순서:** `for`를 왼쪽부터 읽습니다. 바깥 반복이 먼저, 안쪽 반복이 나중입니다.
- **점 세 개:** JavaScript와 Dart에서는 목록 앞에, Go에서는 뒤에 붙어 ‘하나씩 풀어서’라는 뜻이 됩니다.
- **한 겹만 폅니다:** JavaScript의 `flat()`은 한 겹만 폅니다. 더 깊으면 `flat(2)`처럼 적습니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `flatten()`
- 보기: `join()`
- 보기: `concat()`

### 빈칸 Dart

- 보기: `m`
- 보기: `*m`
- 보기: `m...`

### 출력 JavaScript

```javascript
const nested = [[1], [[2, [3]]]];
console.log(nested.flat().length);
```

- 답: `2`
- 보기: `3`
- 보기: `1`
- 보기: `4`
- 풀이: `flat()`은 한 겹만 폅니다. `1`과 `[2, [3]]`이 남아 두 개입니다.
