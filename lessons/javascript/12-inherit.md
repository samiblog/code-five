# 상속과 프로토타입

- 하는 일: 부모의 기능을 물려받고, 그 뒤에서 일어나는 일을 봅니다.
- 견줄 카드: inherit, super-constructor, override, super-method, composition

## 물려받기

`class 자식 extends 부모`라고 적으면 부모의 메서드를 그대로 씁니다. 자식의 생성자에서는 `super(...)`로 부모 생성자를 먼저 부르고, 그다음에 `this`를 씁니다.

```javascript
class Material {
  constructor(name) {
    this.name = name;
  }
  label() {
    return this.name;
  }
}

class Metal extends Material {
  constructor(name, purity) {
    super(name);
    this.purity = purity;
  }
}

const ni = new Metal("니켈", 99);
console.log(ni.label(), ni.purity);
console.log(ni instanceof Material);
```

```text
니켈 99
true
```

`instanceof`는 그 클래스나 그 자식으로 만든 객체인지 묻습니다. 자식에 더 담을 값이 없으면 생성자를 적지 않아도 됩니다.

## 바꾸고 덧붙이기

부모와 같은 이름의 메서드를 적으면 자식 것이 불립니다. 부모의 것도 쓰고 싶으면 `super.이름()`으로 부릅니다.
종류가 다른 객체를 한 배열에 담고 같은 이름으로 불러도 저마다 제 것을 실행합니다.

```javascript
class Material {
  unit() {
    return "톤";
  }
}
class Lithium extends Material {
  unit() {
    return `킬로그램(${super.unit()} 아님)`;
  }
}

const all = [new Material(), new Lithium()];
for (const m of all) {
  console.log(m.unit());
}
```

```text
톤
킬로그램(톤 아님)
```

## 프로토타입

객체는 보통 다른 객체 하나와 이어져 있습니다. 이어진 그 객체를 프로토타입이라고 합니다. 점을 찍어 찾은 이름이 객체에 없으면 프로토타입에서 찾고, 거기에도 없으면 그 위로 올라갑니다.
클래스는 이 구조를 쉽게 적는 문법입니다. 메서드는 객체마다 복사되지 않고 `Material.prototype`에 하나만 있습니다.

```javascript
class Material {
  label() {
    return "원료";
  }
}
class Metal extends Material {}

const m = new Metal();
console.log(Object.hasOwn(m, "label"));
console.log("label" in m);
const up = Object.getPrototypeOf(m);
console.log(up === Metal.prototype);
```

```text
false
true
true
```

`Object.hasOwn`은 객체가 직접 가진 것인지를, `in`은 위까지 훑어 쓸 수 있는지를 봅니다. 배열에서 `map`을 부를 수 있는 것도 모든 배열이 `Array.prototype`에 이어져 있기 때문입니다.

## 상속보다 품기

‘니켈은 원료의 한 종류’처럼 말이 되면 상속이 맞습니다. 기능만 빌리고 싶다면 필드에 담아 맡기는 편이 낫습니다. 바꿔 끼우기 쉽고, 부모를 고쳤을 때 영향이 퍼지지 않습니다.
넘기는 것은 꼭 클래스가 아니어도 됩니다. 필요한 메서드만 있으면 됩니다.

```javascript
class Warehouse {
  constructor(alarm) {
    this.alarm = alarm;
  }
  take(ton) {
    if (ton > 100) {
      this.alarm.send("너무 많음");
    }
  }
}

const screen = {
  send(text) {
    console.log("화면:", text);
  },
};
new Warehouse(screen).take(120);
```

```text
화면: 너무 많음
```

## 확인 문제

### 출력

```javascript
class A {
  hi() {
    return "A";
  }
}
class B extends A {
  hi() {
    return super.hi() + "B";
  }
}
console.log(new B().hi());
```

- 답: `AB`
- 보기: `B`
- 보기: `A`
- 보기: `BA`
- 풀이: `super.hi()`가 부모의 `A`를 돌려주고, 뒤에 `B`를 붙입니다.

### 고르기

- 물음: 자식 생성자에서 `this`를 쓰기 전에 해야 할 일은?
- 답: `super(...)` 부르기
- 보기: `new` 붙이기
- 보기: `return this` 적기
- 보기: 부모 이름 부르기
- 풀이: 부모가 객체를 준비한 뒤에야 `this`를 쓸 수 있습니다. 어기면 `ReferenceError`가 납니다.

### 고르기

- 물음: 객체에 없는 메서드를 부르면 다음으로 찾는 곳은?
- 답: 이어진 프로토타입
- 보기: 바깥 함수의 변수
- 보기: 불러온 모듈
- 보기: 같은 배열의 객체
- 풀이: 프로토타입을 따라 위로 올라가며 찾고, 끝까지 없으면 `undefined`라서 부르는 순간 `TypeError`가 납니다.
