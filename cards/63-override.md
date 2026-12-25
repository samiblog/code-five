# 물려받은 메서드 바꿔 쓰기

- 번호: 63
- 주제: 클래스와 상속
- 하는 일: 부모의 단위는 톤, 자식의 단위는 킬로그램으로 바꿉니다.

## 출력

```text
톤
킬로그램
```

## Python

```python
class Material:
    def unit(self):
        return "톤"

class Lithium(Material):
    def unit(self):
        return "킬로그램"

print(Material().unit())
print(Lithium().unit())
```

- 핵심: `return "킬로그램"`

### 자세히

- **읽는 법:** `Lithium`에 부모와 이름이 같은 `unit`을 다시 적었습니다. `Lithium` 객체에서는 새것이, `Material` 객체에서는 원래 것이 불립니다.
- **부모의 메서드도 새것을 씁니다:** 부모의 다른 메서드가 `self.unit()`을 부르면, 자식 객체일 때는 자식의 `unit`이 불립니다. 그래서 부모를 고치지 않고 일부만 바꿀 수 있습니다.
- **인자는 똑같이:** 받는 인자가 부모와 다르면 부모 자리에 자식을 넘길 때 오류가 납니다. 더 받을 것이 있으면 기본값을 줍니다.
- **값도 바꿉니다:** 클래스에 바로 적은 값도 자식에서 같은 이름으로 다시 적으면 바뀝니다. 메서드 대신 값 하나면 될 때 간단합니다.

```python
class Material:
    unit = "톤"

    def label(self, n):
        return f"{n}{self.unit}"

class Lithium(Material):
    unit = "킬로그램"

print(Material().label(30))
print(Lithium().label(30))
```

```text
30톤
30킬로그램
```

## JavaScript

```javascript
class Material {
  unit() {
    return "톤";
  }
}

class Lithium extends Material {
  unit() {
    return "킬로그램";
  }
}

console.log(new Material().unit());
console.log(new Lithium().unit());
```

- 핵심: `class Lithium extends Material {`
- 가릴 곳: `extends Material`

### 자세히

- **읽는 법:** `Lithium` 안에 부모와 같은 이름 `unit()`을 다시 적었습니다. 자기 클래스에서 먼저 찾으므로 리튬 객체에서는 새로 적은 쪽이 불립니다. 부모의 것은 그대로 남아 있습니다.
- **부모 코드에서도 바뀝니다:** 부모의 다른 메서드가 `this.unit()`을 부르면, 자식 객체에서는 자식의 것이 불립니다. 틀은 부모에 두고 다른 부분만 바꿀 수 있습니다.
- **필드도 덮입니다:** 부모에 `unit = "톤"`, 자식에 `unit = "킬로그램"`이라고 적으면 나중에 채워지는 자식 값이 남습니다. 값 하나만 다르면 이 편이 짧습니다.
- **받는 값은 맞추기:** 부모와 다른 인자를 받게 바꿔도 막지 않습니다. 함께 쓰는 코드가 헷갈리지 않게 같은 모양을 지킵니다.

```javascript
class Material {
  unit() {
    return "톤";
  }
  label() {
    return `단위: ${this.unit()}`;
  }
}
class Lithium extends Material {
  unit() {
    return "킬로그램";
  }
}

console.log(new Material().label());
console.log(new Lithium().label());
```

```text
단위: 톤
단위: 킬로그램
```

## Kotlin

```kotlin
open class Material {
    open fun unit() = "톤"
}

class Lithium : Material() {
    override fun unit() = "킬로그램"
}

fun main() {
    println(Material().unit())
    println(Lithium().unit())
}
```

- 핵심: `override fun unit() = "킬로그램"`
- 가릴 곳: `override fun`

### 자세히

- **읽는 법:** 부모의 `open fun unit()`은 바꿔도 된다고 열어 둔 메서드입니다. 자식의 `override fun unit()`이 같은 이름으로 새 내용을 적습니다. `Lithium().unit()`을 부르면 자식의 것이 실행됩니다.
- **이름과 인자가 같아야 합니다:** 부모에 없는 이름에 `override`를 붙이면 컴파일 오류입니다. 덕분에 이름을 잘못 적은 것을 바로 압니다.
- **속성도 바꿉니다:** `open val unit = "톤"`을 자식에서 `override val unit = "킬로그램"`으로 바꿉니다.
- **더는 못 바꾸게:** `override`한 메서드는 그 클래스가 `open`이면 손자도 바꿀 수 있습니다. 막으려면 `final override fun`이라고 적습니다.
- **부모 코드가 부를 때도 자식 것:** 부모의 다른 메서드 안에서 `unit()`을 불러도, 실제 객체가 자식이면 자식의 것이 불립니다.

```kotlin
open class Material {
    open val unit = "톤"
    fun report(n: Int) = println("$n$unit")
}

class Lithium : Material() {
    override val unit = "킬로그램"
}

fun main() {
    Material().report(3)
    Lithium().report(3)
}
```

```text
3톤
3킬로그램
```

## Go

