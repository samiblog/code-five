# 내용이 같은지 견주기

- 번호: 41
- 주제: 클래스와 구조체
- 하는 일: 따로 만든 두 묶음의 내용이 같으면 ‘같음’을 출력합니다.

## 출력

```text
같음
```

## Python

```python
from dataclasses import dataclass

@dataclass
class Item:
    name: str

a, b = Item("니켈"), Item("니켈")
print("같음" if a == b else "다름")
```

- 핵심: `print("같음" if a == b else "다름")`

### 자세히

- **읽는 법:** `a == b`는 두 객체의 내용을 견줍니다. `@dataclass`가 항목을 차례로 견주는 `__eq__`를 만들어 주었기 때문입니다.
- **보통 클래스는 다릅니다:** `@dataclass` 없이 만든 클래스는 `==`를 써도 같은 하나인지만 봅니다. 내용으로 견주려면 `__eq__`를 직접 만듭니다.
- **`is`:** 내용이 아니라 바로 같은 객체인지 묻습니다. `None`을 확인할 때 말고는 거의 쓰지 않습니다. 숫자나 글에 쓰면 어떤 때는 참, 어떤 때는 거짓이 나와 믿을 수 없습니다.
- **목록과 사전:** `==`가 안에 든 값까지 차례로 견줍니다. 사전은 넣은 순서가 달라도 내용이 같으면 참입니다.
- **집합에 담으려면:** `@dataclass`는 `==`를 만들면서 해시(집합과 사전이 값을 찾을 때 쓰는 숫자)를 없앱니다. 보통 `frozen=True`로 만들어 집합이나 키에 쓸 수 있습니다.

```python
a = [105, [98]]
b = [105, [98]]
c = a
print(a == b, a is b, a is c)
print({1: "a", 2: "b"} == {2: "b", 1: "a"})
print(1 == 1.0, "1" == 1)
```

```text
True False True
True
True False
```

## JavaScript

```javascript
const a = { name: "니켈" };
const b = { name: "니켈" };
const same = a.name === b.name;
console.log(same ? "같음" : "다름");
```

- 핵심: `const same = a.name === b.name;`
- 가릴 곳: `a.name === b.name`
- 없음: 객체의 내용을 견주는 연산자가 없습니다. 필드를 하나씩 견줍니다.

### 자세히

- **읽는 법:** `a.name === b.name`은 두 객체에서 이름을 꺼내 글자끼리 견줍니다. 글자와 숫자는 `===`가 내용을 견주므로 결과가 참입니다.
- **필드가 여럿이면:** `&&`로 이어 모두 견주고, 자주 쓰면 `sameItem(a, b)` 같은 함수로 만듭니다.
- **`JSON.stringify`로 견주기:** 글로 바꿔 견주는 방법은 짧지만 필드 순서가 다르면 다르다고 나옵니다. `undefined`인 필드도 빠지니 간단한 자료에만 씁니다.
- **Node의 도구:** `node:util`의 `isDeepStrictEqual`은 안쪽까지 훑어 내용을 견줍니다. 필드 순서는 따지지 않습니다. 브라우저에는 없습니다.

```javascript
import util from "node:util";

const a = { name: "니켈", tags: ["금속"] };
const b = { tags: ["금속"], name: "니켈" };
console.log(a === b);
const text = JSON.stringify;
console.log(text(a) === text(b));
console.log(util.isDeepStrictEqual(a, b));
```

```text
false
false
true
```

## Kotlin

```kotlin
data class Item(val name: String)

fun main() {
    val a = Item("니켈")
    val b = Item("니켈")
    val same = a == b
    println(if (same) "같음" else "다름")
}
```

- 핵심: `val same = a == b`
- 가릴 곳: `a == b`

### 자세히

- **읽는 법:** `a == b`는 `a`의 `equals`라는 메서드를 부릅니다. `data class`는 이 메서드를 저절로 만들어 속성을 하나씩 견줍니다. 다른지 볼 때는 `!=`입니다.
- **보통 클래스는 다릅니다:** `data`를 빼면 `==`도 같은 객체인지만 봅니다. 내용으로 견주고 싶으면 `data class`로 바꾸거나 `equals`와 `hashCode`를 함께 직접 만듭니다.
- **`null`이어도 멈추지 않습니다:** `a == null`이나, `a`가 `null`인 `a == b`도 안전합니다. 문자열도 `==`로 견줍니다.
- **목록과 배열:** `List`, `Set`, `Map`은 `==`로 내용을 견줍니다. 배열은 그렇지 않아서 `contentEquals`를 씁니다. 배열보다 목록을 쓰는 편이 편합니다.

```kotlin
class Box(val n: Int)

fun main() {
    println(Box(1) == Box(1))
    println(listOf(1, 2) == listOf(1, 2))
    val a = intArrayOf(1, 2)
    val b = intArrayOf(1, 2)
    println(a === b)
    println(a contentEquals b)
}
```

