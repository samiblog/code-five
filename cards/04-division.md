# 나눗셈과 몫

- 번호: 4
- 주제: 변수, 타입, 빈 값
- 하는 일: 7을 2로 나눈 값과, 소수점 아래를 버린 몫을 구합니다.

## 출력

```text
3.5
3
```

## Python

```python
total = 7
n = 2
print(total / n)
print(total // n)
```

- 핵심: `print(total // n)`

## JavaScript

```javascript
const total = 7;
const n = 2;
console.log(total / n);
console.log(Math.trunc(total / n));
```

- 핵심: `console.log(Math.trunc(total / n));`
- 가릴 곳: `Math.trunc`

## Kotlin

```kotlin
fun main() {
    val total = 7
    val n = 2
    println(total.toDouble() / n)
    println(total / n)
}
```

- 핵심: `println(total / n)`
- 가릴 곳: `total / n`

## Go

```go
package main

import "fmt"

func main() {
	total := 7
	n := 2
	avg := float64(total) / float64(n)
	fmt.Println(avg)
	fmt.Println(total / n)
}
```

- 핵심: `fmt.Println(total / n)`
- 가릴 곳: `total / n`

## Dart

```dart
void main() {
  final total = 7;
  final n = 2;
  print(total / n);
  print(total ~/ n);
}
```

- 핵심: `print(total ~/ n);`
- 가릴 곳: `~/`

## 눈여겨볼 차이

- **같은 `/`, 다른 결과:** Kotlin과 Go는 정수끼리 `/`로 나누면 몫만 남습니다. 소수까지 얻으려면 먼저 소수 타입으로 바꿉니다. Go는 양쪽을 모두 바꿔야 합니다.
- **몫 전용 기호:** Python은 `//`, Dart는 `~/`입니다. JavaScript에는 없어서 `Math.trunc`로 소수점 아래를 버립니다.
- **음수일 때:** `-7`을 `2`로 나눈 몫은 Python만 `-4`입니다. Python은 더 작은 정수로 내리고, 나머지 넷은 소수점 아래를 버려 `-3`이 됩니다.
