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

### 자세히

- **읽는 법:** `nums[1:3]`은 1번부터 3번 바로 앞까지입니다. `print(*part)`의 별표는 목록을 풀어 값만 빈칸으로 이어 출력합니다.
- **한쪽 빼기:** `nums[:2]`는 앞의 둘, `nums[2:]`는 셋째부터 끝까지, `nums[-2:]`는 뒤의 둘입니다. `nums[:]`는 전체를 복사합니다.
- **건너뛰기:** 셋째 값은 간격입니다. `nums[::2]`는 하나씩 건너뛰고, `nums[::-1]`은 거꾸로 된 목록입니다.
- **넘쳐도 됩니다:** `nums[1:100]`은 있는 데까지만 줍니다. 값 하나를 읽는 `nums[100]`은 `IndexError`가 납니다.
- **글과 튜플도:** 문자열도 똑같이 자릅니다. `"2026-12"[:4]`는 `"2026"`입니다.

```python
nums = [105, 98, 110, 102]
print(nums[-2:], nums[::-1])
print(nums[2:100])
nums[1:3] = [0]
print(nums)
print("2026-12"[:4])
```

```text
[110, 102] [102, 110, 98, 105]
[110, 102]
[105, 0, 102]
2026
```

## JavaScript

```javascript
const nums = [105, 98, 110, 102];
const part = nums.slice(1, 3);
console.log(part.join(" "));
```

- 핵심: `const part = nums.slice(1, 3);`
- 가릴 곳: `.slice(1, 3)`

### 자세히

- **읽는 법:** `slice(1, 3)`은 번호 1부터 3 앞까지를 새 배열로 줍니다. `join(" ")`은 배열의 값을 빈칸으로 이어 글로 만듭니다.
- **빼먹거나 음수로:** `slice(1)`은 1번부터 끝까지, `slice(-2)`는 뒤에서 둘, `slice()`는 전체 복사입니다. 범위를 넘겨도 오류 없이 있는 만큼만 나옵니다.
- **글에도 있습니다:** `"2026-12".slice(0, 4)`처럼 문자열도 같은 방법으로 자릅니다.
- **`splice`와 헷갈리지 않기:** 이름이 비슷한 `splice`는 원래 배열에서 값을 빼냅니다. 둘째 인자도 끝 번호가 아니라 뺄 개수입니다.

```javascript
const nums = [105, 98, 110, 102];
console.log(nums.slice(-2));
console.log("2026-12".slice(0, 4));
console.log(nums.splice(1, 2));
console.log(nums);
```

```text
[ 110, 102 ]
2026
[ 98, 110 ]
[ 105, 102 ]
```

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

### 자세히

- **읽는 법:** `subList(1, 3)`의 첫 숫자는 시작 번호, 둘째는 끝 번호입니다. 번호는 0부터 세므로 1은 둘째 값입니다. `joinToString(" ")`은 화면에 찍으려고 빈칸으로 이은 것입니다.
- **앞뒤에서 자를 때:** `take(2)`는 앞의 둘, `drop(1)`은 앞의 하나를 뺀 나머지입니다. `takeLast(2)`와 `dropLast(1)`은 뒤에서 셉니다. 개수가 모자라도 멈추지 않고 있는 만큼만 줍니다.
- **범위를 넘으면:** `subList(1, 9)`처럼 없는 번호까지 적으면 `IndexOutOfBoundsException`이 납니다. 길이를 모를 때는 `take`와 `drop`이 안전합니다.
- **일정하게 나누기:** `chunked(2)`는 둘씩 끊고, `windowed(3)`은 한 칸씩 옮기며 셋씩 봅니다. 이동평균을 낼 때 씁니다.

```kotlin
fun main() {
    val p = listOf(105, 98, 110, 102)
    println(p.take(2))
    println(p.drop(1).take(9))
    println(p.chunked(3))
    println(p.windowed(3) { it.average() }
        .map { it.toInt() })
}
```

```text
[105, 98]
[98, 110, 102]
[[105, 98, 110], [102]]
[104, 103]
```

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

### 자세히

- **읽는 법:** `nums[1:3]`은 1번부터 3번 앞까지입니다. 새 목록의 번호는 다시 0부터라서 `part[0]`이 원래의 `nums[1]`입니다.
- **한쪽을 비우기:** `nums[:2]`는 처음부터 둘, `nums[2:]`는 2번부터 끝까지입니다. 음수 번호는 쓸 수 없습니다. 뒤에서 둘은 `nums[len(nums)-2:]`입니다.
- **넘치면 멈춥니다:** 뒤에 잡아 둔 자리보다 멀리 자르면 실행 중에 멈춥니다. 여분의 자리가 있으면 길이를 넘겨도 멈추지 않고, 그 자리에 있던 값이 나옵니다. 그래서 `min(3, len(nums))`로 끝을 맞춥니다.
- **`append`가 원본을 덮습니다:** 잘라 낸 목록 뒤에 원본의 자리가 남아 있으면, `append`가 그 자리에 씁니다. 뜻하지 않게 원본이 바뀝니다. `slices.Clone(nums[1:3])`으로 떼어 내면 안전합니다.
- **문자열도 잘립니다:** `s[:3]`은 세 글자가 아니라 세 바이트입니다. 한글은 한 글자가 3바이트입니다.

```go
import "slices"

func main() {
	nums := []int{105, 98, 110, 102}
	safe := slices.Clone(nums[:2])
	safe = append(safe, 0)
	fmt.Println(nums)

	part := nums[:2]
	part = append(part, 0)
	fmt.Println(nums, len(part))
}
```

```text
[105 98 110 102]
[105 98 0 102] 3
```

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

### 자세히

- **읽는 법:** `sublist(1, 3)`의 첫 숫자는 시작 번호, 둘째 숫자는 멈출 번호입니다. 번호 3의 값은 들어가지 않습니다.
- **끝을 빼면:** `sublist(1)`은 1번부터 끝까지입니다.
- **넘치면 오류입니다:** 목록보다 큰 번호를 적으면 실행 중에 `RangeError`가 납니다. 길이를 모르면 `take`와 `skip`이 안전합니다.
- **`skip`과 `take`:** `nums.skip(1).take(2)`는 하나 건너뛰고 둘을 받습니다. 모자라면 있는 만큼만 줍니다. 결과는 목록이 아니므로 필요하면 `.toList()`를 붙입니다.
- **뒤에서 자르기:** 음수 번호가 없습니다. 끝의 둘은 `nums.sublist(nums.length - 2)`로 얻습니다.

```dart
void main() {
  final nums = [105, 98, 110];
  print(nums.sublist(1));
  print(nums.skip(1).take(9).toList());
  print(nums.sublist(nums.length - 2));
}
```

```text
[98, 110]
[98, 110]
[98, 110]
```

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