```text
false
true
false
true
```

## Go

```go
package main

import "fmt"

type Item struct{ Name string }

func main() {
	a, b := Item{"니켈"}, Item{"니켈"}
	if a == b {
		fmt.Println("같음")
	} else {
		fmt.Println("다름")
	}
}
```

- 핵심: `if a == b {`
- 가릴 곳: `a == b`

### 자세히

- **읽는 법:** `a, b :=`로 두 값을 한 줄에 만듭니다. `a == b`는 필드를 하나씩 모두 견줘, 다 같으면 참입니다.
- **견줄 수 없는 것:** 목록, 사전, 함수는 `==`로 견줄 수 없습니다. `nil`인지 묻는 것만 됩니다. 이런 필드가 든 구조체도 마찬가지로 실행 전에 오류가 납니다.
- **목록과 사전은 함수로:** `slices.Equal(a, b)`와 `maps.Equal(a, b)`를 씁니다. 깊게 겹친 자료는 시험 코드에서 `reflect.DeepEqual`로 견주기도 합니다.
- **포인터는 다릅니다:** `&Item{"니켈"}` 둘을 견주면 내용이 같아도 거짓입니다. 주소를 견주기 때문입니다. 내용을 보려면 `*p == *q`로 적습니다.
- **사전의 키로 쓰기:** 견줄 수 있는 구조체는 사전의 키가 됩니다. 나라와 품목을 함께 키로 쓰고 싶을 때 편합니다.

```go
import "slices"

type Key struct{ Country, Name string }

func main() {
	stock := map[Key]int{}
	stock[Key{"호주", "석탄"}] = 30
	fmt.Println(stock[Key{"호주", "석탄"}])

	a, b := []int{1, 2}, []int{1, 2}
	fmt.Println(slices.Equal(a, b))

	p, q := &Key{}, &Key{}
	fmt.Println(p == q, *p == *q)
}
```

```text
30
true
false true
```

## Dart

```dart
void main() {
  final a = (name: "니켈");
  final b = (name: "니켈");
  final same = a == b;
  print(same ? "같음" : "다름");
}
```

- 핵심: `final same = a == b;`
- 가릴 곳: `a == b`

### 자세히

- **읽는 법:** `(name: "니켈")`은 이름 붙은 칸이 하나인 레코드입니다. `a == b`는 칸의 이름과 값이 모두 같으면 참입니다.
- **목록은 다릅니다:** `[1, 2] == [1, 2]`는 거짓입니다. 목록, 집합, 맵의 `==`는 같은 하나인지만 봅니다. 내용은 하나씩 견주거나 `collection` 꾸러미의 `ListEquality`를 씁니다.
- **레코드 안의 목록:** 레코드는 칸마다 `==`로 견줍니다. 그래서 칸에 목록이 들어 있으면 내용이 같아도 다르다고 나옵니다.
- **클래스에 `==` 만들기:** `operator ==`와 `hashCode`를 함께 만듭니다. `hashCode`는 집합과 맵이 값을 찾을 때 쓰는 숫자라, 같은 객체끼리는 이 숫자도 같아야 합니다.
- **같은 하나인지:** `identical(a, b)`로 확인합니다.

```dart
class Item {
  final String name;
  Item(this.name);

  @override
  bool operator ==(Object o) =>
      o is Item && o.name == name;

  @override
  int get hashCode => name.hashCode;
}

void main() {
  final a = Item("니켈"), b = Item("니켈");
  print(a == b);
  print({a, b}.length);
  print([1, 2] == [1, 2]);
}
```

```text
true
1
false
```

## 눈여겨볼 차이

- **JavaScript의 `===`:** 객체끼리는 같은 하나를 가리킬 때만 참입니다. 내용이 같아도 따로 만들었으면 거짓입니다.
- **Kotlin의 두 비교:** `==`는 내용을, `===`는 같은 하나인지를 봅니다.
- **Dart는 레코드와 클래스가 다릅니다:** 레코드는 `==`로 내용을 견줍니다. 클래스는 `==`를 직접 만들지 않으면 같은 하나인지만 봅니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `a === b`
- 보기: `a = b`
- 보기: `a.same(b)`

### 빈칸 Go

- 보기: `a === b`
- 보기: `a.Equals(b)`
- 보기: `a = b`

### 없는 언어

- 물음: 묶음의 내용이 같은지 연산자 하나로 견줄 수 없는 언어는?

### 출력 JavaScript

```javascript
console.log({ n: 1 } === { n: 1 });
```

- 답: `false`
- 보기: `true`
- 보기: `undefined`
- 보기: `오류`
- 풀이: 두 객체는 따로 만든 것이라, 내용이 같아도 `===`는 거짓입니다.
