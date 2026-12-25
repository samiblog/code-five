# 함수

- 하는 일: 할 일을 함수로 묶고, 이름 붙은 인자와 화살표로 Dart답게 적습니다.
- 견줄 카드: function, named-argument, default-argument, function-value

## 함수 만들기

함수는 `돌려줄 타입 이름(타입 인자)`로 시작합니다. `return` 뒤의 값이 부른 자리로 돌아갑니다. 돌려줄 것이 없으면 `void`입니다.

```dart
int cost(int price, int tons) {
  return price * tons;
}

void report(String name, int won) {
  print("$name 합계 $won");
}

void main() {
  final won = cost(105, 3);
  report("철광석", won);
}
```

```text
철광석 합계 315
```

인자의 타입이 맞지 않거나 개수가 모자라면 실행 전에 막힙니다. 함수를 `main`보다 아래에 적어도 됩니다.

## 화살표

식 하나로 끝나는 함수는 `=>`로 줄입니다. `{ return 식; }`과 같은 뜻입니다.

```dart
int cost(int price, int tons) =>
    price * tons;

bool isHigh(int price) => price > 100;

void main() {
  print(cost(98, 2));
  print(isHigh(98));
}
```

```text
196
false
```

`=>` 뒤에는 식 하나만 올 수 있습니다. 여러 문장이면 중괄호를 씁니다.

## 이름 붙은 인자

Dart 코드의 가장 눈에 띄는 특징입니다. 인자를 `{ }`로 묶으면 부를 때 이름을 붙입니다. `required`는 꼭 넘기라는 표시입니다.

```dart
void order(
  String name, {
  required int tons,
  String unit = "톤",
  String? memo,
}) {
  print("$name $tons$unit ${memo ?? "-"}");
}

void main() {
  order("니켈", tons: 3);
  order("리튬", memo: "급함", tons: 5);
}
```

```text
니켈 3톤 -
리튬 5톤 급함
```

이름 붙은 인자는 셋 가운데 하나여야 합니다. `required`를 붙이거나, `= 값`으로 기본값을 주거나, 타입에 `?`를 붙여 비워 둘 수 있게 합니다.

부르는 쪽에 이름이 남으니 숫자가 여럿이어도 헷갈리지 않습니다. Dart로 앱 화면을 만드는 도구인 Flutter의 코드도 거의 이 꼴로 적습니다.

필수 인자를 빠뜨리면 실행 전에 알려 줍니다.

```dart
void order(
  String name, {
  required int tons,
}) {
  print("$name $tons");
}

void main() {
  order("니켈");
}
```

```text
오류: Required named parameter 'tons'
```

## 함수도 값입니다

함수를 변수에 담거나 다른 함수에 넘길 수 있습니다. 이름 없이 바로 만든 함수는 `(인자) => 식`으로 적습니다.

```dart
int change(int n, int Function(int) rule) {
  return rule(n);
}

int half(int n) => n ~/ 2;

void main() {
  print(change(100, half));
  print(change(100, (n) => n + 5));
  final twice = (int n) => n * 2;
  print(twice(7));
}
```

```text
50
105
14
```

`int Function(int)`은 정수를 받아 정수를 돌려주는 함수의 타입입니다. `half`를 넘길 때 괄호를 붙이지 않은 점이 중요합니다. 괄호를 붙이면 넘기는 것이 아니라 부르는 것입니다.

## 확인 문제

### 고르기

- 물음: `{required int tons}`로 받는 인자를 넘기는 방법은?
- 답: `f(tons: 3)`
- 보기: `f(3)`
- 보기: `f(tons = 3)`
- 보기: `f({3})`
- 풀이: 중괄호로 묶은 인자는 `이름: 값`으로 넘깁니다.

### 출력

```dart
int fee(int n, {int rate = 2}) => n * rate;

void main() {
  print(fee(10) + fee(10, rate: 3));
}
```

- 답: `50`
- 보기: `40`
- 보기: `60`
- 보기: `오류`
- 풀이: 처음에는 기본값 2로 20, 다음에는 3으로 30입니다.

### 출력

```dart
int run(int Function(int) f) => f(4);

void main() {
  print(run((n) => n * n));
}
```

- 답: `16`
- 보기: `8`
- 보기: `4`
- 보기: `n * n`
- 풀이: 넘긴 함수에 4가 들어가 4 곱하기 4가 됩니다.
