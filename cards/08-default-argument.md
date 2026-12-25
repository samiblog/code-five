# 기본값이 있는 인자

- 번호: 8
- 주제: 함수와 흐름
- 하는 일: 단위를 적지 않으면 ‘달러’를 붙입니다.

## 출력

```text
105달러
105원
```

## Python

```python
def quote(price, unit="달러"):
    print(f"{price}{unit}")

quote(105)
quote(105, unit="원")
```

- 핵심: `def quote(price, unit="달러"):`

### 자세히

- **읽는 법:** 인자 목록의 `unit="달러"`에서 `=` 뒤가 기본값입니다. 부를 때 빼면 이 값이 들어갑니다.
- **순서:** 기본값이 있는 인자는 없는 인자 뒤에 둡니다. `def quote(unit="달러", price)`는 실행 전에 오류가 납니다.
- **기본값은 한 번만 만듭니다:** `def`를 읽을 때 만들고 계속 같은 것을 씁니다. 기본값을 `[]`로 두면 앞에서 부를 때 넣은 것이 남아 있습니다.
- **목록은 `None`으로:** 기본값을 `None`으로 두고, 안에서 `if items is None: items = []`로 새로 만듭니다.

```python
def bad(x, items=[]):
    items.append(x)
    return items

def good(x, items=None):
    if items is None:
        items = []
    items.append(x)
    return items

print(bad("니켈"), bad("리튬"))
print(good("니켈"), good("리튬"))
```

```text
['니켈', '리튬'] ['니켈', '리튬']
['니켈'] ['리튬']
```

## JavaScript

```javascript
function quote(price, unit = "달러") {
  console.log(`${price}${unit}`);
}

quote(105);
quote(105, "원");
```

- 핵심: `function quote(price, unit = "달러") {`
- 가릴 곳: `unit = "달러"`

### 자세히

- **읽는 법:** `unit = "달러"`는 부르는 쪽이 둘째 값을 넘기지 않으면 `"달러"`를 쓰라는 뜻입니다. `quote(105)`에는 둘째 값이 없으므로 달러가 붙습니다.
- **`undefined`일 때만:** 기본값은 값이 빠졌거나 `undefined`일 때 들어갑니다. `null`이나 빈 문자열을 넘기면 그 값을 그대로 씁니다.
- **부를 때마다 계산합니다:** `list = []`처럼 적으면 부를 때마다 새 배열이 생깁니다. Python과 달리 앞에서 부를 때 넣은 값이 남지 않습니다.
- **자리:** 기본값이 있는 인자는 뒤쪽에 둡니다. 앞에 두면 그것만 빼고 부를 방법이 없어 `undefined`를 직접 넘겨야 합니다.

```javascript
function add(name, list = []) {
  list.push(name);
  return list.length;
}
console.log(add("니켈"), add("리튬"));

const unit = (u = "달러") => u;
console.log(unit(undefined), unit(null));
```

```text
1 1
달러 null
```

## Kotlin

```kotlin
fun quote(
    price: Int,
    unit: String = "달러",
) {
    println("$price$unit")
}

fun main() {
    quote(105)
    quote(105, unit = "원")
}
```

- 핵심: `unit: String = "달러",`
- 가릴 곳: `= "달러"`

### 자세히

- **읽는 법:** `unit: String = "달러"`는 `unit`을 넘기지 않으면 `"달러"`를 쓰라는 뜻입니다. `price`에는 기본값이 없으니 꼭 넘겨야 합니다. 끝의 쉼표는 있어도 되고, 줄을 더할 때 편해서 흔히 둡니다.
- **부를 때마다 새로 만듭니다:** 기본값은 함수를 부를 때 계산합니다. 그래서 `mutableListOf()`를 기본값으로 두어도 앞에서 부른 것과 섞이지 않습니다.
- **앞의 인자를 쓸 수 있습니다:** 기본값 안에서 왼쪽에 있는 인자를 읽을 수 있습니다. `tax: Int = price / 10`처럼 씁니다.
- **가운데를 건너뛸 때:** 기본값이 여럿이면 바꾸고 싶은 것에만 이름을 붙입니다. 같은 이름의 함수를 여러 개 만들지 않아도 됩니다.

```kotlin
fun bill(
    price: Int,
    count: Int = 1,
    fee: Int = price / 10,
) = price * count + fee

fun main() {
    println(bill(100))
    println(bill(100, 3))
    println(bill(100, fee = 0))
}
```

```text
110
310
100
```

## Go

```go
package main

import "fmt"

func quote(price int, unit string) {
	if unit == "" {
		unit = "달러"
	}
	fmt.Printf("%d%s\n", price, unit)
}

func main() {
	quote(105, "")
	quote(105, "원")
}
```

- 핵심: `if unit == "" {`
- 가릴 곳: `unit == ""`
- 없음: 기본값을 적을 수 없습니다. 빈 값을 넘기기로 정해 두고, 함수 안에서 채웁니다.

