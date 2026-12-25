# 조건에 맞는 것 골라내기

- 번호: 14
- 주제: 목록과 사전
- 하는 일: 100보다 큰 값만 골라 출력합니다.

## 출력

```text
105
110
```

## Python

```python
nums = [105, 98, 110]
big = [n for n in nums if n > 100]
for n in big:
    print(n)
```

- 핵심: `big = [n for n in nums if n > 100]`

### 자세히

- **읽는 법:** 가운데부터 읽습니다. `for n in nums`로 하나씩 꺼내고, `if n > 100`인 것만 남겨, 맨 앞의 `n`을 새 목록에 넣습니다.
- **풀어 쓰면:** 빈 목록을 만들고 `for`와 `if`를 돌며 `append`하는 네 줄과 같습니다. 헷갈리면 먼저 풀어 쓰고 줄입니다.
- **바꾸기까지 한 번에:** 맨 앞에 식을 적으면 골라내며 바꿉니다. `[n * 2 for n in nums if n > 100]`처럼 씁니다.
- **뒤의 `if`에는 `else`가 없습니다:** 고르지 않고 값을 달리 넣고 싶으면 `[n if n > 100 else 0 for n in nums]`처럼 앞에 적습니다.
- **`filter`도 있습니다:** `list(filter(함수, nums))`로 같은 일을 하지만, 보통 이쪽을 더 많이 씁니다.

```python
nums = [105, 98, 110]
print([n - 100 for n in nums if n > 100])
print([n if n > 100 else 0 for n in nums])
```

```text
[5, 10]
[105, 0, 110]
```

## JavaScript

```javascript
const nums = [105, 98, 110];
const big = nums.filter((n) => n > 100);
for (const n of big) {
  console.log(n);
}
```

- 핵심: `const big = nums.filter((n) => n > 100);`
- 가릴 곳: `filter`

### 자세히

- **읽는 법:** `(n) => n > 100`은 값 하나를 받아 참이나 거짓을 돌려주는 짧은 함수입니다. `filter`는 값마다 이 함수를 불러 참이 나온 것만 새 배열에 담습니다.
- **원래 배열은 그대로:** 결과는 늘 새 배열입니다. 맞는 것이 없으면 빈 배열 `[]`이 나옵니다.
- **중괄호를 쓰면 `return`:** `(n) => { n > 100 }`처럼 적으면 돌려주는 값이 없어 모두 걸러집니다. 중괄호를 빼거나 `return`을 적습니다.
- **빈 값 거르기:** `filter((v) => v != null)`은 `null`과 `undefined`만 뺍니다. `filter(Boolean)`이라는 짧은 꼴도 흔하지만 `0`까지 빠지니 가격에는 쓰지 않습니다.

```javascript
const raw = [105, null, 0, 98];
console.log(raw.filter((v) => v != null));
console.log(raw.filter(Boolean));
const bad = raw.filter((v) => { v > 1 });
console.log(bad.length);
```

```text
[ 105, 0, 98 ]
[ 105, 98 ]
0
```

## Kotlin

```kotlin
fun main() {
    val nums = listOf(105, 98, 110)
    val big = nums.filter { it > 100 }
    for (n in big) {
        println(n)
    }
}
```

- 핵심: `val big = nums.filter { it > 100 }`
- 가릴 곳: `{ it > 100 }`

### 자세히

- **읽는 법:** `filter`는 목록의 값을 하나씩 중괄호에 넘깁니다. `it > 100`이 참인 값만 모아 새 목록을 돌려줍니다. 원래 `nums`는 그대로입니다.
- **이름을 붙이기:** `nums.filter { n -> n > 100 }`처럼 `->` 앞에 이름을 적어도 됩니다. 중괄호가 겹치거나 길어지면 `it`보다 이름이 읽기 쉽습니다.
- **비슷한 함수:** `filterNot`은 조건에 안 맞는 것을, `filterNotNull()`은 `null`이 아닌 것을 고릅니다. `partition`은 맞는 것과 안 맞는 것을 한 번에 두 목록으로 나눕니다.
- **개수만 필요하면:** `nums.filter { … }.size`보다 `nums.count { … }`가 짧고, 새 목록도 만들지 않습니다.

```kotlin
fun main() {
    val nums = listOf(105, 98, 110)
    val (high, low) =
        nums.partition { it > 100 }
    println("$high $low")
    println(nums.count { it > 100 })
    println(listOf(1, null).filterNotNull())
}
```

```text
[105, 110] [98]
2
[1]
```

## Go

```go
package main

import "fmt"

func main() {
	nums := []int{105, 98, 110}
	big := []int{}
	for _, n := range nums {
		if n > 100 {
			big = append(big, n)
		}
	}
	for _, n := range big {
		fmt.Println(n)
	}
}
```

