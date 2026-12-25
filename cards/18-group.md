# 키별로 묶기

- 번호: 18
- 주제: 목록과 사전
- 하는 일: 나라별로 품목을 묶고, 나라마다 몇 개인지 출력합니다.

## 출력

```text
호주 2
칠레 1
```

## Python

```python
from collections import defaultdict

rows = [("호주", "철광석"),
        ("칠레", "리튬"),
        ("호주", "원료탄")]
groups = defaultdict(list)
for country, name in rows:
    groups[country].append(name)
print("호주", len(groups["호주"]))
print("칠레", len(groups["칠레"]))
```

- 핵심: `groups[country].append(name)`
- 없음: 기준만 넘기면 묶어 주는 함수가 없습니다. `defaultdict`에 하나씩 넣습니다.

### 자세히

- **읽는 법:** `defaultdict(list)`는 없는 키를 읽을 때 `list()`를 불러 빈 목록을 넣어 주는 사전입니다. 그래서 확인 없이 바로 `append`합니다.
- **괄호 없이 넘깁니다:** `list()`가 아니라 `list`를 넘깁니다. 필요할 때 부를 함수를 건네는 것입니다. `int`를 넘기면 0부터 세는 사전이 됩니다.
- **읽기만 해도 생깁니다:** 없는 키를 `groups["칠레"]`로 읽으면 빈 목록이 사전에 들어갑니다. 확인만 할 때는 `in`이나 `get`을 씁니다.
- **보통 사전으로:** `groups.setdefault(country, []).append(name)`도 같은 일을 합니다. 키가 없을 때만 빈 목록을 넣습니다.
- **`itertools.groupby`:** 이어진 같은 값만 묶습니다. 먼저 정렬하지 않으면 같은 키가 여러 번 나옵니다. 개수만 셀 때는 `Counter`가 가장 짧습니다.

```python
from collections import Counter

rows = [("호주", "철광석"),
        ("칠레", "리튬"),
        ("호주", "원료탄")]
groups = {}
for c, name in rows:
    groups.setdefault(c, []).append(name)
print(groups["호주"])
print(Counter(c for c, _ in rows))
```

```text
['철광석', '원료탄']
Counter({'호주': 2, '칠레': 1})
```

## JavaScript

```javascript
const rows = [
  ["호주", "철광석"],
  ["칠레", "리튬"],
  ["호주", "원료탄"],
];
const groups =
  Object.groupBy(rows, (r) => r[0]);
console.log("호주", groups["호주"].length);
console.log("칠레", groups["칠레"].length);
```

- 핵심: `Object.groupBy(rows, (r) => r[0]);`
- 가릴 곳: `groupBy`

### 자세히

- **읽는 법:** `Object.groupBy`는 묶을 배열과, 값 하나에서 키를 뽑는 함수를 받습니다. `(r) => r[0]`은 줄마다 첫 칸인 나라를 키로 씁니다. 결과는 나라 이름마다 배열이 담긴 객체입니다.
- **없는 키:** 결과에서 없는 나라를 읽으면 빈 배열이 아니라 `undefined`입니다. `groups["브라질"]?.length ?? 0`처럼 받습니다.
- **`Map`으로 받기:** `Map.groupBy`는 같은 일을 하고 `Map`을 돌려줍니다. 키가 글자가 아닐 때 씁니다. 둘 다 Node 21부터 있습니다.
- **직접 묶기:** 합계처럼 배열이 필요 없으면 `Map`에 더해 가는 편이 짧습니다. `(sum.get(k) ?? 0) + v`로 처음 만난 키를 다룹니다.

```javascript
const rows = [["호주", 30], ["칠레", 5],
  ["호주", 20]];
const sum = new Map();
for (const [k, v] of rows) {
  sum.set(k, (sum.get(k) ?? 0) + v);
}
console.log(sum);
```

```text
Map(2) { '호주' => 50, '칠레' => 5 }
```

## Kotlin

```kotlin
fun main() {
    val rows = listOf(
        "호주" to "철광석",
        "칠레" to "리튬",
        "호주" to "원료탄",
    )
    val groups = rows.groupBy { it.first }
    println("호주 ${groups["호주"]?.size}")
    println("칠레 ${groups["칠레"]?.size}")
}
```

- 핵심: `val groups = rows.groupBy { it.first }`
- 가릴 곳: `{ it.first }`

### 자세히

- **읽는 법:** `rows`는 `Pair`의 목록입니다. `groupBy { it.first }`는 줄마다 첫 값을 키로 삼아 같은 키끼리 모읍니다. 결과는 키가 나라, 값이 `Pair` 목록인 사전입니다.
- **남길 값만 고르기:** 중괄호를 하나 더 넘기면 모을 값을 정합니다. `groupBy({ it.first }, { it.second })`는 나라별 품목 이름만 모읍니다. 함수가 둘이면 보통 소괄호 안에 나란히 적습니다.
- **개수만 셀 때:** `groupingBy { it.first }.eachCount()`가 나라별 개수를 바로 줍니다. 목록을 모아 두지 않습니다.
- **묶은 뒤 계산하기:** `mapValues { it.value.sum() }`처럼 이어 부르면 키는 두고 값만 바꿉니다. 여기서 `it`은 키와 값의 한 쌍이라 `it.value`로 읽습니다.

```kotlin
fun main() {
    val rows = listOf(
        "호주" to 100,
        "칠레" to 40,
        "호주" to 50,
    )
    val sums = rows
        .groupBy(
            { it.first }, { it.second },
        )
        .mapValues { it.value.sum() }
    println(sums)
    val counts = rows
        .groupingBy { it.first }
        .eachCount()
    println(counts)
}
```

