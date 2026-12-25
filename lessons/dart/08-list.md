# 리스트와 집합

- 하는 일: 값을 차례로 담고, 목록 안에 펼침과 if와 for를 넣어 봅니다.
- 견줄 카드: append, slice, sort, set, flatten, remove-item

## 리스트의 기본

리스트는 값을 차례로 담습니다. 번호는 0부터 셉니다. 타입은 `List<int>`처럼 담을 것을 꺾쇠 안에 적습니다.

```dart
void main() {
  final names = ["철광석", "니켈"];
  names.add("리튬");
  names[0] = "석탄";
  print(names);
  print(names.length);
  print("${names.first}, ${names.last}");
  names.remove("니켈");
  print(names.contains("니켈"));

  final List<int> empty = [];
  print(empty.isEmpty);
}
```

```text
[석탄, 니켈, 리튬]
3
석탄, 리튬
false
true
```

`final`인데도 내용이 바뀐 점을 눈여겨볼 만합니다. `final`은 `names`에 다른 리스트를 넣는 것만 막습니다.

없는 번호를 읽으면 실행 중에 오류가 납니다. 확실하지 않으면 `elementAtOrNull(9)`로 읽습니다. 없으면 `null`을 줍니다.

## 정렬과 자르기

`sort()`는 그 리스트 자체를 바꿉니다. 원본을 지키려면 먼저 `[...prices]`로 복사합니다. 점 세 개는 안의 값을 펼치라는 뜻입니다.

```dart
void main() {
  final prices = [105, 98, 110];
  final sorted = [...prices];
  sorted.sort();
  print(sorted);
  print(prices);
  sorted.sort((a, b) => b - a);
  print(sorted);
  print(prices.sublist(0, 2));
}
```

```text
[98, 105, 110]
[105, 98, 110]
[110, 105, 98]
[105, 98]
```

`sort`에 넘긴 함수는 두 값을 견줍니다. 음수를 돌려주면 `a`가 앞에 옵니다. `b - a`는 큰 값부터 세웁니다.

## 목록 안의 펼침, if, for

Dart에서는 대괄호 안에 `...`, `if`, `for`를 바로 적을 수 있습니다. 목록을 만들면서 조건을 걸고 되풀이합니다.

```dart
void main() {
  final base = ["니켈", "리튬"];
  final wantCopper = true;
  final all = [
    "철광석",
    ...base,
    if (wantCopper) "구리",
  ];
  print(all);

  final prices = [105, 98, 110];
  final won = [
    for (final p in prices)
      if (p > 100) p * 1300,
  ];
  print(won);
}
```

```text
[철광석, 니켈, 리튬, 구리]
[136500, 143000]
```

`for` 뒤에는 중괄호가 없습니다. 한 바퀴마다 목록에 들어갈 값 하나를 적습니다.

빈 리스트를 만들고 반복문에서 `add`하는 코드보다 짧고, 만든 뒤 바꾸지 않아도 됩니다.

## 집합

집합은 겹치지 않는 값의 모음입니다. 중괄호로 적고, 있는지 묻는 일이 빠릅니다.

```dart
void main() {
  final seen = {"니켈", "리튬"};
  print(seen.add("니켈"));
  print(seen.add("구리"));
  print(seen);

  final raw = [3, 1, 3, 2, 1];
  print(raw.toSet().toList());
  print({1, 2}.union({2, 3}));
}
```

```text
false
true
{니켈, 리튬, 구리}
[3, 1, 2]
{1, 2, 3}
```

`add`는 새로 들어갔으면 `true`입니다. 리스트에서 겹친 값을 지울 때는 `toSet().toList()`를 씁니다.

빈 집합은 `<String>{}`로 적습니다. `{}`만 적으면 다음 편에서 배울 맵이 됩니다.

## 확인 문제

### 고르기

- 물음: 원본 `nums`를 그대로 두고 정렬하려면?
- 답: `[...nums]`로 복사한 뒤 `sort()`
- 보기: `final`로 만든 뒤 `sort()`
- 보기: `nums.sort()`의 결과를 받기
- 보기: `nums.toString()`을 정렬하기
- 풀이: `sort()`는 부른 리스트를 바꾸고 돌려주는 값이 없습니다. `final`도 내용을 지켜 주지 않습니다.

### 출력

```dart
void main() {
  final a = [1, 2];
  final b = [0, ...a, 3];
  print(b.length);
}
```

- 답: `4`
- 보기: `3`
- 보기: `2`
- 보기: `오류`
- 풀이: `...a`가 1과 2로 펼쳐져 0, 1, 2, 3입니다. 점이 없었다면 정수 사이에 리스트 하나가 들어가 3입니다.

### 출력

```dart
void main() {
  final p = [5, 8, 11];
  print([
    for (final n in p)
      if (n.isOdd) n,
  ]);
}
```

- 답: `[5, 11]`
- 보기: `[8]`
- 보기: `[5, 8, 11]`
- 보기: `[true, false, true]`
- 풀이: `isOdd`는 홀수면 참입니다. 홀수만 목록에 들어갑니다.
