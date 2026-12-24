# 바꿀 수 없는 변수

- 번호: 2
- 주제: 변수, 타입, 빈 값
- 하는 일: 한 번 정하면 바꾸지 않을 값을 만들고 두 배를 출력합니다.

## 출력

```text
6
```

## Python

```python
from typing import Final

limit: Final = 3
print(limit * 2)
```

- 핵심: `limit: Final = 3`
- 없음: 다시 넣는 것을 막는 문법이 없습니다. `Final`은 타입 검사 도구에게 알리는 표시입니다.

## JavaScript

```javascript
const limit = 3;
console.log(limit * 2);
```

- 핵심: `const limit = 3;`
- 가릴 곳: `const`

## Kotlin

```kotlin
fun main() {
    val limit = 3
    println(limit * 2)
}
```

- 핵심: `val limit = 3`
- 가릴 곳: `val`

## Go

```go
package main

import "fmt"

func main() {
	const limit = 3
	fmt.Println(limit * 2)
}
```

- 핵심: `const limit = 3`
- 가릴 곳: `const`

## Dart

```dart
void main() {
  final limit = 3;
  print(limit * 2);
}
```

- 핵심: `final limit = 3;`
- 가릴 곳: `final`

## 눈여겨볼 차이

- **막는 때:** Kotlin, Go, Dart는 다시 넣는 코드를 실행 전에 막습니다. JavaScript는 그 줄을 실행할 때 `TypeError`가 납니다. Python의 `Final`은 표시일 뿐이라 실행은 되고, 타입 검사 도구가 알려 줍니다.
- **Go의 `const`:** 숫자, 문자열, 참·거짓 같은 단순한 값에만 씁니다. 목록이나 사전은 `const`로 만들 수 없습니다.
- **목록의 내용:** JavaScript의 `const`, Kotlin의 `val`, Dart의 `final`은 이름에 다른 값을 넣는 것만 막습니다. 바꿀 수 있는 목록을 담으면 내용은 바뀝니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `final`
- 보기: `val`
- 보기: `Final`

### 빈칸 Kotlin

- 보기: `const`
- 보기: `final`
- 보기: `let`

### 없는 언어

- 물음: 다시 넣는 것을 언어가 막아 주지 않는 언어는?

### 출력 JavaScript

```javascript
const a = [1, 2];
a.push(3);
console.log(a.length);
```

- 답: `3`
- 보기: `2`
- 보기: `오류`
- 보기: `undefined`
- 풀이: `const`는 이름에 다른 값을 넣는 것만 막습니다. 배열의 내용은 바뀝니다.
