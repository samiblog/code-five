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
