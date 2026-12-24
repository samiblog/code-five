# 두 값 맞바꾸기

- 번호: 22
- 주제: 변수, 타입, 빈 값
- 하는 일: 두 변수에 든 값을 서로 바꿉니다.

## 출력

```text
98 105
```

## Python

```python
a = 105
b = 98
a, b = b, a
print(a, b)
```

- 핵심: `a, b = b, a`

## JavaScript

```javascript
let a = 105;
let b = 98;
[a, b] = [b, a];
console.log(a, b);
```

- 핵심: `[a, b] = [b, a];`
- 가릴 곳: `[b, a]`

## Kotlin

```kotlin
fun main() {
    var a = 105
    var b = 98
    a = b.also { b = a }
    println("$a $b")
}
```

- 핵심: `a = b.also { b = a }`
- 가릴 곳: `b.also { b = a }`
- 없음: 이미 있는 변수 둘에 한꺼번에 넣는 문법이 없습니다. `also`로 옛 값을 붙들어 두고 바꿉니다.

## Go

```go
package main

import "fmt"

func main() {
	a := 105
	b := 98
	a, b = b, a
	fmt.Println(a, b)
}
```

- 핵심: `a, b = b, a`
- 가릴 곳: `b, a`

## Dart

```dart
void main() {
  var a = 105;
  var b = 98;
  (a, b) = (b, a);
  print("$a $b");
}
```

- 핵심: `(a, b) = (b, a);`
- 가릴 곳: `(b, a)`

## 눈여겨볼 차이

- **묶는 괄호:** Python과 Go는 괄호 없이, JavaScript는 `[ ]`, Dart는 `( )`로 묶습니다.
- **Kotlin의 `also`:** `b`의 옛 값을 먼저 꺼내 두고 중괄호 안에서 `b`를 바꾼 뒤, 꺼내 둔 옛 값을 돌려줍니다. 임시 변수를 하나 만들어도 됩니다.
- **JavaScript의 세미콜론:** `[`로 시작하는 줄은 앞줄에 세미콜론이 없으면 앞줄에 이어진 코드로 읽힙니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `b, a`
- 보기: `(b, a)`
- 보기: `{b, a}`

### 빈칸 Dart

- 보기: `[b, a]`
- 보기: `b, a`
- 보기: `{b, a}`

### 없는 언어

- 물음: 이미 있는 변수 둘을 한 줄 대입으로 맞바꿀 수 없는 언어는?

### 출력 Python

```python
a, b = 1, 2
a, b = b, a
print(a, b)
```

- 답: `2 1`
- 보기: `1 2`
- 보기: `2 2`
- 보기: `1 1`
- 풀이: 오른쪽의 두 값을 먼저 모두 읽은 다음에 왼쪽에 넣습니다.
