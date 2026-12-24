# 더하기 기호의 뜻 정하기

- 번호: 45
- 주제: 클래스와 구조체
- 하는 일: 금액 묶음끼리 `+`로 더할 수 있게 합니다.

## 출력

```text
24
```

## Python

```python
class Won:
    def __init__(self, n):
        self.n = n

    def __add__(self, o):
        return Won(self.n + o.n)

print((Won(15) + Won(9)).n)
```

- 핵심: `def __add__(self, o):`

## JavaScript

```javascript
class Won {
  constructor(n) {
    this.n = n;
  }
  plus(o) {
    return new Won(this.n + o.n);
  }
}

console.log(new Won(15).plus(new Won(9)).n);
```

- 핵심: `plus(o) {`
- 가릴 곳: `plus(o)`
- 없음: 기호의 뜻을 새로 정할 수 없습니다. `plus` 같은 메서드를 만들어 부릅니다.

## Kotlin

```kotlin
class Won(val n: Int) {
    operator fun plus(o: Won) = Won(n + o.n)
}

fun main() {
    println((Won(15) + Won(9)).n)
}
```

- 핵심: `operator fun plus(o: Won) = Won(n + o.n)`
- 가릴 곳: `operator fun plus`

## Go

```go
package main

import "fmt"

type Won struct{ N int }

func (w Won) Add(o Won) Won {
	return Won{w.N + o.N}
}

func main() {
	fmt.Println(Won{15}.Add(Won{9}).N)
}
```

- 핵심: `func (w Won) Add(o Won) Won {`
- 가릴 곳: `Add(o Won)`
- 없음: 기호의 뜻을 새로 정할 수 없습니다. `Add` 같은 메서드를 만들어 부릅니다.

## Dart

```dart
class Won {
  final int n;
  Won(this.n);
  Won operator +(Won o) => Won(n + o.n);
}

void main() {
  print((Won(15) + Won(9)).n);
}
```

- 핵심: `Won operator +(Won o) => Won(n + o.n);`
- 가릴 곳: `operator +`

## 눈여겨볼 차이

- **정하는 이름:** Python은 `__add__`, Kotlin은 `operator fun plus`처럼 정해진 이름을 씁니다. Dart는 기호를 그대로 적습니다.
- **Kotlin의 `operator`:** 이름이 `plus`여도 `operator`를 붙이지 않으면 `+`로 쓸 수 없습니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `fun plus`
- 보기: `operator fun add`
- 보기: `operator fun +`

### 빈칸 Dart

- 보기: `operator plus`
- 보기: `plus`
- 보기: `__add__`

### 출력 JavaScript

```javascript
console.log({ n: 1 } + 1);
```

- 답: `[object Object]1`
- 보기: `NaN`
- 보기: `2`
- 보기: `오류`
- 풀이: 객체는 숫자로 바꿀 수 없으면 문자열로 바뀌어 이어 붙습니다.
