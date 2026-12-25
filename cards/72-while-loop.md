# 조건이 맞는 동안 반복하기

- 번호: 72
- 주제: 함수와 흐름
- 하는 일: 재고가 30보다 많은 동안 40씩 꺼냅니다.

## 출력

```text
100
60
```

## Python

```python
stock = 100
while stock > 30:
    print(stock)
    stock -= 40
```

- 핵심: `while stock > 30:`

### 자세히

- **읽는 법:** 조건 `stock > 30`을 먼저 보고, 참이면 들여 쓴 줄을 실행한 뒤 다시 조건으로 갑니다. 처음부터 거짓이면 한 번도 돌지 않습니다.
- **`while True`와 `break`:** 끝낼 때를 안에서 정할 때 씁니다. 적어도 한 번은 실행해야 하는 일에도 이 방법을 씁니다.
- **`continue`:** 아래를 건너뛰고 다시 조건으로 갑니다. 값을 바꾸는 줄보다 앞에 두면 끝나지 않을 수 있습니다.
- **`:=`로 짧게:** `while (line := 읽기()) != "":`처럼 받으면서 바로 견줄 수 있습니다.
- **`for`와 고르기:** 목록이나 횟수가 있으면 `for`입니다. 언제 끝날지 모르고 조건만 알 때 `while`입니다.

```python
stock, days = 100, 0
while True:
    days += 1
    stock -= 30
    if stock < 30:
        break
print(days, stock)

todo = ["니켈", "리튬"]
while todo:
    print(todo.pop())
```

```text
3 10
리튬
니켈
```

## JavaScript

```javascript
let stock = 100;
while (stock > 30) {
  console.log(stock);
  stock -= 40;
}
```

- 핵심: `while (stock > 30) {`
- 가릴 곳: `while (stock > 30)`

### 자세히

- **읽는 법:** 소괄호 안 조건을 먼저 보고, 참이면 중괄호를 실행한 뒤 다시 조건으로 돌아갑니다. `stock`이 `20`이 되면 `20 > 30`이 거짓이라 끝납니다.
- **가운데에서 끝내기:** 조건을 미리 정하기 어려우면 `while (true)`로 돌고 안에서 `break`로 나옵니다. `continue`는 바로 조건을 다시 보러 갑니다.
- **꺼낼 것이 있는 동안:** `while (queue.length > 0)`과 `queue.shift()`를 짝지으면 쌓인 일을 하나씩 처리합니다.
- **무엇을 고를까:** 몇 번 돌지 알거나 배열을 돌면 `for`, 언제 끝날지 모르면 `while`이 어울립니다.

```javascript
const queue = ["하역", "검사"];
while (queue.length > 0) {
  const job = queue.shift();
  console.log(job);
  if (job === "검사") queue.push("출고");
}
```

```text
하역
검사
출고
```

## Kotlin

```kotlin
fun main() {
    var stock = 100
    while (stock > 30) {
        println(stock)
        stock -= 40
    }
}
```

- 핵심: `while (stock > 30) {`
- 가릴 곳: `while (stock > 30)`

### 자세히

- **읽는 법:** `while (stock > 30)`은 조건을 먼저 보고, 참이면 중괄호를 실행한 뒤 다시 조건으로 돌아갑니다. 100, 60을 찍고 20이 되면 끝납니다. 처음부터 거짓이면 한 번도 실행하지 않습니다.
- **`for`와 고르는 기준:** 횟수나 목록이 정해져 있으면 `for`, 언제 끝날지 모르면 `while`입니다. 남은 재고가 다할 때까지, 답이 맞을 때까지 같은 일에 씁니다.
- **가운데서 끝내기:** `while (true)`로 두고 안에서 `if (…) break`로 나오기도 합니다. 끝내는 조건이 중간에 있을 때 읽기 쉽습니다. `continue`는 바로 다음 차례로 갑니다.
- **`do { } while (…)`:** 중괄호를 먼저 실행하고 조건을 봅니다. 중괄호 안에서 만든 `val`을 조건에서 쓸 수 있습니다.

```kotlin
fun main() {
    var stock = 20
    do {
        val out = 15
        stock -= out
        println("남음 $stock")
    } while (stock >= out)
    var days = 0
    while (true) {
        days++
        if (days * 7 > 20) break
    }
    println(days)
}
```

```text
남음 5
3
```

