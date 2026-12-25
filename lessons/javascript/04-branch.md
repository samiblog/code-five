# 조건으로 나누기

- 하는 일: 값을 견주어 길을 나누고, 빈 값을 다룹니다.
- 견줄 카드: branch, empty-string, fallback-value, choose-value, nullable

## if와 ===

`if` 뒤 소괄호에 조건을 적습니다. 참이면 첫 중괄호, 아니면 `else` 쪽을 실행합니다. 셋 이상은 `else if`로 잇습니다.
같은지는 등호 셋 `===`로, 다른지는 `!==`로 묻습니다. ‘그리고’는 `&&`, ‘또는’은 `||`, ‘아니다’는 `!`로 적습니다.

```javascript
const price = 105;
if (price > 120) {
  console.log("아주 높음");
} else if (price > 100 && price <= 120) {
  console.log("높음");
} else {
  console.log("보통");
}
console.log(price === 105, price === "105");
```

```text
높음
true false
```

숫자 `105`와 글 `"105"`는 타입이 달라 `===`로는 다릅니다. 등호 둘 `==`은 타입을 멋대로 바꿔 견주므로 쓰지 않습니다.

## 참으로 보는 값

조건에는 참거짓이 아닌 값도 들어갑니다. 이때 거짓으로 치는 값은 `0`, `""`, `null`, `undefined`, `NaN`이고, 나머지는 거의 다 참입니다.
글자 `"0"`도, 비어 있는 배열 `[]`도 참입니다. `Boolean(...)`으로 어느 쪽인지 볼 수 있습니다.

```javascript
console.log(Boolean(0), Boolean("0"));
console.log(Boolean(""), Boolean([]));
const memo = "";
if (!memo) {
  console.log("메모 없음");
}
```

```text
false true
false true
메모 없음
```

가격이 `0`일 수 있다면 `if (!price)`는 위험합니다. 0과 없음을 함께 걸러 버리기 때문입니다.

## 값 하나 고르기

`조건 ? 참일 때 : 거짓일 때`는 둘 중 하나를 값으로 돌려줍니다. `if`는 값이 되지 않지만 이것은 값이라서 이름에 바로 담습니다.

```javascript
const stock = 30;
const state = stock < 50 ? "부족" : "충분";
console.log(state);
console.log(`${stock < 50 ? 70 : 0}톤`);
```

```text
부족
70톤
```

## 빈 값 다루기

`??`는 왼쪽이 `null`이나 `undefined`일 때만 오른쪽 값을 씁니다. 비슷한 `||`는 `0`과 빈 글까지 비었다고 봅니다.
빈 값에 점을 찍으면 `TypeError`로 멈춥니다. `?.`로 적으면 멈추지 않고 `undefined`를 돌려줍니다.

```javascript
const price = 0;
console.log(price ?? 99, price || 99);

let name;
console.log(name?.length);
console.log(name?.length ?? 0);
name = "니켈";
console.log(name?.length ?? 0);
```

```text
0 99
undefined
0
2
```

`?.`와 `??`를 이어 쓰면 ‘있으면 읽고, 없으면 이 값’을 한 줄로 적습니다. 다만 꼭 있어야 하는 값에는 쓰지 않습니다. 잘못이 조용히 묻힙니다.

## 확인 문제

### 출력

```javascript
const stock = 0;
console.log(stock || 10);
```

- 답: `10`
- 보기: `0`
- 보기: `true`
- 보기: `undefined`
- 풀이: `||`는 `0`을 거짓으로 보아 오른쪽을 씁니다. `0`을 살리려면 `??`를 씁니다.

### 출력

```javascript
if ("0") {
  console.log("참");
} else {
  console.log("거짓");
}
```

- 답: `참`
- 보기: `거짓`
- 보기: `0`
- 보기: `오류`
- 풀이: 글자가 하나라도 있는 글은 참입니다. 숫자 `0`과 다릅니다.

### 고르기

- 물음: `item`이 비어 있을 수도 있을 때, 멈추지 않고 가격을 읽는 식은?
- 답: `item?.price`
- 보기: `item.price`
- 보기: `item!.price`
- 보기: `item??price`
- 풀이: `?.`는 앞이 비어 있으면 더 읽지 않고 `undefined`를 돌려줍니다.