```go
package main

import "fmt"

type Material struct{}

func (Material) Unit() string {
	return "톤"
}

type Lithium struct{ Material }

func (Lithium) Unit() string {
	return "킬로그램"
}

func main() {
	fmt.Println(Material{}.Unit())
	fmt.Println(Lithium{}.Unit())
}
```

- 핵심: `func (Lithium) Unit() string {`
- 가릴 곳: `Lithium`
- 없음: 바꿔 쓰는 것이 아니라 가리는 것입니다. 같은 이름의 메서드를 만들면 바깥 것이 먼저 불리지만, `Material`의 다른 메서드는 여전히 자기 것을 부릅니다.

### 자세히

- **읽는 법:** `Lithium`은 `Material`을 품었으니 `Unit`이 이미 있습니다. 거기에 `func (Lithium) Unit()`을 새로 달면 얕은 쪽, 곧 `Lithium`의 것이 먼저 불립니다.
- **가려졌을 뿐 남아 있습니다:** `Lithium{}.Material.Unit()`이라고 부르면 ‘톤’이 나옵니다.
- **안쪽은 바깥을 모릅니다:** `Material`에 `Label`이 있고 그 안에서 `m.Unit()`을 부른다면, `Lithium`에서 불러도 ‘톤’이 나옵니다. 받는 이가 언제나 `Material`이기 때문입니다. 다른 언어에서 온 사람이 가장 많이 걸리는 곳입니다.
- **바뀌는 부분은 넘겨받기:** 틀은 하나이고 단위만 다르면, 틀을 함수로 빼고 단위를 인터페이스로 받습니다. 그러면 넘긴 타입의 `Unit`이 불립니다.
- **알려 주는 표시가 없습니다:** 이름을 `Units`로 잘못 적으면 가리지 못하고 새 메서드만 생깁니다. 오류도 나지 않으니 시험으로 확인합니다.

```go
type Material struct{}

func (Material) Unit() string { return "t" }
func (m Material) Label() string {
	return "단위 " + m.Unit()
}

type Lithium struct{ Material }

func (Lithium) Unit() string { return "kg" }

func main() {
	fmt.Println(Lithium{}.Unit())
	fmt.Println(Lithium{}.Label())
}
```

```text
kg
단위 t
```

## Dart

```dart
class Material {
  String unit() => "톤";
}

class Lithium extends Material {
  @override
  String unit() => "킬로그램";
}

void main() {
  print(Material().unit());
  print(Lithium().unit());
}
```

- 핵심: `@override`
- 가릴 곳: `@override`

### 자세히

- **읽는 법:** 자식에 부모와 이름이 같은 메서드를 적으면 자식 것이 불립니다. 위의 `@override`는 바꿔 쓴다는 표시입니다.
- **모양이 맞아야 합니다:** 부모가 `String`을 돌려주면 자식도 `String`이어야 합니다. 받는 인자도 부모와 맞지 않으면 실행 전에 막습니다.
- **더 좁은 타입은 됩니다:** 부모가 `num`을 돌려줄 때 자식이 `int`를 돌려주는 것은 괜찮습니다. 쓰는 쪽에서 보면 `int`도 `num`이기 때문입니다.
- **게터도 바꿉니다:** `String get unit`도 같은 방법으로 바꿔 씁니다. 부모의 메서드가 `unit`을 읽고 있었다면 이제 자식의 값이 나옵니다.
- **`static`은 아닙니다:** 클래스에 딸린 `static` 함수는 물려받지도, 바꿔 쓰지도 않습니다.

```dart
class Material {
  String get unit => "톤";
  void show() => print("단위 $unit");
}

class Lithium extends Material {
  @override
  String get unit => "킬로그램";
}

void main() {
  Material().show();
  Lithium().show();
}
```

```text
단위 톤
단위 킬로그램
```

## 눈여겨볼 차이

- **Kotlin은 꼭 적습니다:** 부모에는 `open`, 자식에는 `override`가 있어야 합니다. 하나라도 없으면 실행되지 않습니다.
- **Dart의 `@override`:** 빼도 돌아가지만, 적어 두면 이름을 잘못 썼을 때 분석 도구가 알려 줍니다.
- **Python과 JavaScript:** 표시할 문법이 없어서, 이름을 잘못 적으면 새 메서드가 하나 더 생길 뿐입니다. Python 3.12부터는 타입 검사 도구가 읽는 `@override`가 있습니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `fun`
- 보기: `open fun`
- 보기: `super fun`

### 빈칸 Go

- 보기: `Material`
- 보기: `Lithium Material`
- 보기: `Lithium override`

### 출력 Go

```go
type Material struct{}

func (Material) Unit() string {
	return "톤"
}
func (m Material) Show() {
	fmt.Println(m.Unit())
}

type Lithium struct{ Material }

func (Lithium) Unit() string {
	return "킬로그램"
}

func main() {
	Lithium{}.Show()
}
```

- 답: `톤`
- 보기: `킬로그램`
- 보기: `오류`
- 보기: `톤킬로그램`
- 풀이: `Show`는 `Material`의 메서드라서 `Material`의 `Unit`을 부릅니다. 상속이라면 킬로그램이 나왔을 것입니다.
