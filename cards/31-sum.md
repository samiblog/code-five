# 모두 더하기

- 번호: 31
- 주제: 목록과 사전
- 하는 일: 목록에 든 값을 모두 더합니다.

## 출력

```text
313
```

## Python

```python
nums = [105, 98, 110]
print(sum(nums))
```

- 핵심: `print(sum(nums))`

### 자세히

- **읽는 법:** `sum`은 목록을 하나 받아 처음부터 끝까지 더한 값을 돌려줍니다. 튜플, 집합, `range`도 됩니다. 빈 목록이면 `0`입니다.
- **계산하며 더하기:** `sum(p * n for p, n in rows)`처럼 괄호 안에 바로 컴프리헨션을 적습니다. 목록을 따로 만들지 않습니다.
- **개수 세기:** 참은 1, 거짓은 0으로 셈합니다. `sum(n > 100 for n in nums)`는 100보다 큰 값의 개수입니다.
- **평균:** 내장 함수가 없어서 `sum(nums) / len(nums)`로 구합니다. `statistics` 모듈의 `mean`도 있습니다. 빈 목록이면 둘 다 오류가 납니다.
- **글은 더하지 못합니다:** 문자열 목록에 쓰면 `TypeError`가 납니다. 글은 `"".join(목록)`으로 잇습니다.

```python
rows = [(105, 2), (15, 4)]
print(sum(p * n for p, n in rows))
nums = [105, 98, 110]
print(sum(n > 100 for n in nums))
print(round(sum(nums) / len(nums), 1))
```

```text
270
2
104.3
```

## JavaScript

```javascript
const nums = [105, 98, 110];
const sum = nums.reduce((a, b) => a + b, 0);
console.log(sum);
```

- 핵심: `const sum = nums.reduce((a, b) => a + b, 0);`
- 가릴 곳: `reduce`
- 없음: 배열에 `sum`이 없습니다. `reduce`로 앞에서부터 더해 갑니다.

### 자세히

- **읽는 법:** `reduce`는 배열을 앞에서부터 훑으며 값을 하나로 줄입니다. `a`는 지금까지 모은 값, `b`는 이번 값, 맨 뒤의 `0`은 `a`의 시작값입니다. 돌려준 `a + b`가 다음 차례의 `a`가 됩니다.
- **시작값은 꼭 적기:** 빼면 첫 값이 시작값이 됩니다. 빈 배열에서는 `TypeError`가 나므로 합계에는 `0`을 적어 둡니다.
- **객체 배열일 때:** `(a, item) => a + item.price`처럼 이번 값에서 필요한 필드만 꺼내 더합니다. 이때 시작값이 없으면 첫 `a`가 객체라서 결과가 이상한 글이 됩니다.
- **`for`도 좋습니다:** `let sum = 0; for (const n of nums) sum += n;`이 더 쉽게 읽히면 그렇게 씁니다. 결과는 같습니다.

```javascript
const items = [
  { name: "니켈", price: 15, ton: 2 },
  { name: "구리", price: 9, ton: 10 },
];
const total = items.reduce(
  (a, x) => a + x.price * x.ton,
  0,
);
console.log(total);
console.log([].reduce((a, b) => a + b, 0));
```

```text
120
0
```

## Kotlin

```kotlin
fun main() {
    val nums = listOf(105, 98, 110)
    println(nums.sum())
}
```

- 핵심: `println(nums.sum())`
- 가릴 곳: `sum()`

### 자세히

- **읽는 법:** `nums.sum()`은 숫자 목록에 딸린 함수로, 값을 모두 더해 돌려줍니다. 빈 목록이면 `0`입니다.
- **객체의 한 값만 더하기:** `items.sumOf { it.price * it.count }`는 중괄호의 값을 더합니다. `map`으로 바꾼 뒤 `sum()`을 부르는 것과 같고 더 짧습니다.
- **함께 쓰는 것:** `average()`는 평균을 소수로, `min()`과 `max()`는 가장 작은 값과 큰 값을 줍니다. 빈 목록에서 `average()`는 `NaN`이고, `min()`은 예외가 납니다.
- **넘침을 조심합니다:** `Int`의 합은 `Int`입니다. 약 21억을 넘으면 오류 없이 엉뚱한 수가 됩니다. 큰 수를 더할 때는 `sumOf { it.toLong() }`을 씁니다.
- **다른 식으로 모으기:** `fold(처음 값) { 모은 값, n -> … }`로 곱하기처럼 더하기가 아닌 일도 합니다.

