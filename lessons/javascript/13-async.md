# 기다리는 일

- 하는 일: 오래 걸리는 일을 맡기고, 끝나면 이어 갑니다.
- 견줄 카드: await, together, timeout

## 한 번에 한 가지

JavaScript 코드는 한 줄기로 실행됩니다. 두 줄이 동시에 돌지 않습니다. 대신 파일 읽기나 서버 응답처럼 기다리는 일은 바깥에 맡기고, 그동안 다른 코드를 실행합니다.
맡긴 일이 끝나면 불러 달라고 한 함수가 줄을 섭니다. 지금 하던 코드가 다 끝나야 줄의 앞에서부터 하나씩 꺼내 실행합니다. 이렇게 도는 장치를 이벤트 루프라고 합니다.
`setTimeout`은 정한 밀리초가 지나면 함수를 줄에 세웁니다. 0을 적어도 지금 코드가 먼저 끝납니다.

```javascript
console.log("주문");
setTimeout(() => console.log("도착"), 0);
console.log("다른 일");
```

```text
주문
다른 일
도착
```

그래서 오래 걸리는 계산을 한 덩어리로 돌리면, 줄 선 일이 모두 밀립니다.

## Promise와 await

`Promise`는 나중에 끝날 일의 결과를 받을 표입니다. 기다리는 함수는 대개 값 대신 이 표를 돌려줍니다.
`async`를 붙인 함수 안에서 `await 표`라고 적으면, 끝날 때까지 그 함수만 쉬었다가 결과를 꺼내 이어 갑니다. 다른 코드는 그동안 움직입니다.
아래 `wait`는 정한 시간 뒤에 끝나는 표를 만듭니다. 흉내 내기에 자주 쓰는 꼴이니 모양만 익혀 둡니다.

```javascript
const wait = (ms) =>
  new Promise((ok) => setTimeout(ok, ms));

async function load(name) {
  console.log(name, "요청");
  await wait(10);
  return `${name} 가격`;
}

const text = await load("니켈");
console.log(text);
const later = load("구리");
console.log(later instanceof Promise);
```

```text
니켈 요청
니켈 가격
구리 요청
true
```

`async` 함수의 결과는 언제나 `Promise`입니다. 마지막 줄처럼 `await`를 빼면 값이 아니라 표가 옵니다. 모듈 파일에서는 함수 밖에서도 `await`를 쓸 수 있습니다.

## 함께 시작하기

`await`를 줄줄이 적으면 앞의 일이 끝나야 다음이 시작됩니다. 서로 상관없는 일이면 먼저 모두 시작하고 `Promise.all`로 함께 기다립니다. 결과는 끝난 순서가 아니라 넣은 순서로 옵니다.

```javascript
const wait = (ms) =>
  new Promise((ok) => setTimeout(ok, ms));

async function load(name, ms) {
  await wait(ms);
  console.log(name, "끝");
  return name.length;
}

const jobs = [
  load("철광석", 40),
  load("니켈", 5),
];
const sizes = await Promise.all(jobs);
console.log(sizes);
```

```text
니켈 끝
철광석 끝
[ 3, 2 ]
```

`load`를 부르는 순간 일이 시작됩니다. 짧은 니켈이 먼저 끝나지만 결과 배열은 철광석이 앞입니다.

## 실패 다루기

기다리던 일이 실패하면 `await`한 자리에서 오류가 던져집니다. 앞에서 배운 `try`와 `catch`를 그대로 씁니다.
서버에서 자료를 받는 `fetch`도 같은 꼴입니다. `const res = await fetch(주소)`로 응답을 기다리고, `await res.json()`으로 내용을 꺼냅니다.

```javascript
async function load(name) {
  if (name === "석탄") {
    throw new Error("자료 없음");
  }
  return 15;
}

for (const name of ["니켈", "석탄"]) {
  try {
    console.log(name, await load(name));
  } catch (e) {
    console.log(name, e.message);
  }
}
```

```text
니켈 15
석탄 자료 없음
```

`await`를 빠뜨리면 `catch`가 잡지 못합니다. 실패가 나중에 따로 드러나 프로그램이 멈추기도 합니다.

## 확인 문제

### 출력

```javascript
let s = "가";
setTimeout(() => {
  s += "나";
}, 0);
s += "다";
console.log(s);
```

- 답: `가다`
- 보기: `가나다`
- 보기: `가다나`
- 보기: `가`
- 풀이: 맡긴 함수는 지금 코드가 다 끝난 뒤에 실행됩니다. 출력할 때는 아직 ‘나’가 붙지 않았습니다.

### 고르기

- 물음: `async` 함수를 `await` 없이 부르면 받는 것은?
- 답: `Promise`
- 보기: `undefined`
- 보기: 돌려준 값
- 보기: 오류
- 풀이: 값은 `await`로 꺼냅니다. 그냥 부르면 아직 끝나지 않은 표가 옵니다.

### 고르기

- 물음: 서로 상관없는 요청 셋을 빨리 끝내는 방법은?
- 답: 모두 부른 뒤 `Promise.all`
- 보기: 하나씩 `await`하기
- 보기: `forEach` 안에서 `await`
- 보기: `setTimeout`으로 미루기
- 풀이: 먼저 모두 시작하면 가장 긴 하나만큼만 기다리면 됩니다.
