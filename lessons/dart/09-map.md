# 맵과 한 번에 다루기

- 하는 일: 키로 값을 찾고, where, map, fold로 목록을 한 번에 다룹니다.
- 견줄 카드: dictionary, filter, map, sum, group

## 맵

맵은 키와 값을 짝지어 담습니다. `Map<String, int>`는 글로 정수를 찾는 맵입니다.

```dart
void main() {
  final prices = {"니켈": 15, "리튬": 9};
  prices["구리"] = 8;
  prices["리튬"] = 10;
  print(prices);
  print(prices["니켈"]);
  print(prices["석탄"]);
  print(prices["석탄"] ?? 0);
  print(prices.containsKey("구리"));
}
```

```text
{니켈: 15, 리튬: 10, 구리: 8}
15
null
0
true
```

없는 키를 읽으면 오류가 아니라 `null`이 나옵니다. 그래서 `prices["니켈"]`의 타입은 `int?`이고, 셈하려면 `??`로 대신 쓸 값을 정합니다.

## 맵 돌기

`entries`가 키와 값의 짝을 하나씩 줍니다. 키만 보려면 `keys`, 값만 보려면 `values`입니다.

```dart
void main() {
  final stock = {"니켈": 30, "리튬": 5};
  for (final e in stock.entries) {
    print("${e.key} ${e.value}톤");
  }
  final months = ["1월", "2월", "1월"];
  final count = <String, int>{};
  for (final m in months) {
    count[m] = (count[m] ?? 0) + 1;
  }
  print(count);
}
```

```text
니켈 30톤
리튬 5톤
{1월: 2, 2월: 1}
```

둘째 부분은 개수를 세는 흔한 꼴입니다. 처음 보는 키는 `null`이라 0부터 시작합니다.

## 고르고 바꾸기

`where`는 조건에 맞는 값만 남기고, `map`은 값을 하나씩 바꿉니다. 이 `map` 메서드는 앞에서 본 맵 타입과 이름만 같습니다.

```dart
void main() {
  final prices = [105, 98, 110];
  final high = prices.where((p) => p > 100);
  print(high.length);
  final labels = high
      .map((p) => "$p달러")
      .toList();
  print(labels);
  print(prices.any((p) => p < 100));
  print(prices.every((p) => p > 0));
}
```

```text
2
[105달러, 110달러]
true
true
```

`where`와 `map`의 결과는 리스트가 아니라 `Iterable`입니다. 하나씩 꺼낼 수 있는 값의 줄이고, 꺼낼 때 비로소 계산합니다.

번호로 읽거나 여러 번 쓸 것이면 끝에 `.toList()`를 붙여 리스트로 굳힙니다.

`any`는 하나라도 맞는지, `every`는 모두 맞는지 묻습니다.

## 하나로 모으기

`fold`는 시작값에서 출발해 값을 하나씩 합쳐 갑니다. 함수의 첫 인자가 지금까지 모은 값, 둘째 인자가 이번 값입니다.

```dart
void main() {
  final tons = {"니켈": 3, "리튬": 5};
  final prices = {"니켈": 15, "리튬": 9};

  final all = tons.entries;
  final sum = all.fold(0, (acc, e) {
    final price = prices[e.key] ?? 0;
    return acc + e.value * price;
  });
  print(sum);

  final list = [105, 98, 110];
  final top = list.reduce(
    (a, b) => a > b ? a : b,
  );
  print(top);
}
```

```text
90
110
```

`reduce`는 시작값 없이 첫 값에서 출발합니다. 그래서 빈 목록에 쓰면 오류가 납니다.

복잡한 셈이라면 `for`로 적는 편이 읽기 쉽습니다. 짧게 끝날 때만 `fold`를 씁니다.

## 확인 문제

### 고르기

- 물음: `where`의 결과를 번호로 읽고 싶다면?
- 답: 뒤에 `.toList()`를 붙인다
- 보기: 그대로 `[0]`을 붙인다
- 보기: `.entries`를 붙인다
- 보기: `final` 대신 `var`로 받는다
- 풀이: `where`는 `Iterable`을 줍니다. 대괄호로 읽으려면 리스트여야 합니다.

### 출력

```dart
void main() {
  final m = {"니켈": 15};
  print((m["리튬"] ?? 1) + 2);
}
```

- 답: `3`
- 보기: `null`
- 보기: `17`
- 보기: `2`
- 풀이: 리튬이 없어 1을 쓰고, 거기에 2를 더합니다.

### 출력

```dart
void main() {
  final n = [1, 2, 3, 4];
  final r = n
      .where((x) => x.isEven)
      .fold(10, (a, b) => a + b);
  print(r);
}
```

- 답: `16`
- 보기: `20`
- 보기: `6`
- 보기: `14`
- 풀이: 짝수 2와 4만 남고, 10에서 시작해 더합니다.
