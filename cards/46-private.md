# 밖에서 못 보게 하기

- 번호: 46
- 주제: 클래스와 구조체
- 하는 일: 개수를 상자 안에 감추고, 더하는 메서드로만 바꿉니다.

## 출력

```text
2
```

## Python

```python
class Box:
    def __init__(self):
        self._n = 0

    def add(self):
        self._n += 1
        return self._n

box = Box()
box.add()
print(box.add())
```

- 핵심: `self._n = 0`
- 없음: 막아 주는 문법이 없습니다. 이름 앞에 `_`를 붙여 건드리지 말라고 알리는 것이 관례입니다.

## JavaScript

```javascript
class Box {
  #n = 0;
  add() {
    return ++this.#n;
  }
}

const box = new Box();
box.add();
console.log(box.add());
```

- 핵심: `#n = 0;`
- 가릴 곳: `#n`

## Kotlin

```kotlin
class Box {
    private var n = 0
    fun add(): Int = ++n
}

fun main() {
    val box = Box()
    box.add()
    println(box.add())
}
```

- 핵심: `private var n = 0`
- 가릴 곳: `private var`

## Go

```go
package main

import "fmt"

type Box struct {
	n int
}

func (b *Box) Add() int {
	b.n++
	return b.n
}

func main() {
	box := Box{}
	box.Add()
	fmt.Println(box.Add())
}
```

- 핵심: `n int`
- 가릴 곳: `n int`

## Dart

```dart
class Box {
  int _n = 0;
  int add() => ++_n;
}

void main() {
  final box = Box();
  box.add();
  print(box.add());
}
```

- 핵심: `int _n = 0;`
- 가릴 곳: `_n`

## 눈여겨볼 차이

- **어디까지 막나:** JavaScript와 Kotlin은 클래스 밖을, Dart는 파일 밖을, Go는 꾸러미 밖을 막습니다.
- **Go는 첫 글자로 정합니다:** 소문자로 시작하면 감추고, 대문자로 시작하면 보입니다.
- **같은 `_`, 다른 힘:** Python에서는 약속일 뿐이지만, Dart에서는 다른 파일에서 쓰면 실행 전에 오류가 납니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `private n`
- 보기: `_n`
- 보기: `var n`

### 빈칸 Dart

- 보기: `#n`
- 보기: `private n`
- 보기: `__n`

### 없는 언어

- 물음: 감춘 값을 밖에서 읽는 것을 막아 주지 않는 언어는?

### 출력 Python

```python
class Box:
    _n = 5

print(Box()._n)
```

- 답: `5`
- 보기: `오류`
- 보기: `None`
- 보기: `0`
- 풀이: `_`는 약속일 뿐이라 밖에서도 읽힙니다.
