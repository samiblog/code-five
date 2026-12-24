# 빈 문자열 확인하기

- 번호: 5
- 주제: 변수, 타입, 빈 값
- 하는 일: 이름이 비어 있으면 ‘이름 없음’, 있으면 이름을 출력합니다.

## 출력

```text
이름 없음
니켈
```

## Python

```python
for name in ["", "니켈"]:
    if not name:
        print("이름 없음")
    else:
        print(name)
```

- 핵심: `if not name:`

## JavaScript

```javascript
for (const name of ["", "니켈"]) {
  if (!name) {
    console.log("이름 없음");
  } else {
    console.log(name);
  }
}
```

- 핵심: `if (!name) {`
- 가릴 곳: `!name`

## Kotlin

```kotlin
fun main() {
    for (name in listOf("", "니켈")) {
        if (name.isEmpty()) {
            println("이름 없음")
        } else {
            println(name)
        }
    }
}
```

- 핵심: `if (name.isEmpty()) {`
- 가릴 곳: `.isEmpty()`

## Go

```go
package main

import "fmt"

func main() {
	names := []string{"", "니켈"}
	for _, name := range names {
		if name == "" {
			fmt.Println("이름 없음")
		} else {
			fmt.Println(name)
		}
	}
}
```

- 핵심: `if name == "" {`
- 가릴 곳: `== ""`

## Dart

```dart
void main() {
  for (final name in ["", "니켈"]) {
    if (name.isEmpty) {
      print("이름 없음");
    } else {
      print(name);
    }
  }
}
```

- 핵심: `if (name.isEmpty) {`
- 가릴 곳: `.isEmpty`

## 눈여겨볼 차이

- **조건에 넣을 수 있는 것:** Python과 JavaScript는 문자열을 조건에 바로 넣고, 빈 문자열을 거짓으로 봅니다. Kotlin, Go, Dart의 조건에는 참·거짓 값만 들어갑니다.
- **괄호 하나 차이:** Kotlin은 `isEmpty()`, Dart는 괄호 없이 `isEmpty`입니다.
- **빈 목록은 다릅니다:** Python은 빈 목록도 거짓이지만, JavaScript는 빈 배열 `[]`을 참으로 봅니다.

## 퀴즈

### 빈칸 Dart

- 보기: `.isEmpty()`
- 보기: `== null`
- 보기: `.length`

### 빈칸 Kotlin

- 보기: `.isEmpty`
- 보기: `== null`
- 보기: `.empty()`

### 출력 JavaScript

```javascript
console.log([] ? "참" : "거짓");
```

- 답: `참`
- 보기: `거짓`
- 보기: `undefined`
- 보기: `오류`
- 풀이: JavaScript는 빈 배열을 참으로 봅니다. Python의 빈 목록은 거짓입니다.
