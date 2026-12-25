# 값 두 개 돌려주기

- 번호: 9
- 주제: 함수와 흐름
- 하는 일: 가격 목록에서 가장 낮은 값과 높은 값을 함께 돌려줍니다.

## 출력

```text
98 110
```

## Python

```python
def low_high(p):
    return min(p), max(p)

prices = [105, 98, 110]
low, high = low_high(prices)
print(low, high)
```

- 핵심: `low, high = low_high(prices)`

### 자세히

- **읽는 법:** `return min(p), max(p)`는 쉼표로 이은 두 값을 튜플 하나로 묶어 돌려줍니다. 받는 쪽의 `low, high`가 이를 하나씩 풀어 담습니다.
- **개수가 맞아야 합니다:** 값이 둘인데 이름을 셋 적으면 `ValueError`가 납니다. `first, *rest = 값`처럼 별표를 붙이면 나머지를 목록으로 받습니다.
- **풀지 않고 받기:** 이름 하나로 받으면 튜플 그대로 담깁니다. `result[0]`처럼 번호로 꺼냅니다.
- **셋을 넘으면:** 순서를 외우기 어려워집니다. `NamedTuple`이나 `@dataclass`로 이름을 붙여 돌려주는 편이 낫습니다.

```python
from typing import NamedTuple

class Range(NamedTuple):
    low: int
    high: int

def find(p):
    return Range(min(p), max(p))

r = find([105, 98, 110])
print(r.low, r.high)
low, high = r
print(high - low)
```

```text
98 110
12
```

## JavaScript

```javascript
function lowHigh(p) {
  return [Math.min(...p), Math.max(...p)];
}

const prices = [105, 98, 110];
const [low, high] = lowHigh(prices);
console.log(low, high);
```

- 핵심: `const [low, high] = lowHigh(prices);`
- 가릴 곳: `[low, high]`
- 없음: 돌려주는 값은 하나뿐입니다. 배열 하나로 묶어 돌려주고, 받을 때 풉니다.

### 자세히

- **읽는 법:** `Math.min(...p)`의 점 세 개는 배열을 풀어 값 하나하나로 넘깁니다. `const [low, high] =`는 돌려받은 배열의 첫째를 `low`, 둘째를 `high`에 담습니다. 이렇게 풀어 받는 것을 구조 분해라고 합니다.
- **객체로 묶기:** 셋 이상이거나 헷갈리기 쉬우면 `return { low, high };`로 돌려주고 `const { low, high } =`로 받습니다. 순서를 외우지 않아도 됩니다.
- **필요한 것만:** 앞의 값을 건너뛰려면 `const [, high] =`처럼 자리를 비웁니다. 객체는 쓸 이름만 적습니다.
- **`return`의 괄호:** `return low, high;`라고 적으면 쉼표가 앞의 값을 버리고 뒤의 값만 돌려줍니다. 대괄호를 빼먹지 않습니다.

```javascript
function lowHigh(p) {
  const low = Math.min(...p);
  const high = Math.max(...p);
  return { low, high };
}

const { high } = lowHigh([105, 98, 110]);
console.log(high);
```

```text
110
```

## Kotlin

```kotlin
fun lowHigh(p: List<Int>): Pair<Int, Int> {
    return Pair(p.min(), p.max())
}

fun main() {
    val prices = listOf(105, 98, 110)
    val (low, high) = lowHigh(prices)
    println("$low $high")
}
```

- 핵심: `val (low, high) = lowHigh(prices)`
- 가릴 곳: `(low, high)`
- 없음: 돌려주는 값은 하나뿐입니다. `Pair`로 묶어 돌려주고, 받을 때 풉니다.

### 자세히

- **읽는 법:** `Pair<Int, Int>`는 정수 두 개를 담는 묶음 타입입니다. `val (low, high) = …`는 묶음을 풀어 첫째는 `low`, 둘째는 `high`에 넣습니다. 이렇게 푸는 것을 구조 분해라고 합니다.
- **풀지 않고 쓰기:** `Pair`의 값은 `first`와 `second`로 꺼냅니다. 셋을 묶는 `Triple`에는 `third`가 더 있습니다. `p.min() to p.max()`처럼 `to`로도 `Pair`를 만듭니다.
- **하나만 필요할 때:** `val (_, high) = lowHigh(prices)`처럼 `_`로 건너뜁니다.
- **이름이 필요하면 `data class`:** `first`, `second`만 보고는 무엇인지 알기 어렵습니다. 여러 곳에서 쓰거나 값이 셋을 넘으면 이름 붙은 묶음을 만드는 편이 낫습니다. `data class`도 똑같이 풀 수 있습니다.

```kotlin
data class Range(
    val low: Int,
    val high: Int,
)

fun lowHigh(p: List<Int>) =
    Range(p.min(), p.max())

fun main() {
    val r = lowHigh(listOf(105, 98, 110))
    println(r.high - r.low)
    val (_, high) = "리튬" to 9
    println(high)
}
```

