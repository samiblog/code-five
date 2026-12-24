# 두 목록 나란히 돌기

- 번호: 33
- 주제: 목록과 사전
- 하는 일: 이름 목록과 가격 목록을 짝지어 출력합니다.

## 출력

```text
니켈 15
리튬 9
```

## Python

```python
names = ["니켈", "리튬"]
prices = [15, 9]
for n, p in zip(names, prices):
    print(n, p)
```

- 핵심: `for n, p in zip(names, prices):`

## JavaScript

```javascript
const names = ["니켈", "리튬"];
const prices = [15, 9];
names.forEach((n, i) => {
  console.log(n, prices[i]);
});
```

- 핵심: `console.log(n, prices[i]);`
- 가릴 곳: `prices[i]`
- 없음: `zip`이 없습니다. 한 목록을 돌면서 번호로 다른 목록을 읽습니다.

## Kotlin

```kotlin
fun main() {
    val names = listOf("니켈", "리튬")
    val prices = listOf(15, 9)
    for ((n, p) in names.zip(prices)) {
        println("$n $p")
    }
}
```

- 핵심: `for ((n, p) in names.zip(prices)) {`
- 가릴 곳: `zip(prices)`

## Go

```go
package main

import "fmt"

func main() {
	names := []string{"니켈", "리튬"}
	prices := []int{15, 9}
	for i, n := range names {
		fmt.Println(n, prices[i])
	}
}
```

- 핵심: `fmt.Println(n, prices[i])`
- 가릴 곳: `prices[i]`
- 없음: `zip`이 없습니다. `range`가 주는 번호로 다른 목록을 읽습니다.

## Dart

```dart
void main() {
  final names = ["니켈", "리튬"];
  final prices = [15, 9];
  for (final (i, n) in names.indexed) {
    print("$n ${prices[i]}");
  }
}
```

- 핵심: `print("$n ${prices[i]}");`
- 가릴 곳: `${prices[i]}`
- 없음: 기본 목록에는 `zip`이 없습니다. `indexed`가 주는 번호로 다른 목록을 읽습니다.

## 눈여겨볼 차이

- **길이가 다르면:** Python과 Kotlin의 `zip`은 짧은 쪽에서 조용히 멈춥니다.
- **번호로 읽을 때:** 두 번째 목록이 짧으면 JavaScript는 `undefined`가 나오고, Go와 Dart는 실행 중에 오류가 납니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `zip prices`
- 보기: `pair(prices)`
- 보기: `with(prices)`

### 빈칸 Dart

- 보기: `$prices[i]`
- 보기: `{prices[i]}`
- 보기: `$(prices[i])`

### 출력 Python

```python
pairs = list(zip([1, 2, 3], ["a"]))
print(len(pairs))
```

- 답: `1`
- 보기: `2`
- 보기: `3`
- 보기: `오류`
- 풀이: `zip`은 짧은 목록이 끝나면 멈춥니다.
