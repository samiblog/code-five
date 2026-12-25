# 모듈과 JSON

- 하는 일: 파일을 나눠 쓰고, 표준 모듈과 JSON을 씁니다.
- 견줄 카드: json, file, date

## 파일을 나누기

파일 하나가 모듈 하나입니다. 안에서 만든 이름은 그 파일에서만 보입니다. 밖에 내줄 것에만 `export`를 붙이고, 쓰는 파일에서 `import`로 가져옵니다.
`price.mjs`에 `export function won(n) { ... }`이라고 적었다면, 옆 파일에서는 `import { won } from "./price.mjs";`라고 적습니다. 내 파일은 `./`로 시작하고 확장자까지 적습니다.
중괄호 안의 이름은 내준 이름과 같아야 합니다. 바꾸고 싶으면 `import { won as toWon }`으로 적습니다. 대표로 하나만 내줄 때는 `export default`를 쓰고, 받을 때 중괄호를 빼고 마음대로 이름을 짓습니다.

## 표준 모듈

Node에는 파일, 경로, 시간 같은 모듈이 들어 있습니다. 이름이 `node:`로 시작합니다. `import`는 파일 맨 위에 모아 적습니다.
아래에서 `path`는 파일 경로를 다루고, `setTimeout`은 `wait`라는 이름으로 바꿔 가져온 것입니다. 앞에서 손으로 만든 `wait`가 이미 들어 있는 셈입니다.

```javascript
import path from "node:path";
import { setTimeout as wait }
  from "node:timers/promises";

const file = "/data/2026/nickel.csv";
console.log(path.basename(file));
console.log(path.extname(file));
await wait(10);
console.log("쉬고 나서");
```

```text
nickel.csv
.csv
쉬고 나서
```

남이 만든 꾸러미는 `npm install 이름`으로 받고, `./`나 `node:` 없이 이름만 적어 가져옵니다. `Math`, `JSON`, `Map`, `console`은 `import` 없이 바로 씁니다.

## JSON 읽고 쓰기

JSON은 자료를 글로 주고받는 형식입니다. JavaScript 객체와 꼴이 거의 같지만 필드 이름을 큰따옴표로 감싸고 함수는 담지 못합니다.
`JSON.parse`는 글을 객체나 배열로, `JSON.stringify`는 그 반대로 바꿉니다. 셋째 자리에 `2`를 적으면 두 칸씩 들여 씁니다.

```javascript
const text = `[
  {"id": "Ni", "price": 15},
  {"id": "Cu", "price": 9}
]`;
const items = JSON.parse(text);
const up = items.map((x) => ({
  id: x.id,
  won: x.price * 1300,
}));
console.log(up.length, items[0].price);
console.log(JSON.stringify(up[0]));
console.log(JSON.stringify(up[1], null, 2));
```

```text
2 15
{"id":"Ni","won":19500}
{
  "id": "Cu",
  "won": 11700
}
```

화살표 뒤에서 객체를 바로 돌려줄 때는 소괄호로 감쌉니다. 감싸지 않으면 중괄호를 함수 몸통으로 읽습니다.

## 파일에 저장하기

`node:fs/promises`의 `writeFile`과 `readFile`은 `await`로 기다려 씁니다. 읽을 때 `"utf8"`을 적어야 글로 받습니다.
아래는 임시 폴더를 하나 만들어 쓰고 읽은 뒤 지웁니다.

```javascript
import fs from "node:fs/promises";
import os from "node:os";
import path from "node:path";

const head = path.join(os.tmpdir(), "p-");
const dir = await fs.mkdtemp(head);
const file = path.join(dir, "stock.json");

const stock = { 니켈: 30, 구리: 5 };
const out = JSON.stringify(stock);
await fs.writeFile(file, out);
const s = await fs.readFile(file, "utf8");
console.log(JSON.parse(s).니켈);
await fs.rm(dir, { recursive: true });
```

```text
30
```

## 확인 문제

### 출력

```javascript
const text = '{"price": 15}';
const item = JSON.parse(text);
console.log(item.price + 1);
```

- 답: `16`
- 보기: `151`
- 보기: `undefined`
- 보기: `NaN`
- 풀이: JSON에서 따옴표 없이 적은 15는 숫자로 바뀝니다.

### 고르기

- 물음: 옆 파일 `price.mjs`가 `export`한 `won`을 가져오는 줄은?
- 답: `import { won } from "./price.mjs";`
- 보기: `import won from "price";`
- 보기: `import { won } from "node:price";`
- 보기: `include { won } from "./price.mjs";`
- 풀이: 이름을 붙여 내준 것은 중괄호로 받고, 내 파일은 `./`와 확장자를 적습니다.

### 출력

```javascript
const a = { n: 1, memo: undefined };
console.log(JSON.stringify(a));
```

- 답: `{"n":1}`
- 보기: `{"n":1,"memo":null}`
- 보기: `{n:1}`
- 보기: `오류`
- 풀이: 값이 `undefined`인 필드는 JSON으로 바꿀 때 빠집니다.
