# 종류와 모양

- 하는 일: enum, 레코드, 패턴, sealed로 값의 종류를 나누고 빠짐없이 다룹니다.
- 견줄 카드: enum, two-results, sealed, type-check, equality

## enum: 정해진 이름들

고를 수 있는 값이 몇 개로 정해져 있으면 `enum`으로 만듭니다. 글로 두면 오타가 나도 모르지만, `enum`은 없는 이름을 실행 전에 막습니다.

```dart
enum Grade { low, middle, high }

String label(Grade g) => switch (g) {
  Grade.low => "낮음",
  Grade.middle => "보통",
  Grade.high => "높음",
};

void main() {
  print(label(Grade.high));
  print(Grade.values.length);
  print(Grade.low.name);
}
```

```text
높음
3
low
```

세 값을 모두 적었으니 `_`가 없어도 됩니다. 나중에 값을 하나 더하면 이 `switch`가 막히면서 고칠 곳을 알려 줍니다.

타입이 분명한 자리에서는 `Grade.high`를 `.high`로 줄일 수 있습니다. Dart 3.10부터 됩니다.

## 레코드: 이름 없는 묶음

클래스를 만들 만큼 크지 않은 묶음은 괄호로 바로 묶습니다. 함수에서 값 둘을 돌려줄 때 좋습니다.

```dart
(int, int) lowHigh(List<int> p) {
  final s = [...p]..sort();
  return (s.first, s.last);
}

void main() {
  final prices = [105, 98, 110];
  final (low, high) = lowHigh(prices);
  print("$low $high");

  final item = (name: "니켈", price: 15);
  print(item.name);
  print(item == (name: "니켈", price: 15));
}
```

```text
98 110
니켈
true
```

칸에 이름을 붙이면 점으로 꺼내고, 붙이지 않으면 `$1`, `$2`로 꺼냅니다. 레코드는 내용이 같으면 `==`가 참입니다.

`..sort()`는 정렬한 뒤 그 리스트를 그대로 돌려주는 꼴입니다. 마지막 편에서 다시 다룹니다.

## 패턴: 모양으로 꺼내기

방금 본 `final (low, high) = ...`가 패턴입니다. 값의 모양을 적어 놓으면, 맞는지 확인하면서 안의 값을 꺼냅니다. `switch`와 `if`에서도 씁니다.

```dart
String read(Object x) => switch (x) {
  int n when n < 0 => "음수",
  int n => "정수 $n",
  [int a, int b] => "둘의 합 ${a + b}",
  {"price": int p} => "가격 $p",
  _ => "모름",
};

void main() {
  print(read(7));
  print(read(-7));
  print(read([3, 4]));
  print(read({"price": 15}));
  if ((1, "니켈") case (1, String name)) {
    print(name);
  }
}
```

```text
정수 7
음수
둘의 합 7
가격 15
니켈
```

`int n`은 정수인지 보고 `n`이라는 이름을 붙입니다. `when`은 조건을 덧붙입니다. 대괄호는 값이 둘인 리스트, 중괄호는 그 키가 있는 맵에 맞습니다.

## sealed: 종류마다 다른 값

종류가 정해져 있는데 담는 값이 서로 다르면 `sealed class`를 씁니다. 자식은 같은 파일에만 둘 수 있어서, 컴파일러가 종류를 모두 압니다. 컴파일러는 실행하기 전에 코드를 번역하고 검사하는 프로그램입니다.

```dart
sealed class Quote {}

class Price extends Quote {
  final int won;
  Price(this.won);
}

class Missing extends Quote {
  final String why;
  Missing(this.why);
}

String text(Quote q) => switch (q) {
  Price(:final won) => "$won원",
  Missing(:final why) => "없음: $why",
};

void main() {
  print(text(Price(1300)));
  print(text(Missing("휴장")));
}
```

```text
1300원
없음: 휴장
```

`Price(:final won)`은 `Price`인지 보고 그 안의 `won`을 꺼냅니다.

`null`이나 빈 글로 실패를 나타내는 대신 종류로 나누면, 받는 쪽이 실패를 잊을 수 없습니다.

## 확인 문제

### 고르기

- 물음: `sealed` 클래스를 `switch` 식에서 다룰 때 좋은 점은?
- 답: 빠뜨린 종류를 실행 전에 알려 준다
- 보기: 종류를 다른 파일에서 늘릴 수 있다
- 보기: 부모의 객체를 바로 만들 수 있다
- 보기: 실행할 때 종류를 저절로 만든다
- 풀이: 종류가 모두 한 파일에 있어 컴파일러가 빠진 것을 찾아 줍니다.

### 출력

```dart
void main() {
  final r = (3, name: "니켈", 8);
  print(r.$2);
}
```

- 답: `8`
- 보기: `니켈`
- 보기: `3`
- 보기: `오류`
- 풀이: `$2`는 이름 없는 칸 가운데 둘째입니다. 이름 붙은 칸은 세지 않습니다.

### 출력

```dart
String f(Object x) => switch (x) {
  [int a, int b] => "$a$b",
  List() => "목록",
  _ => "모름",
};

void main() {
  print(f([1, 2, 3]));
}
```

- 답: `목록`
- 보기: `12`
- 보기: `123`
- 보기: `모름`
- 풀이: 첫 줄은 값이 꼭 둘일 때만 맞습니다. 셋이라서 다음 줄로 갑니다.
