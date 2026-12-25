# 자주 빠지는 함정과 마무리

- 하는 일: 오류 없이 틀린 답을 내는 네 가지 함정을 보고, 배운 것을 모아 짧은 프로그램을 씁니다.
- 견줄 카드: default-argument, equality, copy-with, closure

## 남아 있는 기본값

기본값은 함수를 부를 때마다 만들지 않습니다. `def`를 실행할 때 **한 번** 만들어 계속 씁니다. 그 값이 목록이면 앞에서 넣은 것이 남아 있습니다. `None`을 기본값으로 두고 안에서 새로 만듭니다.

```python
def bad(x, box=[]):
    box.append(x)
    return box

def good(x, box=None):
    if box is None:
        box = []
    box.append(x)
    return box

bad("니켈")
good("니켈")
print(bad("리튬"), good("리튬"))
```

```text
['니켈', '리튬'] ['리튬']
```

## is와 ==, 그리고 얕은 복사

`==`는 내용이 같은지, `is`는 바로 그 객체인지 묻습니다. 숫자나 글을 `is`로 견주면 우연히 참이 되기도 해서 믿을 수 없습니다. `is`는 하나뿐인 `None`에 씁니다.

`copy()`와 `[:]`는 겉만 새로 만듭니다. 안에 든 목록은 함께 가리킵니다. 속까지 새로 만들려면 `deepcopy`를 씁니다.

```python
from copy import deepcopy

a = [[98, 105], [110]]
b = a.copy()
c = deepcopy(a)
print(a == b, a is b, a[0] is b[0])
b[0].append(0)
print(a[0], c[0])
grid = [[0] * 2] * 2
grid[0][0] = 9
print(grid)
```

```text
True False True
[98, 105, 0] [98, 105]
[[9, 0], [9, 0]]
```

마지막은 같은 줄 하나를 두 번 담은 것입니다. `[[0] * 2 for _ in range(2)]`로 적으면 줄마다 새로 만듭니다.

## 늦게 읽는 변수

함수 안에서 밖의 변수를 쓰면, 함수를 **만들 때가 아니라 부를 때** 그 값을 읽습니다. 반복에서 만든 함수들이 모두 마지막 값을 보는 까닭입니다. 기본값으로 받아 두면 만들 때의 값이 남습니다. 앞에서는 함정이던 성질이 여기서는 도움이 됩니다.

```python
rate = 1300
def won(n):
    return n * rate
rate = 1400
print(won(10))

late = [lambda n: n * k for k in (1, 2, 3)]
kept = [lambda n, k=k: n * k
        for k in (1, 2, 3)]
print([f(10) for f in late])
print([f(10) for f in kept])
```

```text
14000
[30, 30, 30]
[10, 20, 30]
```

## 마무리 프로그램

글로 된 자료를 읽어 품목마다 평균과 변화를 내는 프로그램입니다. 함수, `yield`, 예외, 사전, f-string이 어떻게 맞물리는지 봅니다.

처음 나오는 것은 셋입니다. 따옴표 세 개는 여러 줄 글을 그대로 적는 꼴이고, `splitlines`는 글을 줄마다 나눕니다. `:+.1%`의 `+`는 양수에도 부호를 붙입니다.

```python
RAW = """니켈,15.0
리튬,9.0
니켈,미정
니켈,16.5
리튬,8.1"""

def parse(text):
    for no, line in enumerate(
        text.splitlines(), start=1
    ):
        name, value = line.split(",")
        try:
            yield name, float(value)
        except ValueError:
            print(f"{no}째 줄 건너뜀")

groups = {}
for name, p in parse(RAW):
    groups.setdefault(name, []).append(p)

for name, ps in groups.items():
    mean = sum(ps) / len(ps)
    rate = ps[-1] / ps[0] - 1
    print(f"{name} {mean:.2f} {rate:+.1%}")
```

```text
3째 줄 건너뜀
니켈 15.75 +10.0%
리튬 8.55 -10.0%
```

`parse`는 읽는 일만, 아래의 `for`는 묶는 일만, 마지막은 보여 주는 일만 합니다. 이렇게 나누면 자료가 파일로 바뀌어도 앞부분만 고치면 됩니다.

여기서 더 해 볼 만한 것은 셋입니다. 자료를 `Path`로 파일에서 읽기, 결과를 `@dataclass`에 담기, 변화가 큰 순서로 `sorted`하기입니다.

## 확인 문제

### 출력

```python
def add(n, box=[]):
    box.append(n)
    return len(box)

add(1)
add(2)
print(add(3))
```

- 답: `3`
- 보기: `1`
- 보기: `2`
- 보기: `[1, 2, 3]`
- 풀이: 기본값인 목록 하나를 세 번 모두 함께 썼습니다.

### 출력

```python
a = [[1], [2]]
b = a[:]
b[0].append(9)
b.append([3])
print(a)
```

- 답: `[[1, 9], [2]]`
- 보기: `[[1], [2]]`
- 보기: `[[1, 9], [2], [3]]`
- 보기: `[[1], [2], [3]]`
- 풀이: 겉의 목록은 새것이라 `[3]`은 `b`에만 들어갑니다. 안의 `[1]`은 함께 가리키므로 9가 보입니다.

### 고르기

- 물음: `is`를 쓰기에 알맞은 곳은?
- 답: `price is None`
- 보기: `name is "니켈"`
- 보기: `count is 1000`
- 보기: `nums is []`
- 풀이: `None`은 하나뿐입니다. 나머지는 내용을 묻는 것이므로 `==`를 씁니다.
