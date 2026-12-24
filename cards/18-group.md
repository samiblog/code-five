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
