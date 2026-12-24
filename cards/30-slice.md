# 목록 잘라 내기

- 번호: 30
- 주제: 목록과 사전
- 하는 일: 목록에서 둘째와 셋째 값을 잘라 냅니다. 번호는 1과 2입니다.

## 출력

```text
98 110
```

## Python

```python
nums = [105, 98, 110, 102]
part = nums[1:3]
print(*part)
```

- 핵심: `part = nums[1:3]`

## JavaScript

```javascript
const nums = [105, 98, 110, 102];
const part = nums.slice(1, 3);
console.log(part.join(" "));
```

- 핵심: `const part = nums.slice(1, 3);`
- 가릴 곳: `.slice(1, 3)`

## Kotlin

```kotlin
fun main() {
    val nums = listOf(105, 98, 110, 102)
    val part = nums.subList(1, 3)
    println(part.joinToString(" "))
}
```

- 핵심: `val part = nums.subList(1, 3)`
- 가릴 곳: `.subList(1, 3)`

## Go

```go
package main

import "fmt"

func main() {
	nums := []int{105, 98, 110, 102}
	part := nums[1:3]
	fmt.Println(part[0], part[1])
}
```

- 핵심: `part := nums[1:3]`
- 가릴 곳: `[1:3]`

## Dart

```dart
void main() {
  final nums = [105, 98, 110, 102];
  final part = nums.sublist(1, 3);
  print(part.join(" "));
}
```

- 핵심: `final part = nums.sublist(1, 3);`
- 가릴 곳: `.sublist(1, 3)`

## 눈여겨볼 차이

- **끝은 빼고 셉니다:** 다섯 언어 모두 `1`부터 `3` 앞까지입니다. 그래서 값이 두 개 나옵니다.
- **Go는 같은 자리를 봅니다:** 잘라 낸 목록의 값을 바꾸면 원래 목록도 바뀝니다. Python, JavaScript, Dart는 복사본을 만듭니다.
- **Kotlin의 `subList`:** 복사하지 않고 원래 목록의 일부를 보여 줍니다. 복사본이 필요하면 `slice(1..2)`를 씁니다.
- **대소문자:** Kotlin은 `subList`, Dart는 `sublist`입니다.

## 퀴즈

### 빈칸 Dart

- 보기: `.subList(1, 3)`
- 보기: `[1:3]`
- 보기: `.slice(1, 3)`

### 빈칸 JavaScript

- 보기: `[1:3]`
- 보기: `.sublist(1, 3)`
- 보기: `.slice(1, 2)`

### 출력 Go

```go
func main() {
	a := []int{1, 2, 3}
	b := a[:2]
	b[0] = 9
	fmt.Println(a[0])
}
```

- 답: `9`
- 보기: `1`
- 보기: `0`
- 보기: `오류`
- 풀이: Go에서 잘라 낸 목록은 원래 목록과 같은 자리를 봅니다.
