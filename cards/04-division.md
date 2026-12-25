# 나눗셈과 몫

- 번호: 4
- 주제: 변수, 타입, 빈 값
- 하는 일: 7을 2로 나눈 값과, 소수점 아래를 버린 몫을 구합니다.

## 출력

```text
3.5
3
```

## Python

```python
total = 7
n = 2
print(total / n)
print(total // n)
```

- 핵심: `print(total // n)`

### 자세히

- **읽는 법:** `/`는 나눈 값을 늘 소수로 돌려줍니다. 나누어떨어져도 `6 / 2`는 `3.0`입니다. `//`는 몫을 구합니다.
- **나머지:** `%`는 나머지입니다. `divmod(7, 2)`는 몫과 나머지를 한 번에 돌려줍니다.
- **소수에 쓴 몫:** `//`에 소수가 하나라도 끼면 결과도 소수 타입입니다. `7.5 // 2`는 `3.0`입니다.
- **0으로 나누면:** 정수든 소수든 `ZeroDivisionError`가 나며 멈춥니다. 나누기 전에 확인하거나 `try`로 받습니다.
- **소수의 오차:** 소수는 이진수로 담아서 `0.1 + 0.2`가 정확히 `0.3`이 아닙니다. 돈처럼 끝자리가 맞아야 하는 계산에는 `decimal` 모듈의 `Decimal`을 씁니다.

```python
import math

print(divmod(7, 2))
print(6 / 2, 7.5 // 2)
print(0.1 + 0.2 == 0.3)
print(math.isclose(0.1 + 0.2, 0.3))
```

```text
(3, 1)
3.0 3.0
False
True
```

## JavaScript

```javascript
const total = 7;
const n = 2;
console.log(total / n);
console.log(Math.trunc(total / n));
```

- 핵심: `console.log(Math.trunc(total / n));`
- 가릴 곳: `Math.trunc`
- 없음: 몫만 구하는 기호가 없습니다. 나눈 다음 `Math.trunc`로 소수점 아래를 버립니다.

### 자세히

- **읽는 법:** `total / n`은 `3.5`이고, `Math.trunc(...)`가 소수점 아래를 떼어 냅니다. `Math`는 계산 함수를 모아 둔 객체라서 불러올 필요 없이 바로 씁니다.
- **숫자는 한 가지:** 정수와 소수가 모두 `number` 타입입니다. 그래서 `6 / 2`는 `3.0`이 아니라 `3`으로 나옵니다.
- **나머지:** `%`로 구합니다. `7 % 2`는 `1`입니다. 부호는 앞의 수를 따라가서 `-7 % 3`은 `-1`입니다.
- **0으로 나누면:** 오류가 나지 않습니다. `7 / 0`은 `Infinity`, `0 / 0`은 숫자가 아니라는 뜻의 `NaN`입니다. 나누기 전에 0인지 직접 확인합니다.

```javascript
console.log(6 / 2, 7 % 2, -7 % 3);
console.log(7 / 0, 0 / 0);
const boxes = Math.ceil(7 / 2);
console.log("상자", boxes);
```

```text
3 1 -1
Infinity NaN
상자 4
```

## Kotlin

```kotlin
fun main() {
    val total = 7
    val n = 2
    println(total.toDouble() / n)
    println(total / n)
}
```

- 핵심: `println(total / n)`
- 가릴 곳: `total / n`

### 자세히

- **읽는 법:** `total`과 `n`이 모두 `Int`이므로 `total / n`의 결과도 `Int`입니다. `total.toDouble()`은 같은 값의 `Double`을 새로 만들어 줍니다. 한쪽이라도 `Double`이면 결과가 `Double`입니다.
- **숫자를 바로 적을 때:** `7 / 2.0`처럼 한쪽을 소수로 적어도 됩니다. 나눈 뒤에 `(7 / 2).toDouble()`로 바꾸면 이미 버려진 뒤라 `3.0`이 됩니다.
- **나머지:** `%`를 씁니다. `7 % 2`는 `1`입니다. 음수에서는 `%`가 나뉘는 수의 부호를 따르므로 `-7 % 2`는 `-1`입니다. 늘 0 이상인 나머지가 필요하면 `(-7).mod(2)`를 씁니다.
- **0으로 나누기:** 정수끼리는 `ArithmeticException`이 나며 멈춥니다. 소수는 멈추지 않습니다. `7.0 / 0`은 `Infinity`, `0.0 / 0`은 `NaN`입니다.

```kotlin
fun main() {
    println(7 / 2.0)
    println((7 / 2).toDouble())
    println(-7 % 2)
    println((-7).mod(2))
    println(7.0 / 0)
}
```

