# 비어 있을 수 있는 값

- 하는 일: null이 올 수 있는 값을 타입으로 표시하고, 안전하게 다룹니다.
- 견줄 카드: nullable, fallback-value, parse-number

## 물음표가 붙은 타입

`null`은 ‘값이 없음’을 나타내는 특별한 값입니다. Dart의 보통 타입에는 `null`을 담을 수 없습니다. 담으려면 타입 뒤에 `?`를 붙입니다.

```dart
void main() {
  int stock = 30;
  int? price;
  print(stock);
  print(price);
  price = 105;
  print(price);
}
```

```text
30
null
105
```

`int?`는 정수이거나 `null`입니다. 값을 넣지 않으면 `null`로 시작합니다.

물음표가 없는 타입이라면 비었을까 걱정하지 않아도 됩니다. 이것을 null 안전이라고 합니다.

## 확인하지 않으면 못 씁니다

비어 있을 수 있는 값으로 셈하려고 하면 실행 전에 막힙니다.

```dart
void main() {
  int? price = int.tryParse("미정");
  print(price + 5);
}
```

```text
오류: potentially null
```

`int.tryParse`는 글을 정수로 읽어 보고, 읽지 못하면 `null`을 줍니다. 그래서 돌려주는 타입이 `int?`입니다.

`if`는 괄호 안이 참일 때 중괄호를 실행하는 문장입니다. 여기서 `null`이 아닌지 확인하면, 그 안에서는 보통 `int`로 쓸 수 있습니다.

```dart
void main() {
  int? price = int.tryParse("105");
  if (price != null) {
    print(price + 5);
  }
}
```

```text
110
```

## 짧은 기호 ??와 ?.

`a ?? b`는 `a`가 비었을 때 `b`를 씁니다. `a?.메서드()`는 `a`가 비었으면 부르지 않고 `null`을 줍니다.

```dart
void main() {
  String? name;
  print(name ?? "이름 없음");
  print(name?.length);
  name = "니켈";
  print(name ?? "이름 없음");
  print(name.length);

  int? memo;
  memo ??= 1;
  memo ??= 2;
  print(memo);
}
```

```text
이름 없음
null
니켈
2
1
```

`length`는 글의 글자 수입니다. `name`에 글을 넣은 다음 줄부터는 비어 있지 않다는 것을 알기 때문에 `?.` 대신 `.`을 썼습니다.

`??=`는 비었을 때만 값을 넣습니다. `memo ??= 1`에서 1이 들어갔으니 `memo ??= 2`는 아무 일도 하지 않습니다.

## 장담하는 !와 나중에 넣는 late

`price!`는 ‘비어 있지 않다고 장담한다’는 뜻입니다. 장담이 틀리면 실행 중에 멈춥니다.

```dart
void main() {
  int? price = int.tryParse("미정");
  print(price!);
}
```

```text
오류: Null check operator
```

그래서 `!`는 꼭 필요할 때만 씁니다. 대부분은 `??`나 `if`로 풀 수 있습니다.

`late`는 ‘지금은 비워 두지만 읽기 전에 꼭 넣겠다’는 약속입니다. 넣기 전에 읽으면 실행 중에 오류가 납니다.

```dart
late String unit;

void main() {
  unit = "톤";
  print(unit);
}
```

```text
톤
```

## 확인 문제

### 고르기

- 물음: `String?`의 뜻으로 맞는 것은?
- 답: 글이거나 `null`이다
- 보기: 길이가 정해지지 않은 글이다
- 보기: 어떤 타입이든 담는다
- 보기: 빈 글만 담는다
- 풀이: 물음표는 그 타입에 `null`도 올 수 있다는 표시입니다.

### 출력

```dart
void main() {
  int? price;
  print(price ?? 98);
}
```

- 답: `98`
- 보기: `null`
- 보기: `0`
- 보기: `오류`
- 풀이: `price`에 값을 넣지 않아 `null`이므로 `??` 뒤의 값을 씁니다.

### 출력

```dart
void main() {
  int? price = 0;
  print(price ?? 98);
}
```

- 답: `0`
- 보기: `98`
- 보기: `null`
- 보기: `오류`
- 풀이: 0은 비어 있는 값이 아닙니다. `??`는 `null`일 때만 뒤의 값을 씁니다.
