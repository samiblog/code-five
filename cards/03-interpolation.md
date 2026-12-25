# 문자열에 값 넣기

- 번호: 3
- 주제: 변수, 타입, 빈 값
- 하는 일: 품목 이름과 가격을 한 문장으로 만듭니다.

## 출력

```text
니켈: 15.5달러
```

## Python

```python
name = "니켈"
price = 15.5
print(f"{name}: {price}달러")
```

- 핵심: `print(f"{name}: {price}달러")`

### 자세히

- **읽는 법:** 따옴표 앞의 `f`가 ‘중괄호 안을 계산해 넣으라’는 표시입니다. `f`를 빼면 `{name}`이 글자 그대로 나옵니다.
- **식도 됩니다:** `{price * 2}`나 `{name.upper()}`처럼 계산과 함수 부르기를 바로 적습니다. 길어지면 먼저 변수에 담는 편이 읽기 쉽습니다.
- **모양 정하기:** 콜론 뒤에 모양을 적습니다. `{price:.2f}`는 소수 둘째 자리까지, `{rate:.1%}`는 백분율입니다. `{name:>6}`은 여섯 칸에 오른쪽으로 맞춥니다.
- **값 살피기:** `{price=}`처럼 등호를 붙이면 이름과 값이 함께 나옵니다. 코드를 고치며 값을 확인할 때 편합니다.
- **중괄호를 글자로:** `{{`와 `}}`처럼 두 번 적습니다.

```python
price = 15.5
rate = 0.034
print(f"{price=}")
print(f"{price:.2f}달러, {rate:.1%}")
print(f"{{품목}} {'니켈'}")
```

```text
price=15.5
15.50달러, 3.4%
{품목} 니켈
```

## JavaScript

```javascript
const name = "니켈";
const price = 15.5;
console.log(`${name}: ${price}달러`);
```

- 핵심: `` console.log(`${name}: ${price}달러`); ``
- 가릴 곳: `${name}: ${price}`

### 자세히

- **읽는 법:** 백틱은 보통 자판에서 숫자 1 왼쪽에 있습니다. 백틱으로 감싼 글 안에서 `${`와 `}` 사이는 코드로 계산하고, 나온 값을 글로 바꿔 끼웁니다.
- **식도 들어갑니다:** `${price * 2}`나 `${name.length}`처럼 계산이나 메서드 호출을 바로 적습니다. 길어지면 먼저 변수에 담는 편이 읽기 쉽습니다.
- **따옴표에서는 안 됩니다:** `"${name}"`처럼 큰따옴표로 감싸면 `${name}`이 글자 그대로 나옵니다. 오류가 나지 않으니 눈으로 확인합니다.
- **소수 자리 맞추기:** `${price.toFixed(2)}`처럼 적으면 소수 둘째 자리까지 나옵니다. `toFixed`는 숫자가 아니라 글을 돌려줍니다.

```javascript
const price = 15.5;
console.log(`두 배 ${price * 2}`);
console.log(`둘째 ${price.toFixed(2)}`);
console.log("따옴표 ${price}");
```

```text
두 배 31
둘째 15.50
따옴표 ${price}
```

## Kotlin

```kotlin
fun main() {
    val name = "니켈"
    val price = 15.5
    println("$name: ${price}달러")
}
```

- 핵심: `println("$name: ${price}달러")`
- 가릴 곳: `$name: ${price}`

### 자세히

- **읽는 법:** 큰따옴표 안의 `$name`은 변수 `name`의 값으로 바뀝니다. `${price}`도 같은 일을 하고, 중괄호가 어디까지가 이름인지 알려 줍니다. 이렇게 값을 끼운 문자열을 템플릿이라고 합니다.
- **중괄호 안에는 식이 들어갑니다:** `${price * 2}`나 `${name.length}`처럼 계산과 함수 부르기를 적을 수 있습니다. 점을 찍어 들어갈 때 중괄호를 빼면 `$name` 뒤에 `.length`라는 글자가 그대로 붙습니다.
- **`$`를 글자로 쓰기:** `\$`라고 적습니다. `"\$15"`는 `$15`가 됩니다.
- **소수 자리는 따로 맞춥니다:** 템플릿에는 자리를 정하는 기능이 없습니다. `"%.2f".format(price)`로 글을 만들어 끼웁니다.

```kotlin
fun main() {
    val name = "nickel"
    val price = 15.5
    println("$name.length")
    println("${name.length}")
    println("\$${price * 2}")
    println("${"%.2f".format(price)}달러")
}
```

```text
nickel.length
6
$31.0
15.50달러
```

## Go

```go
package main

import "fmt"

func main() {
	name := "니켈"
	price := 15.5
	fmt.Printf("%s: %.1f달러\n",
		name, price)
}
```

