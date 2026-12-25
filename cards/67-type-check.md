# 어떤 종류인지 확인하기

- 번호: 67
- 주제: 클래스와 상속
- 하는 일: 담긴 값이 숫자인지 글자인지 확인하고, 종류에 맞게 다룹니다.

## 출력

```text
숫자 16
글자 2
```

## Python

```python
def show(x):
    if isinstance(x, int):
        print("숫자", x + 1)
    elif isinstance(x, str):
        print("글자", len(x))

show(15)
show("니켈")
```

- 핵심: `if isinstance(x, int):`

### 자세히

- **읽는 법:** `isinstance(x, int)`는 `x`가 정수이거나 그 자식이면 참입니다. 첫 값이 살펴볼 것, 둘째가 타입입니다.
- **여러 타입:** `isinstance(x, (int, float))`나 `isinstance(x, int | float)`로 한 번에 묻습니다. 숫자인지 볼 때 자주 씁니다.
- **참·거짓도 정수입니다:** `bool`은 `int`의 자식이라 `isinstance(True, int)`가 참입니다. 따로 다루려면 `bool`을 먼저 확인합니다.
- **안의 타입은 못 봅니다:** `isinstance(x, list[int])`는 오류입니다. `list`인지만 묻고, 안의 값은 하나씩 확인합니다.
- **`match`로도:** `case int():`나 `case str():`처럼 적습니다. 괄호를 빼면 종류를 묻는 것이 아니라 이름에 담는 뜻이 되니 조심합니다.

```python
def kind(x):
    match x:
        case bool():
            return "참·거짓"
        case int() | float():
            return "숫자"
        case str():
            return "글자"
    return "모름"

for x in [True, 15.5, "니켈", None]:
    print(kind(x))
```

```text
참·거짓
숫자
글자
모름
```

## JavaScript

```javascript
function show(x) {
  if (typeof x === "number") {
    console.log("숫자", x + 1);
  } else if (typeof x === "string") {
    console.log("글자", x.length);
  }
}

show(15);
show("니켈");
```

- 핵심: `if (typeof x === "number") {`
- 가릴 곳: `typeof x === "number"`

### 자세히

- **읽는 법:** `typeof x`는 타입 이름을 글로 돌려줍니다. 그 글을 `"number"`나 `"string"`과 견줍니다. 괄호 없이 값 앞에 적습니다.
- **나오는 이름:** `"boolean"`, `"undefined"`, `"function"`, `"object"`, `"symbol"`, `"bigint"`도 있습니다. 배열과 `Map`은 모두 `"object"`입니다.
- **`null`이 함정입니다:** `typeof null`은 `"object"`입니다. 객체인지 볼 때는 `x !== null`도 함께 확인합니다.
- **배열과 `NaN`:** 배열은 `Array.isArray(x)`로 봅니다. `NaN`도 `"number"`라서, 쓸 수 있는 숫자인지는 `Number.isFinite(x)`가 정확합니다.

```javascript
console.log(typeof null, typeof [1]);
console.log(typeof NaN, typeof console.log);
console.log(Array.isArray([1]));
console.log(Number.isFinite(NaN));
console.log(Number.isFinite(15));
```

```text
object object
number function
true
false
true
```

## Kotlin

```kotlin
fun show(x: Any) {
    when (x) {
        is Int -> println("숫자 ${x + 1}")
        is String ->
            println("글자 ${x.length}")
    }
}

fun main() {
    show(15)
    show("니켈")
}
```

- 핵심: `is Int -> println("숫자 ${x + 1}")`
- 가릴 곳: `is Int`

### 자세히

- **읽는 법:** `Any`는 `null`을 뺀 모든 값을 받는 타입입니다. `is Int`는 담긴 값이 정수인지 묻습니다. 맞으면 그 줄 안에서는 컴파일러가 `x`를 `Int`로 보므로 `x + 1`을 바로 계산합니다.
- **`if`에서도 됩니다:** `if (x is String && x.isNotEmpty())`처럼 확인한 바로 뒤부터 쓸 수 있습니다. 아닌지 볼 때는 `!is`입니다. `if (x !is Int) return` 아래에서는 `x`가 `Int`입니다.
- **`as?`로 바꾸기:** `x as? Int`는 정수면 그 값을, 아니면 `null`을 줍니다. 물음표가 없는 `x as Int`는 틀리면 예외가 납니다.
- **안 되는 때:** 다른 곳에서 바꿀 수 있는 `var` 속성은 확인해도 타입이 좁혀지지 않습니다. `val v = item.value`로 담아 두고 확인합니다. `is List<Int>`처럼 목록 안의 타입까지는 볼 수 없습니다.

```kotlin
fun plusOne(x: Any): Int {
    if (x !is Int) return 0
    return x + 1
}

fun main() {
    println(plusOne(15))
    println(plusOne("니켈"))
    val x: Any = "니켈"
    println(x as? Int)
    println((x as? String)?.length)
}
```

