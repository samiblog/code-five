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

### 자세히

- **읽는 법:** 콜론 뒤의 `,.1f`가 모양입니다. 쉼표는 세 자리 구분, `.1`은 소수 한 자리, `f`는 소수로 적으라는 뜻입니다. 반올림해서 보여 주고 원래 값은 바꾸지 않습니다.
- **정수에는:** `f"{n:,}"`만 적습니다. `d`를 붙인 `:,d`도 같습니다.
- **자주 쓰는 모양:** `.1%`는 100을 곱해 `%`를 붙입니다. `+.1f`는 양수에도 부호를 붙입니다. `>12,.0f`는 열두 칸에 오른쪽으로 맞춥니다.
- **모양을 변수로:** `f"{n:,.{digits}f}"`처럼 안에 중괄호를 한 번 더 써서 자리 수를 넣습니다.
- **결과는 글입니다:** 모양을 맞춘 뒤에는 셈을 할 수 없습니다. 계산을 다 하고 마지막에 바꿉니다.

```python
n = 1234567.891
print(f"{n:>14,.0f}|")
print(f"{0.0345:+.1%}  {-0.012:+.1%}")
digits = 2
print(f"{n:,.{digits}f}")
```

```text
     1,234,568|
+3.5%  -1.2%
1,234,567.89
```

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

### 자세히

- **읽는 법:** `toLocaleString`은 숫자를 나라 관습에 맞는 글로 바꿉니다. `"ko-KR"`이 한국 방식이라는 뜻이고, 뒤의 객체에 자세한 모양을 적습니다. 결과는 숫자가 아니라 글입니다.
- **소수 자리 고정:** `maximumFractionDigits`는 많아야 몇 자리인지입니다. `15`도 `15.0`으로 맞추려면 `minimumFractionDigits: 1`을 함께 적습니다.
- **돈으로 쓰기:** `style: "currency", currency: "KRW"`를 넣으면 앞에 `₩`가 붙고 원 단위로 반올림합니다.
- **여러 번 쓸 때:** `new Intl.NumberFormat("ko-KR", {...})`로 틀을 한 번 만들고 `format(n)`을 부릅니다. 같은 설정을 되풀이해 적지 않아도 됩니다.
- **쉼표가 필요 없으면:** `n.toFixed(1)`이 가장 짧습니다.

```javascript
const won = new Intl.NumberFormat("ko-KR", {
  style: "currency",
  currency: "KRW",
});
console.log(won.format(1234567.891));
const p = (0.0525).toLocaleString("ko-KR", {
  style: "percent",
  minimumFractionDigits: 1,
});
console.log(p);
```

```text
₩1,234,568
5.3%
```

## Kotlin

```kotlin
fun main() {
    val n = 1234567.891
    println("%,.1f".format(n))
}
```

- 핵심: `println("%,.1f".format(n))`
- 가릴 곳: `%,.1f`

### 자세히

- **읽는 법:** `"%,.1f"`는 숫자가 들어갈 모양입니다. `%`가 자리의 시작, `f`는 소수, `.1`은 소수 한 자리입니다. `.format(n)`이 그 자리에 `n`을 넣어 글로 돌려줍니다. 반올림도 해 줍니다.
- **타입과 글자가 맞아야 합니다:** 정수에는 `%d`, 소수에는 `%f`, 문자열에는 `%s`입니다. `Double`에 `%d`를 쓰면 실행 중에 예외가 납니다.
- **폭과 부호:** `%6.1f`는 여섯 칸에 맞춰 앞을 빈칸으로 채웁니다. `%03d`는 0으로 채웁니다. `%+.1f`는 양수에도 `+`를 붙여 등락률에 좋습니다. `%` 글자 자체는 `%%`로 적습니다.
- **나라마다 모양이 다릅니다:** `format`은 기기의 나라 설정을 따릅니다. 독일 설정이면 쉼표와 점이 바뀝니다. 파일에 적거나 다른 기계가 읽을 글이면 `String.format(Locale.US, …)`로 고정합니다.

```kotlin
import java.util.Locale

fun main() {
    println("%+.1f%%".format(2.345))
    println("[%6.1f]".format(98.0))
    println("%,d원".format(1234567))
    println(String.format(
        Locale.GERMANY, "%,.1f", 1234.5,
    ))
}
```

```text
+2.3%
[  98.0]
1,234,567원
1.234,5
```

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

### 자세히

- **읽는 법:** `Sprintf`로 `1234567.9`라는 글을 만든 뒤, 뒤에서부터 세 글자마다 `s[:i] + "," + s[i:]`로 앞부분과 뒷부분 사이에 쉼표를 끼웁니다. 숫자와 점은 한 글자가 한 바이트라 이렇게 잘라도 됩니다.
- **왜 뒤에서부터:** 앞에서부터 끼우면 뒤쪽 자리가 밀립니다. 뒤에서부터 넣으면 아직 손대지 않은 앞쪽 번호는 그대로입니다.
- **함수로 만들어 두기:** 음수까지 다루려면 부호를 떼어 두고 끼운 뒤 다시 붙입니다. 한 번 만들어 여러 곳에서 씁니다.
- **밖의 꾸러미:** Go 팀이 따로 내는 `golang.org/x/text/message`가 나라별 쉼표를 찍어 줍니다. 표준 라이브러리에 들어 있지 않아 모듈에 더해야 합니다.
- **자리 맞춤은 됩니다:** `%8.1f`는 전체를 여덟 칸으로 맞추고 오른쪽에 붙입니다. 숫자를 세로로 맞출 때 씁니다.

```go
func comma(n int) string {
	if n < 0 {
		return "-" + comma(-n)
	}
	if n < 1000 {
		return fmt.Sprint(n)
	}
	rest := fmt.Sprintf(",%03d", n%1000)
	return comma(n/1000) + rest
}

func main() {
	fmt.Println(comma(1234567), comma(-105))
	fmt.Printf("[%8.1f]\n", 105.5)
}
```

```text
1,234,567 -105
[   105.5]
```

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

### 자세히

- **읽는 법:** `toStringAsFixed(1)`은 소수 첫째 자리까지 반올림한 글 `1234567.9`를 줍니다. `replaceRange(i, i, ",")`는 `i`번 자리에 아무것도 지우지 않고 쉼표만 끼웁니다.
- **반복문의 뜻:** 뒤에서부터 세 칸씩 앞으로 가며 쉼표를 넣습니다. 앞에서부터 넣으면 글이 길어져 자리가 밀립니다.
- **정규식으로 한 줄에:** 정수 글이라면 `replaceAllMapped`로도 됩니다. ‘뒤에 숫자가 셋씩 남은 자리’를 찾아 쉼표를 붙입니다.
- **함수로 빼 두기:** 이런 코드는 이름을 붙여 한 곳에만 둡니다. 여러 나라의 표기가 필요하면 `intl` 꾸러미의 `NumberFormat`이 맞습니다.
- **다른 자리 맞춤:** `toStringAsPrecision(3)`은 유효 숫자 셋으로, `toStringAsExponential()`은 10의 거듭제곱 꼴로 적습니다.

```dart
String comma(int n) {
  final spot = RegExp(r"(\d)(?=(\d{3})+$)");
  return n.toString().replaceAllMapped(
    spot,
    (m) => "${m[1]},",
  );
}

void main() {
  print(comma(1234567));
  print(comma(-9800));
  print(1234.5.toStringAsPrecision(3));
}
```

```text
1,234,567
-9,800
1.23e+3
```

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