## Go

```go
package main

import "fmt"

func main() {
	stock := 100
	for stock > 30 {
		fmt.Println(stock)
		stock -= 40
	}
}
```

- 핵심: `for stock > 30 {`
- 가릴 곳: `for stock > 30`
- 없음: `while`이 없습니다. `for` 뒤에 조건만 적으면 같은 뜻입니다. 조건까지 빼면 끝없이 돕니다.

### 자세히

- **읽는 법:** `for stock > 30`은 조건이 참인 동안 돕니다. 한 바퀴를 돌기 전마다 조건을 봅니다. 처음부터 거짓이면 한 번도 돌지 않습니다.
- **끝없이 도는 꼴:** `for { … }`로 적고, 안에서 `break`나 `return`으로 나옵니다. 채널에서 값을 계속 받거나 다시 시도할 때 자주 씁니다.
- **적어도 한 번 돌기:** `for { 할 일; if 끝날 조건 { break } }`처럼 확인을 맨 뒤에 둡니다.
- **횟수 막기:** 조건이 영영 거짓이 되지 않을 수 있으면 횟수를 함께 셉니다. `for try := 0; try < 3; try++`로 세 번까지만 시도하는 식입니다.
- **건너뛰기:** `continue`는 남은 줄을 건너뛰고 조건으로 돌아갑니다. 값을 바꾸는 줄보다 앞에 두면 끝나지 않을 수 있습니다.

```go
func main() {
	stock, days := 100, 0
	for {
		stock -= 40
		days++
		if stock < 30 {
			break
		}
	}
	fmt.Println(days, stock)

	for stock > 1000 {
		fmt.Println("나오지 않음")
	}
}
```

```text
2 20
```

## Dart

```dart
void main() {
  var stock = 100;
  while (stock > 30) {
    print(stock);
    stock -= 40;
  }
}
```

- 핵심: `while (stock > 30) {`
- 가릴 곳: `while (stock > 30)`

### 자세히

- **읽는 법:** 괄호 안의 조건이 참이면 중괄호를 실행하고 다시 조건을 봅니다. `stock -= 40`은 `stock = stock - 40`입니다. 60을 찍은 뒤 20이 되어 멈춥니다.
- **`for`와 고르기:** 몇 번 돌지 알면 `for`, 언제 끝날지 조건만 알면 `while`이 맞습니다.
- **가운데서 나가기:** `while (true)`로 두고 안에서 `break`하는 꼴도 씁니다. 끝낼 조건이 반복 가운데서 정해질 때 편합니다.
- **한 번은 꼭:** `do { ... } while (조건);`은 먼저 실행하고 조건을 봅니다. 끝에 세미콜론이 붙습니다.
- **조건은 참·거짓만:** `while (stock)`처럼 숫자를 바로 적을 수 없습니다. `stock > 0`으로 적습니다.

```dart
void main() {
  var stock = 20;
  do {
    print("꺼냄 $stock");
    stock -= 40;
  } while (stock > 30);

  var year = 0;
  var price = 100.0;
  while (true) {
    price *= 1.1;
    year++;
    if (price > 150) break;
  }
  print("$year년");
}
```

```text
꺼냄 20
5년
```

## 눈여겨볼 차이

- **`do`와 `while`:** JavaScript, Kotlin, Dart에는 한 번은 꼭 실행하고 조건을 나중에 보는 `do { } while (조건)`이 있습니다. Python과 Go에는 없습니다.
- **끝나는 길:** 안에서 `stock`을 바꾸지 않으면 영영 끝나지 않습니다.
- **Python의 콜론:** 괄호 없이 조건을 적고 `:`로 끝냅니다.

## 퀴즈

### 빈칸 Go

- 보기: `while stock > 30`
- 보기: `while (stock > 30)`
- 보기: `loop stock > 30`

### 빈칸 Kotlin

- 보기: `while stock > 30`
- 보기: `for (stock > 30)`
- 보기: `until (stock > 30)`

### 없는 언어

- 물음: `while`이라는 말이 없는 언어는?

### 출력 JavaScript

```javascript
let n = 0;
do {
  n += 5;
} while (n < 0);
console.log(n);
```

- 답: `5`
- 보기: `0`
- 보기: `undefined`
- 보기: `오류`
- 풀이: `do`는 먼저 한 번 실행하고 나서 조건을 봅니다.
