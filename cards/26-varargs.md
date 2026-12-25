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

### 자세히

- **읽는 법:** `*nums`는 넘어온 값을 모두 모아 튜플 `nums`에 담습니다. 부르는 쪽의 `*more`는 반대로 목록을 풀어 하나씩 넘깁니다.
- **안 넘겨도 됩니다:** 아무것도 넘기지 않으면 빈 튜플이 됩니다. 하나는 꼭 받아야 하면 `def total(first, *rest)`로 적습니다.
- **이름 붙은 인자 모으기:** 별표 두 개를 붙인 `kwargs`는 `price=15` 같은 인자를 사전으로 모읍니다. 사전을 풀어서 넘길 때도 별표 두 개를 씁니다.
- **뒤에 오는 인자:** `*nums` 뒤에 적은 인자는 이름을 붙여야만 넘길 수 있습니다.
- **언제 안 쓰나:** 이미 목록이 있다면 목록을 그대로 받는 함수가 더 알기 쉽습니다. `sum`도 목록 하나를 받습니다.

```python
def show(name, *prices, **extra):
    print(name, prices, extra)

show("니켈", 15, 16, unit="달러")
opts = {"unit": "원", "month": 12}
show("리튬", **opts)
```

```text
니켈 (15, 16) {'unit': '달러'}
리튬 () {'unit': '원', 'month': 12}
```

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

### 자세히

- **읽는 법:** 받는 자리의 `...nums`는 넘어온 값을 모두 모아 배열 하나로 만듭니다. 부르는 자리의 `...more`는 반대로 배열을 풀어 값 하나하나로 넘깁니다.
- **진짜 배열:** `nums`에는 `map`, `filter`, `length`를 그대로 씁니다. 아무것도 넘기지 않으면 빈 배열입니다.
- **맨 뒤에 하나만:** `function log(title, ...rest)`처럼 앞의 것을 따로 받고 나머지를 모을 수 있습니다. `...rest` 뒤에는 다른 인자를 둘 수 없습니다.
- **배열을 그냥 넘기면:** `total(more)`라고 적으면 배열 하나가 첫 값으로 들어갑니다. 합이 아니라 글자를 이어 붙인 이상한 값이 나옵니다.

```javascript
function log(title, ...rest) {
  console.log(title, rest.length, rest);
}

log("가격", 105, 98);
log("없음");
const both = [...[1, 2], ...[3]];
console.log(both);
```

```text
가격 2 [ 105, 98 ]
없음 0 []
[ 1, 2, 3 ]
```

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

### 자세히

- **읽는 법:** `vararg nums: Int`는 정수를 몇 개든 받겠다는 뜻입니다. 함수 안에서 `nums`는 정수 배열이라 `sum()`, `size`, `for`를 쓸 수 있습니다. `*more`는 배열을 풀어 하나씩 넘깁니다.
- **목록을 풀 때:** `*`는 배열에 붙입니다. `List<Int>`는 `*list.toIntArray()`, `List<String>`은 `*list.toTypedArray()`로 바꿔서 넘깁니다.
- **섞어 넘기기:** `total(5, *more, 9)`처럼 풀어 넣은 앞뒤에 값을 더 적을 수 있습니다. 하나도 넘기지 않아도 됩니다.
- **함수마다 하나만:** `vararg`는 하나만 둘 수 있습니다. 그 뒤에 다른 인자가 있으면 부를 때 이름을 붙입니다.
- **늘 쓰던 것입니다:** `listOf(105, 98)`이 `vararg`로 만든 함수입니다. 이미 목록으로 가진 값을 받을 때는 `List`를 받는 함수가 더 자연스럽습니다.

```kotlin
fun row(vararg names: String, end: String) =
    names.joinToString(" ") + end

fun main() {
    println(row("니켈", "리튬", end = "."))
    val list = listOf("구리", "주석")
    val all = list.toTypedArray()
    println(row("석탄", *all, end = "!"))
}
```

```text
니켈 리튬.
석탄 구리 주석!
```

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

### 자세히

- **읽는 법:** `nums ...int`는 정수를 몇 개든 받아 `nums`라는 `[]int`로 묶습니다. 그래서 함수 안에서는 보통 목록처럼 돕니다. `more...`는 이미 있는 목록을 그대로 넘기는 표시입니다.
- **마지막에만 둡니다:** 앞에 보통 인자를 둘 수 있습니다. `func log(tag string, nums ...int)`처럼 개수가 정해지지 않은 것은 맨 뒤 하나뿐입니다.
- **하나도 안 넘겨도 됩니다:** `total()`이라고 부르면 `nums`는 길이가 0입니다. 적어도 하나는 필요하면 `func top(first int, rest ...int)`로 만듭니다.
- **섞어 넘기지 못합니다:** `total(1, more...)`는 오류입니다. 먼저 `append`로 한 목록을 만든 뒤 넘깁니다.
- **같은 배열을 봅니다:** `more...`로 넘기면 복사하지 않습니다. 함수 안에서 `nums[0] = 0`이라고 하면 `more`도 바뀝니다. 바꿀 일이 있으면 먼저 `slices.Clone`으로 복사합니다.

```go
func top(first int, rest ...int) int {
	best := first
	for _, n := range rest {
		best = max(best, n)
	}
	return best
}

func main() {
	fmt.Println(top(98))
	more := []int{105, 110}
	fmt.Println(top(98, more...))
}
```

```text
98
110
```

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

### 자세히

- **읽는 법:** `List<int> nums`는 정수 목록 하나를 받습니다. 부를 때 대괄호로 묶어 `total([105, 98])`처럼 넘깁니다. 괄호 안에 대괄호가 한 겹 더 있는 셈입니다.
- **더 넓게 받기:** `Iterable<int>`로 받으면 목록뿐 아니라 집합이나 `where`의 결과도 그대로 넘길 수 있습니다. 돌기만 할 함수라면 이쪽이 편합니다.
- **이어서 넘기기:** 목록에 값을 덧붙여 넘길 때는 `total([...more, 4])`처럼 부르는 자리에서 펼칩니다.
- **개수가 적고 정해졌다면:** 둘이나 셋까지만 받을 때는 `int add(int a, [int b = 0, int c = 0])`처럼 빼도 되는 인자로도 됩니다.

```dart
int total(Iterable<int> nums) {
  var sum = 0;
  for (final n in nums) {
    sum += n;
  }
  return sum;
}

void main() {
  final more = [1, 2, 3];
  print(total([...more, 4]));
  print(total(more.where((n) => n > 1)));
}
```

```text
10
5
```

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
