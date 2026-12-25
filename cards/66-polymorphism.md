# 여러 종류를 한 목록에 담기

- 번호: 66
- 주제: 클래스와 상속
- 하는 일: 종류가 다른 원료를 한 목록에 담고, 똑같은 이름으로 불러 각자 답하게 합니다.

## 출력

```text
톤
킬로그램
```

## Python

```python
class Ore:
    def unit(self):
        return "톤"

class Lithium:
    def unit(self):
        return "킬로그램"

for m in [Ore(), Lithium()]:
    print(m.unit())
```

- 핵심: `print(m.unit())`

### 자세히

- **읽는 법:** 반복문은 `m`이 무엇인지 묻지 않고 `m.unit()`을 부릅니다. `Ore`는 톤, `Lithium`은 킬로그램이라고 각자 답합니다.
- **내장 함수도 그렇습니다:** `len`은 글, 목록, 사전에 모두 통합니다. 저마다 `__len__`을 가졌기 때문입니다. 내 클래스에도 `__len__`을 만들면 `len`이 됩니다.
- **종류를 더할 때:** `unit`이 있는 새 클래스를 목록에 넣으면 됩니다. 반복문은 고치지 않습니다.
- **먼저 묻지 않습니다:** 타입을 확인하고 부르기보다, 그냥 부르고 안 되면 예외로 받는 것이 Python의 흔한 방식입니다.
- **약속을 적어 두기:** 어떤 메서드가 필요한지 알리려면 `Protocol`이나 추상 클래스로 적습니다.

```python
class Warehouse:
    def __init__(self, items):
        self.items = items

    def __len__(self):
        return len(self.items)

w = Warehouse(["니켈", "리튬", "구리"])
for x in ["철광석", {"니켈": 15}, w]:
    print(len(x))
```

```text
3
1
3
```

## JavaScript

```javascript
class Ore {
  unit() {
    return "톤";
  }
}

class Lithium {
  unit() {
    return "킬로그램";
  }
}

const all = [new Ore(), new Lithium()];
for (const m of all) {
  console.log(m.unit());
}
```

- 핵심: `console.log(m.unit());`
- 가릴 곳: `m.unit()`

### 자세히

- **읽는 법:** `all`에는 종류가 다른 객체 둘이 들어 있습니다. `m.unit()`은 그때그때 `m`에 담긴 객체의 메서드를 찾아 부릅니다. 배열에는 어떤 값이든 섞어 담을 수 있습니다.
- **부르는 쪽은 그대로:** 새 원료가 생기면 `unit`을 가진 클래스를 하나 더 만들어 배열에 넣습니다. `for` 안은 고치지 않습니다.
- **종류 이름이 필요하면:** `m.constructor.name`이 클래스 이름을 줍니다. 기록을 남길 때는 좋지만, 이것으로 `if`를 나누면 이 방식을 쓰는 뜻이 없어집니다.
- **메서드가 없을 수도 있으면:** `m.unit?.()`은 메서드가 없으면 부르지 않고 `undefined`를 돌려줍니다.

```javascript
class Ore {
  unit() {
    return "톤";
  }
}

const all = [new Ore(), { name: "석탄" }];
for (const m of all) {
  const unit = m.unit?.() ?? "모름";
  console.log(m.constructor.name, unit);
}
```

```text
Ore 톤
Object 모름
```

## Kotlin

```kotlin
interface Material {
    fun unit(): String
}

class Ore : Material {
    override fun unit() = "톤"
}

class Lithium : Material {
    override fun unit() = "킬로그램"
}

fun main() {
    val all =
        listOf<Material>(Ore(), Lithium())
    for (m in all) println(m.unit())
}
```

- 핵심: `listOf<Material>(Ore(), Lithium())`
- 가릴 곳: `listOf<Material>`

### 자세히

- **읽는 법:** `listOf<Material>(…)`은 `Material` 약속을 지키는 객체라면 무엇이든 담는 목록입니다. `m.unit()`을 부르면 그 차례에 담긴 객체가 자기 방식으로 답합니다.
- **꺾쇠를 빼도 됩니다:** `listOf(Ore(), Lithium())`이라고만 적어도 컴파일러가 공통 타입인 `Material`을 찾아냅니다. 뜻을 분명히 하려고 적은 것입니다.
- **약속에 있는 것만 부릅니다:** `Lithium`에만 있는 메서드는 `m`으로 바로 부를 수 없습니다. `if (m is Lithium)`으로 확인한 안에서 부르거나, `filterIsInstance<Lithium>()`으로 그 종류만 골라냅니다.
- **종류를 더하기 쉽습니다:** 새 클래스를 만들어 목록에 넣으면 끝입니다. 돌면서 부르는 코드는 고치지 않습니다. 거꾸로 할 일을 자주 더한다면 `sealed`와 `when`이 편합니다.

```kotlin
interface Material {
    fun unit(): String
}

class Ore : Material {
    override fun unit() = "톤"
}

class Lithium(val n: Int) : Material {
    override fun unit() = "킬로그램"
}

fun main() {
    val all = listOf(Ore(), Lithium(30))
    println(all.map { it.unit() })
    println(all.filterIsInstance<Lithium>()
        .sumOf { it.n })
}
```

