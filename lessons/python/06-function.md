# 함수 만들기

- 하는 일: 되풀이하는 계산에 이름을 붙이고, 값을 넘기고 돌려받습니다.
- 견줄 카드: function, default-argument, named-argument, two-results, varargs

## 받아서 돌려주기

`def 이름(받을 것):` 아래에 할 일을 들여 씁니다. `return`은 값을 돌려주고 함수를 끝냅니다.

```python
def cost(price, tons):
    return price * tons

total = cost(105, 3)
print(total)
print(cost(15, 2) + 100)
```

```text
315
130
```

함수는 만들 때가 아니라 **부를 때** 실행됩니다. 부르는 줄보다 위에서 먼저 만들어 두어야 합니다.

## print와 return은 다릅니다

`print`는 화면에 보여 줄 뿐입니다. `return`이 없는 함수는 `None`을 돌려줍니다. 결과를 다시 쓰려면 `return`이어야 합니다.

```python
def show(price):
    print("가격", price)

result = show(105)
print(result)
```

```text
가격 105
None
```

계산하는 함수와 보여 주는 함수를 나눠 두면, 같은 계산을 여러 곳에서 쓰고 시험하기도 쉽습니다.

## 일찍 돌아가기

`return`을 만나면 아래는 실행하지 않습니다. 이상한 경우를 맨 위에서 먼저 돌려보내면 `else`가 줄고 읽기 쉬워집니다.

```python
def change(old, new):
    if old is None or old == 0:
        return None
    return (new - old) / old

print(change(100, 105))
print(change(0, 105))
```

```text
0.05
None
```

## 기본값과 이름 붙은 인자

인자에 `=`로 기본값을 주면 부를 때 뺄 수 있습니다. 부르는 쪽에서 이름을 적으면 순서를 외우지 않아도 됩니다. 뜻이 바로 보이지 않는 값에는 이름을 붙이는 편이 좋습니다.

```python
def quote(name, price, unit="달러", plus=0):
    return f"{name} {price + plus}{unit}"

print(quote("니켈", 15))
print(quote("니켈", 15, plus=2))
print(quote(price=20000, name="구리",
            unit="원"))
```

```text
니켈 15달러
니켈 17달러
구리 20000원
```

순서로 넘기는 값이 먼저, 이름 붙인 값이 뒤에 옵니다. 기본값에 목록을 두면 안 되는 까닭은 마지막 편에서 봅니다.

## 여러 값 돌려주기

쉼표로 이어 돌려주면 한 묶음이 됩니다. 받는 쪽에서 이름을 나란히 적으면 하나씩 풀립니다.

별표를 붙인 `*prices`는 몇 개를 넘기든 모두 모아 받습니다.

```python
def summary(*prices):
    low = min(prices)
    high = max(prices)
    return low, high, high - low

low, high, gap = summary(105, 98, 110)
print(low, high, gap)
```

```text
98 110 12
```

함수 안에서 만든 `low`와 밖의 `low`는 서로 다른 이름입니다. 안에서 만든 이름은 함수가 끝나면 사라집니다.

## 확인 문제

### 출력

```python
def double(n):
    n * 2

print(double(15))
```

- 답: `None`
- 보기: `30`
- 보기: `15`
- 보기: `오류`
- 풀이: 계산만 하고 `return`을 적지 않았습니다. 이럴 때 함수는 `None`을 돌려줍니다.

### 출력

```python
n = 5

def change(n):
    n = n + 1
    return n

change(10)
print(n)
```

- 답: `5`
- 보기: `11`
- 보기: `6`
- 보기: `10`
- 풀이: 함수 안의 `n`은 밖의 `n`과 다른 이름입니다. 돌려준 값도 받지 않았습니다.

### 고르기

- 물음: `def f(a, b=2)`를 부를 때 오류가 나는 것은?
- 답: `f(b=3)`
- 보기: `f(1)`
- 보기: `f(1, 3)`
- 보기: `f(b=3, a=1)`
- 풀이: `a`에는 기본값이 없어 꼭 넘겨야 합니다. 이름을 붙이면 순서는 바뀌어도 됩니다.
