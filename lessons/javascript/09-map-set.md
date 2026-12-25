# Map과 Set

- 하는 일: 키로 값을 찾는 사전과, 겹치지 않는 모음을 씁니다.
- 견줄 카드: dictionary, set, group, fallback-value

## Map으로 찾기

`Map`은 키로 값을 찾는 사전입니다. `new Map()`으로 만들고 `set`으로 넣고 `get`으로 읽습니다. 대괄호로 넣고 읽지 않습니다.
처음 값은 키와 값의 짝을 담은 배열로 줍니다. 없는 키를 읽으면 `undefined`라서 `??`와 잘 맞습니다.

```javascript
const prices = new Map([
  ["니켈", 15],
  ["리튬", 9],
]);
prices.set("구리", 10);
prices.set("니켈", 16);
console.log(prices.get("니켈"));
console.log(prices.get("석탄") ?? "없음");
console.log(prices.has("리튬"));
console.log(prices.size);
```

```text
16
없음
true
3
```

같은 키에 다시 넣으면 값이 바뀝니다. `delete`는 빼기입니다.

## 차례로 돌기

`for of`로 돌면 넣은 순서대로 키와 값의 짝이 나옵니다. 대괄호로 풀어 받습니다. `keys()`와 `values()`는 한쪽만 줍니다.
배열로 바꾸려면 `[...prices]`처럼 펼칩니다. 그러면 `toSorted`나 `map`을 쓸 수 있습니다.

```javascript
const prices = new Map([
  ["니켈", 15],
  ["리튬", 9],
]);
for (const [name, price] of prices) {
  console.log(name, price);
}
const low = [...prices].toSorted(
  (a, b) => a[1] - b[1],
);
console.log(low[0]);
```

```text
니켈 15
리튬 9
[ '리튬', 9 ]
```

## 세고 더하기

사전의 대표적인 쓰임은 종류별로 세거나 더하는 것입니다. 처음 만난 키는 값이 없으므로 `?? 0`으로 시작합니다.

```javascript
const rows = [
  { port: "부산", ton: 30 },
  { port: "포항", ton: 45 },
  { port: "부산", ton: 20 },
];
const sum = new Map();
for (const { port, ton } of rows) {
  sum.set(port, (sum.get(port) ?? 0) + ton);
}
console.log(sum);
```

```text
Map(2) { '부산' => 50, '포항' => 45 }
```

## Set으로 겹침 없애기

`Set`은 같은 값을 한 번만 담습니다. `add`, `has`, `delete`, `size`를 씁니다.
배열을 넣었다가 다시 펼치면 겹친 값이 사라집니다. 값이 많고 들어 있는지 여러 번 물을 때는 배열의 `includes`보다 빠릅니다.

```javascript
const raw = ["니켈", "리튬", "니켈"];
const kinds = new Set(raw);
kinds.add("구리");
console.log(kinds.size, kinds.has("석탄"));
console.log([...new Set(raw)]);
```

```text
3 false
[ '니켈', '리튬' ]
```

## 객체와 Map 고르기

필드 이름을 코드에 미리 적어 두는 자료, 곧 이름과 가격이 있는 품목은 객체가 맞습니다. 키가 자료에서 나오고 늘거나 줄면 `Map`이 맞습니다.
둘은 서로 바꿀 수 있습니다. 자료를 글로 저장하는 형식인 JSON으로 바꿀 때는 먼저 객체로 만듭니다. JSON은 뒤에서 배웁니다.

```javascript
const obj = { 니켈: 15, 리튬: 9 };
const map = new Map(Object.entries(obj));
map.set("구리", 10);
console.log(Object.fromEntries(map));
```

```text
{ '니켈': 15, '리튬': 9, '구리': 10 }
```

## 확인 문제

### 출력

```javascript
const s = new Set([1, 2, 2, 3, 3]);
console.log(s.size);
```

- 답: `3`
- 보기: `5`
- 보기: `2`
- 보기: `undefined`
- 풀이: 1, 2, 3만 한 번씩 남습니다.

### 출력

```javascript
const m = new Map();
m.set("a", 1);
m.set("a", 7);
console.log(m.size, m.get("a"));
```

- 답: `1 7`
- 보기: `2 7`
- 보기: `1 1`
- 보기: `2 1`
- 풀이: 키가 같으면 새 칸이 생기지 않고 값만 바뀝니다.

### 고르기

- 물음: `Map`에서 값을 읽는 바른 꼴은?
- 답: `m.get("니켈")`
- 보기: `m["니켈"]`
- 보기: `m.니켈`
- 보기: `m("니켈")`
- 풀이: 대괄호와 점은 `Map`의 칸이 아니라 객체의 필드를 찾습니다. 그래서 `undefined`가 나옵니다.
