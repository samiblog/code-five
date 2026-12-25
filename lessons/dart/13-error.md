# 오류 다루기

- 하는 일: 예외를 던지고, 종류를 골라 잡고, 마지막에 정리합니다.
- 견줄 카드: throw-catch, custom-error, cleanup, constructor-check, wrap-error

## 던지고 잡기

일을 계속할 수 없을 때 `throw`로 예외를 던집니다. 예외는 무엇이 잘못됐는지 담은 객체입니다. `try` 안에서 던져지면 맞는 `on`으로 건너갑니다.

```dart
int parsePrice(String s) {
  final n = int.parse(s);
  if (n < 0) throw Exception("음수");
  return n;
}

void main() {
  for (final s in ["105", "미정", "-3"]) {
    try {
      print(parsePrice(s));
    } on FormatException {
      print("숫자 아님: $s");
    } on Exception catch (e) {
      print(e);
    }
  }
}
```

```text
105
숫자 아님: 미정
Exception: 음수
```

`int.parse`는 읽지 못하면 `FormatException`을 던집니다. `on 종류`는 그 종류만 잡고, 객체를 보고 싶으면 `catch (e)`를 붙입니다. `FormatException`도 `Exception`의 한 종류라서, 좁은 것을 위에 적어야 먼저 잡힙니다.

한 번 던져지면 `try` 안의 남은 줄은 실행되지 않습니다. 잡은 뒤에는 `try` 묶음 다음으로 넘어갑니다.

## 잡지 않으면

아무도 잡지 않은 예외는 함수를 거슬러 올라가 `main` 밖으로 나가고, 프로그램이 멈춥니다.

```dart
void main() {
  final prices = [105, 98];
  print(prices[5]);
}
```

```text
오류: RangeError
```

이런 오류는 잡아서 넘길 일이 아니라 코드를 고칠 일입니다. Dart는 이름으로 구분해 둡니다. `Exception`은 미리 대비할 상황, `Error`는 코드의 실수입니다.

그래서 `catch (e)`로 모두 잡아 조용히 넘기는 코드는 피합니다. 실수까지 감추기 때문입니다.

## 나만의 예외

기본으로 있는 종류로 뜻이 모자라면 직접 만듭니다. `implements Exception`이라고 적고, 필요한 값을 필드로 담습니다.

```dart
class StockShort implements Exception {
  final int need, have;
  StockShort(this.need, this.have);

  int get gap => need - have;
}

int take(int have, int need) {
  if (need > have) {
    throw StockShort(need, have);
  }
  return have - need;
}

void main() {
  try {
    print(take(30, 10));
    print(take(30, 50));
  } on StockShort catch (e) {
    print("${e.gap}톤 부족");
  }
}
```

```text
20
20톤 부족
```

값을 담아 두면 잡은 쪽이 글을 뜯어보지 않고도 모자란 양을 알 수 있습니다.

## 꼭 할 정리

`finally`는 잘 끝나도, 예외가 나도, 중간에 `return`해도 실행됩니다. 파일을 닫는 일처럼 꼭 해야 할 정리를 둡니다.

```dart
void work(bool fail) {
  print("열기");
  try {
    if (fail) throw Exception("끊김");
    print("일하기");
  } finally {
    print("닫기");
  }
}

void main() {
  work(false);
  try {
    work(true);
  } on Exception catch (e) {
    print(e);
  }
}
```

```text
열기
일하기
닫기
열기
닫기
Exception: 끊김
```

`work`는 예외를 잡지 않고 정리만 했습니다. 예외는 부른 쪽으로 나가 거기서 잡혔습니다.

## 던질까, null을 줄까

없는 것이 흔한 일이면 `null`을 돌려주는 편이 가볍습니다. 받는 쪽은 `??`로 끝낼 수 있습니다. `int.tryParse`가 그런 함수입니다.

있어야 할 것이 없거나 까닭을 알려야 하면 예외를 던집니다. 여러 실패를 빠짐없이 다루게 하려면 앞 편의 `sealed` 클래스가 맞습니다.

## 확인 문제

### 고르기

- 물음: `FormatException`만 골라 잡는 꼴은?
- 답: `on FormatException { }`
- 보기: `catch FormatException { }`
- 보기: `if FormatException { }`
- 보기: `throw FormatException { }`
- 풀이: 종류는 `on` 뒤에 적습니다. 객체가 필요하면 `catch (e)`를 덧붙입니다.

### 출력

```dart
int f() {
  try {
    return int.parse("x");
  } on FormatException {
    return -1;
  }
}

void main() {
  print(f());
}
```

- 답: `-1`
- 보기: `x`
- 보기: `0`
- 보기: `오류`
- 풀이: `x`는 숫자로 읽을 수 없어 예외가 나고, 잡은 자리에서 -1을 돌려줍니다.

### 출력

```dart
void main() {
  try {
    throw StateError("닫힘");
  } on FormatException {
    print("형식");
  }
}
```

- 답: `오류`
- 보기: `형식`
- 보기: `닫힘`
- 보기: `null`
- 풀이: 던진 것은 `StateError`인데 `FormatException`만 잡고 있습니다. 맞는 자리가 없어 프로그램이 멈춥니다.
