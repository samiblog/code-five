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

### 자세히

- **읽는 법:** `int(text)`는 글을 정수로, `str(n)`은 숫자를 글로 바꾼 새 값을 돌려줍니다. 원래 `text`는 그대로 글입니다.
- **소수를 정수로:** `int(15.9)`는 소수점 아래를 버려 15가 됩니다. 반올림이 아닙니다. 반올림은 `round`를 씁니다.
- **문장에 넣을 때:** 보통 `str` 대신 `f"값: {n}"`을 씁니다. `print("값:", n)`처럼 쉼표로 넘기면 바꾸지 않아도 됩니다.
- **참·거짓은 조심:** `bool("False")`는 참입니다. 빈 글이 아니기 때문입니다. 글을 참·거짓으로 바꾸려면 `text == "True"`처럼 견줍니다.
- **글자에 곱하기:** `"105" * 2`는 오류 없이 `"105105"`가 됩니다. 입력을 숫자로 바꾸는 일을 잊으면 이렇게 드러납니다.

```python
print(int(15.9), int("-7"))
print("105" * 2)
print(bool("False"), "False" == "True")
```

```text
15 -7
105105
True False
```

## JavaScript

```javascript
const text = "105";
const n = Number(text) + 1;
console.log(n);
console.log("값: " + n);
```

- 핵심: `const n = Number(text) + 1;`
- 가릴 곳: `Number(text)`

### 자세히

- **읽는 법:** `Number(text)`가 글자 `"105"`를 숫자로 바꿉니다. 그래야 `+ 1`이 이어 붙이기가 아니라 더하기가 됩니다. 마지막 줄의 `+`는 한쪽이 글이라 이어 붙입니다.
- **글로 바꾸기:** `String(105)`나 `(105).toString()`을 씁니다. 백틱 안에 `${n}`으로 넣어도 됩니다.
- **더하기만 다릅니다:** `"105" - 1`은 `104`입니다. 빼기, 곱하기, 나누기는 글을 숫자로 바꿔 계산하고, 더하기만 이어 붙이기를 먼저 합니다. 기대지 말고 직접 바꿉니다.
- **참거짓으로:** `Boolean(v)`나 `!!v`를 씁니다. 글자 `"false"`는 비어 있지 않으므로 참입니다.

```javascript
console.log("105" + 1, "105" - 1);
console.log(1 + 2 + "톤", "톤" + 1 + 2);
console.log(String(105).length);
console.log(Boolean("false"));
```

```text
1051 104
3톤 톤12
3
true
```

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

### 자세히

- **읽는 법:** `text.toInt()`가 `"105"`를 정수 `105`로 바꾸고, 거기에 `1`을 더합니다. 못 바꾸는 글이면 `NumberFormatException`이 납니다. `"값: " + n`은 왼쪽이 문자열이라 `n`을 글로 바꿔 붙입니다.
- **왼쪽이 숫자면 안 됩니다:** `n + "원"`은 오류입니다. `"${n}원"`이나 `n.toString() + "원"`으로 적습니다. 보통은 템플릿을 씁니다.
- **숫자끼리도 저절로 바뀌지 않습니다:** `Int` 변수를 `Long`이나 `Double` 변수에 바로 넣을 수 없습니다. `n.toLong()`, `n.toDouble()`로 바꿉니다. 다만 `n + 0.5`처럼 계산할 때는 섞어도 됩니다.
- **소수를 정수로:** `15.9.toInt()`는 소수점 아래를 버려 `15`입니다. 반올림은 `kotlin.math`의 `roundToInt()`를 씁니다.
- **글자 하나:** `'7'`은 `Char`입니다. 숫자 7로 쓰려면 `'7'.digitToInt()`라고 합니다.

```kotlin
fun main() {
    val n = 15
    val big: Long = n.toLong()
    println(big * 1_000_000_000)
    println(n + 0.5)
    println(15.9.toInt())
    println("${n}원")
    println('7'.digitToInt())
}
```

```text
15000000000
15.5
15
15원
7
```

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

### 자세히

- **읽는 법:** `Atoi`는 글자를 정수로, `Itoa`는 정수를 글자로 바꿉니다. `strconv`는 문자열과 다른 타입을 바꿔 주는 꾸러미입니다.
- **`string(65)`은 함정:** 정수를 `string(…)`으로 감싸면 숫자 글자가 아니라 그 번호의 문자가 나옵니다. `string(rune(65))`은 `A`입니다. 숫자를 글로 만들 때는 `Itoa`나 `Sprintf`를 씁니다.
- **숫자끼리 바꾸기:** `float64(n)`, `int(f)`처럼 타입 이름을 함수처럼 부릅니다. 소수 변수를 `int(price)`로 바꾸면 반올림하지 않고 소수점 아래를 버립니다.
- **소수를 글로:** `strconv.FormatFloat`가 있지만 인자가 많습니다. 보통은 `fmt.Sprintf("%.1f", f)`가 쉽습니다.
- **`_`로 버린 대가:** 숫자가 아닌 글이면 `n`은 0입니다. 오류를 버리면 자료의 오타가 가격 0으로 섞여 들어갑니다.

```go
import "strconv"

func main() {
	price := 15.9
	fmt.Println(int(price))
	fmt.Println(string(rune(65)))
	fmt.Println(strconv.Itoa(65))

	n, err := strconv.Atoi("15.9")
	fmt.Println(n, err != nil)
}
```

```text
15
A
65
0 true
```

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

### 자세히

- **읽는 법:** `int.parse(text)`는 글을 정수로 읽습니다. 읽지 못하면 오류를 던집니다. `n.toString()`은 숫자를 글로 바꾸고, `+`는 글끼리 잇습니다.
- **끼워 넣기가 더 쉽습니다:** `"값: $n"`처럼 적으면 `toString()`을 부르지 않아도 됩니다. 보통 이렇게 씁니다.
- **소수 자리 정하기:** `toStringAsFixed(2)`는 소수 둘째 자리까지 반올림한 글을 줍니다. 결과는 숫자가 아니라 글입니다.
- **정수와 소수 사이:** `n.toDouble()`은 소수로, `x.toInt()`는 소수점 아래를 버린 정수로 바꿉니다. `int`는 `double` 변수에 저절로 들어가지 않으므로 직접 바꿉니다. `double x = 3;`처럼 숫자를 바로 적을 때만 됩니다.

```dart
void main() {
  final n = 105;
  double x = n.toDouble();
  print(x);
  print("값: $n");
  print((x / 4).toStringAsFixed(1));
  print(26.9.toInt());
}
```

```text
105.0
값: 105
26.3
26
```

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
