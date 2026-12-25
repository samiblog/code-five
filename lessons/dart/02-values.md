# 이름과 값

- 하는 일: 값에 이름을 붙이는 세 가지 방법과 기본 타입을 익힙니다.
- 견줄 카드: variable, constant, division, convert-type

## var로 이름 붙이기

값에 이름을 붙인 것을 변수라고 합니다. `var`로 만들고, 다음부터는 이름만 적어 바꿉니다.

```dart
void main() {
  var price = 100;
  price = price + 5;
  price += 10;
  print(price);
}
```

```text
115
```

`price += 10`은 `price = price + 10`의 줄임입니다.

처음 넣은 값이 정수라서 `price`는 정수만 담습니다. 여기에 글을 넣는 코드는 실행 전에 막힙니다.

```dart
void main() {
  var price = 100;
  price = "미정";
  print(price);
}
```

```text
오류: can't be assigned
```

## 기본 타입

타입은 값의 종류입니다. 자주 쓰는 것은 넷입니다.

- `int`: 정수입니다. `105`
- `double`: 소수입니다. `98.5`
- `String`: 글입니다. `"니켈"`
- `bool`: 참과 거짓입니다. `true`, `false`

`var` 자리에 타입을 직접 적어도 됩니다. 짐작할 값이 없거나 뜻을 분명히 하고 싶을 때 씁니다.

```dart
void main() {
  int count = 7;
  double rate = 1320.5;
  bool open = true;
  print(count * rate);
  print(open);
  print(count / 2);
  print(count ~/ 2);
  print(count % 2);
}
```

```text
9243.5
true
3.5
3
1
```

`/`의 결과는 늘 `double`입니다. 몫만 정수로 얻으려면 `~/`, 나머지는 `%`를 씁니다.

## 바뀌지 않는 값

한 번 정하고 바꾸지 않을 값은 `final`로 만듭니다. 다시 넣으려고 하면 실행 전에 막아 줍니다.

`const`는 더 엄격해서, 실행하기 전에 이미 정해지는 값에만 씁니다.

```dart
void main() {
  const poundsPerTon = 2204.62;
  final tons = 3;
  final pounds = tons * poundsPerTon;
  print(pounds.round());
}
```

```text
6614
```

`round()`는 가까운 정수로 바꾸는 메서드입니다. 메서드는 값 뒤에 점을 찍어 부르는 함수입니다.

처음에는 모두 `final`로 만들고, 정말 바꿔야 할 때만 `var`로 고치는 것이 Dart에서 흔한 습관입니다.

## 타입 바꾸기

`int`는 `double` 변수에 저절로 들어가지 않습니다. `toDouble()`과 `toInt()`로 직접 바꿉니다. `double x = 3;`처럼 숫자를 바로 적을 때만 그냥 됩니다.

```dart
void main() {
  final n = 105;
  final double x = n.toDouble();
  print(x);
  print(98.9.toInt());
  print(int.parse("15") + 1);
}
```

```text
105.0
98
16
```

`toInt()`는 반올림하지 않고 소수점 아래를 버립니다. `int.parse`는 글을 정수로 읽습니다.

## 확인 문제

### 고르기

- 물음: 한 번 정한 뒤 바꾸지 않을 값에 알맞은 것은?
- 답: `final`
- 보기: `var`
- 보기: `void`
- 보기: `double`
- 풀이: `final`로 만든 이름에는 값을 다시 넣을 수 없습니다.

### 출력

```dart
void main() {
  print(6 / 2);
}
```

- 답: `3.0`
- 보기: `3`
- 보기: `0`
- 보기: `오류`
- 풀이: `/`는 딱 나누어져도 소수를 줍니다. `6 ~/ 2`라면 `3`입니다.

### 출력

```dart
void main() {
  final price = 100;
  price = 105;
  print(price);
}
```

- 답: `오류`
- 보기: `100`
- 보기: `105`
- 보기: `205`
- 풀이: `final`에 값을 다시 넣는 코드는 실행 전에 막힙니다.
