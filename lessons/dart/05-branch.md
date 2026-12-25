# 갈래 나누기

- 하는 일: if와 두 가지 switch로 조건에 따라 다른 일을 합니다.
- 견줄 카드: branch, choose-value

## if와 else

괄호 안의 조건이 참이면 중괄호를 실행합니다. `else if`로 이어 가고, 나머지는 `else`가 받습니다.

```dart
void main() {
  final price = 105;
  if (price > 120) {
    print("높음");
  } else if (price > 90) {
    print("보통");
  } else {
    print("낮음");
  }
}
```

```text
보통
```

조건에는 `bool` 값만 들어갑니다. 숫자나 글을 바로 넣을 수 없으니 `count > 0`이나 `name.isNotEmpty`처럼 묻는 꼴로 적습니다.

## 조건 잇기

`&&`는 둘 다 참일 때, `||`는 하나라도 참일 때 참입니다. `!`는 뒤집습니다. 같은지는 `==`, 다른지는 `!=`로 봅니다.

```dart
void main() {
  final stock = 20;
  final name = "니켈";
  if (name == "니켈" && stock < 30) {
    print("더 사기");
  }
  final busy = stock > 50 || stock < 25;
  print(busy);
  print(!busy);
  final mark = stock > 10 ? "있음" : "부족";
  print(mark);
}
```

```text
더 사기
true
false
있음
```

`조건 ? 값1 : 값2`는 둘 중 하나를 고르는 짧은 표현입니다. 값을 고를 때만 쓰고, 일을 시킬 때는 `if`를 씁니다.

## switch 문

값 하나를 여러 후보와 견줄 때는 `switch`가 깔끔합니다. 맞는 `case` 아래의 문장을 실행합니다.

```dart
void main() {
  final code = "Li";
  switch (code) {
    case "Fe":
      print("철광석");
    case "Ni" || "Li":
      print("전지 원료");
      print("값 변동이 큼");
    default:
      print("모름");
  }
}
```

```text
전지 원료
값 변동이 큼
```

한 `case`가 끝나면 `switch` 전체가 끝납니다. `||`로 후보를 묶을 수 있고, `default`가 나머지를 받습니다.

## switch 식

`switch`는 값을 돌려줄 수도 있습니다. `case`를 쓰지 않고 `후보 => 값,`을 늘어놓습니다. 나머지는 `_`가 받습니다.

이렇게 결과가 값이 되는 코드를 식이라고 하고, 일을 시키기만 하는 코드를 문장이라고 합니다. 식은 `=` 뒤에 놓을 수 있습니다.

```dart
void main() {
  final price = 105;
  final level = switch (price) {
    > 120 => "높음",
    > 90 => "보통",
    _ => "낮음",
  };
  print(level);
}
```

```text
보통
```

숫자는 `> 120`처럼 비교를 그대로 적을 수 있습니다. 위에서부터 처음 맞는 줄을 고릅니다.

닫는 중괄호 뒤에 세미콜론이 붙습니다. `final level = ...;`라는 문장 하나이기 때문입니다.

## 빠진 경우를 잡아 줍니다

`switch` 식은 어떤 값이 와도 답이 있어야 합니다. 나머지를 받는 줄이 없으면 실행 전에 막습니다.

```dart
void main() {
  final code = "Ni";
  final name = switch (code) {
    "Ni" => "니켈",
    "Li" => "리튬",
  };
  print(name);
}
```

```text
오류: not exhaustively matched
```

## 확인 문제

### 고르기

- 물음: `switch` 식에서 나머지 모든 값을 받는 것은?
- 답: `_`
- 보기: `else`
- 보기: `case`
- 보기: `null`
- 풀이: 식에서는 `_ => 값`으로 적습니다. 문장으로 쓴 `switch`에서는 `default`를 씁니다.

### 출력

```dart
void main() {
  final n = 130;
  print(switch (n) {
    > 90 => "보통",
    > 120 => "높음",
    _ => "낮음",
  });
}
```

- 답: `보통`
- 보기: `높음`
- 보기: `낮음`
- 보기: `오류`
- 풀이: 위에서부터 보다가 처음 맞는 줄에서 멈춥니다. 좁은 조건을 위에 두어야 합니다.

### 출력

```dart
void main() {
  final stock = 3;
  if (stock) {
    print("있음");
  }
}
```

- 답: `오류`
- 보기: `있음`
- 보기: `true`
- 보기: `3`
- 풀이: 조건에는 `bool`만 들어갑니다. `stock > 0`으로 적어야 합니다.
