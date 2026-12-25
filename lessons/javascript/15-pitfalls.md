# 함정과 마무리

- 하는 일: 자주 빠지는 함정을 모아 보고, 배운 것으로 짧은 프로그램을 씁니다.
- 견줄 카드: equality, sort, round, copy-with, parse-number

## 견주기와 소수

등호 둘 `==`은 타입이 다르면 바꿔서 견줍니다. 규칙이 복잡해 엉뚱한 참이 나오니 `===`만 씁니다. 하나 예외로, `x == null`은 `null`과 `undefined`를 한 번에 묻는 꼴로 흔히 씁니다.
소수는 이진수로 담아서 조금 어긋날 때가 있습니다. 딱 같은지 묻지 말고 차이가 아주 작은지 보거나, 돈은 가장 작은 단위의 정수로 계산합니다.

```javascript
console.log(0 == "", 0 === "");
console.log(null == undefined);
const sum = 0.1 + 0.2;
console.log(sum, sum === 0.3);
console.log(Math.abs(sum - 0.3) < 1e-9);
console.log(NaN === NaN, Number.isNaN(NaN));
```

```text
true false
true
0.30000000000000004 false
true
false true
```

`1e-9`는 0.000000001입니다. `NaN`은 자기 자신과도 같지 않아 `Number.isNaN`으로 묻습니다.

## 정렬과 복사

견주는 함수를 넘기지 않으면 숫자도 글자로 바꿔 늘어놓습니다. 또 `sort`는 원래 배열을 바꾸고, `toSorted`는 새 배열을 줍니다.
`=`는 객체와 배열을 복사하지 않습니다. 펼침은 한 겹만 복사하고, 안쪽까지 새로 만들려면 `structuredClone`을 씁니다.

```javascript
const nums = [9, 105, 15];
console.log(nums.toSorted());
console.log(nums.toSorted((a, b) => a - b));

const a = { name: "니켈", tons: [30] };
const thin = { ...a };
const deep = structuredClone(a);
a.tons.push(50);
console.log(thin.tons, deep.tons);
```

```text
[ 105, 15, 9 ]
[ 9, 15, 105 ]
[ 30, 50 ] [ 30 ]
```

## 잃어버린 this

메서드를 떼어 넘기면 점 앞의 객체가 사라집니다. 메서드 안에서 `function`으로 만든 함수도 자기 `this`를 새로 가져 같은 일이 생깁니다. 화살표 함수는 바깥의 `this`를 그대로 씁니다.

```javascript
class Report {
  unit = "톤";
  rows(list) {
    return list.map((n) => n + this.unit);
  }
  broken(list) {
    return list.map(function (n) {
      return n + this.unit;
    });
  }
}

const r = new Report();
console.log(r.rows([30, 50]));
try {
  r.broken([30]);
} catch (e) {
  console.log(e.name);
}
```

```text
[ '30톤', '50톤' ]
TypeError
```

## 마무리 프로그램

배운 것을 모아 봅니다. 글로 된 입고 기록을 읽어 품목별 합계를 큰 순서로 찍습니다. 숫자가 아닌 줄은 세어 두고 건너뜁니다.
위에서부터 읽으며 짚어 봅니다. 기록을 한 줄씩 나누고, 구조 분해로 받고, `Map`에 더하고, 정렬해 출력합니다.

```javascript
const log = `니켈,30
구리,미정
리튬,20
니켈,25`;

const sum = new Map();
let bad = 0;
for (const line of log.split("\n")) {
  const [name, text] = line.split(",");
  const ton = Number(text);
  if (Number.isNaN(ton)) {
    bad += 1;
    continue;
  }
  sum.set(name, (sum.get(name) ?? 0) + ton);
}

const rows = [...sum].toSorted(
  (a, b) => b[1] - a[1],
);
for (const [name, ton] of rows) {
  const right = String(ton).padStart(4);
  console.log(`${name}${right}톤`);
}
console.log(`못 읽은 줄 ${bad}개`);
```

```text
니켈  55톤
리튬  20톤
못 읽은 줄 1개
```

여기서 스스로 바꿔 봅니다. 평균을 더하거나, 품목마다 몇 번 들어왔는지 세거나, 결과를 JSON으로 찍어 봅니다. 더 나아가면 `log`를 파일에서 읽게 바꾸면 됩니다.

## 확인 문제

### 출력

```javascript
const list = [10, 9, 1];
console.log(list.toSorted().join(" "));
```

- 답: `1 10 9`
- 보기: `1 9 10`
- 보기: `10 9 1`
- 보기: `9 10 1`
- 풀이: 글자로 견주면 `"10"`이 `"9"`보다 앞입니다. 숫자는 `(a, b) => a - b`를 넘깁니다.

### 출력

```javascript
console.log(0.1 + 0.2 === 0.3);
```

- 답: `false`
- 보기: `true`
- 보기: `undefined`
- 보기: `오류`
- 풀이: 더한 값이 0.3보다 아주 조금 큽니다. 차이가 작은지로 견줍니다.

### 출력

```javascript
const a = [[1], [2]];
const b = [...a];
b[0].push(9);
console.log(a[0].length);
```

- 답: `2`
- 보기: `1`
- 보기: `3`
- 보기: `오류`
- 풀이: 바깥 배열만 새것이고 안쪽 배열은 함께 씁니다. 그래서 `a`에서도 바뀌어 보입니다.
