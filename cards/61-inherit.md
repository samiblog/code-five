# 상속받기

- 번호: 61
- 주제: 클래스와 상속
- 하는 일: 부모의 메서드를 그대로 물려받은 클래스를 만들어 씁니다.

## 출력

```text
재고 확인
```

## Python

```python
class Material:
    def check(self):
        print("재고 확인")

class Nickel(Material):
    pass

Nickel().check()
```

- 핵심: `class Nickel(Material):`

### 자세히

- **읽는 법:** `class Nickel(Material):`의 괄호 안이 부모입니다. `Nickel()`은 `Material`의 메서드를 모두 가진 객체입니다. 새로 더할 것이 없어 몸통에 `pass`만 적었습니다.
- **찾는 차례:** `check`를 부르면 객체, `Nickel`, `Material` 순으로 찾아 처음 나온 것을 씁니다. 끝까지 없으면 `AttributeError`입니다.
- **더하기:** 자식에 메서드를 적으면 부모의 것에 하나가 늘어납니다. 부모는 자식의 메서드를 모릅니다.
- **무엇의 한 종류인가:** `isinstance(Nickel(), Material)`은 참입니다. 부모를 받는 함수에 자식을 넘겨도 됩니다.
- **모든 클래스의 부모:** 괄호를 비우면 `object`를 물려받습니다. 상속은 한두 단계에서 멈추는 편이 읽기 쉽습니다.

```python
class Material:
    def check(self):
        return "재고 확인"

class Nickel(Material):
    def grade(self):
        return "1급"

n = Nickel()
print(n.check(), n.grade())
print(isinstance(n, Material))
print(hasattr(Material(), "grade"))
```

```text
재고 확인 1급
True
False
```

## JavaScript

```javascript
class Material {
  check() {
    console.log("재고 확인");
  }
}

class Nickel extends Material {}

new Nickel().check();
```

- 핵심: `class Nickel extends Material {}`
- 가릴 곳: `extends Material`

### 자세히

- **읽는 법:** `extends Material`은 부모가 `Material`이라는 뜻입니다. `Nickel`의 몸통은 비었지만 `check`를 부를 수 있습니다. 객체와 `Nickel`에 없으면 부모에서 찾기 때문입니다.
- **찾는 순서:** 객체 자신, 자기 클래스, 부모 클래스 순으로 올라가며 처음 만나는 것을 씁니다. 이 줄기를 프로토타입 사슬이라고 합니다.
- **생성자도 물려받습니다:** 자식에 `constructor`를 적지 않으면 받은 값을 부모 생성자에 그대로 넘깁니다.
- **무엇의 객체인가:** 자식 객체는 부모의 객체이기도 해서 `instanceof Material`도 참입니다.

```javascript
class Material {
  constructor(name) {
    this.name = name;
  }
}
class Nickel extends Material {
  symbol = "Ni";
}

const n = new Nickel("니켈");
console.log(n);
console.log(n instanceof Material);
```

```text
Nickel { name: '니켈', symbol: 'Ni' }
true
```

## Kotlin

```kotlin
open class Material {
    fun check() = println("재고 확인")
}

class Nickel : Material()

fun main() {
    Nickel().check()
}
```

- 핵심: `class Nickel : Material()`
- 가릴 곳: `: Material()`

### 자세히

- **읽는 법:** `open class Material`은 물려받을 수 있게 열어 둔 클래스입니다. `class Nickel : Material()`은 `Material`을 물려받고, 만들 때 부모부터 만든다는 뜻입니다. `Nickel`의 몸통이 비어 있어도 `check()`를 쓸 수 있습니다.
- **부모 자리에 넣을 수 있습니다:** `val m: Material = Nickel()`이 됩니다. `Material`을 받는 함수에 `Nickel`을 넘겨도 됩니다. 거꾸로는 안 됩니다.
- **만드는 순서:** 부모의 `init`이 먼저, 자식의 `init`이 나중입니다.
- **왜 닫아 두었나:** 물려받을 것을 생각하지 않고 만든 클래스를 누가 물려받으면, 부모를 고칠 때 자식이 깨집니다. 그래서 정말 열어 둘 클래스에만 `open`을 붙입니다.
- **언제 쓰나:** ‘니켈은 원료다’처럼 말이 될 때만 씁니다. 코드를 같이 쓰려는 것뿐이면 함수로 빼거나 품어서 씁니다.

```kotlin
open class Material {
    init {
        println("부모")
    }
}

class Nickel : Material() {
    init {
        println("자식")
    }
}

fun main() {
    val m: Material = Nickel()
    println(m is Nickel)
}
```

```text
부모
자식
true
```

## Go

```go
package main

import "fmt"

type Material struct{}

func (Material) Check() {
	fmt.Println("재고 확인")
}

type Nickel struct {
	Material
}

func main() {
	Nickel{}.Check()
}
```

