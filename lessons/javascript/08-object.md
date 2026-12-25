# 객체

- 하는 일: 이름 붙은 값을 묶고, 풀어서 받고, 일부만 바꿔 복사합니다.
- 견줄 카드: data-class, named-argument, copy-with, equality, group

## 묶고 꺼내기

중괄호 안에 `이름: 값`을 적으면 객체입니다. 클래스를 만들지 않아도 바로 자료 한 묶음이 됩니다. 이름 쪽을 필드 또는 속성이라고 합니다.
점으로 꺼내고 바꿉니다. 필드 이름이 변수에 들어 있으면 대괄호를 씁니다.

```javascript
const item = { name: "니켈", price: 15 };
item.price = 16;
item.unit = "톤";
const key = "name";
console.log(item.price, item[key]);
console.log(item);
console.log(item.stock);
```

```text
16 니켈
{ name: '니켈', price: 16, unit: '톤' }
undefined
```

없던 필드에 넣으면 새로 생기고, 없는 필드를 읽으면 `undefined`입니다. 필드 이름을 잘못 적어도 조용하니 조심합니다.

## 풀어서 받기

객체에서 필요한 필드만 이름으로 꺼내는 것을 구조 분해라고 합니다. 왼쪽 중괄호에 꺼낼 이름을 적습니다. 배열은 대괄호로, 순서대로 풉니다.
함수가 받는 자리에도 쓸 수 있습니다. 부를 때 이름이 보여서, 인자가 많은 함수에 자주 씁니다.

```javascript
const item = { name: "니켈", price: 15 };
const { name, price } = item;
console.log(name, price);

const [first, second] = [105, 98];
console.log(first - second);

function ship({ name, ton = 1 }) {
  console.log(`${name} ${ton}톤`);
}
ship({ ton: 30, name: "구리" });
ship({ name: "리튬" });
```

```text
니켈 15
7
구리 30톤
리튬 1톤
```

반대로 변수 이름과 필드 이름이 같으면 `{ name, price }`로 짧게 객체를 만듭니다.

## 펼쳐서 새로 만들기

`...item`은 객체의 필드를 풀어 놓습니다. 새 객체 안에서 풀고 뒤에 바꿀 필드를 적으면, 일부만 다른 복사본이 됩니다.
JavaScript에서는 원본을 고치기보다 이렇게 새로 만드는 방식을 즐겨 씁니다. 다른 곳에서 쓰던 값이 갑자기 바뀌지 않습니다.

```javascript
const a = { name: "니켈", price: 15 };
const b = { ...a, price: 16 };
const same = a;
same.price = 99;
console.log(a.price, b.price);
console.log(a === same, a === b);
```

```text
99 16
true false
```

`same = a`는 복사가 아닙니다. 두 이름이 같은 객체를 가리킵니다. 객체끼리의 `===`도 내용이 아니라 같은 하나인지를 봅니다.

## 객체의 목록

실제 자료는 객체를 담은 배열일 때가 많습니다. 앞에서 배운 `filter`, `map`, `reduce`를 그대로 씁니다.
객체 하나의 필드를 돌 때는 `Object.entries`가 이름과 값의 짝을 줍니다.

```javascript
const rows = [
  { name: "니켈", ton: 30 },
  { name: "구리", ton: 5 },
  { name: "리튬", ton: 20 },
];
const big = rows.filter((r) => r.ton >= 20);
console.log(big.map((r) => r.name));
const add = (acc, r) => acc + r.ton;
const ton = big.reduce(add, 0);
console.log(ton);

const rate = { 달러: 1300, 엔: 9 };
for (const [k, v] of Object.entries(rate)) {
  console.log(k, v);
}
```

```text
[ '니켈', '리튬' ]
50
달러 1300
엔 9
```

## 확인 문제

### 출력

```javascript
const a = { n: 1 };
const b = a;
b.n = 5;
console.log(a.n);
```

- 답: `5`
- 보기: `1`
- 보기: `undefined`
- 보기: `오류`
- 풀이: `b`는 복사본이 아니라 같은 객체의 다른 이름입니다.

### 출력

```javascript
const a = { x: 1, y: 2 };
const b = { x: 9, ...a };
console.log(b.x);
```

- 답: `1`
- 보기: `9`
- 보기: `2`
- 보기: `undefined`
- 풀이: 뒤에 적은 것이 이깁니다. `...a`가 나중이라 `x`가 다시 1이 됩니다.

### 고르기

- 물음: 객체에 없는 필드를 점으로 읽으면?
- 답: `undefined`가 나온다
- 보기: 오류로 멈춘다
- 보기: `null`이 나온다
- 보기: 빈 문자열이 나온다
- 풀이: 읽는 것까지는 오류가 아닙니다. 그 결과에 다시 점을 찍으면 그때 멈춥니다.
