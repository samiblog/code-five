# 반복하기

- 하는 일: 목록을 돌고, 횟수를 세며 돌고, 조건이 맞는 동안 돕니다.
- 견줄 카드: count-loop, indexed-loop, while-loop, labeled-break

## 목록을 도는 for of

대괄호 안에 값을 쉼표로 늘어놓으면 배열입니다. 값을 순서대로 담는 목록입니다.
`for (const 이름 of 배열)`은 값을 하나씩 꺼내 묶음을 되풀이합니다. 돌 때마다 이름을 새로 만들기 때문에 `const`로 적어도 됩니다.

```javascript
const names = ["철광석", "니켈", "리튬"];
for (const name of names) {
  console.log(name, name.length);
}
```

```text
철광석 3
니켈 2
리튬 2
```

`of`를 `in`으로 잘못 적지 않게 조심합니다. `for in`은 값이 아니라 `"0"`, `"1"` 같은 자리 이름을 글로 줍니다.

## 번호를 세는 for

번호가 필요하면 소괄호 안에 셋을 적습니다. 시작 `let i = 0`, 계속할 조건 `i < 3`, 한 바퀴 돌 때마다 할 일 `i++`입니다. `i++`는 1을 더한다는 뜻입니다.

```javascript
for (let i = 0; i < 3; i++) {
  console.log(`${i + 1}번째 배`);
}

const prices = [105, 98];
for (let i = 0; i < prices.length; i++) {
  console.log(i, prices[i]);
}
```

```text
1번째 배
2번째 배
3번째 배
0 105
1 98
```

값과 번호가 함께 필요할 때는 `for (const [i, p] of prices.entries())`로 적기도 합니다. `entries()`가 둘을 짝지어 줍니다.

## 모으면서 돌기

반복의 흔한 쓰임은 하나씩 보며 결과를 쌓는 것입니다. 바뀌는 값은 반복 밖에 `let`으로 만들어 둡니다. 안에서 만들면 돌 때마다 새로 생깁니다.

```javascript
const loads = [30, 50, 20];
let total = 0;
let max = loads[0];
for (const n of loads) {
  total += n;
  if (n > max) {
    max = n;
  }
}
console.log(total, max);
```

```text
100 50
```

## while과 빠져나오기

`while`은 조건이 참인 동안 되풀이합니다. 몇 번 돌지 미리 모를 때 씁니다.
`break`는 반복을 끝내고, `continue`는 이번 차례만 건너뜁니다. 둘 다 `for`에서도 씁니다. 아래처럼 `if`에 딸린 문장이 하나뿐이면 중괄호를 빼고 한 줄로 적기도 합니다.

```javascript
let stock = 100;
let days = 0;
while (stock > 0) {
  stock -= 30;
  days++;
}
console.log(days, stock);

for (const n of [5, -1, 8, 0, 9]) {
  if (n < 0) continue;
  if (n === 0) break;
  console.log(n);
}
```

```text
4 -20
5
8
```

`while` 안에서 조건에 쓰는 값이 바뀌지 않으면 영영 끝나지 않습니다. 터미널에서는 Ctrl+C로 멈춥니다.

## 확인 문제

### 출력

```javascript
let sum = 0;
for (let i = 1; i <= 3; i++) {
  sum += i;
}
console.log(sum);
```

- 답: `6`
- 보기: `3`
- 보기: `5`
- 보기: `10`
- 풀이: `i <= 3`이라 1, 2, 3을 모두 더합니다.

### 고르기

- 물음: 배열의 값을 하나씩 꺼내는 반복은?
- 답: `for (const x of list)`
- 보기: `for (const x in list)`
- 보기: `for x of list`
- 보기: `while (x of list)`
- 풀이: `in`은 값이 아니라 자리 이름을 줍니다. 소괄호도 빼면 안 됩니다.