```text
{호주=150, 칠레=40}
{호주=2, 칠레=1}
```

## Go

```go
package main

import "fmt"

func main() {
	rows := [][2]string{
		{"호주", "철광석"},
		{"칠레", "리튬"},
		{"호주", "원료탄"},
	}
	groups := map[string][]string{}
	for _, r := range rows {
		c := r[0]
		groups[c] = append(groups[c], r[1])
	}
	fmt.Println("호주", len(groups["호주"]))
	fmt.Println("칠레", len(groups["칠레"]))
}
```

- 핵심: `groups[c] = append(groups[c], r[1])`
- 가릴 곳: `append(groups[c], r[1])`
- 없음: 기준만 넘기면 묶어 주는 함수가 없습니다. 반복문으로 하나씩 넣습니다.

### 자세히

- **읽는 법:** `map[string][]string`은 문자열 키마다 문자열 목록이 하나씩 달린 사전입니다. `groups[c]`로 그 나라의 목록을 꺼내고, 하나 더한 것을 같은 자리에 다시 넣습니다.
- **왜 바로 될까:** 처음 보는 나라의 목록은 `nil`입니다. `nil` 목록에도 `append`가 되니 따로 확인할 필요가 없습니다.
- **개수만 셀 때:** `counts := map[string]int{}`를 두고 `counts[c]++`라고 적습니다. 처음 보는 키는 0에서 시작합니다.
- **사전 안의 사전은 다릅니다:** `map[string]map[string]int`는 안쪽 사전이 `nil`이라 바로 넣으면 멈춥니다. 안쪽을 `make`로 만들어 넣은 뒤 써야 합니다.
- **`[2]string`:** 카드의 `[][2]string`은 문자열 둘짜리 배열을 담은 목록입니다. 실제 코드에서는 뜻이 드러나게 구조체를 만들어 `r.Country`로 읽는 편이 낫습니다.

```go
func main() {
	kinds := []string{"Ni", "Li", "Ni"}
	counts := map[string]int{}
	for _, k := range kinds {
		counts[k]++
	}
	fmt.Println(counts["Ni"], counts["Cu"])

	stock := map[string]map[string]int{}
	stock["포항"] = map[string]int{}
	stock["포항"]["니켈"] += 30
	fmt.Println(stock)
}
```

```text
2 0
map[포항:map[니켈:30]]
```

## Dart

```dart
void main() {
  final rows = [
    ("호주", "철광석"),
    ("칠레", "리튬"),
    ("호주", "원료탄"),
  ];
  final groups = <String, List<String>>{};
  for (final (country, name) in rows) {
    (groups[country] ??= []).add(name);
  }
  print("호주 ${groups["호주"]?.length}");
  print("칠레 ${groups["칠레"]?.length}");
}
```

- 핵심: `(groups[country] ??= []).add(name);`
- 가릴 곳: `??= []`
- 없음: 기본 목록에는 기준만 넘기면 묶어 주는 함수가 없습니다. 반복문으로 하나씩 넣습니다.

### 자세히

- **읽는 법:** `groups[country] ??= []`는 그 나라의 목록이 없으면 빈 목록을 만들어 넣습니다. 괄호로 묶은 결과가 그 목록이라서 바로 `.add(name)`을 부릅니다.
- **같은 일의 다른 꼴:** `groups.putIfAbsent(country, () => []).add(name)`도 같습니다. 없을 때만 함수를 불러 빈 목록을 만듭니다.
- **타입을 적은 까닭:** `<String, List<String>>{}`는 글을 키로, 글 목록을 값으로 담는 빈 맵입니다. 비어 있으면 타입을 짐작할 값이 없으니 적어 줍니다.
- **개수만 셀 때:** 목록이 필요 없으면 `count[c] = (count[c] ?? 0) + 1`로 셉니다. 처음 보는 키는 `null`이므로 `?? 0`이 꼭 필요합니다.
- **꾸러미:** `collection` 꾸러미를 더하면 `groupBy` 함수를 쓸 수 있습니다.

```dart
void main() {
  final seen = ["호주", "칠레", "호주"];
  final count = <String, int>{};
  for (final c in seen) {
    count[c] = (count[c] ?? 0) + 1;
  }
  print(count);
}
```

```text
{호주: 2, 칠레: 1}
```

## 눈여겨볼 차이

- **바로 묶는 함수:** JavaScript의 `Object.groupBy`와 Kotlin의 `groupBy`는 묶는 기준만 넘기면 됩니다. 나머지는 하나씩 넣습니다.
- **없는 키를 처음 만날 때:** Python의 `defaultdict(list)`는 빈 목록을 저절로 만듭니다. Dart의 `??=`는 비어 있을 때만 빈 목록을 넣습니다.
- **Go의 빈 목록:** 없는 키를 읽으면 빈 목록처럼 쓸 수 있는 값이 나와서, 따로 만들지 않고 바로 `append`합니다.
- **Kotlin의 `?.`:** 사전에서 꺼낸 값은 없을 수도 있어서 `?.size`로 읽습니다. Dart의 `?.length`도 같습니다.

## 퀴즈

### 빈칸 Dart

- 보기: `|| []`
- 보기: `?: []`
- 보기: `+= []`

### 빈칸 JavaScript

- 보기: `group`
- 보기: `groupby`
- 보기: `partition`

### 출력 Go

```go
func main() {
	m := map[string][]int{}
	fmt.Println(len(m["니켈"]))
}
```

- 답: `0`
- 보기: `1`
- 보기: `nil`
- 보기: `오류`
- 풀이: 없는 키를 읽으면 빈 목록처럼 쓸 수 있는 값이 나옵니다.