```text
[톤, 킬로그램]
30
```

## Go

```go
package main

import "fmt"

type Material interface{ Unit() string }

type Ore struct{}

func (Ore) Unit() string { return "톤" }

type Lithium struct{}

func (Lithium) Unit() string {
	return "킬로그램"
}

func main() {
	all := []Material{Ore{}, Lithium{}}
	for _, m := range all {
		fmt.Println(m.Unit())
	}
}
```

- 핵심: `all := []Material{Ore{}, Lithium{}}`
- 가릴 곳: `[]Material`

### 자세히

- **읽는 법:** `[]Material{Ore{}, Lithium{}}`은 약속을 지키는 값들의 목록입니다. 구조체는 서로 다르지만 둘 다 `Unit()`이 있어서 담깁니다. `m.Unit()`은 담긴 것의 메서드를 부릅니다.
- **인터페이스 값의 속:** 실제 타입과 실제 값이 함께 들어 있습니다. `%T`로 출력하면 `main.Ore`처럼 실제 타입이 보입니다.
- **약속에 있는 것만 부릅니다:** `m`으로는 `Unit()`만 부를 수 있습니다. `Ore`에 다른 필드나 메서드가 있어도 바로 쓸 수 없습니다. 꼭 필요하면 타입 스위치로 꺼냅니다.
- **목록끼리는 바뀌지 않습니다:** `[]Ore`를 `[]Material` 자리에 넘길 수 없습니다. 반복문으로 하나씩 옮겨 담아야 합니다.
- **빈 인터페이스 값:** 아무것도 담지 않은 `var m Material`은 `nil`입니다. 거기서 `m.Unit()`을 부르면 실행 중에 멈춥니다.

```go
type Material interface{ Unit() string }

type Ore struct{}

func (Ore) Unit() string { return "톤" }

func main() {
	ores := []Ore{{}, {}}
	var all []Material
	for _, o := range ores {
		all = append(all, o)
	}
	fmt.Println(len(all), all[0].Unit())
	fmt.Printf("%T\n", all[0])
}
```

```text
2 톤
main.Ore
```

## Dart

```dart
abstract interface class Material {
  String unit();
}

class Ore implements Material {
  String unit() => "톤";
}

class Lithium implements Material {
  String unit() => "킬로그램";
}

void main() {
  List<Material> all = [Ore(), Lithium()];
  for (final m in all) print(m.unit());
}
```

- 핵심: `List<Material> all = [Ore(), Lithium()];`
- 가릴 곳: `List<Material>`

### 자세히

- **읽는 법:** `List<Material> all`은 `Material`이라는 약속을 지킨 객체만 담는 목록입니다. 반복문은 종류를 묻지 않고 `m.unit()`만 부르고, 답은 객체마다 다릅니다.
- **타입을 적는 까닭:** `final all = [Ore(), Lithium()];`이라고만 적으면 공통 타입을 짐작합니다. 뜻을 분명히 하려면 `<Material>[...]`처럼 적습니다.
- **약속에 있는 것만 부릅니다:** `Ore`에만 있는 메서드는 `m`으로 부를 수 없습니다. 필요하면 `if (m is Ore)`로 확인한 뒤 부릅니다.
- **함수도 같은 방식으로:** 인자 타입을 `Material`로 적으면 나중에 만든 종류도 그대로 받습니다. 함수는 고치지 않습니다.
- **종류가 정해져 있다면:** 새 종류보다 새 일이 자주 늘어나면, `sealed` 클래스와 `switch`로 한곳에 모으는 편이 나을 수 있습니다.

```dart
abstract interface class Material {
  int cost(int count);
}

class Ore implements Material {
  int cost(int count) => count * 100;
}

class Metal implements Material {
  int cost(int count) => count * 900 + 50;
}

void main() {
  final all = <Material>[Ore(), Metal()];
  final sum =
      all.fold(0, (a, m) => a + m.cost(2));
  print(sum);
}
```

```text
2050
```

## 눈여겨볼 차이

- **어떤 메서드가 불리나:** 변수의 타입이 아니라 실제로 담긴 객체의 것이 불립니다. 다섯 언어가 모두 같습니다.
- **Python과 JavaScript:** 공통 부모나 약속이 없어도 이름만 맞으면 됩니다. 없는 객체가 섞여 있으면 그 차례에 오류가 납니다.
- **조건문이 줄어듭니다:** 종류마다 `if`로 나누던 코드를 각 클래스 안으로 옮긴 것입니다.

## 퀴즈

### 빈칸 Go

- 보기: `[]any`
- 보기: `[]Ore`
- 보기: `Material`

### 빈칸 Kotlin

- 보기: `listOf<Ore>`
- 보기: `listOf<Any>`
- 보기: `listOf<Lithium>`

### 출력 JavaScript

```javascript
class Coal {}

const m = new Coal();
console.log(m.unit());
```

- 답: `오류`
- 보기: `undefined`
- 보기: `톤`
- 보기: `킬로그램`
- 풀이: `unit`이라는 메서드가 없는 객체라서, 그 메서드를 부르는 순간 `TypeError`가 납니다.
