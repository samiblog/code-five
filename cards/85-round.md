# 반올림과 내림

- 번호: 85
- 주제: 핵심 라이브러리
- 하는 일: 가격 15.7을 반올림하고, 소수점 아래를 버립니다.

## 출력

```text
16 15
```

## Python

```python
import math

price = 15.7
print(round(price), math.floor(price))
```

- 핵심: `print(round(price), math.floor(price))`

### 자세히

- **읽는 법:** `round`는 바로 쓰는 내장 함수이고, `floor`는 `math`를 불러와 씁니다. 둘 다 여기서는 정수를 돌려줍니다.
- **자리 정하기:** `round(15.678, 1)`은 `15.7`입니다. 소수에 자리를 적으면 소수로 돌려줍니다. 정수에 쓴 `round(1234, -2)`는 백의 자리에 맞춘 정수 `1200`입니다.
- **올림과 버림:** `math.ceil`은 올리고, `math.floor`는 내리고, `math.trunc`와 `int`는 소수점 아래를 버립니다. 음수에서 내림과 버림이 갈립니다.
- **보이는 것과 다른 값:** `round(2.675, 2)`는 `2.67`입니다. 2.675가 실제로는 조금 작은 수로 담겨 있기 때문입니다.
- **돈 계산:** 정해진 규칙대로 올려야 하면 `decimal`의 `Decimal`에 글로 값을 넣고 `ROUND_HALF_UP`을 씁니다. 보여 주기만 할 때는 `f"{p:.1f}"`면 됩니다.

```python
import math
from decimal import Decimal, ROUND_HALF_UP

print(math.floor(-2.3), math.trunc(-2.3))
print(math.ceil(2.1), round(1234, -2))
print(round(2.675, 2))
d = Decimal("2.675")
print(d.quantize(Decimal("0.01"),
                 ROUND_HALF_UP))
```

```text
-3 -2
3 1200
2.67
2.68
```

## JavaScript

```javascript
const price = 15.7;
const high = Math.round(price);
console.log(high, Math.floor(price));
```

- 핵심: `const high = Math.round(price);`
- 가릴 곳: `Math.round`

### 자세히

- **읽는 법:** `Math.round`는 가까운 정수로, `Math.floor`는 더 작은 정수로 내립니다. 결과도 `number`입니다. 변환 없이 바로 계산에 씁니다.
- **네 가지:** 올림은 `Math.ceil`, 소수점 아래 버림은 `Math.trunc`입니다. 음수에서 `floor`와 `trunc`가 갈립니다. `-15.7`은 `-16`과 `-15`입니다.
- **소수 자리에서 반올림:** 둘째 자리까지면 `Math.round(x * 100) / 100`으로 숫자를 얻습니다. 보여 주기만 하면 `x.toFixed(2)`로 글을 만듭니다.
- **딱 떨어지지 않는 수:** `(1.005).toFixed(2)`는 `1.01`이 아니라 `1.00`입니다. 컴퓨터에 담긴 값이 `1.005`보다 조금 작기 때문입니다. 돈은 전이나 원처럼 가장 작은 단위의 정수로 계산하면 안전합니다.

```javascript
const p = -15.7;
console.log(Math.floor(p), Math.trunc(p));
const x = 15.678;
console.log(Math.round(x * 100) / 100);
console.log(typeof x.toFixed(2));
console.log((1.005).toFixed(2));
```

```text
-16 -15
15.68
string
1.00
```

## Kotlin

```kotlin
import kotlin.math.*

fun main() {
    val price = 15.7
    val low = floor(price).toInt()
    println("${price.roundToInt()} $low")
}
```

- 핵심: `println("${price.roundToInt()} $low")`
- 가릴 곳: `roundToInt()`

### 자세히

- **읽는 법:** `roundToInt()`는 가까운 정수로 반올림해 `Int`를 줍니다. `floor(price)`는 내린 값이지만 타입은 `Double`이라 `toInt()`를 붙였습니다. `import kotlin.math.*`는 이 함수들을 불러오는 줄입니다.
- **올림과 버림:** `ceil`은 올립니다. `15.7.toInt()`는 소수점 아래를 떼기만 합니다. 양수에서는 `floor`와 같고, 음수에서는 다릅니다. `floor(-1.5)`는 `-2.0`, `(-1.5).toInt()`는 `-1`입니다.
- **`round`는 다릅니다:** `kotlin.math.round(2.5)`는 `2.0`입니다. 딱 절반이면 짝수로 갑니다. `roundToInt()`는 `3`입니다. 이름이 비슷하니 확인하고 씁니다.
- **소수 둘째 자리까지:** 계산에 쓸 값은 `(x * 100).roundToInt() / 100.0`, 보여 줄 글은 `"%.2f".format(x)`입니다. 돈처럼 끝자리까지 맞아야 하면 `BigDecimal`을 씁니다.