- 핵심: `fmt.Printf("%s: %.1f달러\n",`
- 가릴 곳: `%s: %.1f`
- 없음: 문자열 안에 변수를 바로 넣는 문법이 없습니다. `Printf`에 자리 표시를 적고 값을 따로 넘깁니다.

### 자세히

- **읽는 법:** `Printf`의 첫 인자는 틀입니다. `%s` 자리에 `name`이, `%.1f` 자리에 `price`가 차례로 들어갑니다. 끝의 `\n`은 줄바꿈입니다.
- **자주 쓰는 자리 표시:** `%d`는 정수, `%s`는 문자열, `%.2f`는 소수 둘째 자리까지, `%t`는 참·거짓입니다. `%v`는 무엇이든 기본 모양으로 보여 줍니다. 퍼센트 기호 자체는 `%%`로 적습니다.
- **살펴볼 때 좋은 것:** `%T`는 타입 이름, `%q`는 따옴표로 감싼 글, `%+v`는 필드 이름까지 붙인 구조체입니다. 값이 이상할 때 찍어 보기 좋습니다.
- **출력하지 않고 문자열로:** `fmt.Sprintf`는 같은 틀로 문자열을 만들어 돌려줍니다. 변수에 담거나 다른 함수에 넘길 때 씁니다.
- **짝이 안 맞으면:** 실행은 되고 글 안에 `%!d(string=니켈)` 같은 표시가 섞여 나옵니다. `go vet`이라는 검사 도구가 미리 찾아 줍니다.

```go
func main() {
	rate := 3.456
	s := fmt.Sprintf("%.1f%%", rate)
	fmt.Println(s)
	fmt.Printf("%T %q\n", rate, s)
	fmt.Printf("%d\n", "니켈")
}
```

```text
3.5%
float64 "3.5%"
%!d(string=니켈)
```

## Dart

```dart
void main() {
  final name = "니켈";
  final price = 15.5;
  print("$name: ${price}달러");
}
```

- 핵심: `print("$name: ${price}달러");`
- 가릴 곳: `$name: ${price}`

### 자세히

- **읽는 법:** 문자열 안의 `$name`은 변수 `name`의 값으로 바뀝니다. `${price}`는 중괄호 안을 계산한 값으로 바뀝니다.
- **중괄호가 필요한 때:** 이름 하나면 `$name`으로 충분합니다. `item.price`처럼 점이 있거나 계산을 넣으면 `${ }`로 감쌉니다. `$item.price`라고 쓰면 `item`만 바뀌고 `.price`는 글자로 남습니다.
- **한글이 붙어도 됩니다:** Dart의 이름에는 한글을 쓸 수 없어서 `$price달러`도 뜻대로 나옵니다. 영문이나 숫자, 밑줄이 바로 붙을 때는 중괄호로 끊어 줍니다.
- **달러 글자 그대로:** `$`를 그대로 보이려면 앞에 역슬래시를 붙여 `\$`로 적습니다. 따옴표 앞에 `r`을 붙인 `r"$5"`도 됩니다.

```dart
void main() {
  final name = "nickel";
  final price = 15.5;
  print("$name 길이 ${name.length}");
  print("${name}_lme");
  print("\$${price * 2}");
}
```

```text
nickel 길이 6
nickel_lme
$31.0
```

## 눈여겨볼 차이

- **감싸는 기호:** Python은 따옴표 앞에 `f`를 붙이고 `{}`를 씁니다. JavaScript는 따옴표 대신 백틱으로 감싸고 `${}`를 씁니다. Kotlin과 Dart는 보통 따옴표 안에 바로 `$`를 씁니다.
- **Kotlin의 중괄호:** `$price달러`라고 쓰면 `price달러`라는 이름을 찾다가 오류가 납니다. 한글이 바로 붙을 때는 `${price}`로 감쌉니다.
- **Go의 자리 표시:** `%s`는 문자열, `%.1f`는 소수 첫째 자리까지의 숫자가 들어갈 자리입니다. `Printf`는 줄을 바꾸지 않아서 `\n`을 직접 씁니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `{name}: {price}`
- 보기: `%s: %s`
- 보기: `#{name}: #{price}`

### 빈칸 JavaScript

- 보기: `$name: $price`
- 보기: `{name}: {price}`
- 보기: `%s: %s`

### 없는 언어

- 물음: 문자열 안에 변수를 바로 넣는 문법이 없는 언어는?

### 출력 JavaScript

```javascript
console.log("${1 + 1}");
```

- 답: `${1 + 1}`
- 보기: `2`
- 보기: `1 + 1`
- 보기: `오류`
- 풀이: 백틱이 아니라 보통 따옴표로 감싸면 글자 그대로 나옵니다.
