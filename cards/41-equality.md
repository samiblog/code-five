# 내용이 같은지 견주기

- 번호: 41
- 주제: 클래스와 구조체
- 하는 일: 따로 만든 두 묶음의 내용이 같으면 ‘같음’을 출력합니다.

## 출력

```text
같음
```

## Python

```python
from dataclasses import dataclass

@dataclass
class Item:
    name: str

a, b = Item("니켈"), Item("니켈")
print("같음" if a == b else "다름")
```

- 핵심: `print("같음" if a == b else "다름")`

## JavaScript

```javascript
const a = { name: "니켈" };
const b = { name: "니켈" };
const same = a.name === b.name;
console.log(same ? "같음" : "다름");
```

- 핵심: `const same = a.name === b.name;`
- 가릴 곳: `a.name === b.name`
- 없음: 객체의 내용을 견주는 연산자가 없습니다. 필드를 하나씩 견줍니다.

## Kotlin

```kotlin
data class Item(val name: String)

fun main() {
    val a = Item("니켈")
    val b = Item("니켈")
    val same = a == b
    println(if (same) "같음" else "다름")
}
```

- 핵심: `val same = a == b`
- 가릴 곳: `a == b`

## Go

```go
package main

import "fmt"

type Item struct{ Name string }

func main() {
	a, b := Item{"니켈"}, Item{"니켈"}
	if a == b {
		fmt.Println("같음")
	} else {
		fmt.Println("다름")
	}
}
```

- 핵심: `if a == b {`
- 가릴 곳: `a == b`

## Dart

```dart
void main() {
  final a = (name: "니켈");
  final b = (name: "니켈");
  final same = a == b;
  print(same ? "같음" : "다름");
}
```

- 핵심: `final same = a == b;`
- 가릴 곳: `a == b`

## 눈여겨볼 차이

- **JavaScript의 `===`:** 객체끼리는 같은 하나를 가리킬 때만 참입니다. 내용이 같아도 따로 만들었으면 거짓입니다.
- **Kotlin의 두 비교:** `==`는 내용을, `===`는 같은 하나인지를 봅니다.
- **Dart는 레코드와 클래스가 다릅니다:** 레코드는 `==`로 내용을 견줍니다. 클래스는 `==`를 직접 만들지 않으면 같은 하나인지만 봅니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `a === b`
- 보기: `a = b`
- 보기: `a.same(b)`

### 빈칸 Go

- 보기: `a === b`
- 보기: `a.Equals(b)`
- 보기: `a = b`

### 없는 언어

- 물음: 묶음의 내용이 같은지 연산자 하나로 견줄 수 없는 언어는?

### 출력 JavaScript

```javascript
console.log({ n: 1 } === { n: 1 });
```

- 답: `false`
- 보기: `true`
- 보기: `undefined`
- 보기: `오류`
- 풀이: 두 객체는 따로 만든 것이라, 내용이 같아도 `===`는 거짓입니다.
