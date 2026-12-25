# 예외 처리와 with

- 하는 일: 오류가 났을 때 멈추지 않고 대처하고, 쓴 것은 꼭 정리합니다.
- 견줄 카드: throw-catch, parse-number, cleanup, custom-error, wrap-error

## 오류는 위로 올라갑니다

Python에서는 일이 잘못되면 **예외**가 생깁니다. 아무도 받지 않으면 부른 쪽으로 차례로 올라가다가 프로그램이 멈춥니다. `try` 안에서 난 예외를 `except`가 받으면 멈추지 않습니다.

```python
def to_price(text):
    try:
        return float(text)
    except ValueError:
        return None

for text in ["105.5", "미정", "98"]:
    print(text, to_price(text))
```

```text
105.5 105.5
미정 None
98 98.0
```

`float("미정")`에서 `ValueError`가 나자 `return None`으로 옮겨 갔습니다. 반복은 끊기지 않고 끝까지 돕니다.

## 종류를 골라 받기

예외마다 이름이 있습니다. 값이 이상하면 `ValueError`, 타입이 틀리면 `TypeError`, 없는 키는 `KeyError`, 없는 파일은 `FileNotFoundError`입니다.

`as e`로 받으면 이유를 읽을 수 있습니다. 아래처럼 종류마다 다르게 대처합니다.

```python
prices = {"니켈": "15.5", "리튬": "?"}

def read(name):
    try:
        return float(prices[name])
    except KeyError as e:
        print("없는 품목", e)
    except ValueError as e:
        print(type(e).__name__)

print(read("니켈"))
read("구리")
read("리튬")
```

```text
15.5
없는 품목 '구리'
ValueError
```

받을 자신이 있는 종류만 적습니다. `except:`로 모두 받아 `pass`로 넘기면, 이름을 잘못 적은 실수까지 숨어 버립니다. 고칠 수 없는 오류는 그냥 멈추게 두는 편이 낫습니다.

## 직접 일으키기

잘못된 값을 받았을 때는 `raise`로 알립니다. 이상한 숫자가 계산에 섞여 한참 뒤에 드러나는 것보다, 그 자리에서 멈추는 쪽이 찾기 쉽습니다.

```python
def cost(price, tons):
    if tons <= 0:
        raise ValueError(f"수량이 {tons}")
    return price * tons

try:
    print(cost(105, 3))
    print(cost(105, -1))
    print("여기는 오지 않음")
except ValueError as e:
    print("계산 못 함:", e)
```

```text
315
계산 못 함: 수량이 -1
```

## 꼭 정리하기

`finally`는 오류가 나든 `return`으로 나가든 마지막에 실행됩니다. `else`는 오류가 없었을 때만 실행됩니다.

```python
def job(n):
    try:
        x = 100 / n
    except ZeroDivisionError:
        print("0으로 나눔")
    else:
        print("결과", x)
    finally:
        print("정리")

job(4)
job(0)
```

```text
결과 25.0
정리
0으로 나눔
정리
```

## with는 정리까지 맡깁니다

파일처럼 열고 나서 꼭 닫아야 하는 것은 `with`로 씁니다. 들여 쓴 묶음을 벗어나는 순간 저절로 닫힙니다. 오류가 나도 닫힙니다. `finally`를 직접 적을 일이 거의 없어집니다.

```python
import tempfile

with tempfile.TemporaryFile("w+") as f:
    f.write("105\n98\n")
    f.seek(0)
    total = 0
    for line in f:
        total += int(line)
print(total, f.closed)
```

```text
203 True
```

`import`는 Python에 딸려 오는 도구를 불러오는 말입니다. 모듈 편에서 자세히 봅니다. `TemporaryFile`은 잠깐 쓰고 사라지는 파일입니다. `f.seek(0)`은 읽을 자리를 처음으로 되돌립니다.

## 확인 문제

### 출력

```python
try:
    n = int("15.5")
except ValueError:
    n = 0
print(n)
```

- 답: `0`
- 보기: `15`
- 보기: `15.5`
- 보기: `오류`
- 풀이: `int`는 소수점이 있는 글을 읽지 못해 `ValueError`를 냅니다. `except`가 받아 0을 넣습니다.

### 출력

```python
try:
    print({"Ni": 15}["Li"])
except ValueError:
    print("값 오류")
```

- 답: `오류`
- 보기: `값 오류`
- 보기: `None`
- 보기: `15`
- 풀이: 없는 키는 `KeyError`입니다. 받는 종류가 달라 그대로 멈춥니다.

### 고르기

- 물음: `except:`로 모두 받아 `pass`로 넘기면 나쁜 까닭은?
- 답: 코드의 실수까지 숨는다
- 보기: 문법 오류라 실행되지 않는다
- 보기: `finally`가 실행되지 않는다
- 보기: 첫 오류만 받을 수 있다
- 풀이: 이름을 잘못 적은 `NameError`도 조용히 지나갑니다. 결과만 틀려서 원인을 찾기 어렵습니다.