- 핵심: `if n > 100 {`
- 가릴 곳: `n > 100`
- 없음: 목록에서 바로 골라내는 함수가 표준 라이브러리에 없습니다. 반복문과 `append`로 새 목록을 만듭니다.

### 자세히

- **읽는 법:** `[]int{}`는 빈 정수 목록입니다. 목록을 돌며 조건이 맞는 `n`만 `big`에 더합니다. 원래 `nums`는 바뀌지 않습니다.
- **빈 목록 만들기:** `var big []int`로 시작해도 똑같이 됩니다. 이쪽을 더 많이 씁니다. 다만 `encoding/json`으로 내보내면 `nil` 목록은 `null`, `[]int{}`는 `[]`가 됩니다.
- **왜 직접 돌까:** 반복문이면 조건이 둘로 늘거나, 중간에 멈추거나, 오류를 다뤄야 할 때도 모양이 그대로입니다. Go에서는 이 세 줄이 정해진 표현입니다.
- **직접 만들기:** 자주 쓰면 목록과 조건 함수를 받는 제네릭 함수 `filter`를 하나 만들어 둡니다. 어떤 타입의 목록이든 받게 할 수 있습니다.
- **그 자리에서 지우기:** 원래 목록에서 바로 빼도 되면 `slices.DeleteFunc`를 씁니다. 남길 조건이 아니라 지울 조건을 넘기고, 결과를 다시 담습니다.

```go
import "slices"

func low(n int) bool { return n <= 100 }

func main() {
	nums := []int{105, 98, 110}
	nums = slices.DeleteFunc(nums, low)
	fmt.Println(nums, len(nums))
}
```

```text
[105 110] 2
```

## Dart

```dart
void main() {
  final nums = [105, 98, 110];
  final big = nums.where((n) => n > 100);
  for (final n in big) {
    print(n);
  }
}
```

- 핵심: `final big = nums.where((n) => n > 100);`
- 가릴 곳: `where`

### 자세히

- **읽는 법:** `where`는 값마다 괄호 안의 함수를 부릅니다. `(n) => n > 100`이 참을 준 값만 남습니다. `n`은 마음대로 지은 이름입니다.
- **결과는 `Iterable`:** 하나씩 꺼낼 수 있는 줄이라는 타입입니다. `for`로 돌거나 `length`를 물을 수 있지만, `big[0]`처럼 번호로 읽을 수는 없습니다.
- **두 번 돌면 두 번 계산합니다:** 결과를 여러 번 쓰면 조건도 그만큼 다시 확인합니다. 한 번 만들어 두고 쓰려면 `.toList()`로 굳힙니다.
- **목록 안의 `if`:** 바로 목록을 만들 때는 `[for (final n in nums) if (n > 100) n]`도 많이 씁니다.
- **타입으로 고르기:** 섞인 목록에서 숫자만 남기려면 `whereType<int>()`가 짧고, 결과의 타입도 정확해집니다.

```dart
void main() {
  final nums = [105, 98, 110];
  final big = [
    for (final n in nums)
      if (n > 100) n,
  ];
  print(big);
  final mixed = [105, "미정", 98];
  print(mixed.whereType<int>().toList());
}
```

```text
[105, 110]
[105, 98]
```

## 눈여겨볼 차이

- **이름이 다른 Dart:** JavaScript와 Kotlin은 `filter`, Dart는 `where`입니다.
- **Kotlin의 `it`:** 받는 값이 하나면 이름을 짓지 않고 `it`으로 씁니다. 함수 하나만 넘길 때는 소괄호 없이 `{ }`만 적습니다.
- **Go는 직접 돕니다:** 목록에 바로 쓰는 `filter`가 표준 라이브러리에 없어서, 반복문과 `append`로 새 목록을 만듭니다.
- **Dart는 나중에 계산:** `where`의 결과는 목록이 아니고, 꺼낼 때마다 조건을 확인합니다. 목록이 필요하면 뒤에 `.toList()`를 붙입니다.

## 퀴즈

### 빈칸 Dart

- 보기: `filter`
- 보기: `select`
- 보기: `find`

### 빈칸 JavaScript

- 보기: `where`
- 보기: `find`
- 보기: `select`

### 없는 언어

- 물음: 목록에서 조건에 맞는 것을 반복문으로 직접 골라야 하는 언어는?

### 출력 Dart

```dart
void main() {
  var n = 0;
  final out = [1, 2].where((x) {
    n++;
    return true;
  });
  print(n);
}
```

- 답: `0`
- 보기: `2`
- 보기: `1`
- 보기: `오류`
- 풀이: `where`는 결과를 꺼낼 때 비로소 계산합니다. 아직 꺼내지 않아 한 번도 돌지 않았습니다.
