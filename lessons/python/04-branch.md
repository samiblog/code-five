# 조건으로 나누기

- 하는 일: 조건에 따라 다른 코드를 실행하고, 무엇을 참으로 보는지 익힙니다.
- 견줄 카드: branch, choose-value, empty-string, nullable

## if, elif, else

위에서부터 조건을 보다가 **처음 참인 곳 하나만** 실행합니다. `elif`는 ‘아니고 만약’, `else`는 ‘그 밖에 모두’입니다.

```python
price = 108
if price > 120:
    print("매우 높음")
elif price > 100:
    print("높음")
elif price > 80:
    print("보통")
else:
    print("낮음")
```

```text
높음
```

108은 80보다도 크지만 `보통`은 나오지 않습니다. 이미 위에서 하나를 골랐기 때문입니다. 그래서 좁은 조건을 위에 둡니다.

## 견주고 잇기

견주는 기호는 `==`, `!=`, `<`, `<=`, `>`, `>=`입니다. 조건은 `and`, `or`, `not`으로 잇습니다. 범위는 수학처럼 `80 <= p < 100`으로 바로 적을 수 있습니다.

```python
p = 95
name = "니켈"
print(80 <= p < 100)
print(p > 100 or name == "니켈")
print(not p > 100)
print(name in ("니켈", "리튬"))
```

```text
True
True
True
True
```

여러 값 가운데 하나인지는 `in`으로 묻습니다. `name == "니켈" or "리튬"`은 늘 참으로 보는 잘못된 코드입니다. 뒤의 `"리튬"`이 혼자 조건이 되기 때문입니다.

## 참으로 보는 값

조건에는 참·거짓이 아닌 값도 넣을 수 있습니다. `0`, 빈 글 `""`, `None`, 빈 목록은 거짓으로 봅니다. 나머지는 거의 참입니다.

```python
memo = ""
if memo:
    print(memo)
else:
    print("메모 없음")

price = 0
if not price:
    print("값이 없나?")
if price is None:
    print("정말 없음")
```

```text
메모 없음
값이 없나?
```

글이 비었는지는 `if memo:`가 짧고 좋습니다. 숫자는 다릅니다. 0도 거짓이라, 없는지를 물을 때는 `is None`을 씁니다.

## 값 하나 고르기

두 값 가운데 하나를 고를 때는 한 줄로 적습니다. 가운데의 조건이 참이면 앞의 값, 거짓이면 뒤의 값입니다. `abs`는 부호를 뗀 크기를 돌려줍니다.

```python
change = -3
mark = "상승" if change > 0 else "하락"
print(mark, abs(change))
```

```text
하락 3
```

## match로 모양 보기

한 값을 여러 경우와 견줄 때는 `match`를 씁니다. `|`로 여러 값을 묶고, `_`는 나머지 모두입니다. 값의 모양을 보고 안의 것을 꺼내 이름에 담을 수도 있습니다.

아래의 `split()`은 빈칸으로 글을 나눕니다. 둘로 나뉘고 첫 조각이 `구매`면, 둘째 조각을 `n`에 담습니다.

```python
order = "구매 30"
match order.split():
    case ["구매" | "주문", n]:
        print("더하기", int(n))
    case ["판매", n]:
        print("빼기", int(n))
    case _:
        print("모르는 말")
```

```text
더하기 30
```

## 확인 문제

### 출력

```python
p = 130
if p > 100:
    print("높음")
elif p > 120:
    print("매우 높음")
```

- 답: `높음`
- 보기: `매우 높음`
- 보기: `높음 매우 높음`
- 보기: `오류`
- 풀이: 처음 참인 곳만 실행합니다. 좁은 조건인 120을 위에 두어야 뜻대로 됩니다.

### 출력

```python
n = 0
print("있음" if n else "없음")
```

- 답: `없음`
- 보기: `있음`
- 보기: `0`
- 보기: `오류`
- 풀이: `0`은 거짓으로 봅니다. 0도 있는 값으로 다루려면 `n is not None`으로 묻습니다.

### 고르기

- 물음: `code`가 `"Ni"`이거나 `"Li"`인지 바르게 묻는 것은?
- 답: `code in ("Ni", "Li")`
- 보기: `code == "Ni" or "Li"`
- 보기: `code == ("Ni", "Li")`
- 보기: `code == "Ni" and "Li"`
- 풀이: `or` 뒤의 `"Li"`는 `code`와 견주지 않고 혼자 참이 됩니다.
