# 되풀이하기

- 하는 일: for, for in, while로 같은 일을 여러 번 시킵니다.
- 견줄 카드: count-loop, while-loop, labeled-break, indexed-loop

## 횟수를 세는 for

괄호 안은 세 칸입니다. 시작, 계속할 조건, 한 바퀴마다 할 일을 세미콜론으로 나눕니다.

```dart
void main() {
  var sum = 0;
  for (var day = 1; day <= 3; day++) {
    sum += day * 10;
    print("$day일째 $sum톤");
  }
}
```

```text
1일째 10톤
2일째 30톤
3일째 60톤
```

`day++`는 1을 더합니다. `sum`은 반복 밖에서 만들었기 때문에 바퀴가 바뀌어도 값이 이어집니다.

반대로 반복 안에서 만든 변수는 한 바퀴가 끝나면 사라집니다.

## 목록을 도는 for in

값 여러 개를 차례로 담은 것을 리스트라고 하고 대괄호로 적습니다. `for (final 이름 in 리스트)`는 값을 하나씩 꺼내 줍니다.

```dart
void main() {
  final prices = [105, 98, 110];
  var top = 0;
  for (final p in prices) {
    if (p > top) {
      top = p;
    }
  }
  print("최고 $top");
}
```

```text
최고 110
```

번호가 필요 없다면 이 꼴이 가장 안전합니다. 끝을 잘못 세는 실수가 없습니다.

번호도 필요하면 `prices.indexed`를 돌며 `(번호, 값)`으로 나눠 받습니다.

```dart
void main() {
  final names = ["철광석", "니켈"];
  for (final (i, name) in names.indexed) {
    print("${i + 1}. $name");
  }
}
```

```text
1. 철광석
2. 니켈
```

## 조건만 보는 while

몇 번 돌지 모르고 언제 끝낼지만 알 때는 `while`을 씁니다. 조건이 거짓이 되면 끝납니다.

```dart
void main() {
  var stock = 100;
  var days = 0;
  while (stock > 0) {
    stock -= 30;
    days++;
  }
  print("$days일 뒤 바닥, $stock");
}
```

```text
4일 뒤 바닥, -20
```

반복 안에서 조건에 쓰인 값을 바꾸지 않으면 영영 끝나지 않습니다. `while`을 쓸 때 가장 먼저 확인할 일입니다.

먼저 한 번 실행하고 조건을 나중에 보려면 `do { } while (조건);`을 씁니다.

## 건너뛰고 멈추기

`continue`는 이번 바퀴의 남은 부분을 건너뛰고, `break`는 반복 전체를 끝냅니다.

```dart
void main() {
  for (final p in [105, -1, 98, 0, 110]) {
    if (p == 0) break;
    if (p < 0) continue;
    print(p);
  }
  print("끝");
}
```

```text
105
98
끝
```

음수는 건너뛰고, 0을 만나자 멈췄습니다. 그래서 110은 나오지 않습니다. 할 일이 한 문장이면 `if` 뒤의 중괄호를 뺄 수 있습니다.

## 확인 문제

### 고르기

- 물음: 반복 전체가 아니라 이번 바퀴만 건너뛰는 것은?
- 답: `continue`
- 보기: `break`
- 보기: `return`
- 보기: `default`
- 풀이: `break`는 반복을 끝내고, `return`은 함수까지 끝냅니다.

### 출력

```dart
void main() {
  var n = 0;
  for (var i = 0; i < 5; i += 2) {
    n++;
  }
  print(n);
}
```

- 답: `3`
- 보기: `2`
- 보기: `4`
- 보기: `5`
- 풀이: `i`가 0, 2, 4일 때 돕니다. 6은 조건에 맞지 않습니다.

### 출력

```dart
void main() {
  var stock = 50;
  while (stock > 20) {
    stock -= 20;
  }
  print(stock);
}
```

- 답: `10`
- 보기: `30`
- 보기: `20`
- 보기: `-10`
- 풀이: 50, 30, 10으로 줄고, 10은 20보다 크지 않아 멈춥니다.
