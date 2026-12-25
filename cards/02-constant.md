# 바꿀 수 없는 변수

- 번호: 2
- 주제: 변수, 타입, 빈 값
- 하는 일: 한 번 정하면 바꾸지 않을 값을 만들고 두 배를 출력합니다.

## 출력

```text
6
```

## Python

```python
from typing import Final

limit: Final = 3
print(limit * 2)
```

- 핵심: `limit: Final = 3`
- 없음: 다시 넣는 것을 막는 문법이 없습니다. `Final`은 타입 검사 도구에게 알리는 표시입니다.

### 자세히

- **읽는 법:** `limit: Final = 3`에서 콜론 뒤의 `Final`은 이름에 붙인 표시입니다. 값은 `=` 뒤의 `3`입니다. 표시만 쓰려 해도 `typing`에서 불러와야 합니다.
- **타입까지 적기:** `limit: Final[int] = 3`처럼 대괄호 안에 타입을 적습니다. 빼면 검사 도구가 값을 보고 정합니다.
- **대문자 관례:** 표시 없이 `MAX_COUNT = 3`처럼 모두 대문자로 적는 방법이 더 흔합니다. 읽는 사람에게 바꾸지 말라고 알리는 약속입니다. 파일 맨 위에 모아 둡니다.
- **정말 바뀌지 않는 값:** 이름은 막지 못해도 내용은 막을 수 있습니다. 목록 대신 튜플 `(1, 2)`, 집합 대신 `frozenset`을 씁니다. Python 3.15에는 바꿀 수 없는 사전 `frozendict`도 생겼습니다. 여러 값을 묶을 때는 `@dataclass(frozen=True)`가 있습니다.

```python
CODES = ("Ni", "Li")
CODES[0] = "Cu"
```

```text
오류: does not support item assignment
```

## JavaScript

```javascript
const limit = 3;
console.log(limit * 2);
```

- 핵심: `const limit = 3;`
- 가릴 곳: `const`

### 자세히

- **읽는 법:** `const`는 이 이름에 다른 값을 다시 넣지 않겠다는 표시입니다. `limit`이 이름, `3`이 값입니다. 만들 때 값을 꼭 함께 적어야 합니다.
- **기본은 `const`:** 다시 넣을 일이 있는 변수만 `let`으로 만들고, 나머지는 모두 `const`로 만드는 것이 흔한 습관입니다. 읽는 사람이 바뀌는 값만 눈여겨보면 됩니다.
- **보이는 범위:** `let`과 `const`로 만든 이름은 그 중괄호 안에서만 보입니다. 안쪽에서 같은 이름을 새로 만들면 바깥 것을 잠시 가립니다.
- **대문자 이름:** `MAX_LOAD`처럼 모두 대문자로 적는 것은 프로그램 내내 정해 둔 값이라는 약속입니다. 문법으로 다른 점은 없습니다.

```javascript
const rate = 1300;
if (rate > 1000) {
  const rate = 1;
  console.log("안쪽", rate);
}
console.log("바깥", rate);
```

```text
안쪽 1
바깥 1300
```

## Kotlin

```kotlin
fun main() {
    val limit = 3
    println(limit * 2)
}
```

- 핵심: `val limit = 3`
- 가릴 곳: `val`

### 자세히

- **읽는 법:** `val`은 값을 한 번만 넣을 수 있는 이름을 만듭니다. `limit`에 `3`을 넣었으니, 뒤에 `limit = 4`라고 적으면 `'val' cannot be reassigned`라는 오류가 나고 실행되지 않습니다.
- **나중에 한 번 넣기:** `val`도 만들 때 바로 넣지 않아도 됩니다. 타입을 적어 두고 `if`의 갈래마다 한 번씩 넣으면 됩니다. 빠진 갈래가 있으면 컴파일러가 알려 줍니다.
- **`const val`:** 컴파일할 때 이미 정해지는 값에 붙입니다. 숫자, 글자, 문자열, 참·거짓만 되고, 함수 안이 아니라 파일의 맨 바깥이나 `object` 안에 적습니다. 이름은 보통 `MAX_STOCK`처럼 대문자로 짓습니다.
- **언제 쓰나:** 늘 `val`부터 씁니다. 편집기도 바뀌지 않는 `var`를 보면 `val`로 고치라고 권합니다.

