# 함수

- 하는 일: 함수를 만들고, 값처럼 넘기고, 바깥 변수를 기억하게 합니다.
- 견줄 카드: function, default-argument, function-value, closure, varargs

## 이름 붙여 만들기

`function` 뒤에 이름을 적고, 소괄호에 받을 값의 이름을 적습니다. `return`이 결과를 돌려주고 함수를 끝냅니다.
기본값은 `=`로 적습니다. 부르는 쪽이 그 값을 넘기지 않았을 때 쓰입니다.

```javascript
function won(dollar, rate = 1300) {
  return dollar * rate;
}

console.log(won(15));
console.log(won(15, 1400));
```

```text
19500
21000
```

`return`이 없는 함수는 `undefined`를 돌려줍니다. 받는 개수도 검사하지 않아, 덜 넘기면 빠진 자리에 `undefined`가 들어갑니다.

## 화살표 함수

짧은 함수는 `(받을 값) => 돌려줄 식`으로 적습니다. 이름을 붙이고 싶으면 `const`에 담습니다.
여러 줄이 필요하면 중괄호를 쓰고 `return`을 직접 적습니다. 중괄호를 쓰면서 `return`을 빼먹는 실수가 잦습니다.

```javascript
const half = (n) => n / 2;
const grade = (price) => {
  if (price > 100) {
    return "높음";
  }
  return "낮음";
};
const forgot = (n) => { n / 2; };

console.log(half(15), grade(105));
console.log(forgot(15));
```

```text
7.5 높음
undefined
```

## 함수도 값입니다

함수를 다른 함수에 넘길 수 있습니다. 넘길 때는 괄호 없이 이름만 적습니다. 괄호를 붙이면 그 자리에서 실행됩니다.
JavaScript에는 ‘이 일이 생기면 이 함수를 불러 줘’ 하고 함수를 맡기는 자리가 아주 많습니다. 이렇게 맡긴 함수를 콜백이라고 합니다.

```javascript
function each(list, work) {
  for (const x of list) {
    console.log(work(x));
  }
}

const tag = (n) => `${n}톤`;
each([30, 50], tag);
each([30, 50], (n) => n * 2);
```

```text
30톤
50톤
60
100
```

## 바깥을 기억하는 함수

함수 안에서 만든 함수는 바깥 함수의 변수를 계속 쓸 수 있습니다. 바깥 함수가 끝난 뒤에도 그렇습니다. 이것을 클로저라고 합니다.
아래에서 `total`은 밖에서 직접 만질 수 없고, 돌려받은 함수로만 바뀝니다.

```javascript
function makeStock(start) {
  let total = start;
  return (n) => {
    total += n;
    return total;
  };
}

const busan = makeStock(100);
const pohang = makeStock(0);
busan(30);
console.log(busan(20), pohang(5));
```

```text
150 5
```

`makeStock`을 부를 때마다 `total`이 새로 생기므로 두 창고는 서로 섞이지 않습니다.

## 확인 문제

### 출력

```javascript
const add = (a, b = 10) => a + b;
console.log(add(5));
```

- 답: `15`
- 보기: `5`
- 보기: `NaN`
- 보기: `오류`
- 풀이: 둘째 값을 넘기지 않아 기본값 `10`이 쓰입니다.

### 출력

```javascript
const twice = (n) => { n * 2; };
console.log(twice(4));
```

- 답: `undefined`
- 보기: `8`
- 보기: `4`
- 보기: `오류`
- 풀이: 중괄호를 쓰면 `return`을 적어야 값이 돌아옵니다.

### 고르기

- 물음: 함수 `check`를 실행하지 않고 다른 함수에 넘기는 것은?
- 답: `run(check)`
- 보기: `run(check())`
- 보기: `run("check")`
- 보기: `run() => check`
- 풀이: 괄호를 붙인 `check()`는 먼저 실행되고 그 결과가 넘어갑니다.
