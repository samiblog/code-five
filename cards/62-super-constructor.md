# 부모 생성자에 값 넘기기

- 번호: 62
- 주제: 클래스와 상속
- 하는 일: 이름은 부모가 담고, 순도만 자식이 새로 담습니다.

## 출력

```text
니켈 99
```

## Python

```python
class Material:
    def __init__(self, name):
        self.name = name

class Metal(Material):
    def __init__(self, name, purity):
        super().__init__(name)
        self.purity = purity

metal = Metal("니켈", 99)
print(metal.name, metal.purity)
```

- 핵심: `super().__init__(name)`

### 자세히

- **읽는 법:** `super()`는 부모 쪽을 가리킵니다. `super().__init__(name)`이 부모의 생성자에 `name`을 넘겨 `self.name`을 담게 하고, 이어서 자식이 `purity`를 담습니다.
- **`self`는 적지 않습니다:** `super().__init__(self, name)`처럼 넣으면 인자가 하나 많다는 `TypeError`가 납니다.
- **먼저 부릅니다:** 꼭 첫 줄일 필요는 없지만, 부모가 담은 값을 쓰려면 먼저 불러야 합니다. 맨 앞에 두는 것이 안전합니다.
- **자식이 담을 것이 없으면:** `__init__`을 아예 적지 않습니다. 부모의 생성자를 그대로 물려받습니다.
- **`@dataclass`끼리 물려받으면:** 부모의 항목 뒤에 자식의 항목이 이어진 `__init__`이 저절로 만들어집니다.

```python
from dataclasses import dataclass

@dataclass
class Material:
    name: str

@dataclass
class Metal(Material):
    purity: int

print(Metal("니켈", 99))
```

```text
Metal(name='니켈', purity=99)
```

## JavaScript

```javascript
class Material {
  constructor(name) {
    this.name = name;
  }
}

class Metal extends Material {
  constructor(name, purity) {
    super(name);
    this.purity = purity;
  }
}

const metal = new Metal("니켈", 99);
console.log(metal.name, metal.purity);
```

- 핵심: `super(name);`
- 가릴 곳: `super(name)`

### 자세히

- **읽는 법:** `super(name)`이 부모의 `constructor`를 불러 `this.name`을 채웁니다. 그 뒤에 자식이 `this.purity`를 더합니다.
- **빼먹으면:** 자식이 `constructor`를 적었는데 `super(...)`를 부르지 않으면, 만들 때 `ReferenceError`가 납니다. 부모에 넘길 값이 없어도 `super()`를 적습니다.
- **담을 것이 정해져 있으면:** 받을 값이 늘지 않으면 자식에 생성자를 적지 않아도 됩니다. 필드 한 줄이면 충분합니다.
- **`super` 전에 할 수 있는 일:** `this`를 쓰지 않는 계산이나 값 확인은 먼저 해도 됩니다. 넘길 값을 다듬을 때 씁니다.

```javascript
class Material {
  constructor(name) {
    this.name = name;
  }
}
class Metal extends Material {
  constructor(name) {
    const clean = name.trim();
    super(clean);
    this.size = clean.length;
  }
}

console.log(new Metal("  니켈 "));
```

```text
Metal { name: '니켈', size: 2 }
```

## Kotlin

```kotlin
open class Material(val name: String)

class Metal(
    name: String,
    val purity: Int,
) : Material(name)

fun main() {
    val metal = Metal("니켈", 99)
    println("${metal.name} ${metal.purity}")
}
```

- 핵심: `) : Material(name)`
- 가릴 곳: `Material(name)`

### 자세히

- **읽는 법:** `Metal`이 받은 `name`을 `Material(name)`으로 부모에게 넘깁니다. `name: String` 앞에 `val`이 없으니 자식은 담지 않고 건네주기만 합니다. `val purity`는 자식이 담습니다.
- **`val`을 붙이면 부딪힙니다:** 자식에도 `val name`이라고 적으면 부모에 같은 이름의 속성이 있어 오류가 납니다. 부모가 담을 값에는 `val`을 빼는 것이 규칙입니다.
- **고정된 값 넘기기:** `class Nickel : Material("니켈")`처럼 정해진 값을 넘겨도 됩니다. 종류마다 이름이 정해져 있을 때 씁니다.
- **부모에 기본값이 있으면:** `open class Material(val unit: String = "톤")`이면 자식은 `: Material()`로 비워 둘 수 있습니다.

```kotlin
open class Material(
    val name: String,
    val unit: String = "톤",
)

class Nickel : Material("니켈")
class Lithium :
    Material("리튬", unit = "킬로그램")

fun main() {
    val all = listOf(Nickel(), Lithium())
    for (m in all) {
        println("${m.name} ${m.unit}")
    }
}
```

```text
니켈 톤
리튬 킬로그램
```

## Go

