# 라이브러리와 마무리

- 하는 일: 코드를 나누고 확장하는 방법을 보고, 배운 것을 모아 짧은 프로그램을 씁니다.
- 견줄 카드: private, extension, json, regex

## 불러오기와 감추기

다른 파일의 코드를 쓰려면 맨 위에 `import`를 적습니다. `dart:`로 시작하면 기본 라이브러리, `package:`로 시작하면 더해서 쓰는 꾸러미, `"item.dart"`처럼 적으면 내 파일입니다.

`as 이름`을 붙이면 그 이름을 앞에 달아 부르고, `show 이름`을 붙이면 그것만 가져옵니다.

```dart
import "dart:convert" show jsonDecode;
import "dart:math" as math;

void main() {
  print(math.max(105, 98));
  print(math.sqrt(16));
  final row = jsonDecode('{"price": 15}');
  print(row["price"]);
}
```

```text
105
4.0
15
```

이름 앞에 밑줄을 붙이면 그 파일 밖에서 보이지 않습니다. 필드, 함수, 클래스에 모두 통합니다. 파일 하나가 라이브러리 하나라고 보면 됩니다.

## 확장 메서드와 연쇄

`extension`은 이미 있는 타입에 메서드를 더합니다. 기본 리스트에 없는 `sum`도 이렇게 만듭니다.

연쇄 `..`은 같은 객체에 여러 일을 시키고, 마지막에 그 객체를 돌려줍니다. `sort()`처럼 돌려주는 값이 없는 메서드를 이어 쓸 때 좋습니다.

```dart
extension Sum on Iterable<int> {
  int get sum => fold(0, (a, b) => a + b);
}

void main() {
  final prices = [105, 98]
    ..add(110)
    ..sort();
  print(prices);
  print(prices.sum);
}
```

```text
[98, 105, 110]
313
```

점 하나는 메서드가 돌려준 값으로, 점 둘은 처음 객체로 이어 갑니다.

## 자주 빠지는 함정

- **리스트의 `==`:** 내용이 같아도 따로 만들었으면 거짓입니다. 집합과 맵도 그렇습니다. 레코드는 칸의 값을 견줍니다.
- **`map`만 부르기:** 꺼내지 않으면 실행되지 않습니다. 일을 시킬 때는 `for`를 씁니다.
- **`final` 리스트:** 다른 리스트를 넣지 못할 뿐, `add`는 됩니다. 내용까지 굳히려면 `const`입니다.
- **소수의 오차:** `0.1 + 0.2`는 정확히 0.3이 아닙니다. 돈은 정수로 셈합니다.

```dart
void main() {
  print([1, 2] == [1, 2]);
  print((1, 2) == (1, 2));
  [1, 2].map(print);
  print(0.1 + 0.2 == 0.3);
}
```

```text
false
true
false
```

셋째 줄의 `map(print)`는 아무것도 출력하지 않았습니다.

## 마무리: 재고 보고서

글로 된 재고 자료를 읽어, 틀린 줄은 건너뛰고 모자란 품목을 알려 주는 프로그램입니다. 클래스, 패턴, null 다루기, 목록 안의 `for`가 모두 나옵니다.

`static`이 붙은 함수는 객체 없이 `Stock.tryParse`처럼 클래스 이름으로 부릅니다.

```dart
class Stock {
  final String name;
  final int tons;
  Stock(this.name, this.tons);
  static Stock? tryParse(String s) {
    if (s.split(",") case [var n, var t]) {
      final v = int.tryParse(t);
      if (v != null) return Stock(n, v);
    }
    return null;
  }
}

void main() {
  final rows = ["Ni,30", "Li,?", "Cu,5"];
  final all = [
    for (final r in rows)
      ?Stock.tryParse(r),
  ];
  print("${all.length}줄 읽음");
  for (final s in all) {
    if (s.tons < 10) {
      print("${s.name} 부족");
    }
  }
}
```

```text
2줄 읽음
Cu 부족
```

`case [var n, var t]`는 나눈 결과가 꼭 둘일 때만 맞고, 그때 두 이름에 담습니다. 숫자로 읽지 못하면 `null`을 돌려줍니다.

리스트 안의 `?값`은 `null`이면 넣지 않는다는 표시입니다. Dart 3.8부터 됩니다.

자료의 모양을 타입으로 적고, 비어 있을 수 있는 곳을 물음표로 드러내고, 나머지는 실행 전 검사에 맡기는 것이 Dart다운 방식입니다. 이 프로그램에 가격을 더해 총액을 내 보면 좋은 연습이 됩니다.

## 확인 문제

### 고르기

- 물음: `[3, 1]..sort()`가 주는 값은?
- 답: 정렬된 그 리스트
- 보기: 없음(`void`)
- 보기: 가장 작은 값 1
- 보기: 정렬하기 전의 복사본
- 풀이: 점 둘은 메서드가 돌려준 값을 버리고 처음 객체를 줍니다.

### 출력

```dart
extension Won on int {
  String get won => "$this원";
}

void main() {
  print((10 + 5).won);
}
```

- 답: `15원`
- 보기: `105원`
- 보기: `10원`
- 보기: `오류`
- 풀이: 확장 안의 `this`는 점 앞의 값, 곧 15입니다.

### 출력

```dart
void main() {
  int? a;
  int? b = 4;
  print([?a, ?b, 6].length);
}
```

- 답: `2`
- 보기: `3`
- 보기: `1`
- 보기: `오류`
- 풀이: `a`는 `null`이라 빠지고 4와 6만 들어갑니다.
