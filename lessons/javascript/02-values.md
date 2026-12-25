# 값과 이름

- 하는 일: 값에 이름을 붙이고, 어떤 종류의 값이 있는지 봅니다.
- 견줄 카드: variable, constant, division, convert-type

## const와 let

`const`는 다시 넣지 않을 값에, `let`은 나중에 바꿀 값에 붙입니다. 먼저 `const`로 적고, 바꿀 일이 생기면 `let`으로 고칩니다.
`stock += 30`은 `stock = stock + 30`을 줄인 것입니다.

```javascript
const name = "니켈";
let stock = 100;
stock += 30;
stock = stock - 10;
console.log(name, stock);
```

```text
니켈 120
```

`const`에 다른 값을 넣으면 그 줄에서 멈춥니다. 실수로 값을 덮는 일을 막아 줍니다.

```javascript
const rate = 1300;
rate = 1400;
```

```text
오류: Assignment to constant variable
```

이름은 `ironOre`처럼 둘째 낱말부터 대문자로 시작해 붙여 씁니다. 한글 이름도 되지만 보통은 영문으로 적습니다.

## 기본 타입

값에는 종류가 있고, 이것을 타입이라고 합니다. 이름에는 타입이 없어서 `let`으로 만든 이름에는 숫자를 넣었다가 글을 넣어도 됩니다.
처음에 알아 둘 것은 숫자 `number`, 글 `string`, 참거짓 `boolean` 셋입니다. `typeof`를 값 앞에 적으면 타입 이름이 나옵니다.

```javascript
console.log(typeof 15, typeof 15.5);
console.log(typeof "니켈", typeof true);
console.log(7 / 2, 6 / 2);
console.log(7 % 2, 2 ** 10);
console.log(Math.trunc(7 / 2));
```

```text
number number
string boolean
3.5 3
1 1024
3
```

정수와 소수를 나누지 않고 모두 `number`입니다. 그래서 나눗셈도 몫만 남지 않고 소수까지 나옵니다. `%`는 나머지이고, 거듭제곱은 별표 두 개로 적습니다. 몫만 필요하면 `Math.trunc`로 소수점 아래를 버립니다.

## undefined와 null

비어 있음을 나타내는 값이 둘입니다. `undefined`는 아직 값을 넣지 않았을 때 언어가 주는 값입니다. `null`은 비었다고 사람이 직접 넣는 값입니다.
앞으로 없는 것을 읽을 때마다 `undefined`를 만나게 됩니다. 오류가 아니라 값이라서, 그대로 두면 한참 뒤에야 문제가 드러납니다.

```javascript
let price;
console.log(price);
price = null;
console.log(price);
console.log(undefined + 1);
```

```text
undefined
null
NaN
```

`undefined`로 계산하면 `NaN`이 나옵니다. ‘숫자가 아님’이라는 뜻의 값입니다. 화면에 `NaN`이 보이면 어딘가에서 `undefined`나 글이 계산에 섞인 것입니다. `null`은 `0`으로 쳐서 계산하므로 더 눈에 띄지 않습니다.

## 글과 숫자 사이

파일이나 입력란에서 온 숫자는 글일 때가 많습니다. `Number(...)`로 숫자로 바꾸고, `String(...)`으로 글로 바꿉니다.
바꾸지 않고 더하면 오류 없이 이어 붙습니다. 이 언어에서 가장 흔한 실수입니다.

```javascript
const text = "105";
console.log(text + 1);
console.log(Number(text) + 1);
console.log(Number("미정"));
```

```text
1051
106
NaN
```

## 확인 문제

### 고르기

- 물음: `let price;`라고만 적었을 때 `price`에 든 값은?
- 답: undefined
- 보기: null
- 보기: 0
- 보기: 빈 문자열
- 풀이: 값을 넣지 않은 이름에는 언어가 `undefined`를 넣어 둡니다. `null`은 사람이 직접 넣어야 합니다.

### 출력

```javascript
const a = "10";
const b = 5;
console.log(a + b);
```

- 답: `105`
- 보기: `15`
- 보기: `NaN`
- 보기: `오류`
- 풀이: 한쪽이 글이면 `+`는 이어 붙입니다. 더하려면 `Number(a) + b`로 적습니다.

### 출력

```javascript
const n = 5;
n = n + 1;
console.log(n);
```

- 답: `오류`
- 보기: `5`
- 보기: `6`
- 보기: `undefined`
- 풀이: `const`로 만든 이름에 다시 넣으려다 `TypeError`로 멈춥니다.