```text
3.5
3.0
-1
1
Infinity
```

## Go

```go
package main

import "fmt"

func main() {
	total := 7
	n := 2
	avg := float64(total) / float64(n)
	fmt.Println(avg)
	fmt.Println(total / n)
}
```

- 핵심: `fmt.Println(total / n)`
- 가릴 곳: `total / n`

### 자세히

- **읽는 법:** `total / n`은 정수끼리 나눈 값이라 3입니다. `float64(total)`은 정수를 소수로 바꾼 새 값을 만듭니다. `total` 자체는 그대로 정수입니다.
- **타입이 다르면 계산하지 않습니다:** `int`와 `float64`를 섞어 곱하면 `mismatched types` 오류가 납니다. 저절로 바꿔 주지 않으니 `float64(n) * 1.5`처럼 직접 적습니다.
- **코드에 적은 숫자는 예외:** `avg * 2`의 2는 타입이 정해지지 않은 상수라 소수에 바로 쓸 수 있습니다. 하지만 `7 / 2`처럼 둘 다 정수로 적으면 3입니다. `7 / 2.0`은 3.5입니다.
- **나머지:** `%`는 나머지입니다. 정수에만 씁니다. 소수의 나머지는 `math.Mod`로 구합니다. `-7 % 2`는 `-1`입니다.
- **0으로 나누면:** 정수 변수 0으로 나누면 실행 중에 멈춥니다. 소수는 멈추지 않고 `+Inf`(무한대)나 `NaN`이 됩니다.

```go
func main() {
	tons := 7
	fmt.Println(float64(tons) * 1.5)
	fmt.Println(7/2, 7/2.0)
	fmt.Println(tons % 2)

	zero := 0.0
	fmt.Println(1 / zero)
}
```

```text
10.5
3 3.5
1
+Inf
```

## Dart

```dart
void main() {
  final total = 7;
  final n = 2;
  print(total / n);
  print(total ~/ n);
}
```

- 핵심: `print(total ~/ n);`
- 가릴 곳: `~/`

### 자세히

- **읽는 법:** `~/`는 나눈 뒤 소수점 아래를 버리고 정수를 줍니다. 물결과 빗금을 붙여 적은 기호 하나입니다.
- **`/`는 늘 소수입니다:** 정수끼리 딱 나누어져도 결과는 `double`입니다. `6 / 2`는 `3.0`으로 나오고, `int` 변수에 바로 담을 수 없습니다.
- **나머지는 `%`:** `7 % 2`는 `1`입니다. 음수를 나눠도 `%`의 결과는 음수가 되지 않습니다. 몫 `~/`와 짝이 맞는 나머지가 필요하면 `remainder`를 씁니다.
- **0으로 나누면:** `7 / 0`은 오류가 아니라 `Infinity`입니다. `7 ~/ 0`은 정수로 나타낼 수 없어서 오류를 던집니다.

```dart
void main() {
  print(6 / 2);
  print(7 % 2);
  print(-7 % 3);
  print((-7).remainder(3));
  print(7 / 0);
}
```

```text
3.0
1
2
-1
Infinity
```

## 눈여겨볼 차이

- **같은 `/`, 다른 결과:** Kotlin과 Go는 정수끼리 `/`로 나누면 몫만 남습니다. 소수까지 얻으려면 먼저 소수 타입으로 바꿉니다. Go는 양쪽을 모두 바꿔야 합니다.
- **몫 전용 기호:** Python은 `//`, Dart는 `~/`입니다. JavaScript에는 없어서 `Math.trunc`로 소수점 아래를 버립니다.
- **음수일 때:** `-7`을 `2`로 나눈 몫은 Python만 `-4`입니다. Python은 더 작은 정수로 내리고, 나머지 넷은 소수점 아래를 버려 `-3`이 됩니다.

## 퀴즈

### 빈칸 Dart

- 보기: `//`
- 보기: `/`
- 보기: `%`

### 빈칸 JavaScript

- 보기: `Math.ceil`
- 보기: `Math.round`
- 보기: `Math.abs`

### 없는 언어

- 물음: 나누기 기호만으로는 몫을 구할 수 없는 언어는?

### 출력 Python

```python
print(-7 // 2)
```

- 답: `-4`
- 보기: `-3`
- 보기: `-3.5`
- 보기: `3`
- 풀이: Python의 `//`는 더 작은 정수로 내립니다. 나머지 네 언어는 `-3`입니다.

### 출력 Go

```go
func main() {
	fmt.Println(7 / 2)
}
```

- 답: `3`
- 보기: `3.5`
- 보기: `4`
- 보기: `오류`
- 풀이: Go는 정수끼리 나누면 몫만 남습니다.
