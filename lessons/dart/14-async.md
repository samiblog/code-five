# 기다리는 일

- 하는 일: 나중에 끝나는 일을 Future와 await로, 여러 번 오는 값을 Stream으로 다룹니다.
- 견줄 카드: await, together, timeout, channel

## 나중에 올 값

인터넷에서 자료를 받는 일은 시간이 걸립니다. Dart는 그런 일을 시켜 놓고 다른 일을 계속합니다. 이때 ‘나중에 올 값’을 나타내는 타입이 `Future`입니다.

`async`를 붙인 함수 안에서 `await`를 쓰면 값이 올 때까지 기다렸다가 다음 줄로 갑니다.

```dart
Future<int> loadPrice() async {
  await Future.delayed(
    Duration(milliseconds: 10),
  );
  return 105;
}

void main() async {
  print("요청");
  final price = await loadPrice();
  print("받음 $price");
}
```

```text
요청
받음 105
```

`Future.delayed`는 정한 시간만큼 기다리는 일로, 여기서는 인터넷을 흉내 냅니다.

`async` 함수가 돌려주는 타입은 `Future`로 적습니다. 정수를 `return`해도 받는 쪽에는 `Future<int>`가 갑니다. 돌려줄 값이 없으면 `Future<void>`로 적습니다. 기다려 줄 곳이 없는 `main`은 `void`로 두어도 됩니다.

## 기다리지 않으면

`await`를 빼면 일만 시작하고 바로 다음 줄로 갑니다. 순서를 눈여겨보면 차이가 보입니다.

```dart
Future<void> save() async {
  await Future.delayed(
    Duration(milliseconds: 10),
  );
  print("저장 끝");
}

void main() async {
  final job = save();
  print("다른 일");
  await job;
  print("모두 끝");
}
```

```text
다른 일
저장 끝
모두 끝
```

`job`에는 아직 끝나지 않은 일이 담겨 있습니다. 나중에 `await job`으로 기다릴 수 있습니다.

`await`를 실수로 빠뜨리면 값 대신 `Instance of 'Future<int>'`가 찍힙니다. 이 글이 보이면 `await`부터 찾습니다.

## 함께 시키기

서로 상관없는 일은 하나씩 기다리지 말고 한꺼번에 시작합니다. `Future.wait`가 모두 끝나기를 기다려 결과를 리스트로 줍니다.

```dart
Future<int> load(String name) async {
  await Future.delayed(
    Duration(milliseconds: 10),
  );
  if (name == "구리") {
    throw StateError("자료 없음");
  }
  return name.length * 10;
}

void main() async {
  final all = await Future.wait([
    load("철광석"),
    load("니켈"),
  ]);
  print(all);
  try {
    await load("구리");
  } on StateError catch (e) {
    print(e.message);
  }
}
```

```text
[30, 20]
자료 없음
```

결과는 끝난 순서가 아니라 넣은 순서로 나옵니다.

기다리던 일에서 예외가 나면 `await` 자리에서 던져집니다. 그래서 `try`로 감싸는 방법이 보통 코드와 같습니다.

## 여러 번 오는 값

`Future`는 값이 한 번 옵니다. 시세처럼 여러 번 오는 값은 `Stream`입니다. `async*`를 붙인 함수에서 `yield`로 하나씩 보내고, `await for`로 받습니다.

```dart
Stream<int> ticks() async* {
  for (final p in [105, 98, 110]) {
    await Future.delayed(
      Duration(milliseconds: 5),
    );
    yield p;
  }
}

void main() async {
  await for (final p in ticks()) {
    print("시세 $p");
  }
  final high = await ticks()
      .where((p) => p > 100)
      .toList();
  print(high);
}
```

```text
시세 105
시세 98
시세 110
[105, 110]
```

보내는 함수가 끝나면 `await for`도 끝납니다. 리스트처럼 `where`나 `map`을 이어 쓸 수 있습니다.

## 확인 문제

### 고르기

- 물음: `Future<int>`에서 정수를 꺼내는 방법은?
- 답: `async` 함수 안에서 `await`를 쓴다
- 보기: `toInt()`를 부른다
- 보기: `final int`로 받는다
- 보기: `!`를 붙인다
- 풀이: 값이 아직 오지 않았을 수 있으므로 `await`로 기다려서 받습니다.

### 출력

```dart
Future<int> load() async => 5;

void main() async {
  final a = await load();
  final b = await load();
  print(a + b);
}
```

- 답: `10`
- 보기: `5`
- 보기: `55`
- 보기: `오류`
- 풀이: `await`로 꺼낸 값은 보통 정수라서 바로 더할 수 있습니다.

### 출력

```dart
Future<int> load() async => 5;

void main() {
  final a = load();
  print(a + 1);
}
```

- 답: `오류`
- 보기: `6`
- 보기: `5`
- 보기: `null`
- 풀이: `await`가 없어 `a`는 정수가 아니라 `Future<int>`입니다. 1을 더할 수 없어 실행 전에 막힙니다.
