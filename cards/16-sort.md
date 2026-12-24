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
