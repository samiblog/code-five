# 모두 같은 방식으로 바꾸기

- 번호: 15
- 주제: 목록과 사전
- 하는 일: 목록의 값을 모두 두 배로 바꿉니다.

## 출력

```text
210
196
```

## Python

```python
nums = [105, 98]
out = [n * 2 for n in nums]
for n in out:
    print(n)
```

- 핵심: `out = [n * 2 for n in nums]`

### 자세히

- **읽는 법:** 대괄호는 목록을 만든다는 뜻입니다. `for n in nums`로 꺼낸 값마다 맨 앞의 `n * 2`를 계산해 담습니다. 이 문법을 컴프리헨션이라고 부릅니다.
- **괄호에 따라 달라집니다:** `{}`로 감싸면 집합, `{키: 값 for …}`이면 사전입니다. `()`로 감싸면 목록을 만들지 않고 하나씩 내놓는 제너레이터가 됩니다.
- **`n`은 안에서만:** 컴프리헨션 안의 이름은 밖에 남지 않습니다. 보통 `for`와 다른 점입니다.
- **언제 안 쓰나:** 출력이나 저장처럼 일을 시키는 반복은 보통 `for`로 씁니다. 두 줄을 넘게 되면 풀어 쓰는 편이 읽기 쉽습니다.
- **`map`도 있습니다:** `list(map(int, ["1", "2"]))`처럼 이미 있는 함수를 그대로 쓸 때 짧습니다.

```python
prices = {"니켈": 15, "리튬": 9}
up = {k: v * 2 for k, v in prices.items()}
print(up["니켈"])
print({len(name) for name in prices})
print(list(map(int, ["105", "98"])))
```

```text
30
{2}
[105, 98]
```

## JavaScript

```javascript
const nums = [105, 98];
const out = nums.map((n) => n * 2);
for (const n of out) {
  console.log(n);
}
```

- 핵심: `const out = nums.map((n) => n * 2);`
- 가릴 곳: `(n) => n * 2`

### 자세히

- **읽는 법:** `map`은 배열의 값을 하나씩 `(n) => n * 2`에 넣고, 돌려받은 값으로 같은 길이의 새 배열을 만듭니다. `nums`는 바뀌지 않습니다.
- **객체로 바꾸기:** 화살표 뒤에 객체를 바로 돌려줄 때는 `(n) => ({ price: n })`처럼 소괄호로 감쌉니다. 감싸지 않으면 중괄호를 함수 몸통으로 읽습니다.
- **번호도 옵니다:** 넘긴 함수는 값, 번호, 배열을 차례로 받습니다. 그래서 `["10", "10"].map(parseInt)`처럼 함수 이름만 넘기면 번호까지 들어가 엉뚱한 값이 나옵니다.
- **이어 쓰기:** `filter`와 `map`은 점으로 이어 부를 수 있습니다. 위에서 아래로 골라내고, 바꾸고, 모으는 순서로 읽힙니다.

```javascript
const text = ["105", "98", "110"];
const rows = text
  .map((s) => Number(s))
  .filter((n) => n > 100)
  .map((n) => ({ price: n }));
console.log(rows);
console.log(["10", "10"].map(parseInt));
```

```text
[ { price: 105 }, { price: 110 } ]
[ 10, NaN ]
```

## Kotlin

```kotlin
fun main() {
    val nums = listOf(105, 98)
    val out = nums.map { it * 2 }
    for (n in out) {
        println(n)
    }
}
```

- 핵심: `val out = nums.map { it * 2 }`
- 가릴 곳: `{ it * 2 }`

### 자세히

- **읽는 법:** `map`은 목록의 값을 하나씩 중괄호에 넘기고, 중괄호가 낸 값들로 새 목록을 만듭니다. `it * 2`가 새 값입니다. 중괄호의 마지막 식이 결과가 되며, `return`은 적지 않습니다.
- **타입이 바뀌어도 됩니다:** `nums.map { "${it}달러" }`는 정수 목록에서 문자열 목록을 만듭니다. 객체 목록에서 이름만 뽑는 `items.map { it.name }`도 자주 씁니다.
- **빼면서 바꾸기:** `mapNotNull`은 결과가 `null`인 것을 버립니다. 글을 숫자로 바꾸면서 못 바꾸는 것을 거를 때 알맞습니다.
- **이어 부르기:** `filter` 뒤에 바로 `map`을 붙일 수 있습니다. 화면에 찍기만 할 때는 `map`이 아니라 `forEach`나 `for`를 씁니다.

```kotlin
fun main() {
    val texts = listOf("105", "미정", "98")
    val nums = texts
        .mapNotNull { it.toIntOrNull() }
    println(nums)
    val out = nums
        .filter { it > 100 }
        .map { "${it}달러" }
    println(out)
}
```