```kotlin
import kotlin.math.*

fun main() {
    println(round(2.5))
    println(2.5.roundToInt())
    println(floor(-1.5))
    println((-1.5).toInt())
    val x = 15.678
    println((x * 100).roundToInt() / 100.0)
}
```

```text
2.0
3
-2.0
-1
15.68
```

## Go

```go
package main

import (
	"fmt"
	"math"
)

func main() {
	price := 15.7
	high := math.Round(price)
	fmt.Println(high, math.Floor(price))
}
```

- 핵심: `high := math.Round(price)`
- 가릴 곳: `math.Round`

### 자세히

- **읽는 법:** `math.Round`는 가까운 쪽으로, `math.Floor`는 아래로 보냅니다. 둘 다 `float64`를 받아 `float64`를 줍니다. `Println`이 소수점 아래가 없는 소수를 `16`으로 보여 줄 뿐입니다.
- **둘째 자리까지:** 자리 수를 정하는 인자가 없습니다. `math.Round(x*100) / 100`으로 올렸다 내립니다. 보여 주기만 할 거라면 `%.2f`가 맞습니다.
- **음수에서 갈립니다:** `math.Floor(-1.5)`는 -2, `math.Trunc(-1.5)`는 -1입니다. `int(x)`도 `Trunc`처럼 버립니다. 올림은 `math.Ceil`입니다.
- **짝수로 보내기:** 절반을 가까운 짝수로 보내려면 `math.RoundToEven`을 씁니다. 많은 값을 반올림해 더할 때 한쪽으로 쏠리지 않습니다.
- **`%.0f`는 `Round`와 다릅니다:** `2.5`를 `%.0f`로 찍으면 2가 나옵니다. 출력할 때는 절반을 짝수로 보내기 때문입니다.

```go
import "math"

func main() {
	x := 105.678
	fmt.Println(math.Round(x*100) / 100)
	fmt.Println(math.Floor(-1.5), int(-x))
	fmt.Println(math.Round(2.5))
	fmt.Println(math.RoundToEven(2.5))
	fmt.Printf("%.0f\n", 2.5)
}
```

```text
105.68
-2 -105
3
2
2
```

## Dart

```dart
void main() {
  const price = 15.7;
  final high = price.round();
  print("$high ${price.floor()}");
}
```

- 핵심: `final high = price.round();`
- 가릴 곳: `round()`

### 자세히

- **읽는 법:** `price.round()`는 가까운 정수로, `price.floor()`는 작은 쪽 정수로 바꿉니다. 둘 다 결과가 `int`입니다. 숫자 뒤에 점을 찍어 부르는 메서드라 불러올 것이 없습니다.
- **나머지 둘:** `ceil()`은 큰 쪽 정수, `truncate()`는 소수점 아래를 버린 정수입니다. 음수에서 `floor`와 `truncate`가 갈립니다. `-1.5`는 각각 `-2`와 `-1`입니다.
- **소수 자리까지:** 소수 둘째 자리까지 맞춘 글이 필요하면 `toStringAsFixed(2)`를 씁니다. 숫자로 필요하면 `(x * 100).round() / 100`으로 셈합니다.
- **소수로 남기기:** `roundToDouble()`은 `16.0`처럼 `double`로 줍니다.
- **소수의 오차:** `0.1 + 0.2`는 `0.30000000000000004`입니다. 돈은 원이나 센트 같은 정수로 셈하고, 보여 줄 때만 나눕니다.

```dart
void main() {
  const x = -1.5;
  print("${x.floor()} ${x.truncate()}");
  print(15.01.ceil());
  const rate = 1320.456;
  print((rate * 100).round() / 100);
  print(0.1 + 0.2);
}
```

```text
-2 -1
16
1320.46
0.30000000000000004
```

## 눈여겨볼 차이

- **딱 절반일 때:** Python은 가까운 짝수로 갑니다. `round(2.5)`는 2, `round(3.5)`는 4입니다. JavaScript, Kotlin, Go, Dart는 2.5를 3으로 올립니다.
- **음수의 절반:** `-2.5`를 JavaScript와 Kotlin의 `roundToInt`는 -2로, Go와 Dart는 -3으로 만듭니다.
- **돌려주는 타입:** Go의 `math.Round`는 정수가 아니라 소수를 돌려줍니다. 정수가 필요하면 `int(...)`로 바꿉니다.

## 퀴즈

### 빈칸 Dart

- 보기: `rounded()`
- 보기: `floor()`
- 보기: `toInt()`

### 빈칸 JavaScript

- 보기: `Math.trunc`
- 보기: `round`
- 보기: `Math.floor`

### 출력 Python

```python
print(round(2.5), round(3.5))
```

- 답: `2 4`
- 보기: `3 4`
- 보기: `2 3`
- 보기: `3 3`
- 풀이: 딱 절반이면 가까운 짝수로 갑니다. 한쪽으로 치우치지 않게 하려는 방식입니다.
