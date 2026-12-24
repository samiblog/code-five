# 쉼표와 소수 자리 맞추기

- 번호: 38
- 주제: 문자열 다루기
- 하는 일: 큰 수에 세 자리마다 쉼표를 찍고 소수 첫째 자리까지 보입니다.

## 출력

```text
1,234,567.9
```

## Python

```python
n = 1234567.891
print(f"{n:,.1f}")
```

- 핵심: `print(f"{n:,.1f}")`

## JavaScript

```javascript
const n = 1234567.891;
const s = n.toLocaleString("ko-KR", {
  maximumFractionDigits: 1,
});
console.log(s);
```

- 핵심: `maximumFractionDigits: 1,`
- 가릴 곳: `maximumFractionDigits: 1`

## Kotlin

```kotlin
fun main() {
    val n = 1234567.891
    println("%,.1f".format(n))
}
```

- 핵심: `println("%,.1f".format(n))`
- 가릴 곳: `%,.1f`

## Go

```go
package main

import "fmt"

func main() {
	n := 1234567.891
	s := fmt.Sprintf("%.1f", n)
	for i := len(s) - 5; i > 0; i -= 3 {
		s = s[:i] + "," + s[i:]
	}
	fmt.Println(s)
}
```

- 핵심: `s = s[:i] + "," + s[i:]`
- 가릴 곳: `s = s[:i] + "," + s[i:]`
- 없음: `fmt`에 세 자리 쉼표를 찍는 기능이 없습니다. 소수 자리만 맞추고 쉼표는 직접 넣습니다.

## Dart

```dart
void main() {
  final n = 1234567.891;
  var s = n.toStringAsFixed(1);
  for (var i = s.length - 5;
      i > 0; i -= 3) {
    s = s.replaceRange(i, i, ",");
  }
  print(s);
}
```

- 핵심: `s = s.replaceRange(i, i, ",");`
- 가릴 곳: `s = s.replaceRange(i, i, ",")`
- 없음: 기본 라이브러리에 세 자리 쉼표를 찍는 기능이 없습니다. 직접 넣거나 `intl` 꾸러미를 더해 씁니다.

## 눈여겨볼 차이

- **쉼표의 자리:** Python은 `:,.1f`, Kotlin은 `%,.1f`입니다. 점 앞의 쉼표가 세 자리 구분, `.1`이 소수 자리입니다.
- **JavaScript는 자리 수를 말로 적습니다:** 정해 주지 않으면 소수 셋째 자리까지 나옵니다.
- **직접 넣을 때:** 뒤에서 다섯 글자 앞이 첫 쉼표 자리입니다. 소수점과 소수 한 자리, 정수 세 자리를 건너뜁니다. 음수는 따로 살펴야 합니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `%.1f`
- 보기: `%.1,f`
- 보기: `%,.3f`

### 빈칸 JavaScript

- 보기: `fractionDigits: 1`
- 보기: `maximumFractionDigits: 2`
- 보기: `digits: 1`

### 출력 Python

```python
print(f"{1234.6:,.0f}")
```

- 답: `1,235`
- 보기: `1,234`
- 보기: `1234.6`
- 보기: `1,234.6`
- 풀이: `,`는 세 자리 쉼표, `.0f`는 소수 자리를 없애고 반올림하라는 뜻입니다.