```text
16
0
null
2
```

## Go

```go
package main

import "fmt"

func show(x any) {
	switch v := x.(type) {
	case int:
		fmt.Println("숫자", v+1)
	case string:
		fmt.Println("글자", len([]rune(v)))
	}
}

func main() {
	show(15)
	show("니켈")
}
```

- 핵심: `switch v := x.(type) {`
- 가릴 곳: `x.(type)`

### 자세히

- **읽는 법:** `x any`는 무엇이든 받습니다. `x.(type)`은 담긴 것의 실제 타입을 묻는 말로, `switch`에서만 씁니다. `case int:` 안에서는 `v`가 `int`라서 `v+1`이 됩니다. `any`인 `x`로는 더할 수 없습니다.
- **하나만 확인할 때:** `n, ok := x.(int)`로 씁니다. 맞으면 값과 `true`, 아니면 0과 `false`입니다. `ok` 없이 `x.(int)`만 쓰면 틀렸을 때 실행이 멈춥니다.
- **인터페이스인지도 묻습니다:** `case error:`나 `case fmt.Stringer:`처럼 약속을 적으면 그 메서드를 갖춘 값이 모두 걸립니다. 위에서부터 보므로 좁은 것을 먼저 적습니다.
- **비슷한 타입은 다릅니다:** `int`와 `int64`, `float64`는 서로 다른 타입입니다. JSON에서 온 숫자는 `float64`이니 `case int:`에는 걸리지 않습니다.
- **`any`를 줄이기:** 타입을 버렸다가 다시 묻는 일입니다. 메서드가 같으면 인터페이스로, 코드가 같으면 제네릭으로 푸는 편이 실행 전에 실수를 잡아 줍니다.

```go
func toInt(x any) (int, bool) {
	switch v := x.(type) {
	case int:
		return v, true
	case float64:
		return int(v), true
	case nil:
		return 0, true
	}
	return 0, false
}

func main() {
	fmt.Println(toInt(15.7))
	fmt.Println(toInt("15"))
}
```

```text
15 true
0 false
```

## Dart

```dart
void show(Object x) {
  if (x is int) {
    print("숫자 ${x + 1}");
  } else if (x is String) {
    print("글자 ${x.length}");
  }
}

void main() {
  show(15);
  show("니켈");
}
```

- 핵심: `if (x is int) {`
- 가릴 곳: `x is int`

### 자세히

- **읽는 법:** `Object x`는 `null`만 빼고 무엇이든 받습니다. `x is int`가 참인 중괄호 안에서는 `x`가 정수라서 `x + 1`을 할 수 있습니다. `String`인 쪽에서는 `x.length`가 됩니다.
- **아니라고 묻기:** `x is! int`로 씁니다. `if (x is! int) return;` 다음 줄부터는 `x`를 정수로 다룹니다.
- **`as`는 장담입니다:** `(x as int)`는 정수라고 믿고 바꿉니다. 틀리면 실행 중에 오류가 납니다. 확신이 없으면 `is`를 먼저 씁니다.
- **필드는 안 풀릴 수 있습니다:** 바꿀 수 있는 필드나 공개된 필드는 확인한 뒤에도 타입이 그대로일 때가 있습니다. `final v = item.value;`처럼 변수에 담고 확인하면 됩니다.
- **갈래가 여럿이면:** `switch`에 `int n => ...`처럼 적으면 타입 확인과 이름 붙이기를 한 번에 합니다.

```dart
String show(Object x) => switch (x) {
  int n when n < 0 => "음수",
  int n => "숫자 ${n + 1}",
  String s => "글자 ${s.length}",
  _ => "모름",
};

void main() {
  print(show(15));
  print(show(-1));
  print(show("니켈"));
  print(show(1.5));
}
```

```text
숫자 16
음수
글자 2
모름
```

## 눈여겨볼 차이

- **확인하면 타입이 바뀝니다:** Kotlin과 Dart는 `is`로 확인한 뒤부터 `x`를 그 타입으로 다룹니다. Go는 `v`에 바뀐 값을 담아 줍니다.
- **JavaScript는 둘로 나뉩니다:** 숫자나 글자는 `typeof`, 클래스로 만든 객체는 `x instanceof Item`으로 확인합니다.
- **Python의 `type(x) == int`:** 자식 클래스를 놓칩니다. 그래서 보통 `isinstance`를 씁니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `Int`
- 보기: `x is Int`
- 보기: `instanceof Int`

### 빈칸 Dart

- 보기: `x == int`
- 보기: `x instanceof int`
- 보기: `typeof x == int`

### 출력 Python

```python
print(isinstance(True, int))
```

- 답: `True`
- 보기: `False`
- 보기: `오류`
- 보기: `None`
- 풀이: Python에서 `bool`은 `int`의 자식이라, 참과 거짓도 정수로 봅니다.