```kotlin
const val MAX_STOCK = 200

fun main() {
    val stock = 230
    val state: String
    if (stock > MAX_STOCK) {
        state = "넘침"
    } else {
        state = "여유"
    }
    println(state)
}
```

```text
넘침
```

## Go

```go
package main

import "fmt"

func main() {
	const limit = 3
	fmt.Println(limit * 2)
}
```

- 핵심: `const limit = 3`
- 가릴 곳: `const`

### 자세히

- **읽는 법:** `const limit = 3`은 `limit`이라는 이름에 3을 묶어 둡니다. `:=`가 아니라 `=`를 씁니다. 뒤에서 `limit = 4`라고 적으면 실행되지 않습니다.
- **타입 없는 상수:** `limit`처럼 타입을 적지 않은 상수는 쓰이는 자리에 맞춰집니다. 그래서 정수에도 소수에도 곱할 수 있습니다. 변수라면 `float64(n)`처럼 바꿔야 합니다.
- **묶어 적기:** 여러 개는 `const ( … )` 안에 한 줄씩 적습니다. 함수 밖에 두면 꾸러미 전체에서 씁니다.
- **실행 전에 정해지는 값만:** 함수를 불러서 얻는 값은 상수가 될 수 없습니다. `const now = time.Now()`는 오류입니다. 그럴 때는 `var`를 쓰고 바꾸지 않기로 약속합니다.
- **쓰지 않아도 됩니다:** 변수와 달리 상수는 만들고 쓰지 않아도 오류가 나지 않습니다.

```go
const (
	fee  = 2
	unit = "달러"
)

func main() {
	tons := 10
	price := 1.5
	fmt.Println(tons * fee)
	fmt.Println(price * fee)
	fmt.Println(unit)
}
```

```text
20
3
달러
```

## Dart

```dart
void main() {
  final limit = 3;
  print(limit * 2);
}
```

- 핵심: `final limit = 3;`
- 가릴 곳: `final`

### 자세히

- **읽는 법:** `final`은 값을 한 번만 넣을 수 있는 변수를 만듭니다. 타입은 `3`을 보고 `int`로 정합니다. `final int limit = 3;`처럼 타입을 함께 적어도 됩니다.
- **`const`는 더 엄격합니다:** `const`는 실행하기 전에 이미 정해지는 값에만 씁니다. 숫자와 글자는 되지만, 실행해야 아는 현재 시각은 `final`에만 담깁니다.
- **`const` 목록:** `const [1, 2]`는 내용까지 굳습니다. 여기에 `add`를 부르면 실행 중에 오류가 납니다.
- **무엇을 고를까:** 다시 넣을 일이 없으면 `final`, 코드에 박아 둔 값이면 `const`, 바뀌는 값만 `var`를 씁니다. 이렇게 쓰면 무엇이 변하는지 한눈에 보입니다.

```dart
void main() {
  const days = [1, 2, 3];
  final copy = [...days];
  copy.add(4);
  print(copy.length);
  try {
    days.add(4);
  } on UnsupportedError {
    print("const는 못 바꿈");
  }
}
```

```text
4
const는 못 바꿈
```

## 눈여겨볼 차이

- **막는 때:** Kotlin, Go, Dart는 다시 넣는 코드를 실행 전에 막습니다. JavaScript는 그 줄을 실행할 때 `TypeError`가 납니다. Python의 `Final`은 표시일 뿐이라 실행은 되고, 타입 검사 도구가 알려 줍니다.
- **Go의 `const`:** 숫자, 문자열, 참·거짓 같은 단순한 값에만 씁니다. 목록이나 사전은 `const`로 만들 수 없습니다.
- **목록의 내용:** JavaScript의 `const`, Kotlin의 `val`, Dart의 `final`은 이름에 다른 값을 넣는 것만 막습니다. 바꿀 수 있는 목록을 담으면 내용은 바뀝니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `final`
- 보기: `val`
- 보기: `Final`

### 빈칸 Kotlin

- 보기: `const`
- 보기: `final`
- 보기: `let`

### 없는 언어

- 물음: 다시 넣는 것을 언어가 막아 주지 않는 언어는?

### 출력 JavaScript

```javascript
const a = [1, 2];
a.push(3);
console.log(a.length);
```

- 답: `3`
- 보기: `2`
- 보기: `오류`
- 보기: `undefined`
- 풀이: `const`는 이름에 다른 값을 넣는 것만 막습니다. 배열의 내용은 바뀝니다.
