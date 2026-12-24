# 개수가 정해지지 않은 인자

- 번호: 26
- 주제: 함수와 흐름
- 하는 일: 값을 몇 개든 받아 더합니다. 목록에 든 값도 풀어서 넘깁니다.

## 출력

```text
203
6
```

## Python

```python
def total(*nums):
    return sum(nums)

print(total(105, 98))
more = [1, 2, 3]
print(total(*more))
```

- 핵심: `print(total(*more))`

## JavaScript

```javascript
function total(...nums) {
  return nums.reduce((a, b) => a + b, 0);
}

console.log(total(105, 98));
const more = [1, 2, 3];
console.log(total(...more));
```

- 핵심: `function total(...nums) {`
- 가릴 곳: `...nums`

## Kotlin

```kotlin
fun total(vararg nums: Int) = nums.sum()

fun main() {
    println(total(105, 98))
    val more = intArrayOf(1, 2, 3)
    println(total(*more))
}
```

- 핵심: `fun total(vararg nums: Int) = nums.sum()`
- 가릴 곳: `vararg nums: Int`

## Go

```go
package main

import "fmt"

func total(nums ...int) int {
	sum := 0
	for _, n := range nums {
		sum += n
	}
	return sum
}

func main() {
	fmt.Println(total(105, 98))
	more := []int{1, 2, 3}
	fmt.Println(total(more...))
}
```

- 핵심: `func total(nums ...int) int {`
- 가릴 곳: `nums ...int`

## Dart

```dart
int total(List<int> nums) =>
    nums.fold(0, (a, b) => a + b);

void main() {
  print(total([105, 98]));
  final more = [1, 2, 3];
  print(total(more));
}
```

- 핵심: `int total(List<int> nums) =>`
- 가릴 곳: `List<int> nums`
- 없음: 개수가 정해지지 않은 인자가 없습니다. 목록 하나로 묶어서 넘깁니다.

## 눈여겨볼 차이

- **점 세 개의 자리:** JavaScript는 이름 앞에 `...nums`, Go는 타입 앞에 `nums ...int`입니다. 풀어서 넘길 때도 JavaScript는 앞에, Go는 뒤에 붙입니다.
- **별표:** Python은 받을 때와 풀 때 모두 `*`를 씁니다. Kotlin은 받을 때 `vararg`, 풀 때 `*`입니다.

## 퀴즈

### 빈칸 Go

- 보기: `...int nums`
- 보기: `nums []int`
- 보기: `*nums int`

### 빈칸 Kotlin

- 보기: `nums: Int...`
- 보기: `*nums: Int`
- 보기: `nums: List<Int>`

### 없는 언어

- 물음: 개수가 정해지지 않은 인자를 받을 수 없어 목록으로 넘겨야 하는 언어는?

### 출력 Python

```python
def count(*items):
    return len(items)

print(count(*[1, 2, 3]))
```

- 답: `3`
- 보기: `1`
- 보기: `6`
- 보기: `오류`
- 풀이: `*`가 목록을 풀어서 인자 세 개로 넘깁니다.
