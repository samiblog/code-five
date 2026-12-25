# 부모 메서드에 덧붙이기

- 번호: 64
- 주제: 클래스와 상속
- 하는 일: 부모가 만든 글을 그대로 쓰고, 뒤에 순도만 붙입니다.

## 출력

```text
니켈, 순도 99%
```

## Python

```python
class Material:
    def label(self):
        return "니켈"

class Metal(Material):
    def label(self):
        name = super().label()
        return name + ", 순도 99%"

print(Metal().label())
```

- 핵심: `name = super().label()`

### 자세히

- **읽는 법:** `super().label()`은 부모의 `label`을 불러 그 글을 받습니다. 거기에 순도를 붙여 돌려줍니다. 부모가 바뀌면 자식도 함께 바뀝니다.
- **받은 값을 돌려주기:** 부모가 값을 돌려주는 메서드라면 자식도 `return`을 적어야 합니다. 빼먹으면 `None`이 나옵니다.
- **다른 메서드도:** `super()`로 부모의 어떤 메서드든 부를 수 있습니다. 하지만 자식에서 바꾸지 않은 메서드라면 `self.이름()`이 맞습니다.
- **`__str__`에도 씁니다:** 부모의 소개말에 덧붙일 때 `super().__str__()`을 부릅니다.
- **부모가 여럿일 때:** `super()`는 정해진 순서의 다음 클래스를 가리킵니다. 그 순서는 `클래스.__mro__`에서 봅니다.

```python
class Material:
    def rows(self):
        return ["이름", "가격"]

class Metal(Material):
    def rows(self):
        return super().rows() + ["순도"]

print(Metal().rows())
print([c.__name__ for c in Metal.__mro__])
```

```text
['이름', '가격', '순도']
['Metal', 'Material', 'object']
```

## JavaScript

```javascript
class Material {
  label() {
    return "니켈";
  }
}

class Metal extends Material {
  label() {
    return super.label() + ", 순도 99%";
  }
}

console.log(new Metal().label());
```

- 핵심: `return super.label() + ", 순도 99%";`
- 가릴 곳: `super.label()`

### 자세히

- **읽는 법:** `super.label()`은 지금 메서드가 아니라 부모의 `label`을 부릅니다. 돌려받은 글에 `", 순도 99%"`를 붙여 다시 돌려줍니다.
- **`this`는 그대로입니다:** 부모의 메서드 안에서도 `this`는 지금 이 자식 객체입니다. 그래서 자식이 담은 값을 그대로 읽습니다.
- **앞에도 뒤에도:** 부모의 일을 먼저 할지 나중에 할지는 `super.label()`을 적는 자리로 정합니다. 생성자의 `super(...)`와 달리 순서에 제한이 없습니다.
- **다른 메서드에서도:** `label` 안이 아니어도 `super.다른이름()`을 부를 수 있습니다. 다만 바꿔 쓰지 않은 메서드라면 `this.`로 충분합니다.

```javascript
class Material {
  constructor(name) {
    this.name = name;
  }
  save() {
    console.log(this.name, "저장");
  }
}
class Metal extends Material {
  save() {
    console.log("순도 확인");
    super.save();
  }
}

new Metal("니켈").save();
```

```text
순도 확인
니켈 저장
```

## Kotlin

```kotlin
open class Material {
    open fun label() = "니켈"
}

class Metal : Material() {
    override fun label() =
        super.label() + ", 순도 99%"
}

fun main() {
    println(Metal().label())
}
```

- 핵심: `super.label() + ", 순도 99%"`
- 가릴 곳: `super.label()`

### 자세히

- **읽는 법:** `super.label()`은 바꾸기 전의 부모 메서드를 부릅니다. `"니켈"`을 받아 뒤에 글을 덧붙인 것이 자식의 `label()`입니다. 부모의 글이 바뀌면 자식의 글도 따라 바뀝니다.
- **속성에도 씁니다:** `override val price get() = super.price + 1`처럼 부모의 속성값에 덧붙일 수 있습니다.
- **앞에 부를지 뒤에 부를지:** 순서를 마음대로 정합니다. 준비하는 일은 부모부터, 치우는 일은 자식부터 하는 것이 보통입니다.
- **약속이 여럿일 때:** 두 인터페이스에 이름과 인자가 같은 메서드가 있으면 반드시 직접 정해야 합니다. `super<Priced>.label()`처럼 꺾쇠로 누구의 것인지 고릅니다.

```kotlin
interface Named {
    fun label() = "니켈"
}

interface Priced {
    fun label() = "15달러"
}

class Item : Named, Priced {
    override fun label() =
        super<Named>.label() + " " +
            super<Priced>.label()
}

fun main() {
    println(Item().label())
}
```

