# 값에 따라 나누기

- 번호: 12
- 주제: 함수와 흐름
- 하는 일: 원소 기호를 품목 이름으로 바꾸고, 모르면 ‘모름’을 돌려줍니다.

## 출력

```text
니켈
모름
```

## Python

```python
def name_of(code):
    match code:
        case "Ni":
            return "니켈"
        case "Li":
            return "리튬"
        case _:
            return "모름"

print(name_of("Ni"))
print(name_of("Xx"))
```

- 핵심: `match code:`

## JavaScript

```javascript
function nameOf(code) {
  switch (code) {
    case "Ni":
      return "니켈";
    case "Li":
      return "리튬";
    default:
      return "모름";
  }
}

console.log(nameOf("Ni"));
console.log(nameOf("Xx"));
```

- 핵심: `switch (code) {`
- 가릴 곳: `switch`

## Kotlin

```kotlin
fun nameOf(code: String): String =
    when (code) {
        "Ni" -> "니켈"
        "Li" -> "리튬"
        else -> "모름"
    }

fun main() {
    println(nameOf("Ni"))
    println(nameOf("Xx"))
}
```

- 핵심: `when (code) {`
- 가릴 곳: `when`

## Go

```go
package main

import "fmt"

func nameOf(code string) string {
	switch code {
	case "Ni":
		return "니켈"
	case "Li":
		return "리튬"
	default:
		return "모름"
	}
}

func main() {
	fmt.Println(nameOf("Ni"))
	fmt.Println(nameOf("Xx"))
}
```

- 핵심: `switch code {`
- 가릴 곳: `switch code`

## Dart

```dart
String nameOf(String code) =>
    switch (code) {
      "Ni" => "니켈",
      "Li" => "리튬",
      _ => "모름",
    };

void main() {
  print(nameOf("Ni"));
  print(nameOf("Xx"));
}
```

- 핵심: `switch (code) {`
- 가릴 곳: `switch`

## 눈여겨볼 차이

- **값이 되는 문법:** Kotlin의 `when`과 Dart의 `switch`는 그 자체가 값이라서 `=`나 `=>` 뒤에 바로 놓을 수 있습니다.
- **나머지를 받는 말:** Python은 `case _`, JavaScript와 Go는 `default`, Kotlin은 `else`, Dart는 `_`입니다.
- **멈추는 방식:** JavaScript는 `break`나 `return`이 없으면 다음 `case`까지 이어서 실행합니다. Go는 한 `case`만 실행하고 끝납니다.

## 퀴즈

### 빈칸 Dart

- 보기: `when`
- 보기: `match`
- 보기: `case`

### 빈칸 Kotlin

- 보기: `switch`
- 보기: `match`
- 보기: `case`

### 출력 JavaScript

```javascript
let s = "";
switch (1) {
  case 1: s += "a";
  case 2: s += "b";
}
console.log(s);
```

- 답: `ab`
- 보기: `a`
- 보기: `b`
- 보기: `오류`
- 풀이: `break`가 없으면 다음 `case`까지 이어서 실행합니다.
