# 숫자와 문자열 서로 바꾸기

- 번호: 21
- 주제: 변수, 타입, 빈 값
- 하는 일: 글자로 된 “105”를 숫자로 바꿔 1을 더하고, 다시 문장에 붙입니다.

## 출력

```text
106
값: 106
```

## Python

```python
text = "105"
n = int(text) + 1
print(n)
print("값: " + str(n))
```

- 핵심: `n = int(text) + 1`

## JavaScript

```javascript
const text = "105";
const n = Number(text) + 1;
console.log(n);
console.log("값: " + n);
```

- 핵심: `const n = Number(text) + 1;`
- 가릴 곳: `Number(text)`

## Kotlin

```kotlin
fun main() {
    val text = "105"
    val n = text.toInt() + 1
    println(n)
    println("값: " + n)
}
```

- 핵심: `val n = text.toInt() + 1`
- 가릴 곳: `text.toInt()`

## Go

```go
package main

import (
	"fmt"
	"strconv"
)

func main() {
	text := "105"
	n, _ := strconv.Atoi(text)
	n = n + 1
	fmt.Println(n)
	fmt.Println("값: " + strconv.Itoa(n))
}
```

- 핵심: `n, _ := strconv.Atoi(text)`
- 가릴 곳: `strconv.Atoi(text)`

## Dart

```dart
void main() {
  final text = "105";
  final n = int.parse(text) + 1;
  print(n);
  print("값: " + n.toString());
}
```

- 핵심: `final n = int.parse(text) + 1;`
- 가릴 곳: `int.parse(text)`

## 눈여겨볼 차이

- **JavaScript는 말없이 바꿉니다:** 바꾸는 걸 잊고 `"105" + 1`이라고 쓰면 오류 없이 `1051`이 됩니다. 나머지 넷은 오류로 알려 줍니다.
- **숫자를 문장에 붙일 때:** JavaScript와 Kotlin은 문자열 뒤에 숫자를 `+`로 바로 붙입니다. Python, Go, Dart는 먼저 문자열로 바꿉니다.
- **Go의 두 번째 값:** `Atoi`는 결과와 오류를 함께 돌려줍니다. 여기서는 오류를 `_`로 버렸지만, 실제로는 확인해야 합니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `Int(text)`
- 보기: `text.toInteger()`
- 보기: `int(text)`

### 빈칸 Dart

- 보기: `Int.parse(text)`
- 보기: `text.toInt()`
- 보기: `parseInt(text)`

### 출력 JavaScript

```javascript
console.log("105" + 1);
```

- 답: `1051`
- 보기: `106`
- 보기: `NaN`
- 보기: `오류`
- 풀이: 한쪽이 문자열이면 `+`는 더하지 않고 이어 붙입니다.
