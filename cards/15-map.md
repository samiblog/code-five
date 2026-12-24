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