```text
[105, 98]
[105달러]
```

## Go

```go
package main

import "fmt"

func main() {
	nums := []int{105, 98}
	out := []int{}
	for _, n := range nums {
		out = append(out, n*2)
	}
	for _, n := range out {
		fmt.Println(n)
	}
}
```

- 핵심: `out = append(out, n*2)`
- 가릴 곳: `append(out, n*2)`
- 없음: 목록을 한 번에 바꾸는 함수가 표준 라이브러리에 없습니다. 반복문으로 하나씩 더합니다.

### 자세히

- **읽는 법:** `out`은 결과를 모을 빈 목록입니다. 한 바퀴마다 `n*2`를 끝에 더합니다. 번호는 쓰지 않으니 `_`로 버립니다.
- **길이를 알면 미리 만들기:** 결과 개수가 원래와 같으니 `out := make([]int, len(nums))`로 자리를 만들고 `out[i] = n * 2`로 채워도 됩니다. 옮기는 일이 없어 더 빠릅니다.
- **두 방법을 섞지 않기:** `make([]int, 2)`로 만든 뒤 `append`하면 앞에 0이 둘 남습니다. `append`를 쓸 거면 `make([]int, 0, 2)`로 만듭니다.
- **타입이 바뀔 때:** 정수 목록을 문자열 목록으로 바꾸는 것도 같은 모양입니다. 결과 목록의 타입만 `[]string`으로 적습니다.
- **제자리에서 바꾸기:** 원래 값이 필요 없으면 새 목록 없이 `nums[i] *= 2`로 바꿉니다.

```go
func main() {
	nums := []int{105, 98}
	labels := make([]string, len(nums))
	for i, n := range nums {
		labels[i] = fmt.Sprintf("%d원", n)
	}
	fmt.Println(labels)

	bad := make([]int, 2)
	bad = append(bad, nums...)
	fmt.Println(bad)
}
```

```text
[105원 98원]
[0 0 105 98]
```

## Dart

```dart
void main() {
  final nums = [105, 98];
  final out = nums.map((n) => n * 2);
  for (final n in out) {
    print(n);
  }
}
```

- 핵심: `final out = nums.map((n) => n * 2);`
- 가릴 곳: `(n) => n * 2`

### 자세히

- **읽는 법:** `nums.map(...)`은 값마다 괄호 안의 함수를 부르고, 돌려받은 값을 차례로 내놓습니다. 여기서는 `n`이 `n * 2`로 바뀝니다.
- **목록이 필요하면 `.toList()`:** `map`의 결과는 목록이 아니라 `Iterable`입니다. `List<int>`를 받는 함수에 넘기려면 뒤에 `.toList()`를 붙입니다.
- **타입이 바뀌어도 됩니다:** 숫자를 받아 글을 돌려주면 글의 줄이 됩니다. `map((n) => "$n달러")`처럼 씁니다.
- **부르기만 해서는 안 돕니다:** `map`은 값을 꺼낼 때 계산합니다. 출력처럼 일을 시키려고 `map`만 부르면 아무 일도 일어나지 않습니다. 그럴 때는 `for`를 씁니다.

```dart
void main() {
  final nums = [105, 98];
  nums.map((n) => print("안 나옴 $n"));
  final labels =
      nums.map((n) => "$n달러").toList();
  print(labels);
  print(labels[1]);
}
```

```text
[105달러, 98달러]
98달러
```

## 눈여겨볼 차이

- **셋은 `map`:** JavaScript, Kotlin, Dart는 이름이 같습니다. JavaScript와 Dart는 `(n) => 식`, Kotlin은 `{ it … }` 모양으로 바꾸는 방법을 넘깁니다.
- **Python의 순서:** 바꾸는 식 `n * 2`가 앞에 오고 반복이 뒤에 옵니다.
- **Go의 `map`은 다른 뜻:** Go에서 `map`은 키로 값을 찾는 사전의 타입 이름입니다. 값을 바꾸는 일은 반복문으로 합니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `(n) => n * 2`
- 보기: `{ n * 2 }`
- 보기: `(it * 2)`

### 빈칸 JavaScript

- 보기: `{ it * 2 }`
- 보기: `n * 2`
- 보기: `(n) -> n * 2`

### 없는 언어

- 물음: 목록의 값을 모두 바꿀 때 반복문을 직접 써야 하는 언어는?

### 출력 JavaScript

```javascript
const nums = ["10", "10", "10"];
console.log(nums.map(parseInt).join(" "));
```

- 답: `10 NaN 2`
- 보기: `10 10 10`
- 보기: `10 0 0`
- 보기: `오류`
- 풀이: `map`은 값과 함께 번호도 넘깁니다. `parseInt`가 번호를 몇 진수인지로 받아 엉뚱한 값이 나옵니다.
