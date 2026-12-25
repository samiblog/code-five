# 여러 클래스에 기능 섞기

- 번호: 69
- 주제: 클래스와 상속
- 하는 일: 기록하는 기능을 따로 만들어 두고, 이미 부모가 있는 클래스에 섞어 넣습니다.

## 출력

```text
기록: 니켈
```

## Python

```python
class Logging:
    def log(self):
        print("기록:", self.name)

class Material:
    name = "니켈"

class Nickel(Logging, Material):
    pass

Nickel().log()
```

- 핵심: `class Nickel(Logging, Material):`

### 자세히

- **읽는 법:** `class Nickel(Logging, Material):`은 부모 둘을 물려받습니다. `Logging`은 혼자 쓰는 클래스가 아니라 섞어 넣을 기능입니다. `self.name`은 섞인 뒤에 `Material` 쪽에서 찾습니다.
- **순서:** 섞을 기능을 왼쪽, 본래 부모를 맨 오른쪽에 적습니다. 그래야 섞은 기능이 부모의 메서드에 덧붙을 수 있습니다.
- **`super()`로 이어 가기:** 섞는 클래스에서 `super().메서드()`를 부르면 오른쪽에 적은 클래스로 넘어갑니다. 여럿을 섞어도 차례로 이어집니다.
- **값은 담지 않습니다:** 섞는 클래스는 `__init__` 없이 메서드만 두는 편이 안전합니다. 이름 끝에 `Mixin`을 붙이는 관례가 있습니다.
- **많아지면:** 어디서 온 메서드인지 찾기 어려워집니다. 둘을 넘으면 품어서 쓰는 방법을 먼저 생각합니다.

```python
class Material:
    def label(self):
        return "니켈"

class BracketMixin:
    def label(self):
        return f"[{super().label()}]"

class Nickel(BracketMixin, Material):
    pass

print(Nickel().label())
```

```text
[니켈]
```

## JavaScript

```javascript
const Logging = (B) => class extends B {
  log() {
    console.log("기록:", this.name);
  }
};

class Material {
  name = "니켈";
}

class Nickel extends Logging(Material) {}

new Nickel().log();
```

- 핵심: `class Nickel extends Logging(Material) {}`
- 가릴 곳: `Logging(Material)`
- 없음: 섞는 문법이 없습니다. 클래스를 받아 기능을 더한 새 클래스를 돌려주는 함수로 흉내 냅니다.

### 자세히

- **읽는 법:** `Logging`은 클래스 `B`를 받아, `B`를 부모로 하는 새 클래스를 돌려주는 함수입니다. `extends` 뒤에는 클래스를 돌려주는 식도 올 수 있어 `Logging(Material)`이 통합니다.
- **여러 개 섞기:** `extends Logging(Saving(Material))`처럼 겹칩니다. 안쪽부터 차례로 부모가 됩니다. 메서드 이름이 겹치면 바깥에 적은 쪽이 불립니다.
- **객체로 섞기:** `Object.assign(Nickel.prototype, { log() {...} })`는 메서드만 복사해 넣습니다. 짧지만 그 안에서 `super`로 이어 부르기 어렵습니다.
- **아껴 쓰기:** 겹칠수록 메서드가 어디서 왔는지 찾기 힘듭니다. 기능 하나면 함수나 품어 쓰기가 먼저입니다.

```javascript
const Logging = (B) => class extends B {
  save() {
    console.log("기록");
    super.save();
  }
};
const Checking = (B) => class extends B {
  save() {
    console.log("확인");
    super.save();
  }
};
const Base = class {
  save() { console.log("저장"); }
};
new (Logging(Checking(Base)))().save();
```

```text
기록
확인
저장
```

## Kotlin

```kotlin
interface Logging {
    val name: String
    fun log() = println("기록: $name")
}

open class Material {
    val name = "니켈"
}

class Nickel : Material(), Logging

fun main() {
    Nickel().log()
}
```

- 핵심: `class Nickel : Material(), Logging`
- 가릴 곳: `Logging`
- 없음: `mixin`이 없습니다. 몸통이 있는 메서드를 인터페이스에 적어 두고, 여러 개를 함께 붙입니다. 인터페이스에는 값을 저장할 수 없습니다.

### 자세히

- **읽는 법:** `interface Logging`의 `log()`에는 `=` 뒤에 내용이 있어서, 붙이기만 하면 바로 쓸 수 있습니다. `val name: String`은 붙이는 쪽이 갖춰야 할 값입니다. `Nickel`은 `Material`에서 `name`을 물려받아 이미 갖추었습니다.
- **적는 순서:** 쌍점 뒤에 부모 클래스는 하나만, 인터페이스는 쉼표로 여러 개 적습니다. 부모에게만 괄호가 붙습니다.
- **값을 담아야 할 때:** 인터페이스의 속성은 약속일 뿐 자리가 없습니다. 개수를 세는 것처럼 담을 값이 필요하면 붙이는 클래스가 `override var count = 0`으로 만들어 줍니다.
- **담은 채로 섞기:** 값까지 가진 기능은 클래스로 만들고 `by`로 붙입니다. `class Nickel : Material(), Counter by CounterImpl()`처럼 적습니다.

