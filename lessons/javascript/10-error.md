# 오류 다루기

- 하는 일: 오류를 던지고, 잡고, 끝나면 정리합니다.
- 견줄 카드: throw-catch, custom-error, cleanup, wrap-error, parse-number

## 던지고 잡기

할 수 없는 일을 만나면 `throw new Error("까닭")`으로 던집니다. 함수는 그 자리에서 끝납니다.
부른 쪽은 `try`로 감싸고 `catch (e)`에서 받습니다. `e.message`가 적은 글입니다. `try` 안의 남은 줄은 건너뜁니다.

```javascript
function toPrice(text) {
  const n = Number(text);
  if (Number.isNaN(n)) {
    throw new Error(`숫자 아님: ${text}`);
  }
  return n;
}

try {
  console.log(toPrice("15.5"));
  console.log(toPrice("미정"));
  console.log("여기는 안 옴");
} catch (e) {
  console.log(e.message);
}
console.log("계속");
```

```text
15.5
숫자 아님: 미정
계속
```

아무도 잡지 않으면 프로그램이 거기서 멈춥니다.

## 언제 던져지나

언어가 스스로 던지는 오류도 있습니다. 빈 값에 점을 찍으면 `TypeError`, 없는 이름을 쓰면 `ReferenceError`, `JSON.parse`에 틀린 글을 넘기면 `SyntaxError`입니다. `JSON.parse`는 정해진 형식의 글을 값으로 바꾸는 함수로, 뒤에서 자세히 배웁니다.
반대로 조용한 경우도 많습니다. 없는 필드, 0으로 나누기, 숫자가 아닌 글 바꾸기는 오류가 아니라 이상한 값을 줍니다. 그래서 위의 `toPrice`처럼 직접 살펴 던지는 함수가 쓸모 있습니다.

```javascript
console.log(1 / 0, Number("미정"));

const jobs = [
  () => undefined.price,
  () => JSON.parse("{가격}"),
];
for (const job of jobs) {
  try {
    job();
  } catch (e) {
    console.log(e.name);
  }
}
```

```text
Infinity NaN
TypeError
SyntaxError
```

## 골라 잡기

`catch`는 종류를 가리지 않고 모두 잡습니다. 안에서 `instanceof`로 종류를 묻고, 모르는 오류는 `throw e;`로 다시 던집니다.
모르는 오류까지 삼키면 오타처럼 고쳐야 할 잘못이 숨습니다.

```javascript
function read(text) {
  try {
    return JSON.parse(text);
  } catch (e) {
    if (e instanceof SyntaxError) {
      return null;
    }
    throw e;
  }
}

console.log(read("15"));
console.log(read("열다섯"));
```

```text
15
null
```

## 끝나면 꼭 하는 일

`finally`에 적은 묶음은 잘 끝나도, 오류가 나도, 중간에 `return`해도 실행됩니다. 열어 둔 것을 닫는 일을 여기에 적습니다.

```javascript
function load(ok) {
  console.log("연결");
  try {
    if (!ok) throw new Error("끊김");
    return "가격표";
  } catch (e) {
    return e.message;
  } finally {
    console.log("닫기");
  }
}

console.log(load(true));
console.log(load(false));
```

```text
연결
닫기
가격표
연결
닫기
끊김
```

## 확인 문제

### 출력

```javascript
let s = "";
try {
  s += "가";
  throw new Error("멈춤");
  s += "나";
} catch (e) {
  s += "다";
}
console.log(s);
```

- 답: `가다`
- 보기: `가나다`
- 보기: `다`
- 보기: `멈춤`
- 풀이: 던진 뒤의 줄은 실행되지 않고 바로 `catch`로 갑니다.

### 출력

```javascript
const item = {};
console.log(item.price.unit);
```

- 답: `오류`
- 보기: `undefined`
- 보기: `null`
- 보기: `{}`
- 풀이: `item.price`는 `undefined`이고, 거기에 다시 점을 찍어 `TypeError`가 납니다.

### 고르기

- 물음: `catch`에서 다룰 줄 모르는 오류를 만나면?
- 답: `throw e;`로 다시 던진다
- 보기: 아무것도 하지 않는다
- 보기: `return;`으로 끝낸다
- 보기: `finally`를 지운다
- 풀이: 다시 던져야 바깥에서 알아차립니다. 조용히 넘기면 잘못을 찾기 어렵습니다.