```text
12
9
```

## Go

```go
package main

import (
	"fmt"
	"slices"
)

func lowHigh(p []int) (int, int) {
	return slices.Min(p), slices.Max(p)
}

func main() {
	prices := []int{105, 98, 110}
	low, high := lowHigh(prices)
	fmt.Println(low, high)
}
```

- 핵심: `low, high := lowHigh(prices)`
- 가릴 곳: `low, high :=`

### 자세히

- **읽는 법:** `(int, int)`는 정수 둘을 돌려준다는 뜻입니다. `return` 뒤에 쉼표로 둘을 적고, 부르는 쪽은 `low, high :=`로 차례대로 받습니다.
- **가장 흔한 쓰임은 오류:** 결과와 오류를 함께 돌려주는 함수가 아주 많습니다. 오류는 늘 마지막 자리에 둡니다. 있는지를 알리는 `ok`도 마지막입니다.
- **결과에 이름 붙이기:** `func lowHigh(p []int) (low, high int)`처럼 적으면 무엇이 무엇인지 드러납니다. 이름은 설명으로 쓰고, `return low, high`는 그대로 적는 편이 읽기 쉽습니다.
- **묶음은 아닙니다:** `x := lowHigh(prices)`처럼 한 이름으로 받을 수 없습니다. 목록에 담거나 돌려 쓸 일이 있으면 구조체로 만듭니다. 셋이 넘어도 구조체가 낫습니다.
- **빈 목록:** `slices.Min`은 빈 목록을 받으면 실행 중에 멈춥니다. 먼저 `len(p) == 0`을 확인합니다.

```go
func average(p []int) (avg int, ok bool) {
	if len(p) == 0 {
		return 0, false
	}
	sum := 0
	for _, n := range p {
		sum += n
	}
	return sum / len(p), true
}

func main() {
	avg, ok := average([]int{100, 110})
	fmt.Println(avg, ok)
	_, ok = average(nil)
	fmt.Println(ok)
}
```

```text
105 true
false
```

## Dart

```dart
(int, int) lowHigh(List<int> p) {
  final sorted = [...p]..sort();
  return (sorted.first, sorted.last);
}

void main() {
  final prices = [105, 98, 110];
  final (low, high) = lowHigh(prices);
  print("$low $high");
}
```

- 핵심: `final (low, high) = lowHigh(prices);`
- 가릴 곳: `(low, high)`

### 자세히

- **읽는 법:** `(int, int)`는 정수 두 개를 묶은 타입입니다. 이렇게 이름 없이 값을 묶은 것을 레코드라고 합니다. `return (a, b)`로 묶어 주고, `final (low, high) = ...`로 풀어 받습니다.
- **풀지 않고 쓰기:** 통째로 담아 두었다면 `r.$1`, `r.$2`로 꺼냅니다. 번호는 1부터입니다.
- **칸에 이름 붙이기:** `({int low, int high})`로 적으면 `r.low`처럼 이름으로 꺼냅니다. 풀어 받을 때는 `final (:low, :high) = r;`처럼 이름 앞에 콜론을 붙입니다. 칸이 많거나 타입이 같아 헷갈릴 때 좋습니다.
- **필요한 것만:** 쓰지 않을 칸은 `final (low, _) = ...`처럼 `_`로 비워 둡니다.
- **내용은 못 바꿉니다:** 레코드는 만든 뒤에 칸을 고칠 수 없습니다. 메서드가 필요하거나 여러 곳에서 쓰는 묶음이면 클래스로 만듭니다.

```dart
({int low, int high}) range(List<int> p) {
  final s = [...p]..sort();
  return (low: s.first, high: s.last);
}

void main() {
  final r = range([105, 98, 110]);
  print(r.low);
  final (:low, :high) = r;
  print(high - low);
}
```

```text
98
12
```

## 눈여겨볼 차이

- **묶는 방법:** Python은 튜플, JavaScript는 배열, Kotlin은 `Pair`, Dart는 레코드 하나로 묶어 돌려줍니다. Go는 묶지 않고 값 두 개를 그대로 돌려줍니다.
- **나눠 받는 괄호:** Python과 Go는 괄호 없이, JavaScript는 `[ ]`, Kotlin과 Dart는 `( )`로 받습니다.
- **Go에서 하나만 필요할 때:** 쓰지 않는 변수가 있으면 실행 전에 오류가 나므로 `low, _ := lowHigh(prices)`처럼 `_`로 버립니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `{low, high}`
- 보기: `low, high`
- 보기: `<low, high>`

### 빈칸 Dart

- 보기: `[low, high]`
- 보기: `low, high`
- 보기: `{low, high}`

### 출력 JavaScript

```javascript
const [a, , b] = [1, 2, 3];
console.log(a, b);
```

- 답: `1 3`
- 보기: `1 2`
- 보기: `1 undefined`
- 보기: `오류`
- 풀이: 쉼표 사이를 비우면 그 자리의 값을 건너뜁니다.
