# 컴프리헨션과 제너레이터

- 하는 일: 목록과 사전을 한 줄로 만들고, 값을 하나씩 만들어 내는 방법을 익힙니다.
- 견줄 카드: map, filter, flatten, generator, any-all

## 네 줄을 한 줄로

빈 목록을 만들고, 돌면서, 바꾼 값을 더하는 일은 매우 흔합니다. 컴프리헨션은 이 모양을 한 줄로 적습니다. `[담을 것 for 이름 in 여럿]`입니다.

```python
prices = [105, 98, 110]

won = []
for p in prices:
    won.append(p * 1300)
print(won)

print([p * 1300 for p in prices])
```

```text
[136500, 127400, 143000]
[136500, 127400, 143000]
```

읽을 때는 `for`부터 읽고 맨 앞으로 돌아옵니다. ‘`prices`의 `p`마다, `p * 1300`을 담는다’입니다.

## 골라서 담기

뒤에 `if`를 붙이면 조건에 맞는 것만 담습니다. 앞의 식에서 값을 고르는 `if`와 `else`는 다른 일입니다. 뒤의 `if`는 **담을지 말지**, 앞의 것은 **무엇을 담을지**를 정합니다.

```python
prices = [105, None, 98, None]
good = [p for p in prices if p is not None]
print(good)
fill = [0 if p is None else p
        for p in prices]
print(fill)
```

```text
[105, 98]
[105, 0, 98, 0]
```

## 사전과 집합도

중괄호로 감싸고 `키: 값`을 적으면 사전이 됩니다. 값만 적으면 집합입니다. 줄을 나눠 적어도 됩니다.

```python
rows = [("철광석", 105), ("니켈", 15),
        ("리튬", 9)]
cheap = {
    name: price
    for name, price in rows
    if price < 100
}
print(cheap)
swap = {v: k for k, v in cheap.items()}
print(swap[9])
```

```text
{'니켈': 15, '리튬': 9}
리튬
```

`for`가 둘을 넘거나 조건이 길어지면 보통 `for`로 풀어 씁니다. 짧은 것보다 읽히는 것이 먼저입니다. 출력처럼 일을 시키는 반복도 보통 `for`로 씁니다.

## 만들지 않고 흘려보내기

소괄호로 감싸면 목록을 만들지 않습니다. 달라고 할 때 하나씩 계산하는 **제너레이터**가 됩니다. `sum`, `max`, `any`처럼 한 번 훑고 마는 함수에 넘길 때 씁니다. 이때는 괄호를 한 겹만 적습니다.

`any`는 하나라도 참인지, `all`은 모두 참인지 봅니다. `_`는 쓰지 않을 값을 받는 이름으로 흔히 씁니다.

```python
rows = [(105, 3), (15, 20), (9, 5)]
print(sum(p * t for p, t in rows))
print(any(p > 100 for p, _ in rows))
print(all(t >= 5 for _, t in rows))

g = (p for p, _ in rows)
print(list(g), list(g))
```

```text
660
True
False
[105, 15, 9] []
```

마지막 줄을 봅니다. 제너레이터는 **한 번 쓰면 비어 있습니다**. 두 번 쓸 값이면 목록으로 만듭니다.

## yield로 직접 만들기

함수 안에 `yield`를 적으면 그 함수는 제너레이터를 돌려줍니다. 값을 하나 내놓고 멈췄다가, 다음을 달라고 하면 그 아래부터 이어 갑니다.

```python
def running(nums):
    total = 0
    for n in nums:
        total += n
        yield total

for t in running([100, 50, 30]):
    print(t, end=" ")
```

```text
100 150 180 
```

큰 파일을 한 줄씩 다루거나, 끝이 정해지지 않은 값을 만들 때 좋습니다. 필요한 만큼만 만들기 때문입니다.

## 확인 문제

### 출력

```python
nums = [1, 2, 3, 4]
print([n * 10 for n in nums if n % 2 == 0])
```

- 답: `[20, 40]`
- 보기: `[10, 30]`
- 보기: `[2, 4]`
- 보기: `[10, 20, 30, 40]`
- 풀이: 짝수만 고른 뒤 10을 곱해 담습니다.

### 출력

```python
g = (n for n in [1, 2, 3])
sum(g)
print(sum(g))
```

- 답: `0`
- 보기: `6`
- 보기: `12`
- 보기: `오류`
- 풀이: 첫 `sum`이 값을 모두 꺼냈습니다. 비어 있는 것을 더하면 0입니다.

### 고르기

- 물음: 컴프리헨션보다 보통 `for`가 어울리는 일은?
- 답: 값마다 파일에 저장하기
- 보기: 모든 값을 두 배로 만들기
- 보기: 100보다 큰 값만 모으기
- 보기: 이름과 가격의 사전 만들기
- 풀이: 컴프리헨션은 새 목록이나 사전을 만들 때 씁니다. 일을 시키는 반복은 `for`가 뜻에 맞습니다.
