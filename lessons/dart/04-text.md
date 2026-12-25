# 글 다루기

- 하는 일: 문자열에 값을 끼워 넣고, 자르고 다듬고 바꿉니다.
- 견줄 카드: interpolation, split-join, text-replace, trim-case, multiline-text

## 값 끼워 넣기

문자열 안에 `$이름`을 적으면 그 값이 들어갑니다. 계산이나 점이 있으면 `${ }`로 감쌉니다.

```dart
void main() {
  final name = "니켈";
  final price = 15.5;
  print("$name 가격은 $price달러");
  print("두 톤이면 ${price * 2}달러");
  print("이름은 ${name.length}자");
}
```

```text
니켈 가격은 15.5달러
두 톤이면 31.0달러
이름은 2자
```

큰따옴표와 작은따옴표는 똑같이 동작합니다. 글 안에 한쪽 따옴표가 있으면 다른 쪽으로 감싸면 편합니다.

`+`로 글을 이을 수도 있지만 숫자는 바로 붙지 않습니다. 그래서 끼워 넣기를 주로 씁니다.

## 소수 자리 맞추기

`toStringAsFixed(1)`은 소수 첫째 자리까지 반올림한 글을 줍니다. 결과는 숫자가 아니라 `String`입니다.

```dart
void main() {
  final rate = 1320.456;
  final text = rate.toStringAsFixed(1);
  print("환율 $text원");
  print("7".padLeft(3, "0"));
}
```

```text
환율 1320.5원
007
```

`padLeft(3, "0")`은 전체가 세 글자가 되도록 앞을 0으로 채웁니다.

## 자르고 찾기

번호는 0부터 셉니다. `s[0]`은 첫 글자이고, `substring(a, b)`는 `a`번부터 `b`번 앞까지입니다.

```dart
void main() {
  final code = "LME-NI-2026";
  print(code[0]);
  print(code.substring(4, 6));
  print(code.substring(7));
  print(code.indexOf("NI"));
  print(code.contains("CU"));
  print(code.startsWith("LME"));
}
```

```text
L
NI
2026
4
false
true
```

`indexOf`는 찾은 자리의 번호를 주고, 없으면 `-1`을 줍니다.

## 다듬고 바꾸기

문자열의 메서드는 원래 글을 바꾸지 않고 새 글을 돌려줍니다. 결과를 담아야 쓸 수 있습니다.

```dart
void main() {
  final raw = "  nickel up  ";
  final clean = raw.trim();
  print("[$clean]");
  print(clean.toUpperCase());
  print(clean.replaceAll("up", "down"));
  print(clean);
  print(clean.isEmpty);
}
```

```text
[nickel up]
NICKEL UP
nickel down
nickel up
false
```

마지막에서 둘째 줄을 보면 `clean`은 그대로입니다. `isEmpty`는 글이 비었는지 묻는 속성이라 괄호가 없습니다.

## 특별한 글자

`\n`은 줄바꿈, `\$`는 달러 글자입니다. 여러 줄은 따옴표 세 개로 감쌉니다.

```dart
void main() {
  print("니켈\n리튬");
  print("가격 \$15");
  print("""품목: 구리
단위: 톤""");
}
```

```text
니켈
리튬
가격 $15
품목: 구리
단위: 톤
```

## 확인 문제

### 고르기

- 물음: `"${price * 2}원"`에서 중괄호가 필요한 까닭은?
- 답: 이름 하나가 아니라 계산이라서
- 보기: 뒤에 한글이 붙어서
- 보기: 숫자를 넣을 때는 늘 필요해서
- 보기: 결과를 정수로 바꾸려고
- 풀이: 이름 하나면 `$price`로 충분합니다. 계산이나 점이 들어가면 감쌉니다.

### 출력

```dart
void main() {
  final s = "nickel";
  s.toUpperCase();
  print(s);
}
```

- 답: `nickel`
- 보기: `NICKEL`
- 보기: `Nickel`
- 보기: `오류`
- 풀이: 바뀐 글은 새로 만들어지고, 받지 않았으니 버려집니다.

### 출력

```dart
void main() {
  print("철광석105".substring(1, 4));
}
```

- 답: `광석1`
- 보기: `철광석`
- 보기: `광석10`
- 보기: `광석`
- 풀이: 1번부터 4번 앞까지, 세 글자입니다. 번호는 0부터 셉니다.
