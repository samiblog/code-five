# 배열

- 하는 일: 목록에 넣고 빼고, 골라내고 바꾸고 모읍니다.
- 견줄 카드: append, slice, filter, map, sum

## 넣고 빼고 읽기

자리는 0부터 셉니다. `push`는 끝에 넣고 `pop`은 끝에서 빼서 돌려줍니다. 앞쪽은 `unshift`와 `shift`입니다.
`const`로 만든 배열도 내용은 바뀝니다. 막는 것은 이름에 다른 배열을 넣는 일뿐입니다.

```javascript
const names = ["철광석", "니켈"];
names.push("리튬");
names[1] = "구리";
console.log(names);
console.log(names.length, names.at(-1));
console.log(names[10]);
console.log(names.includes("니켈"));
```

```text
[ '철광석', '구리', '리튬' ]
3 리튬
undefined
false
```

없는 자리를 읽으면 `undefined`입니다. 오류로 알려 주지 않으니 번호가 맞는지 스스로 살핍니다.

## 고르고 바꾸기

`filter`는 함수가 참을 돌려준 값만 남기고, `map`은 값마다 함수의 결과로 바꿉니다. 앞에서 배운 화살표 함수를 넘깁니다.
둘 다 원래 배열은 두고 새 배열을 돌려주므로 점으로 이어 쓸 수 있습니다. 위에서 아래로 읽으면 됩니다.

```javascript
const prices = [105, 98, 110];
const labels = prices
  .filter((p) => p > 100)
  .map((p) => `${p}달러`);
console.log(labels);
console.log(prices.length);
```

```text
[ '105달러', '110달러' ]
3
```

`for`로 새 배열에 `push`해도 결과는 같습니다. 고르고 바꾸는 일이 뚜렷하면 이쪽이 뜻이 잘 드러납니다.

## 하나로 모으기

`reduce`는 배열을 값 하나로 줄입니다. 함수가 받는 `acc`는 지금까지 모은 값, `p`는 이번 값입니다. 맨 뒤의 `0`에서 시작합니다.

```javascript
const prices = [105, 98, 110];
const sum = prices.reduce(
  (acc, p) => acc + p,
  0,
);
console.log(sum);
const mean = sum / prices.length;
console.log(mean.toFixed(1));
console.log(Math.max(...prices));
```

```text
313
104.3
110
```

`Math.max`는 배열이 아니라 값 여러 개를 받습니다. 배열 앞의 점 세 개가 값을 하나씩 풀어 넘깁니다. 이것을 펼침이라고 합니다.

## 찾기와 정렬

`find`는 맞는 첫 값을, `some`은 하나라도 맞는지를 알려 줍니다.
정렬은 `toSorted`에 견주는 함수를 넘깁니다. `a - b`면 작은 값부터, `b - a`면 큰 값부터입니다. 함수를 빼면 숫자를 글자처럼 늘어놓으니 꼭 넘깁니다.

```javascript
const prices = [105, 98, 110];
console.log(prices.find((p) => p > 100));
console.log(prices.some((p) => p > 200));
const up = prices.toSorted((a, b) => a - b);
console.log(up);
console.log(up.slice(0, 2));
```

```text
105
false
[ 98, 105, 110 ]
[ 98, 105 ]
```

## 확인 문제

### 출력

```javascript
const list = [3, 8, 5];
const big = list.filter((n) => n > 4);
console.log(big.length);
```

- 답: `2`
- 보기: `1`
- 보기: `3`
- 보기: `8`
- 풀이: 8과 5가 남아 길이는 2입니다.

### 출력

```javascript
const list = [1, 2, 3];
list.map((n) => n * 10);
console.log(list[0]);
```

- 답: `1`
- 보기: `10`
- 보기: `undefined`
- 보기: `오류`
- 풀이: `map`은 새 배열을 돌려줍니다. 결과를 담지 않았고 `list`는 그대로입니다.

### 고르기

- 물음: 원래 배열을 바꾸는 메서드는?
- 답: push
- 보기: map
- 보기: filter
- 보기: slice
- 풀이: `push`는 그 배열에 값을 넣습니다. 나머지 셋은 새 배열을 돌려줍니다.
