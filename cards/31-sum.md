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

## JavaScript

```javascript
const nums = [105, 98, 110];
const sum = nums.reduce((a, b) => a + b, 0);
console.log(sum);
```

- 핵심: `const sum = nums.reduce((a, b) => a + b, 0);`
- 가릴 곳: `reduce`
- 없음: 배열에 `sum`이 없습니다. `reduce`로 앞에서부터 더해 갑니다.

## Kotlin

```kotlin
fun main() {
    val nums = listOf(105, 98, 110)
    println(nums.sum())
}
```

- 핵심: `println(nums.sum())`
- 가릴 곳: `sum()`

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
