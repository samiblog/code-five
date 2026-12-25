# 되풀이하기

- 하는 일: 여러 값을 하나씩 꺼내거나, 조건이 맞는 동안 같은 일을 되풀이합니다.
- 견줄 카드: count-loop, indexed-loop, while-loop, zip, labeled-break

## for는 하나씩 꺼냅니다

`for 이름 in 여럿:`은 여럿에서 하나씩 꺼내 이름에 붙이고, 들여 쓴 줄을 실행합니다. 대괄호로 감싼 것은 값을 차례로 담은 목록입니다.

합계를 구할 때는 반복 앞에서 0으로 시작하고, 안에서 더합니다. 가장 많이 쓰는 모양입니다.

```python
prices = [105, 98, 110]
total = 0
for p in prices:
    total += p
print(total)
```

```text
313
```

`print(total)`을 들여 쓰면 더할 때마다 출력합니다. 어디까지가 반복 안인지 들여쓰기로 살핍니다.

## 횟수와 번호

횟수만큼 돌 때는 `range`를 씁니다. `range(3)`은 0, 1, 2이고, `range(1, 4)`는 1, 2, 3입니다. 끝 숫자는 넣지 않습니다.

값과 번호가 함께 필요하면 `enumerate`를 씁니다. `start=1`을 넘기면 1부터 셉니다.

```python
for day in range(1, 4):
    print(day, end=" ")
print()

names = ["철광석", "니켈"]
for i, name in enumerate(names, start=1):
    print(f"{i}. {name}")
```

```text
1 2 3 
1. 철광석
2. 니켈
```

`names[0]`, `names[1]`처럼 번호로 하나씩 꺼내는 코드가 떠오르면, 대부분 값을 바로 도는 `for`로 바꿀 수 있습니다.

## 두 목록 나란히

`zip`은 두 목록에서 하나씩 꺼내 짝을 지어 줍니다. 길이가 다르면 짧은 쪽에서 멈춥니다. 길이가 다를 때 알고 싶으면 `strict=True`를 넘깁니다.

```python
names = ["철광석", "니켈"]
tons = [300, 20]
for name, t in zip(names, tons):
    print(name, t)
```

```text
철광석 300
니켈 20
```

## 건너뛰기와 멈추기

`continue`는 이번 차례만 건너뛰고, `break`는 반복을 끝냅니다. 자료에서 빈 값을 거르고 원하는 것을 찾으면 멈추는 코드입니다.

```python
prices = [98, None, 105, 110]
for p in prices:
    if p is None:
        continue
    if p > 100:
        print("찾음", p)
        break
    print("지나감", p)
```

```text
지나감 98
찾음 105
```

## while은 조건이 맞는 동안

몇 번 돌지 모를 때는 `while`을 씁니다. 조건을 보고, 참이면 실행하고, 다시 조건으로 갑니다. 안에서 조건을 바꾸는 줄이 없으면 끝나지 않습니다. 그럴 때는 Ctrl+C로 멈춥니다.

```python
stock = 100
days = 0
while stock >= 30:
    stock -= 30
    days += 1
print(f"{days}일 뒤 {stock}톤 남음")
```

```text
3일 뒤 10톤 남음
```

## 확인 문제

### 출력

```python
total = 0
for i in range(1, 4):
    total += i
print(total)
```

- 답: `6`
- 보기: `10`
- 보기: `3`
- 보기: `4`
- 풀이: 1, 2, 3을 더합니다. `range`의 끝 숫자 4는 들어가지 않습니다.

### 출력

```python
n = 0
for p in [98, 105, 110]:
    if p > 100:
        break
    n += 1
print(n)
```

- 답: `1`
- 보기: `2`
- 보기: `0`
- 보기: `3`
- 풀이: 98에서 한 번 세고, 105에서 반복이 끝납니다. `break` 아래는 실행되지 않습니다.

### 고르기

- 물음: 목록의 값과 번호를 함께 받으려면?
- 답: `enumerate`
- 보기: `zip`
- 보기: `range`
- 보기: `len`
- 풀이: `for i, x in enumerate(목록)`으로 씁니다. `zip`은 두 목록을 짝지을 때 씁니다.