```kotlin
fun main() {
    val big = listOf(
        2_000_000_000, 2_000_000_000,
    )
    println(big.sum())
    println(big.sumOf { it.toLong() })
    val n = listOf(2, 3, 4)
    println(n.fold(1) { a, b -> a * b })
}
```

```text
-294967296
4000000000
24
```

## Go

```go
package main

import "fmt"

func main() {
	nums := []int{105, 98, 110}
	total := 0
	for _, n := range nums {
		total += n
	}
	fmt.Println(total)
}
```

- 핵심: `total += n`
- 가릴 곳: `+= n`
- 없음: `sum`도 `reduce`도 표준 라이브러리에 없습니다. 반복문으로 더합니다.

### 자세히

- **읽는 법:** `total := 0`은 합을 모을 변수입니다. 반드시 반복문 밖에 둡니다. `total += n`은 `total = total + n`을 줄인 말입니다.
- **타입 맞추기:** 소수 목록이면 `total := 0.0`이나 `var total float64`로 시작합니다. `total := 0`은 정수라서 소수를 더하면 오류가 납니다.
- **평균:** `float64(total) / float64(len(nums))`입니다. 빈 목록이면 0으로 나누게 되어 `NaN`이 나오니 먼저 길이를 봅니다.
- **제네릭으로 만들어 두기:** 숫자 타입마다 따로 쓰기 싫으면 `[T int | float64]`를 붙인 함수를 하나 만듭니다. 두 타입 가운데 하나를 받는다는 조건입니다.
- **소수 합의 오차:** 0.1을 열 번 더해도 정확히 1이 되지 않습니다. 돈은 정수 단위(원, 센트)로 바꿔 더하면 어긋나지 않습니다.

```go
func sum[T int | float64](nums []T) T {
	var total T
	for _, n := range nums {
		total += n
	}
	return total
}

func main() {
	fmt.Println(sum([]int{105, 98}))
	fmt.Println(sum([]float64{1.5, 2.25}))
}
```

```text
203
3.75
```

## Dart

```dart
void main() {
  final nums = [105, 98, 110];
  final sum = nums.fold(0, (a, b) => a + b);
  print(sum);
}
```

- 핵심: `final sum = nums.fold(0, (a, b) => a + b);`
- 가릴 곳: `fold`
- 없음: 기본 목록에는 `sum`이 없습니다. `fold`로 0부터 더해 갑니다.

### 자세히

- **읽는 법:** `fold(0, ...)`의 `0`은 시작값입니다. 함수의 `a`는 지금까지 모은 값, `b`는 이번 값입니다. 돌려준 `a + b`가 다음 차례의 `a`가 됩니다.
- **시작값이 타입을 정합니다:** 소수 목록이면 `0`이 아니라 `0.0`으로 시작합니다. `print(...)` 안에 바로 적으면 타입을 짐작하지 못해 막히는데, 그때는 `fold<int>(0, ...)`처럼 타입을 적습니다.
- **다른 타입으로 모으기:** 시작값의 타입은 목록과 달라도 됩니다. 묶음 목록에서 가격만 더할 때 쓰입니다.
- **반복문도 좋습니다:** `var sum = 0;`을 두고 `for`로 더하는 쪽이 읽기 쉬울 때가 많습니다. 짧은 합계가 아니면 억지로 `fold`를 쓰지 않습니다.
- **꾸러미:** `collection` 꾸러미를 더하면 숫자 목록에 `sum`과 `average`가 생깁니다.

```dart
void main() {
  final rates = [1.5, 2.0, 3.5];
  final sum = rates.fold(
    0.0,
    (a, b) => a + b,
  );
  print(sum / rates.length);
  final names = ["니켈", "철광석"];
  print(names.fold<int>(
    0,
    (a, s) => a + s.length,
  ));
}
```

```text
2.3333333333333335
5
```

## 눈여겨볼 차이

- **시작값의 자리:** JavaScript의 `reduce`는 시작값 `0`을 뒤에, Dart의 `fold`는 앞에 적습니다.
- **Dart의 `reduce`:** 시작값이 없는 짝입니다. 빈 목록에 쓰면 오류가 납니다. `fold`는 시작값을 돌려줍니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `sum`
- 보기: `total()`
- 보기: `reduce()`

### 빈칸 Dart

- 보기: `reduce`
- 보기: `sum`
- 보기: `total`

### 출력 JavaScript

```javascript
console.log([].reduce((a, b) => a + b));
```

- 답: `오류`
- 보기: `0`
- 보기: `undefined`
- 보기: `NaN`
- 풀이: 시작값 없이 빈 배열에 `reduce`를 쓰면 `TypeError`가 납니다.