- 핵심: `Material`
- 가릴 곳: `Material`
- 없음: 상속이 없습니다. 다른 구조체를 이름 없이 품으면 그 메서드를 제 것처럼 부를 수 있습니다. 그래도 `Nickel`이 `Material`의 한 종류가 되지는 않습니다.

### 자세히

- **읽는 법:** `Nickel` 안에 필드 이름 없이 `Material`만 적었습니다. 이것을 품기(embedding)라고 합니다. `Nickel{}.Check()`라고 쓰면 Go가 `Nickel{}.Material.Check()`로 찾아가 부릅니다.
- **필드가 하나 있는 것과 같습니다:** 품은 것의 필드 이름은 타입 이름 그대로 `Material`입니다. 그래서 `n.Material`로 꺼내 쓸 수 있습니다. 필드도 메서드처럼 `n.Name`으로 바로 읽힙니다.
- **`Material`을 받는 함수에는 못 넘깁니다:** `func ship(m Material)`에 `Nickel`을 넘기면 오류입니다. `n.Material`을 넘기거나, 함수가 인터페이스를 받게 만듭니다. 품은 메서드도 인터페이스를 채우는 데 쳐 줍니다.
- **왜 이렇게 나눴을까:** 상속은 코드를 나눠 쓰는 일과 한 종류로 다루는 일을 묶습니다. Go는 앞의 것은 품기로, 뒤의 것은 인터페이스로 따로 합니다. 부모를 고쳤을 때 자식이 뜻밖에 바뀌는 일이 줄어듭니다.
- **먼저 물을 것:** 메서드 몇 개를 거저 얻으려고만 품으면 필요 없는 메서드까지 밖으로 나옵니다. 그럴 때는 이름 붙은 필드로 둡니다.

```go
type Material struct{ Name string }

func (m Material) Check() string {
	return m.Name + " 확인"
}

type Nickel struct{ Material }

type Checker interface{ Check() string }

func run(c Checker) {
	fmt.Println(c.Check())
}

func main() {
	run(Nickel{Material{"니켈"}})
}
```

```text
니켈 확인
```

## Dart

```dart
class Material {
  void check() => print("재고 확인");
}

class Nickel extends Material {}

void main() {
  Nickel().check();
}
```

- 핵심: `class Nickel extends Material {}`
- 가릴 곳: `extends Material`

### 자세히

- **읽는 법:** `extends Material`은 `Material`을 부모로 삼아 물려받는다는 말입니다. `Nickel`의 몸통이 비어 있어도 부모의 `check()`를 부를 수 있습니다.
- **필드도 물려받습니다:** 부모의 필드와 게터도 자식 것이 됩니다. 생성자는 물려받지 않으므로, 부모가 값을 받는다면 자식에도 생성자가 있어야 합니다.
- **자식은 부모로도 통합니다:** `Material m = Nickel();`이 됩니다. `Material`을 받는 함수에 `Nickel`을 넘겨도 됩니다.
- **물려받지 못하게:** 클래스 앞에 `final`이나 `interface`를 붙이면 다른 파일에서 `extends`할 수 없습니다. Dart 3.0부터 됩니다.
- **부모를 적지 않으면:** 모든 클래스는 `Object`의 자식입니다. 그래서 `toString`과 `==`가 어디에나 있습니다.

```dart
class Material {
  int count = 0;
  void add(int n) => count += n;
}

class Nickel extends Material {
  bool get low => count < 10;
}

void main() {
  final n = Nickel();
  n.add(5);
  print(n.count);
  print(n.low);
  print(n is Material);
}
```

```text
5
true
true
```

## 눈여겨볼 차이

- **Kotlin은 닫혀 있습니다:** 부모에 `open`을 붙이지 않으면 물려받을 수 없습니다. 나머지 언어는 열려 있습니다.
- **괄호:** Kotlin의 `Material()`은 부모의 생성자를 부른다는 뜻이라 괄호가 필요합니다.
- **부모의 수:** Python은 부모를 여럿 둘 수 있습니다. JavaScript, Kotlin, Dart의 부모 클래스는 하나뿐입니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `: Material`
- 보기: `extends Material`
- 보기: `(Material)`

### 빈칸 JavaScript

- 보기: `: Material`
- 보기: `(Material)`
- 보기: `inherits Material`

### 없는 언어

- 물음: 상속이 없어 다른 구조체를 품는 언어는?

### 출력 Kotlin

```kotlin
class Material {
    fun name() = "A"
}

class Nickel : Material()

fun main() {
    println(Nickel().name())
}
```

- 답: `오류`
- 보기: `A`
- 보기: `null`
- 보기: `B`
- 풀이: `open`이 없는 클래스는 물려받을 수 없어서 실행하기 전에 오류가 납니다.
