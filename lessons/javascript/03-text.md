# 문자열

- 하는 일: 글을 만들고, 값을 끼우고, 자르고 바꿉니다.
- 견줄 카드: interpolation, split-join, text-replace, trim-case, string-length

## 따옴표와 백틱

글은 큰따옴표나 작은따옴표로 감쌉니다. 둘은 같은 뜻이고, 한 가지로 맞춰 씁니다.
백틱으로 감싸면 두 가지가 더 됩니다. `${ }` 안에 식을 적으면 결과가 끼워지고, 줄도 그대로 바꿀 수 있습니다. 백틱은 보통 자판에서 숫자 1 왼쪽에 있습니다.

```javascript
const name = "니켈";
const price = 15.5;
console.log(`${name} ${price}달러`);
console.log(`열 톤이면 ${price * 10}달러`);
console.log(`첫 줄
둘째 줄`);
```

```text
니켈 15.5달러
열 톤이면 155달러
첫 줄
둘째 줄
```

`+`로도 이을 수 있지만, 값이 둘을 넘으면 백틱이 읽기 쉽습니다.

## 길이와 자리

`length`는 글자 수입니다. 메서드가 아니라 속성이라 괄호를 붙이지 않습니다.
자리는 0부터 세고, `date[0]`처럼 대괄호에 번호를 적어 그 자리의 글자를 꺼냅니다. `at(-1)`은 맨 뒤 글자이고, `slice(시작, 끝)`은 시작부터 끝 바로 앞까지 잘라 냅니다.

```javascript
const date = "2026-12-24";
console.log(date.length);
console.log(date[0], date.at(-1));
console.log(date.slice(0, 4));
console.log(date.slice(5));
```

```text
10
2 4
2026
12-24
```

없는 자리를 읽으면 오류가 아니라 `undefined`가 나옵니다. 또 그림 글자는 한 개라도 `length`가 대개 2 이상입니다.

## 찾고 바꾸기

값 뒤에 점을 찍고 부르는 함수를 메서드라고 합니다. 글에는 자주 쓰는 일이 메서드로 들어 있습니다.
어느 메서드도 원래 글을 바꾸지 않습니다. 늘 새 글을 돌려주므로 결과를 이름에 담아야 합니다.

```javascript
const raw = "  lme nickel ";
const clean = raw.trim();
console.log(clean.toUpperCase());
console.log(clean.includes("nickel"));
console.log(clean.replaceAll("e", "E"));
console.log(`[${raw}]`);
```

```text
LME NICKEL
true
lmE nickEl
[  lme nickel ]
```

`trim`은 앞뒤 빈칸을 떼고, `includes`는 들어 있는지 참거짓으로 답합니다. 마지막 줄을 보면 `raw`는 처음 그대로입니다.

## 나누고 잇기

`split`은 글을 나눠 여러 조각의 묶음으로 만들고, `join`은 그 묶음을 다시 한 글로 잇습니다. 이 묶음을 배열이라고 합니다. 배열은 뒤에서 자세히 배웁니다.
`toFixed(2)`는 숫자를 소수 둘째 자리까지 적은 글로 바꿉니다. `padStart`는 앞을 채워 길이를 맞춥니다.

```javascript
const parts = "니켈,리튬,구리".split(",");
console.log(parts.length, parts[1]);
console.log(parts.join(" / "));
console.log((15.5).toFixed(2));
console.log(String(7).padStart(3, "0"));
```

```text
3 리튬
니켈 / 리튬 / 구리
15.50
007
```

## 확인 문제

### 출력

```javascript
const s = "nickel";
s.toUpperCase();
console.log(s);
```

- 답: `nickel`
- 보기: `NICKEL`
- 보기: `Nickel`
- 보기: `undefined`
- 풀이: `toUpperCase`는 새 글을 돌려줍니다. 결과를 담지 않았으니 `s`는 그대로입니다.

### 출력

```javascript
const n = 3;
console.log("${n}톤");
```

- 답: `${n}톤`
- 보기: `3톤`
- 보기: `n톤`
- 보기: `오류`
- 풀이: 값을 끼우는 것은 백틱뿐입니다. 큰따옴표 안에서는 글자 그대로 나옵니다.

### 고르기

- 물음: `"2026-12".slice(0, 4)`의 결과는?
- 답: 2026
- 보기: 2026-
- 보기: 026-
- 보기: 202
- 풀이: 0번부터 4번 바로 앞까지 네 글자입니다.
