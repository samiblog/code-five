# 클래스

- 하는 일: 값과 할 일을 한 묶음으로 만들고, 생성자의 여러 꼴과 게터를 씁니다.
- 견줄 카드: class-create, method-state, named-constructor, getter, to-string

## 묶음 만들기

클래스는 값과 그 값을 다루는 함수를 묶은 설계도입니다. 설계도로 만든 것 하나하나를 객체라고 합니다.

```dart
class Item {
  final String name;
  int tons;

  Item(this.name, this.tons);

  void add(int n) {
    tons += n;
  }
}

void main() {
  final item = Item("니켈", 30);
  item.add(5);
  print("${item.name} ${item.tons}");
}
```

```text
니켈 35
```

`name`과 `tons`는 객체마다 갖는 값이고 필드라고 부릅니다. `Item(this.name, this.tons);`는 객체를 만들 때 불리는 생성자입니다. `this.`을 붙이면 받은 값이 바로 필드에 담깁니다.

`add`처럼 클래스 안에 있는 함수는 메서드입니다. 안에서는 자기 필드를 이름만으로 씁니다.

## 이름 붙여 만들기

생성자에도 이름 붙은 인자를 씁니다. 필드가 여럿이면 이 꼴이 훨씬 읽기 쉽습니다.

```dart
class Trade {
  final String name;
  final int tons;
  final bool urgent;

  Trade({
    required this.name,
    required this.tons,
    this.urgent = false,
  });
}

void main() {
  final t = Trade(name: "리튬", tons: 5);
  print("${t.name} ${t.tons} ${t.urgent}");
}
```

```text
리튬 5 false
```

규칙은 함수와 같습니다. `required`를 붙이거나 기본값을 주거나, 필드 타입에 `?`를 붙입니다.

## 생성자를 더 두기

`클래스.이름` 꼴로 생성자를 더 만들 수 있습니다. 콜론 뒤에서 필드를 채우고, 계산이 여러 줄이면 `factory`를 붙여 직접 만들어 돌려줍니다.

```dart
class Item {
  final String name;
  final int price;
  Item(this.name, this.price);

  Item.free(this.name) : price = 0;

  factory Item.parse(String text) {
    final parts = text.split(":");
    final price = int.parse(parts[1]);
    return Item(parts[0], price);
  }
}

void main() {
  print(Item.free("견본").price);
  print(Item.parse("니켈:15").price);
}
```

```text
0
15
```

## 게터와 출력할 글

`get`을 붙이면 읽을 때마다 계산하는 속성이 됩니다. 쓰는 쪽은 괄호 없이 필드처럼 읽습니다.

`toString`은 객체를 출력할 때 나올 글을 정합니다. 모든 객체가 이미 갖고 있는 메서드라, 바꿔 쓴다는 뜻으로 `@override`를 적습니다.

```dart
class Plate {
  final int w, h;
  Plate(this.w, this.h);

  int get area => w * h;

  @override
  String toString() => "$w x $h";
}

void main() {
  final p = Plate(3, 4);
  print(p.area);
  print(p);
}
```

```text
12
3 x 4
```

## 더 짧은 꼴

Dart 3.13부터는 클래스 이름 옆에 필드와 생성자를 한꺼번에 적을 수 있습니다. 안에 더 적을 것이 없으면 세미콜론으로 끝냅니다.

```dart
class Item(
  final String name, {
  final int price = 0,
});

void main() {
  final a = Item("니켈", price: 15);
  final b = Item("견본");
  print(a.price + b.price);
  print(b.name);
}
```

```text
15
견본
```

값만 담는 작은 클래스에 알맞습니다. 아직 많은 코드가 앞의 꼴로 쓰여 있으니 둘 다 읽을 수 있으면 됩니다.

## 확인 문제

### 고르기

- 물음: `Item(this.name);`이 하는 일은?
- 답: 받은 값을 `name` 필드에 담는다
- 보기: `name` 필드를 출력한다
- 보기: `name`이라는 메서드를 부른다
- 보기: 다른 객체의 이름을 복사한다
- 풀이: `this.`이 붙은 인자는 같은 이름의 필드로 바로 들어갑니다.

### 출력

```dart
class Box {
  int n = 1;
  int get twice => n * 2;
}

void main() {
  final box = Box();
  box.n = 5;
  print(box.twice);
}
```

- 답: `10`
- 보기: `2`
- 보기: `5`
- 보기: `오류`
- 풀이: 게터는 읽을 때 계산합니다. `final box`여도 안의 `n`은 바꿀 수 있습니다.

### 출력

```dart
class Box {
  int n = 0;
}

void main() {
  final a = Box();
  final b = a;
  b.n = 7;
  print(a.n);
}
```

- 답: `7`
- 보기: `0`
- 보기: `14`
- 보기: `오류`
- 풀이: `b = a`는 복사가 아닙니다. 두 이름이 같은 객체를 가리킵니다.
