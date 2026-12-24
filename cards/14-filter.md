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

## 눈여겨볼 차이

- **이름이 다른 Dart:** JavaScript와 Kotlin은 `filter`, Dart는 `where`입니다.
- **Kotlin의 `it`:** 받는 값이 하나면 이름을 짓지 않고 `it`으로 씁니다. 함수 하나만 넘길 때는 소괄호 없이 `{ }`만 적습니다.
- **Go는 직접 돕니다:** 목록에 바로 쓰는 `filter`가 표준 라이브러리에 없어서, 반복문과 `append`로 새 목록을 만듭니다.
- **Dart는 나중에 계산:** `where`의 결과는 목록이 아니고, 꺼낼 때마다 조건을 확인합니다. 목록이 필요하면 뒤에 `.toList()`를 붙입니다.
