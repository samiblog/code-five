# 정렬하기

- 번호: 16
- 주제: 목록과 사전
- 하는 일: 원래 목록은 그대로 두고, 작은 값부터 정렬한 새 목록을 만듭니다. 새 목록과 원래 목록의 첫 값을 출력합니다.

## 출력

```text
98
105
```

## Python

```python
nums = [105, 98, 110]
up = sorted(nums)
print(up[0])
print(nums[0])
```

- 핵심: `up = sorted(nums)`

### 자세히

- **읽는 법:** `sorted(nums)`는 `nums`를 읽어 정렬한 새 목록을 돌려줍니다. 튜플, 집합, 사전을 넘겨도 돌려주는 것은 목록입니다.
- **제자리 정렬:** `nums.sort()`는 그 목록을 바꾸고 `None`을 돌려줍니다. 원래 순서가 필요 없을 때 씁니다.
- **큰 것부터:** `reverse=True`를 넘깁니다.
- **무엇으로 견줄지:** `key`에 함수를 넘깁니다. `key=len`이면 길이로, `key=lambda r: r[1]`이면 둘째 값으로 줄을 세웁니다. 튜플을 돌려주면 앞이 같을 때 뒤로 견줍니다.
- **같은 값의 순서:** 기준이 같으면 원래 순서를 지킵니다. 숫자와 글자가 섞인 목록은 견줄 수 없어 `TypeError`가 납니다.

```python
rows = [("니켈", 15), ("구리", 9),
        ("아연", 9)]
print(sorted(rows, key=lambda r: r[1]))
rows.sort(key=lambda r: (-r[1], r[0]))
print([name for name, _ in rows])
```

```text
[('구리', 9), ('아연', 9), ('니켈', 15)]
['니켈', '구리', '아연']
```

## JavaScript

```javascript
const nums = [105, 98, 110];
const up =
  nums.toSorted((a, b) => a - b);
console.log(up[0]);
console.log(nums[0]);
```

- 핵심: `nums.toSorted((a, b) => a - b);`
- 가릴 곳: `(a, b) => a - b`

### 자세히

- **읽는 법:** `toSorted`는 정렬한 새 배열을 돌려줍니다. `(a, b) => a - b`는 둘을 견주는 함수로, 음수가 나오면 `a`를 앞에, 양수가 나오면 `b`를 앞에 둡니다.
- **큰 값부터:** 순서를 뒤집어 `(a, b) => b - a`로 적습니다.
- **글자 정렬:** 글은 `(a, b) => a.localeCompare(b, "ko")`를 넘기면 한국어 순서로 견줍니다. 객체는 `(a, b) => a.price - b.price`처럼 기준 필드를 꺼내 견줍니다.
- **`sort`는 원본을 바꿉니다:** 같은 일을 하는 `sort`는 그 배열을 직접 바꾸고 돌려줍니다. `toSorted`는 Node 20부터 있어서, 더 오래된 곳에서는 `[...nums].sort(...)`로 복사한 뒤 정렬합니다.

```javascript
const items = [
  { name: "니켈", price: 15 },
  { name: "구리", price: 9 },
];
const byName = items.toSorted((a, b) =>
  a.name.localeCompare(b.name, "ko"),
);
console.log(byName[0].name);
console.log([9, 15, 105].sort());
```

```text
구리
[ 105, 15, 9 ]
```

## Kotlin

```kotlin
fun main() {
    val nums = listOf(105, 98, 110)
    val up = nums.sorted()
    println(up[0])
    println(nums[0])
}
```

- 핵심: `val up = nums.sorted()`
- 가릴 곳: `sorted()`

### 자세히

- **읽는 법:** `nums.sorted()`는 작은 값부터 늘어놓은 새 목록을 돌려줍니다. 그 목록을 `up`에 담았고, `nums`는 처음 순서 그대로입니다. `up[0]`은 첫 값입니다.
- **이름에 규칙이 있습니다:** `sorted`처럼 ‘~ed’로 끝나면 새 목록을 만듭니다. `sort()`는 `mutableListOf`로 만든 목록 자체를 바꾸고 돌려주는 값이 없습니다. `shuffled`와 `shuffle`도 같은 짝입니다.
- **큰 것부터:** `sortedDescending()`을 씁니다. 정렬 뒤에 `reversed()`를 부르는 것보다 뜻이 분명합니다.
- **기준을 정해서:** `sortedBy { it.price }`는 중괄호의 값으로 견줍니다. 기준이 둘이면 `sortedWith(compareBy({ it.kind }, { it.price }))`처럼 앞의 것부터 적습니다. 값이 같으면 원래 순서를 지킵니다.

```kotlin
fun main() {
    val items = listOf(
        "니켈" to 15,
        "리튬" to 9,
        "주석" to 30,
    )
    val low = items.sortedBy { it.second }
    println(low.map { it.first })
    val nums = mutableListOf(3, 1, 2)
    nums.sort()
    println(nums)
    println(nums.sortedDescending())
}
```

