# 밖에서 못 보게 하기

- 번호: 46
- 주제: 클래스와 구조체
- 하는 일: 개수를 상자 안에 감추고, 더하는 메서드로만 바꿉니다.

## 출력

```text
2
```

## Python

```python
class Box:
    def __init__(self):
        self._n = 0

    def add(self):
        self._n += 1
        return self._n

box = Box()
box.add()
print(box.add())
```

- 핵심: `self._n = 0`
- 없음: 막아 주는 문법이 없습니다. 이름 앞에 `_`를 붙여 건드리지 말라고 알리는 것이 관례입니다.

### 자세히

- **읽는 법:** `self._n = 0`의 밑줄은 ‘안에서만 쓰는 값’이라는 표시입니다. 이름의 일부일 뿐이라 `box._n`으로 읽고 바꿀 수는 있습니다. 편집기와 검사 도구가 밖에서 쓰면 알려 주기도 합니다.
- **읽기만 열어 두기:** `@property`로 `count`를 만들면 밖에서 `box.count`로 읽되, `box.count = 5`는 `AttributeError`로 막힙니다. 가장 자주 쓰는 방법입니다.
- **밑줄 두 개:** `__n`은 실제 이름이 `_Box__n`으로 바뀝니다. 감추려는 것이 아니라, 물려받은 클래스에서 이름이 겹치지 않게 하려는 기능입니다.
- **앞뒤로 밑줄 두 개:** `__init__`처럼 앞뒤에 있는 이름은 Python이 정한 것입니다. 새로 지어 쓰지 않습니다.

```python
class Box:
    def __init__(self):
        self._n = 3

    @property
    def count(self):
        return self._n

box = Box()
box.count = 5
```

```text
오류: AttributeError
```

## JavaScript

```javascript
class Box {
  #n = 0;
  add() {
    return ++this.#n;
  }
}

const box = new Box();
box.add();
console.log(box.add());
```

- 핵심: `#n = 0;`
- 가릴 곳: `#n`

### 자세히

- **읽는 법:** `#n`은 앞의 `#`까지 합친 것이 이름입니다. 클래스 안에서만 `this.#n`으로 읽고 바꿉니다. `++this.#n`은 1을 더한 뒤 그 값을 돌려줍니다.
- **밖에서 쓰면:** 클래스 밖에 `box.#n`이라고 적으면 문법 오류라서 파일이 아예 실행되지 않습니다. `box.n`이나 `box["#n"]`은 다른 이름이라 `undefined`입니다.
- **먼저 적어 둡니다:** `#n`은 클래스 몸통에 미리 적어야 합니다. 생성자에서 갑자기 만들 수 없습니다. 메서드도 `#check()`처럼 감출 수 있습니다.
- **읽기만 열기:** `get n() { return this.#n; }`을 두면 밖에서 볼 수는 있고 바꿀 수는 없습니다.
- **옛 코드의 `_n`:** 밑줄은 건드리지 말라는 약속일 뿐 막아 주지 않습니다.

```javascript
class Box {
  #n = 0;
  get n() {
    return this.#n;
  }
  add() {
    this.#n += 1;
  }
}

const box = new Box();
box.add();
console.log(box.n, box["#n"]);
console.log(box);
```

```text
1 undefined
Box {}
```

## Kotlin

```kotlin
class Box {
    private var n = 0
    fun add(): Int = ++n
}

fun main() {
    val box = Box()
    box.add()
    println(box.add())
}
```

- 핵심: `private var n = 0`
- 가릴 곳: `private var`

### 자세히

- **읽는 법:** `private var n`은 이 클래스 안에서만 보이는 값입니다. 밖에서 `box.n`이라고 적으면 컴파일 오류가 납니다. `++n`은 1을 더한 뒤의 값을 냅니다. 뒤에 붙인 `n++`는 더하기 전의 값을 냅니다.
- **읽기만 열어 두기:** `var count = 0` 아래에 `private set`을 적으면 밖에서는 읽을 수만 있고 바꾸는 것은 안에서만 됩니다. 실제로 자주 쓰는 모양입니다.
- **아무것도 적지 않으면 `public`입니다:** 어디서나 보입니다. `protected`는 물려받은 클래스까지, `internal`은 같은 모듈까지 보입니다. 모듈은 함께 컴파일하는 한 덩어리입니다.
- **함수와 클래스에도 붙입니다:** 파일 맨 바깥의 `private fun`은 그 파일 안에서만 보입니다. 생성자를 막으려면 `class Box private constructor()`라고 적습니다.

