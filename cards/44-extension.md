# 이미 있는 타입에 기능 더하기

- 번호: 44
- 주제: 클래스와 구조체
- 하는 일: 정수에 ‘원’을 붙이는 기능을 만들어 씁니다.

## 출력

```text
15원
```

## Python

```python
def won(n):
    return f"{n}원"

print(won(15))
```

- 핵심: `print(won(15))`
- 없음: 정수 같은 기본 타입에는 메서드를 더할 수 없습니다. 보통 함수로 만듭니다.

## JavaScript

```javascript
const won = (n) => `${n}원`;

console.log(won(15));
```

- 핵심: `console.log(won(15));`
- 가릴 곳: `won(15)`
- 없음: 안전하게 더하는 문법이 없습니다. `prototype`을 고치면 되지만 모든 코드에 영향을 주므로, 보통 함수로 만듭니다.

## Kotlin

```kotlin
fun Int.won() = "${this}원"

fun main() {
    println(15.won())
}
```

- 핵심: `fun Int.won() = "${this}원"`
- 가릴 곳: `Int.won()`

## Go

```go
package main

import "fmt"

type Won int

func (w Won) Text() string {
	return fmt.Sprintf("%d원", int(w))
}

func main() {
	fmt.Println(Won(15).Text())
}
```

- 핵심: `func (w Won) Text() string {`
- 가릴 곳: `(w Won) Text()`
- 없음: 남이 만든 타입에는 메서드를 더할 수 없습니다. 새 이름의 타입을 만들어 거기에 붙입니다.

## Dart

```dart
extension Won on int {
  String won() => "$this원";
}

void main() {
  print(15.won());
}
```

- 핵심: `extension Won on int {`
- 가릴 곳: `on int`

## 눈여겨볼 차이

- **Kotlin과 Dart의 확장:** 원래 타입은 바뀌지 않습니다. 확장을 불러온 파일에서만 메서드처럼 쓸 수 있습니다.
- **`this`:** 확장 안에서 `this`는 점 앞에 있는 값, 여기서는 `15`입니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `won(this Int)`
- 보기: `extend Int.won()`
- 보기: `won.Int()`

### 빈칸 Dart

- 보기: `for int`
- 보기: `of int`
- 보기: `: int`

### 출력 Python

```python
int.won = lambda n: f"{n}원"
print((15).won())
```

- 답: `오류`
- 보기: `15`
- 보기: `None`
- 보기: `15원`
- 풀이: 기본 타입 `int`에는 새 메서드를 넣을 수 없어 `TypeError`가 납니다.
