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
