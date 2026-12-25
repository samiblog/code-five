# 물려받고 섞기

- 하는 일: extends로 물려받고, implements로 약속을 지키고, mixin으로 기능을 섞습니다.
- 견줄 카드: inherit, override, abstract, interface, mixin

## extends로 물려받기

`class 자식 extends 부모`라고 적으면 부모의 필드와 메서드가 자식 것이 됩니다. 부모의 것을 바꿔 쓸 때는 `@override`를 적습니다.

```dart
class Material {
  final String name;
  Material(this.name);
  String unit() => "톤";
  void show() => print("$name ${unit()}");
}

class Lithium extends Material {
  Lithium() : super("리튬");

  @override
  String unit() => "킬로그램";
}

void main() {
  Material("철광석").show();
  Lithium().show();
}
```

```text
철광석 톤
리튬 킬로그램
```

`super("리튬")`은 부모의 생성자를 부릅니다. `show`는 부모에 하나만 있는데도, 리튬에서 부르면 바꿔 쓴 `unit`이 불립니다.

받은 값을 부모에게 그대로 넘길 때는 `Metal(super.name);`처럼 줄여 씁니다.

## 빈칸을 남긴 부모

`abstract class`는 객체를 바로 만들 수 없는 클래스입니다. 몸통이 없는 메서드를 두면 자식이 꼭 채워야 합니다.

```dart
abstract class Material {
  int price();
  void report() => print("가격 ${price()}");
}

class Nickel extends Material {
  @override
  int price() => 15;
}

void main() {
  Nickel().report();
}
```

```text
가격 15
```

자식이 `price`를 빠뜨리면 실행 전에 막힙니다.

## implements로 약속 지키기

`extends`는 부모의 코드를 물려받는 것이고, `implements`는 메서드 모양만 약속하는 것입니다. 몸통은 모두 직접 만듭니다.

약속만 적는 클래스는 `abstract interface class`로 만듭니다. `implements` 뒤에는 쉼표로 여러 개를 적을 수 있습니다.

```dart
abstract interface class Priced {
  int price();
}

class Ore implements Priced {
  @override
  int price() => 105;
}

class Freight implements Priced {
  @override
  int price() => 12;
}

void main() {
  final all = <Priced>[Ore(), Freight()];
  var sum = 0;
  for (final p in all) {
    sum += p.price();
  }
  print(sum);
}
```

```text
117
```

원료와 운임은 한 종류가 아니지만, 가격을 묻는 약속은 함께 지킬 수 있습니다. 이런 때는 상속보다 약속이 맞습니다.

## mixin으로 섞기

부모는 하나만 둘 수 있습니다. 여러 클래스에 같은 기능을 넣고 싶으면 `mixin`으로 만들어 `with`로 섞습니다.

```dart
mixin Logging {
  final List<String> logs = [];
  void log(String s) => logs.add(s);
}

mixin Stock {
  int tons = 0;
}

class Warehouse with Logging, Stock {
  void put(int n) {
    tons += n;
    log("+$n");
  }
}

void main() {
  final w = Warehouse();
  w.put(30);
  w.put(5);
  print(w.tons);
  print(w.logs);
}
```

```text
35
[+30, +5]
```

고르는 기준은 이렇습니다. ‘한 종류다’면 `extends`, ‘이 일을 할 수 있다’는 약속이면 `implements`, 여러 곳에 붙일 기능이면 `with`입니다.

셋 다 필요 없이 다른 객체를 필드로 들고 쓰면 되는 때도 많습니다. 간단한 쪽을 먼저 생각합니다.

## 확인 문제

### 고르기

- 물음: 부모의 코드를 물려받지 않고 메서드 약속만 지키는 말은?
- 답: `implements`
- 보기: `extends`
- 보기: `with`
- 보기: `super`
- 풀이: `implements`는 모양만 약속하므로 몸통을 모두 직접 적습니다.

### 출력

```dart
class A {
  String who() => "A";
  String hi() => "나는 ${who()}";
}

class B extends A {
  @override
  String who() => "B";
}

void main() {
  print(B().hi());
}
```

- 답: `나는 B`
- 보기: `나는 A`
- 보기: `나는 AB`
- 보기: `오류`
- 풀이: `hi`는 부모 것이지만, 그 안의 `who`는 실제 객체인 `B`의 것이 불립니다.

### 출력

```dart
abstract class Material {
  int price();
}

void main() {
  print(Material().price());
}
```

- 답: `오류`
- 보기: `0`
- 보기: `null`
- 보기: `15`
- 풀이: 추상 클래스로는 객체를 만들 수 없어 실행 전에 막힙니다.