```kotlin
class Stock {
    var count = 0
        private set

    fun add(n: Int) {
        if (n > 0) count += n
    }
}

fun main() {
    val stock = Stock()
    stock.add(30)
    stock.add(-5)
    println(stock.count)
}
```

```text
30
```

## Go

```go
package main

import "fmt"

type Box struct {
	n int
}

func (b *Box) Add() int {
	b.n++
	return b.n
}

func main() {
	box := Box{}
	box.Add()
	fmt.Println(box.Add())
}
```

- 핵심: `n int`
- 가릴 곳: `n int`

### 자세히

- **읽는 법:** `n`은 소문자로 시작하는 필드라 이 꾸러미 안에서만 보입니다. `Add`는 대문자라 밖에서도 부릅니다. `func (b *Box)`의 별표는 원래 상자의 `n`을 바꾸겠다는 뜻입니다.
- **무엇에나 같은 규칙:** 타입, 함수, 상수, 필드, 메서드가 모두 첫 글자로 정해집니다. 한글에는 대문자가 없어서 한글로 지은 이름은 밖에서 볼 수 없습니다.
- **카드에서는 막히지 않습니다:** `main`과 `Box`가 같은 꾸러미라서 `box.n = 100`이 그대로 됩니다. 정말 감추려면 `Box`를 다른 폴더, 다른 꾸러미로 옮깁니다.
- **읽게만 해 주기:** `func (b *Box) Count() int`처럼 값을 돌려주는 메서드를 답니다. `GetCount`가 아니라 `Count`로 짓는 것이 관례입니다.
- **JSON에서 자주 걸립니다:** 소문자 필드는 `encoding/json`에서도 보이지 않습니다. 읽어도 채워지지 않고 내보내도 빠집니다.

```go
import "encoding/json"

type Box struct {
	Name string
	n    int
}

func (b *Box) Add(k int)  { b.n += k }
func (b *Box) Count() int { return b.n }

func main() {
	box := Box{Name: "니켈"}
	box.Add(3)
	out, _ := json.Marshal(box)
	fmt.Println(box.Count(), string(out))
}
```

```text
3 {"Name":"니켈"}
```

## Dart

```dart
class Box {
  int _n = 0;
  int add() => ++_n;
}

void main() {
  final box = Box();
  box.add();
  print(box.add());
}
```

- 핵심: `int _n = 0;`
- 가릴 곳: `_n`

### 자세히

- **읽는 법:** `int _n = 0;`에서 이름 앞의 밑줄이 비공개 표시입니다. `++_n`은 1을 먼저 더하고 그 값을 돌려줍니다. 밖에서는 `add()`로만 값을 바꿉니다.
- **따로 적는 말이 없습니다:** `private` 같은 낱말이 없고 이름만으로 정합니다. 클래스, 함수, 파일 맨 위의 변수에도 똑같이 통합니다. `_Helper`는 그 파일 안에서만 쓰는 클래스입니다.
- **같은 파일에서는 보입니다:** 한 파일에 적은 다른 클래스와 `main`은 `_n`을 읽고 바꿀 수 있습니다. 정말 감추려면 클래스를 다른 파일로 옮깁니다.
- **읽기만 허락하기:** 필드는 `_n`으로 감추고 `int get n => _n;`을 두면, 밖에서 읽을 수는 있고 바꿀 수는 없습니다.

```dart
class Box {
  int _n = 0;
  int get n => _n;
  void add() => _n++;
}

void main() {
  final box = Box();
  box.add();
  print(box.n);
  box._n = 9; // 같은 파일이라 됨
  print(box.n);
}
```

```text
1
9
```

## 눈여겨볼 차이

- **어디까지 막나:** JavaScript와 Kotlin은 클래스 밖을, Dart는 파일 밖을, Go는 꾸러미 밖을 막습니다.
- **Go는 첫 글자로 정합니다:** 소문자로 시작하면 감추고, 대문자로 시작하면 보입니다.
- **같은 `_`, 다른 힘:** Python에서는 약속일 뿐이지만, Dart에서는 다른 파일에서 쓰면 실행 전에 오류가 납니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `private n`
- 보기: `_n`
- 보기: `var n`

### 빈칸 Dart

- 보기: `#n`
- 보기: `private n`
- 보기: `__n`

### 없는 언어

- 물음: 감춘 값을 밖에서 읽는 것을 막아 주지 않는 언어는?

### 출력 Python

```python
class Box:
    _n = 5

print(Box()._n)
```

- 답: `5`
- 보기: `오류`
- 보기: `None`
- 보기: `0`
- 풀이: `_`는 약속일 뿐이라 밖에서도 읽힙니다.
