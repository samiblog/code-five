# 클래스와 this

- 하는 일: 자료와 그것을 다루는 함수를 한 틀에 묶습니다.
- 견줄 카드: class-create, method-state, private, getter, static

## 틀을 만들고 객체 만들기

클래스는 같은 모양의 객체를 여럿 만드는 틀입니다. `new`를 붙여 부르면 새 객체가 생기고, `constructor`가 받은 값을 담습니다.
`this`는 지금 다루는 그 객체입니다. 안에서 필드와 메서드를 쓸 때는 `this.`을 꼭 붙입니다.

```javascript
class Stock {
  constructor(name, ton) {
    this.name = name;
    this.ton = ton;
  }

  add(n) {
    this.ton += n;
  }

  label() {
    return `${this.name} ${this.ton}톤`;
  }
}

const ni = new Stock("니켈", 100);
const cu = new Stock("구리", 5);
ni.add(30);
console.log(ni.label());
console.log(cu.label());
```

```text
니켈 130톤
구리 5톤
```

두 객체는 필드를 따로 갖습니다. 니켈에 더해도 구리는 그대로입니다.

## 감추고 지키기

처음 값이 정해진 필드는 클래스 몸통에 바로 적습니다. 이름 앞에 `#`을 붙이면 클래스 밖에서 읽지도 바꾸지도 못합니다.
메서드 앞에 `get`을 붙이면 괄호 없이 읽는 속성이 됩니다. 밖에는 읽기만 열어 두고, 바꾸는 일은 메서드로만 하게 합니다. 그러면 메서드 안에서 값을 검사할 수 있습니다.

```javascript
class Stock {
  #ton = 0;

  get ton() {
    return this.#ton;
  }

  take(n) {
    if (n > this.#ton) {
      throw new Error("재고 부족");
    }
    this.#ton -= n;
  }

  add(n) {
    this.#ton += n;
  }
}

const s = new Stock();
s.add(50);
s.take(20);
console.log(s.ton);
```

```text
30
```

## 클래스에 딸린 함수

`static`을 붙이면 객체가 아니라 클래스 이름으로 부릅니다. 글에서 객체를 만드는 함수처럼, 아직 객체가 없을 때 쓸 기능을 둡니다.

```javascript
class Item {
  constructor(name, price) {
    this.name = name;
    this.price = price;
  }

  static parse(text) {
    const [name, price] = text.split(":");
    return new Item(name, Number(price));
  }
}

const item = Item.parse("니켈:15");
console.log(item);
```

```text
Item { name: '니켈', price: 15 }
```

## this는 점 앞의 것

`this`는 함수가 어디에 적혔는지가 아니라 어떻게 불렸는지로 정해집니다. `ni.label()`로 부르면 점 앞의 `ni`가 `this`입니다.
메서드만 떼어 담으면 점 앞이 없어집니다. 그때 `this`는 `undefined`라서 오류가 납니다. 넘길 때는 화살표 함수로 감쌉니다.

```javascript
class Stock {
  ton = 30;
  show() {
    console.log(this.ton);
  }
}

const s = new Stock();
const call = (f) => f();
call(() => s.show());
try {
  call(s.show);
} catch (e) {
  console.log(e.name);
}
```

```text
30
TypeError
```

화살표 함수는 자기 `this`를 갖지 않고 바깥의 것을 그대로 씁니다. 그래서 메서드 안에서 `map`이나 `filter`에 넘기는 함수는 화살표로 적습니다.

## 확인 문제

### 출력

```javascript
class Box {
  n = 1;
  up() {
    this.n += 1;
  }
}
const a = new Box();
const b = new Box();
a.up();
console.log(a.n, b.n);
```

- 답: `2 1`
- 보기: `2 2`
- 보기: `1 1`
- 보기: `오류`
- 풀이: 객체마다 `n`이 따로 있습니다. `a`만 바뀝니다.

### 고르기

- 물음: 객체 `s`의 메서드 `show`를 콜백으로 넘기는 안전한 꼴은?
- 답: `run(() => s.show())`
- 보기: `run(s.show)`
- 보기: `run(s.show())`
- 보기: `run(this.show)`
- 풀이: 감싼 함수 안에서 `s.show()`로 부르므로 점 앞의 `s`가 `this`로 남습니다.

### 출력

```javascript
class Item {
  constructor(name) {
    this.name = name;
  }
}
const a = Item("니켈");
console.log(a.name);
```

- 답: `오류`
- 보기: `니켈`
- 보기: `undefined`
- 보기: `Item`
- 풀이: 클래스는 `new` 없이 부르면 `TypeError`가 납니다.
