# 모듈과 파일

- 하는 일: 코드를 파일로 나누고, 표준 라이브러리를 불러 쓰고, 파일을 읽고 씁니다.
- 견줄 카드: file, date, json

## 불러 쓰는 세 가지 꼴

`.py` 파일 하나가 **모듈** 하나입니다. `import`로 부르면 그 안의 함수와 클래스를 씁니다. Python에 딸려 오는 모듈 모음을 표준 라이브러리라고 합니다.

`import math`는 `math.` 뒤에 이름을 적습니다. `from`으로 부르면 이름만 가져오고, `as`는 다른 이름을 붙입니다.

```python
import math
from datetime import date
import statistics as st

print(math.ceil(15.2))
d = date(2026, 12, 25)
print(d.year, d.isoformat())
print(st.median([105, 98, 110]))
```

```text
16
2026 2026-12-25
105
```

`from math import *`처럼 모두 가져오는 꼴은 쓰지 않습니다. 어떤 이름이 어디서 왔는지 알 수 없게 됩니다.

## 내 파일을 불러 쓰기

`price.py`에 만든 함수는 같은 폴더의 다른 파일에서 `import price`로 부릅니다. 이때 `price.py`가 **위에서 아래로 한 번 실행됩니다**. 시험 삼아 적은 `print`까지 실행되면 곤란합니다.

그래서 바로 실행했을 때만 할 일을 `if __name__ == "__main__":` 아래에 둡니다. `__name__`은 직접 실행하면 `"__main__"`, 불려 오면 모듈의 이름입니다.

```python
import math

def won(dollar, rate=1300):
    return math.floor(dollar * rate)

def main():
    print(won(15.5))

print(__name__, math.__name__)
if __name__ == "__main__":
    main()
```

```text
__main__ math
20150
```

내 파일 이름을 `random.py`나 `json.py`처럼 지으면 표준 라이브러리 대신 내 파일이 불릴 수 있습니다. 이름이 겹치지 않게 짓습니다.

## 파일에 쓰고 읽기

경로는 `pathlib`의 `Path`로 다룹니다. 빗금 `/`으로 폴더와 이름을 잇습니다. 짧은 파일은 `write_text`와 `read_text`면 됩니다.

한글이 깨지지 않게 인코딩을 `utf-8`로 적습니다. Python 3.15부터는 이것이 기본이지만, 그 전에는 윈도우에서 달랐습니다.

```python
import tempfile
from pathlib import Path

folder = Path(tempfile.mkdtemp())
path = folder / "price.txt"
path.write_text("니켈 15\n리튬 9\n",
                encoding="utf-8")

with path.open(encoding="utf-8") as f:
    for line in f:
        name, price = line.split()
        print(name, int(price) * 2)
print(path.name, path.exists())
```

```text
니켈 30
리튬 18
price.txt True
```

`mkdtemp`은 임시 폴더를 만듭니다. 실제로는 `Path("data")`처럼 쓰려는 폴더를 적습니다.

## 표준 라이브러리 맛보기

자주 쓰는 모듈은 `csv`(쉼표로 나눈 표), `json`, `re`(모양으로 찾기), `collections`(세고 묶기), `datetime`(날짜), `itertools`(반복 도구)입니다. 직접 만들기 전에 있는지 먼저 찾아봅니다.

`csv.DictReader`는 첫 줄을 이름으로 삼아 줄마다 사전을 줍니다. 값은 모두 글입니다. 여기서는 파일 대신 `StringIO`로 글을 파일처럼 읽습니다.

```python
import csv
import json
from io import StringIO

text = "name,price\n니켈,15\n리튬,9\n"
rows = list(csv.DictReader(StringIO(text)))
print(rows[0]["price"] == "15")
data = {r["name"]: int(r["price"])
        for r in rows}
print(json.dumps(data, ensure_ascii=False))
```

```text
True
{"니켈": 15, "리튬": 9}
```

밖의 꾸러미는 `pip install 이름`으로 받습니다. 일마다 `python -m venv .venv`로 따로 환경을 만들어 두면 버전이 서로 부딪치지 않습니다.

## 확인 문제

### 고르기

- 물음: `if __name__ == "__main__":` 아래의 코드는 언제 실행되나?
- 답: 그 파일을 직접 실행할 때
- 보기: 다른 파일이 불러올 때마다
- 보기: 오류가 났을 때만
- 보기: 언제나 맨 먼저
- 풀이: 불려 왔을 때는 `__name__`이 모듈의 이름이라 조건이 거짓입니다.

### 출력

```python
from math import floor

print(floor(15.9) + math.ceil(0.5))
```

- 답: `오류`
- 보기: `16`
- 보기: `17`
- 보기: `15`
- 풀이: `floor`만 가져왔을 뿐 `math`라는 이름은 없습니다. `NameError`가 납니다.

### 출력

```python
from pathlib import Path

p = Path("data") / "price.csv"
print(p.suffix)
```

- 답: `.csv`
- 보기: `csv`
- 보기: `price`
- 보기: `price.csv`
- 풀이: `suffix`는 점까지 포함한 확장자입니다. 점과 확장자를 뺀 이름은 `stem`입니다.