```text
[리튬, 니켈, 주석]
[1, 2, 3]
[3, 2, 1]
```

## Go

```go
package main

import (
	"fmt"
	"slices"
)

func main() {
	nums := []int{105, 98, 110}
	up := slices.Clone(nums)
	slices.Sort(up)
	fmt.Println(up[0])
	fmt.Println(nums[0])
}
```

- 핵심: `slices.Sort(up)`
- 가릴 곳: `slices.Sort`

### 자세히

- **읽는 법:** `slices.Clone(nums)`는 목록을 복사합니다. `slices.Sort(up)`은 그 복사본을 작은 값부터 늘어놓습니다. 돌려주는 값이 없어서 `up = slices.Sort(up)`이라고 쓰면 오류입니다.
- **기준을 정해 정렬:** `slices.SortFunc(items, 함수)`에 두 값을 받아 정수를 돌려주는 함수를 넘깁니다. 앞이 먼저면 음수, 같으면 0, 뒤가 먼저면 양수입니다. `cmp.Compare(a, b)`가 그 정수를 만들어 줍니다.
- **큰 값부터:** `cmp.Compare(b, a)`처럼 순서를 바꿔 넘깁니다. 정렬한 뒤 `slices.Reverse`로 뒤집어도 됩니다.
- **같은 값의 순서:** `Sort`와 `SortFunc`는 같은 값끼리의 원래 순서를 지켜 준다고 약속하지 않습니다. 지켜야 하면 `slices.SortStableFunc`를 씁니다.
- **옛 코드의 `sort`:** `sort.Ints`, `sort.Slice`는 `slices` 꾸러미가 생기기 전부터 쓰던 것입니다. 지금도 되지만 새 코드에서는 `slices`를 씁니다. `slices`는 Go 1.21부터 있습니다.

```go
import (
	"cmp"
	"slices"
)

func byLen(a, b string) int {
	return cmp.Compare(len(b), len(a))
}

func main() {
	names := []string{"Ni", "Coal", "Ore"}
	slices.SortFunc(names, byLen)
	fmt.Println(names)
}
```

```text
[Coal Ore Ni]
```

## Dart

```dart
void main() {
  final nums = [105, 98, 110];
  final up = [...nums]..sort();
  print(up[0]);
  print(nums[0]);
}
```

- 핵심: `final up = [...nums]..sort();`
- 가릴 곳: `..sort()`

### 자세히

- **읽는 법:** `[...nums]`는 `nums`의 값을 하나씩 펼쳐 새 목록을 만듭니다. 이어 붙인 `..sort()`가 그 새 목록을 작은 값부터 줄 세웁니다.
- **기준 넘기기:** `sort((a, b) => a.compareTo(b))`처럼 두 값을 견주는 함수를 넘깁니다. 음수면 `a`가 앞, 양수면 `b`가 앞입니다. 큰 값부터는 `b.compareTo(a)`로 뒤집습니다.
- **기준 없이 되는 것:** 숫자와 문자열처럼 스스로 견줄 줄 아는 값만 `sort()`로 됩니다. 내가 만든 클래스는 `Comparable`이라는 약속을 지키게 만들지 않았다면, 기준을 넘기지 않을 때 실행 중에 오류가 납니다.
- **같은 값의 순서:** `sort`는 같은 값끼리 원래 순서를 지킨다고 약속하지 않습니다. 순서가 중요하면 둘째 기준까지 견줍니다.

```dart
void main() {
  final items = [("니켈", 15), ("리튬", 9)];
  items.sort(
    (a, b) => a.$2.compareTo(b.$2),
  );
  print(items.first.$1);
  final nums = [98, 110, 105]
    ..sort((a, b) => b.compareTo(a));
  print(nums);
}
```

```text
리튬
[110, 105, 98]
```

## 눈여겨볼 차이

- **JavaScript의 함정:** 비교 방법을 넘기지 않으면 숫자도 글자처럼 견줘서 105, 110, 98 순서가 됩니다. 숫자는 `(a, b) => a - b`를 넘깁니다.
- **새 목록인지, 제자리인지:** Python의 `sorted`, JavaScript의 `toSorted`, Kotlin의 `sorted`는 새 목록을 만듭니다. Go와 Dart의 정렬은 그 목록 자체를 바꾸므로 먼저 복사합니다.
- **Dart의 점 두 개:** `..sort()`는 정렬한 뒤 그 목록을 그대로 돌려줍니다. `sort()`만 쓰면 돌려주는 값이 없습니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `(a, b) => b - a`
- 보기: `a - b`
- 보기: `a < b`

### 빈칸 Dart

- 보기: `.sort()`
- 보기: `.sorted()`
- 보기: `..sorted()`

### 출력 JavaScript

```javascript
console.log([10, 9, 1].sort().join(" "));
```

- 답: `1 10 9`
- 보기: `1 9 10`
- 보기: `10 9 1`
- 보기: `오류`
- 풀이: 비교 방법을 넘기지 않으면 숫자도 글자처럼 견줍니다.