```kotlin
interface Counter {
    var count: Int
    fun hit() = println("${count}번째")
}

class CounterImpl : Counter {
    override var count = 1
}

class Nickel : Counter by CounterImpl()

fun main() {
    val n = Nickel()
    n.hit()
    n.count += 1
    n.hit()
}
```

```text
1번째
2번째
```

## Go

```go
package main

import "fmt"

type Logging struct{ Name string }

func (l Logging) Log() {
	fmt.Println("기록:", l.Name)
}

type Material struct{ Price int }

type Nickel struct {
	Material
	Logging
}

func main() {
	n := Nickel{Logging: Logging{"니켈"}}
	n.Log()
}
```

- 핵심: `Logging`
- 가릴 곳: `Logging`
- 없음: 섞는 문법이 없습니다. 구조체를 여러 개 품습니다. 품은 쪽은 바깥 구조체의 값을 볼 수 없어서 이름을 직접 줍니다.

### 자세히

- **읽는 법:** `Nickel`은 `Material`과 `Logging`을 둘 다 품습니다. `Nickel{Logging: Logging{"니켈"}}`은 `Logging`만 채우고 `Material`은 제로 값으로 둡니다. `n.Log()`는 `n.Logging.Log()`입니다.
- **몇 개든 품습니다:** 부모가 하나라는 제한이 없습니다. 대신 품은 것끼리는 서로를 모릅니다. `Logging`에서 `Price`를 읽을 수 없습니다.
- **이름이 겹치면:** 두 곳에 같은 깊이로 `Name`이 있으면 `n.Name`은 `ambiguous selector` 오류입니다. 품는 것만으로는 오류가 아니고, 부를 때 납니다. `n.Logging.Name`으로 고르거나 바깥에 새로 만듭니다.
- **바깥 것을 알아야 하면:** 함수로 만들고 필요한 약속을 받습니다. `func Log(x Named)`라면 이름이 있는 어떤 타입에도 씁니다. 값이 필요 없는 기능이면 이쪽이 더 단순합니다.
- **흔한 쓰임:** `sync.Mutex`를 품어 `c.Lock()`으로 쓰는 코드가 있습니다. 다만 잠그는 메서드가 밖에 드러나므로 `mu sync.Mutex`라고 이름을 붙이는 편이 낫습니다.

```go
type Named interface{ Name() string }

type Port struct{ city string }

func (p Port) Name() string {
	return p.city
}

func Log(x Named) {
	fmt.Println("기록:", x.Name())
}

func main() {
	Log(Port{"포항"})
}
```

```text
기록: 포항
```

## Dart

```dart
mixin Logging {
  String get name;
  void log() => print("기록: $name");
}

class Material {
  final name = "니켈";
}

class Nickel extends Material
    with Logging {}

void main() {
  Nickel().log();
}
```

- 핵심: `with Logging {}`
- 가릴 곳: `with Logging`

### 자세히

- **읽는 법:** `mixin Logging`은 다른 클래스에 섞을 기능 묶음입니다. `String get name;`은 섞이는 쪽에 `name`이 있어야 한다는 조건입니다. `Nickel`은 부모에게서 `name`을 받으므로 `log()`가 돌아갑니다.
- **부모가 없어도 됩니다:** `class Item with Logging { }`처럼 바로 섞습니다. 믹스인만으로 객체를 만들 수는 없습니다.
- **섞을 곳 좁히기:** `mixin Logging on Material`로 적으면 `Material`의 자식에만 섞을 수 있고, 안에서 부모의 메서드를 바로 부를 수 있습니다.
- **이름이 겹치면:** 뒤에 적은 것이 이깁니다. `with A, B`에 같은 메서드가 있으면 `B`의 것이 불립니다. 클래스에 직접 적은 메서드는 그보다 먼저입니다.
- **필드도 담습니다:** 믹스인에 필드를 둘 수 있지만 생성자는 적을 수 없습니다.

```dart
mixin A {
  String who() => "A";
}
mixin B {
  String who() => "B";
}

class Item with A, B {}

void main() {
  print(Item().who());
  print(Item() is A);
}
```

```text
B
true
```

## 눈여겨볼 차이

- **Dart의 `with`:** 부모는 `extends`로 하나만, 섞을 기능은 `with` 뒤에 여러 개 적습니다.
- **Python은 부모를 여럿 둡니다:** 같은 이름의 메서드가 있으면 왼쪽에 적은 것이 먼저 불립니다.

## 퀴즈

### 빈칸 Dart

- 보기: `mixin Logging`
- 보기: `, Logging`
- 보기: `implements Logging`

### 빈칸 Kotlin

- 보기: `with Logging`
- 보기: `Logging()`
- 보기: `mixin Logging`

### 출력 Python

```python
class A:
    def who(self): return "A"

class B:
    def who(self): return "B"

class C(A, B):
    pass

print(C().who())
```

- 답: `A`
- 보기: `B`
- 보기: `AB`
- 보기: `오류`
- 풀이: 왼쪽에 적은 부모부터 찾습니다.
