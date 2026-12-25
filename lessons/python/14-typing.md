# 타입 힌트

- 하는 일: 함수가 무엇을 받고 돌려주는지 적어 두고, 실행하기 전에 실수를 찾습니다.
- 견줄 카드: nullable, interface, generic, type-check

## 적는 자리

인자는 이름 뒤에 콜론과 타입을, 돌려주는 값은 괄호 뒤에 `->`와 타입을 적습니다. 돌려주는 것이 없으면 `-> None`입니다. 기본값은 타입 뒤에 둡니다.

```python
def cost(price: float, n: int = 1) -> float:
    return price * n

def show(text: str) -> None:
    print(text)

show(f"{cost(15.5, 2)}달러")
```

```text
31.0달러
```

변수에도 적을 수 있지만, 값을 보면 뻔한 곳에는 적지 않습니다. 함수의 인자와 돌려주는 값부터 적는 것이 가장 쓸모 있습니다.

## 막지 않는 표시입니다

Python은 실행할 때 이 표시를 검사하지 않습니다. 틀린 타입을 넘겨도 할 수 있는 데까지 합니다. 아래는 오류 없이 엉뚱한 답을 냅니다.

```python
def total(price: int, tons: int) -> int:
    return price * tons

print(total("105", 2))
print(total.__annotations__["price"])
```

```text
105105
<class 'int'>
```

표시를 읽는 것은 편집기와 `mypy`, `pyright` 같은 검사 도구입니다. 도구를 켜 두면 `"105"` 아래에 밑줄이 그어집니다. 밖에서 들어온 자료는 도구가 볼 수 없으니, 받는 자리에서 직접 바꾸고 확인합니다.

## 담는 것과 없을 수 있는 것

목록과 사전은 대괄호 안에 무엇이 들었는지 적습니다. `list[float]`, `dict[str, int]`, `tuple[str, float]`입니다.

없을 수도 있으면 `float | None`입니다. 그러면 검사 도구가 `None`을 확인하지 않은 셈을 짚어 줍니다. 사전의 `get`이 바로 이런 값을 돌려줍니다.

```python
def change(
    prices: dict[str, float],
    name: str,
    base: float,
) -> float | None:
    now = prices.get(name)
    if now is None:
        return None
    return now - base

prices = {"니켈": 15.5}
print(change(prices, "니켈", 15.0))
print(change(prices, "구리", 9.0))
```

```text
0.5
None
```

## 받을 때는 넓게, 줄 때는 좁게

인자를 `list`로 적으면 튜플이나 제너레이터는 안 된다는 뜻이 됩니다. 돌기만 한다면 `Iterable`로 넓게 받습니다. 돌려줄 때는 `list`처럼 정확히 적어야 받는 쪽이 편합니다.

긴 타입에는 `type`으로 이름을 붙입니다. Python 3.12부터 됩니다.

아래의 `lambda n: n > 100`은 이름 없는 짧은 함수입니다. `n`을 받아 콜론 뒤의 값을 돌려줍니다.

```python
from collections.abc import Callable
from collections.abc import Iterable

type Rule = Callable[[float], bool]

def pick(nums: Iterable[float],
         rule: Rule) -> list[float]:
    return [n for n in nums if rule(n)]

print(pick((98, 105), lambda n: n > 100))
print(pick(range(3), lambda n: n > 0))
```

```text
[105]
[1, 2]
```

`Callable[[float], bool]`은 소수 하나를 받아 참·거짓을 돌려주는 함수입니다. 정수는 `float` 자리에 넘겨도 된다고 봅니다.

## 확인 문제

### 출력

```python
def double(n: int) -> int:
    return n * 2

print(double("Ni"))
```

- 답: `NiNi`
- 보기: `오류`
- 보기: `Ni2`
- 보기: `None`
- 풀이: 실행할 때는 표시를 검사하지 않습니다. 글에 2를 곱해 두 번 이어진 글이 됩니다.

### 고르기

- 물음: 이름으로 가격을 찾는 사전의 타입은?
- 답: `dict[str, float]`
- 보기: `dict[float, str]`
- 보기: `dict{str: float}`
- 보기: `list[str, float]`
- 풀이: 키의 타입을 먼저, 값의 타입을 나중에 적습니다.

### 고르기

- 물음: `float | None`을 돌려주는 함수의 결과를 쓸 때 먼저 할 일은?
- 답: `None`인지 확인한다
- 보기: `float`로 바꾼다
- 보기: `try`로 감싼다
- 보기: 0을 더한다
- 풀이: `None`은 셈할 수 없습니다. `float(None)`도 `TypeError`가 납니다.
