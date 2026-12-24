# 번호와 함께 목록 돌기

- 번호: 11
- 주제: 함수와 흐름
- 하는 일: 품목마다 앞에 번호를 붙여 출력합니다.

## 출력

```text
0 철광석
1 니켈
```

## Python

```python
names = ["철광석", "니켈"]
for i, name in enumerate(names):
    print(i, name)
```

- 핵심: `for i, name in enumerate(names):`

## JavaScript

```javascript
const names = ["철광석", "니켈"];
names.forEach((name, i) => {
  console.log(i, name);
});
```

- 핵심: `names.forEach((name, i) => {`
- 가릴 곳: `(name, i)`

## Kotlin

```kotlin
fun main() {
    val names = listOf("철광석", "니켈")
    for ((i, name) in names.withIndex()) {
        println("$i $name")
    }
}
```

- 핵심: `for ((i, name) in names.withIndex()) {`
- 가릴 곳: `withIndex()`

## Go

```go
package main

import "fmt"

func main() {
	names := []string{"철광석", "니켈"}
	for i, name := range names {
		fmt.Println(i, name)
	}
}
```

- 핵심: `for i, name := range names {`
- 가릴 곳: `i, name := range`

## Dart

```dart
void main() {
  final names = ["철광석", "니켈"];
  for (final (i, name) in names.indexed) {
    print("$i $name");
  }
}
```

- 핵심: `for (final (i, name) in names.indexed) {`
- 가릴 곳: `indexed`

## 눈여겨볼 차이

- **순서가 반대인 JavaScript:** `forEach`는 값을 먼저, 번호를 나중에 줍니다. 나머지 넷은 번호가 먼저입니다.
- **Go의 `range`:** 목록에 쓰면 늘 번호가 먼저 나옵니다. 값만 필요하면 `for _, name := range names`처럼 번호를 버립니다.
- **Kotlin과 Dart:** `withIndex()`와 `indexed`가 번호와 값을 한 묶음으로 만들어 주고, 괄호로 나눠 받습니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `indexed`
- 보기: `enumerate()`
- 보기: `indices`

### 빈칸 Go

- 보기: `name, i := range`
- 보기: `i, name in range`
- 보기: `(i, name) := range`

### 출력 JavaScript

```javascript
for (const i in ["니켈"]) {
  console.log(typeof i);
}
```

- 답: `string`
- 보기: `number`
- 보기: `object`
- 보기: `undefined`
- 풀이: `for … in`이 주는 번호는 숫자가 아니라 문자열입니다. 값을 돌 때는 `for … of`를 씁니다.