### 자세히

- **읽는 법:** 부르는 쪽은 `quote(105, "")`처럼 자리를 꼭 채웁니다. 함수는 `unit`이 비었는지 보고 ‘달러’를 넣습니다. 인자도 변수라 함수 안에서 바꿀 수 있고, 부른 쪽은 바뀌지 않습니다.
- **함수를 둘로 나누기:** 기본값이 하나면 가장 읽기 쉽습니다. `Quote(105)`와 `QuoteIn(105, "원")`을 만들고, 앞의 것이 뒤의 것을 부르게 합니다. 이름이 같고 인자만 다른 함수는 둘 수 없어서 이름을 바꿉니다.
- **선택할 것이 많으면 구조체:** `Options` 구조체를 받으면 부르는 쪽은 바꿀 것만 이름을 붙여 적습니다. 적지 않은 필드는 제로 값이 되고, 함수가 그것을 기본값으로 바꿉니다.
- **조심할 것:** 0이나 빈 문자열이 진짜 값일 수 있으면 ‘안 적음’과 구별되지 않습니다. 그래서 제로 값이 그대로 알맞은 기본값이 되게 이름을 짓습니다. `Wrap bool`보다 `NoWrap bool`이 나을 때가 있습니다.
- **왜 없을까:** 부르는 줄만 보고도 무엇이 넘어가는지 모두 보이게 하려는 선택입니다. 인자가 자꾸 늘면 나눠 보라는 신호로도 읽습니다.

```go
type Options struct {
	Unit   string
	Digits int
}

func quote(p float64, o Options) string {
	if o.Unit == "" {
		o.Unit = "달러"
	}
	return fmt.Sprintf("%.*f%s",
		o.Digits, p, o.Unit)
}

func main() {
	fmt.Println(quote(105.4, Options{}))
	o := Options{Digits: 1}
	fmt.Println(quote(105.4, o))
}
```

```text
105달러
105.4달러
```

## Dart

```dart
void quote(
  int price, {
  String unit = "달러",
}) {
  print("$price$unit");
}

void main() {
  quote(105);
  quote(105, unit: "원");
}
```

- 핵심: `String unit = "달러",`
- 가릴 곳: `= "달러"`

### 자세히

- **읽는 법:** 괄호 안의 `{ }`는 이름을 붙여 넘기는 인자를 모은 곳입니다. `String unit = "달러"`는 넘기지 않으면 `"달러"`를 쓰라는 뜻입니다. 부를 때는 `unit: "원"`으로 적습니다.
- **이름 없는 기본값:** 대괄호 `[ ]`로 묶으면 순서대로 넘기면서 빼도 되는 인자가 됩니다. `void quote(int price, [String unit = "달러"])`는 `quote(105, "원")`으로 부릅니다.
- **둘을 섞지는 못합니다:** 한 함수에서 `{ }`와 `[ ]`를 함께 쓸 수 없습니다. 둘 다 꼭 받는 인자보다 뒤에 적습니다.
- **기본값은 상수만:** 기본값에는 `const`가 되는 값만 적을 수 있습니다. 목록이면 `const []`로 적습니다. 실행할 때 정할 값이면 `null`을 받아 안에서 채웁니다.
- **기본값을 빼려면:** `{String? unit}`처럼 물음표를 붙입니다. 넘기지 않으면 `null`이 들어옵니다.

```dart
void quote(int price, [String u = "달러"]) {
  print("$price$u");
}

void note(int price, {String? memo}) {
  print("$price ${memo ?? "메모 없음"}");
}

void main() {
  quote(105, "원");
  note(105);
}
```

```text
105원
105 메모 없음
```

## 눈여겨볼 차이

- **Go에는 기본값이 없습니다:** 부르는 쪽이 모든 값을 넘겨야 합니다. 여기서는 빈 문자열을 받으면 함수 안에서 채웁니다.
- **이름을 붙여 부르기:** Python과 Kotlin은 `unit = "원"`처럼 `=`로, Dart는 `unit: "원"`처럼 `:`로 씁니다. JavaScript와 Go는 순서대로만 넘깁니다.
- **Dart의 중괄호:** 인자 목록 안의 `{ }`로 묶인 인자는 이름을 붙여야만 넘길 수 있습니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `: "달러"`
- 보기: `?: "달러"`
- 보기: `:= "달러"`

### 빈칸 Dart

- 보기: `: "달러"`
- 보기: `?? "달러"`
- 보기: `:= "달러"`

### 없는 언어

- 물음: 함수 인자에 기본값을 적을 수 없는 언어는?

### 출력 Python

```python
def add(items=[]):
    items.append(1)
    return len(items)

add()
print(add())
```

- 답: `2`
- 보기: `1`
- 보기: `0`
- 보기: `오류`
- 풀이: 기본값으로 둔 목록은 한 번만 만들어져 부를 때마다 같은 목록을 씁니다. Python에서 자주 걸리는 함정입니다.