```text
니켈 15달러
```

## Go

```go
package main

import "fmt"

type Material struct{}

func (Material) Label() string {
	return "니켈"
}

type Metal struct{ Material }

func (m Metal) Label() string {
	return m.Material.Label() + ", 순도 99%"
}

func main() {
	fmt.Println(Metal{}.Label())
}
```

- 핵심: `return m.Material.Label() + ", 순도 99%"`
- 가릴 곳: `m.Material.Label()`
- 없음: `super`가 없습니다. 품은 구조체의 이름을 적어 `m.Material.Label()`로 부릅니다.

### 자세히

- **읽는 법:** `m.Material`이 품은 구조체이고, `m.Material.Label()`이 그쪽 메서드입니다. 돌려받은 글 뒤에 `+`로 순도를 붙입니다.
- **이름을 빼면 끝나지 않습니다:** `m.Label()`이라고 적으면 자기 자신을 다시 부릅니다. 쌓이다가 `stack overflow`로 프로그램이 멈춥니다.
- **어느 것인지 분명합니다:** 여러 개를 품었을 때도 이름을 적으니 헷갈리지 않습니다. `m.Logging.Name`과 `m.Material.Name`처럼 골라 부릅니다.
- **감싸기에도 씁니다:** 인터페이스를 품어도 됩니다. 원래 것을 품고 메서드 하나만 새로 만들어 앞뒤에 일을 덧붙이면, 나머지 메서드는 그대로 지나갑니다. 기록을 남기거나 시간을 잴 때 자주 쓰는 방법입니다.

```go
type Source interface{ Price() int }

type Market struct{}

func (Market) Price() int { return 15 }

type WithFee struct{ Source }

func (w WithFee) Price() int {
	return w.Source.Price() + 2
}

func main() {
	fmt.Println(WithFee{Market{}}.Price())
	twice := WithFee{WithFee{Market{}}}
	fmt.Println(twice.Price())
}
```

```text
17
19
```

## Dart

```dart
class Material {
  String label() => "니켈";
}

class Metal extends Material {
  @override
  String label() =>
      super.label() + ", 순도 99%";
}

void main() {
  print(Metal().label());
}
```

- 핵심: `super.label() + ", 순도 99%";`
- 가릴 곳: `super.label()`

### 자세히

- **읽는 법:** `super.label()`은 부모가 만든 `label`을 부릅니다. 그 결과에 `+`로 글을 이어 새 값을 돌려줍니다.
- **문자열 안에 넣기:** `"${super.label()}, 순도 99%"`로 적어도 같습니다.
- **언제 부르나:** 부모가 하던 일을 지키면서 조금 더하려면 `super`를 부르고, 완전히 바꾸려면 부르지 않습니다. 부모의 준비 작업이 꼭 필요하면 첫 줄에, 정리 작업이면 마지막 줄에 부르는 것이 보통입니다.
- **바로 위만 부릅니다:** `super`는 한 단계 위의 것입니다. 할아버지 것을 건너뛰어 부르는 방법은 없습니다.
- **섞은 기능에도:** `with`로 기능을 섞었다면 `super`는 섞은 순서에서 바로 앞의 것을 가리킵니다.

```dart
class Material {
  void open() => print("문 열기");
}

class Nickel extends Material {
  @override
  void open() {
    super.open();
    print("순도 재기");
  }
}

void main() {
  Nickel().open();
}
```

```text
문 열기
순도 재기
```

## 눈여겨볼 차이

- **괄호:** Python만 `super()`처럼 괄호를 붙입니다. 나머지는 `super.`입니다.
- **자기 이름을 부르면:** `super` 자리에 자기 자신을 적으면 끝없이 자기를 부르다가 멈춥니다.

## 퀴즈

### 빈칸 Go

- 보기: `super.Label()`
- 보기: `Material.Label()`
- 보기: `m.super.Label()`

### 빈칸 JavaScript

- 보기: `super().label()`
- 보기: `this.label()`
- 보기: `Material.label()`

### 없는 언어

- 물음: 부모를 부르는 `super`가 없는 언어는?

### 출력 Kotlin

```kotlin
open class Base {
    open fun run() = print("A")
}

class Child : Base() {
    override fun run() {
        super.run()
        println("B")
    }
}

fun main() = Child().run()
```

- 답: `AB`
- 보기: `BA`
- 보기: `B`
- 보기: `A`
- 풀이: 부모의 메서드를 먼저 부르고 나서 자기 일을 합니다.