```go
package main

import "fmt"

type Material struct{ Name string }

type Metal struct {
	Material
	Purity int
}

func main() {
	metal := Metal{Material{"니켈"}, 99}
	fmt.Println(metal.Name, metal.Purity)
}
```

- 핵심: `metal := Metal{Material{"니켈"}, 99}`
- 가릴 곳: `Material{"니켈"}`
- 없음: 부모 생성자가 없습니다. 품은 구조체를 만들 때 그 값을 함께 채웁니다.

### 자세히

- **읽는 법:** `Metal{Material{"니켈"}, 99}`의 첫 값은 품은 `Material`, 둘째는 `Purity`입니다. `metal.Name`은 한 겹 안의 이름을 바로 읽은 것입니다.
- **이름을 적으면:** `Metal{Material: Material{Name: "니켈"}, Purity: 99}`입니다. 품은 것의 필드 이름이 타입 이름이라 `Material: Material{…}`로 겹쳐 보입니다.
- **Go 1.27부터는 바로 적습니다:** `Metal{Name: "니켈", Purity: 99}`처럼 품은 구조체의 필드를 한 번에 채울 수 있습니다. 그전 버전에서는 오류입니다. 읽는 것과 넣는 것(`metal.Name = "구리"`)은 예전부터 됐습니다.
- **만드는 함수가 있다면 그것을 부릅니다:** `Material`에 검사가 있으면 `NewMetal` 안에서 `NewMaterial(name)`을 불러 결과를 품습니다. 저절로 불리는 것이 없으니 직접 적어야 합니다.
- **빠뜨리면:** 품은 것을 채우지 않아도 오류가 나지 않습니다. 이름이 빈 문자열인 채로 돌아갑니다.

```go
type Material struct{ Name string }

func NewMaterial(name string) Material {
	return Material{"[" + name + "]"}
}

type Metal struct {
	Material
	Purity int
}

func main() {
	a := Metal{NewMaterial("니켈"), 99}
	fmt.Println(a.Name)
	m := Metal{Name: "구리", Purity: 98}
	fmt.Println(m)
}
```

```text
[니켈]
{{구리} 98}
```

## Dart

```dart
class Material {
  final String name;
  Material(this.name);
}

class Metal extends Material {
  final int purity;
  Metal(super.name, this.purity);
}

void main() {
  final metal = Metal("니켈", 99);
  print("${metal.name} ${metal.purity}");
}
```

- 핵심: `Metal(super.name, this.purity);`
- 가릴 곳: `super.name`

### 자세히

- **읽는 법:** `super.name`은 받은 값을 부모 생성자로, `this.purity`는 자식의 필드로 보냅니다. 부를 때는 `Metal("니켈", 99)`처럼 한 줄로 넘깁니다.
- **풀어 쓴 꼴:** 넘기기 전에 값을 바꾸려면 `Metal(String n, this.purity) : super("금속 $n");`처럼 콜론 뒤에 적습니다. `super(...)`는 콜론 뒤의 맨 끝에 둡니다.
- **이름 붙은 인자:** 부모가 `{required this.name}`으로 받으면 자식도 `{required super.name}`으로 적습니다. `super.`를 쓰는 꼴은 Dart 2.17부터 됩니다.
- **실행 순서:** 콜론 뒤에서 자식의 필드를 채우고, 부모 생성자를 부르고, 마지막에 자식 생성자의 몸통을 실행합니다.
- **부모가 아무것도 받지 않으면:** 적지 않아도 부모의 생성자가 저절로 불립니다.

```dart
class Material {
  final String name;
  Material({required this.name}) {
    print("부모 $name");
  }
}

class Metal extends Material {
  Metal({required super.name}) {
    print("자식 $name");
  }
}

void main() {
  Metal(name: "니켈");
}
```

```text
부모 니켈
자식 니켈
```

## 눈여겨볼 차이

- **JavaScript의 순서:** `super(...)`를 부르기 전에는 `this`를 쓸 수 없습니다. 먼저 쓰면 실행할 때 오류가 납니다.
- **Python은 저절로 부르지 않습니다:** 자식에 `__init__`을 새로 만들고 `super().__init__`을 빼먹으면, 부모가 담을 값이 비어 있습니다.
- **Dart의 줄임:** `super.name`은 받은 값을 부모 생성자에 그대로 넘깁니다. 풀어 쓰면 `: super(name)`입니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `super.name = name`
- 보기: `Material(name)`
- 보기: `this.super(name)`

### 빈칸 Dart

- 보기: `super name`
- 보기: `this.name`
- 보기: `name`

### 출력 Python

```python
class Material:
    def __init__(self):
        self.name = "니켈"

class Metal(Material):
    def __init__(self):
        self.purity = 99

print(Metal().name)
```

- 답: `오류`
- 보기: `니켈`
- 보기: `None`
- 보기: `99`
- 풀이: 부모의 `__init__`이 불리지 않아 `name`이 만들어지지 않았습니다.
