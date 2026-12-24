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
