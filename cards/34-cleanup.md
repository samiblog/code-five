# 끝나면 꼭 정리하기

- 번호: 34
- 주제: 실패 다루기
- 하는 일: 중간에 돌아가도 정리하는 코드가 꼭 실행되게 합니다.

## 출력

```text
시작
정리
끝
```

## Python

```python
def work():
    try:
        print("시작")
        return
    finally:
        print("정리")

work()
print("끝")
```

- 핵심: `finally:`

### 자세히

- **읽는 법:** `try:` 안에서 `return`을 만나도 바로 나가지 않습니다. `finally:` 아래를 먼저 실행한 다음 함수를 끝냅니다. 오류가 나서 나갈 때도 같습니다.
- **오류를 없애지는 않습니다:** `except` 없이 `finally`만 있으면 정리한 뒤 오류가 그대로 밖으로 나갑니다.
- **`with`가 먼저입니다:** 여닫는 물건에는 `with open(...) as f:`가 짧고 안전합니다. `finally`는 `with`를 쓸 수 없는 것에 씁니다.
- **나만의 `with`:** `contextlib`의 `contextmanager`를 함수 위에 붙이면 `with`에 쓸 수 있습니다. `yield` 앞이 준비, 뒤가 정리입니다.
- **`finally` 안에서 `return`하지 않습니다:** 앞에서 난 오류와 돌려줄 값이 사라집니다. Python 3.14부터는 이런 코드에 경고가 나옵니다.

```python
from contextlib import contextmanager

@contextmanager
def opened(name):
    print("열기", name)
    try:
        yield name
    finally:
        print("닫기", name)

with opened("창고") as n:
    print("쓰기", n)
```

```text
열기 창고
쓰기 창고
닫기 창고
```

## JavaScript

```javascript
function work() {
  try {
    console.log("시작");
    return;
  } finally {
    console.log("정리");
  }
}

work();
console.log("끝");
```

- 핵심: `} finally {`
- 가릴 곳: `finally`

### 자세히

- **읽는 법:** `try` 안을 실행하다가 `return`을 만나도 바로 나가지 않습니다. `finally`의 중괄호를 먼저 실행하고 나서 함수가 끝납니다.
- **오류가 나도 실행됩니다:** `try`에서 오류가 던져지면 `catch`, `finally` 순서로 갑니다. `catch` 없이 `try`와 `finally`만 쓰면 정리한 뒤 오류가 바깥으로 이어집니다.
- **`finally`에서 `return`하지 않기:** 거기서 값을 돌려주면 원래 돌려주려던 값도, 던져진 오류도 사라집니다.
- **`using`:** Node 24부터는 `using file = open();`처럼 적으면 그 중괄호를 벗어날 때 객체의 `[Symbol.dispose]` 메서드가 저절로 불립니다. 정리할 방법을 객체가 들고 있을 때 씁니다.

```javascript
function open(name) {
  console.log(name, "열기");
  return {
    [Symbol.dispose]() {
      console.log(name, "닫기");
    },
  };
}

{
  using file = open("가격표");
  console.log("읽는 중");
}
console.log("끝");
```

```text
가격표 열기
읽는 중
가격표 닫기
끝
```

## Kotlin

```kotlin
fun work() {
    try {
        println("시작")
        return
    } finally {
        println("정리")
    }
}

fun main() {
    work()
    println("끝")
}
```

- 핵심: `} finally {`
- 가릴 곳: `finally`

### 자세히

- **읽는 법:** `try` 안을 실행하다가 `return`을 만나도, 함수를 떠나기 전에 `finally` 안을 실행합니다. 그래서 `정리`가 찍힌 뒤에 `main`으로 돌아가 `끝`을 찍습니다.
- **예외가 나도 실행합니다:** `catch`가 없으면 `finally`를 실행한 다음 예외가 그대로 위로 올라갑니다. `finally`는 오류를 잡는 곳이 아닙니다. 잡으려면 `catch`를 사이에 적습니다.
- **`finally`에서 `return`하지 않습니다:** 앞에서 돌려주려던 값이나 올라가던 예외를 덮어 버립니다. 정리만 합니다.
- **닫는 것은 `use`로:** 파일처럼 `close()`가 있는 것은 `reader.use { … }`로 씁니다. 중괄호가 끝나거나 예외가 나면 저절로 닫습니다. 손으로 `finally`를 적을 일이 거의 없어집니다.

```kotlin
class Port : AutoCloseable {
    fun load() = println("싣기")
    override fun close() = println("닫기")
}

fun main() {
    Port().use {
        it.load()
    }
    try {
        println("시작")
    } finally {
        println("정리")
    }
}
```

```text
싣기
닫기
시작
정리
```

## Go

```go
package main

import "fmt"

func work() {
	defer fmt.Println("정리")
	fmt.Println("시작")
}

func main() {
	work()
	fmt.Println("끝")
}
```

- 핵심: `defer fmt.Println("정리")`
- 가릴 곳: `defer`
- 없음: `try`와 `finally`가 없습니다. `defer`를 붙인 줄이 함수가 끝날 때 실행됩니다.

### 자세히

- **읽는 법:** `defer`는 뒤에 적은 함수 부르기를 미뤄 둡니다. `work`가 끝나는 순간, 어떻게 끝나든 ‘정리’가 출력됩니다. 중간에 `return`해도, `panic`이 나도 실행됩니다.
- **늘 쓰는 자리:** 파일을 열고 오류를 확인한 다음 줄에 `defer f.Close()`를 적습니다. 잠금을 풀 때의 `defer mu.Unlock()`도 같습니다. 오류를 먼저 확인해야 열지도 못한 파일을 닫지 않습니다.
- **인자는 바로 계산됩니다:** `defer fmt.Println(n)`의 `n`은 적힌 순간의 값입니다. 끝날 때의 값이 필요하면 `defer func() { fmt.Println(n) }()`로 감쌉니다. 맨 뒤 괄호를 빠뜨리지 않습니다.
- **블록이 아니라 함수가 끝날 때:** 반복문 안에 적으면 한 바퀴마다 실행되지 않고 함수 끝에 몰립니다. 파일 여러 개를 돌 때는 한 개를 다루는 일을 함수로 뺍니다.
- **실행되지 않는 때:** `os.Exit`나 `log.Fatal`로 프로그램을 끝내면 `defer`는 실행되지 않습니다.

```go
func work() {
	n := 1
	defer fmt.Println("바로 정한 값", n)
	defer func() {
		fmt.Println("끝날 때 값", n)
	}()
	n = 2
}

func main() {
	work()
}
```

```text
끝날 때 값 2
바로 정한 값 1
```

## Dart

```dart
void work() {
  try {
    print("시작");
    return;
  } finally {
    print("정리");
  }
}

void main() {
  work();
  print("끝");
}
```

- 핵심: `} finally {`
- 가릴 곳: `finally`

### 자세히

- **읽는 법:** `try { }` 안의 일을 하고, 어떻게 끝나든 `finally { }`를 실행합니다. 여기서는 `return`을 만났지만 함수를 나가기 전에 정리부터 합니다.
- **`catch`와 함께:** 순서는 `try`, `on`이나 `catch`, `finally`입니다. 오류를 잡았을 때도, 잡지 않아 밖으로 나갈 때도 `finally`는 실행됩니다.
- **잡지는 않습니다:** `finally`만 있으면 오류는 그대로 밖으로 나갑니다. 정리만 하고 처리는 부른 쪽에 맡기는 꼴입니다.
- **안에서 `return`하지 않기:** `finally` 안에서 `return`하면 던져진 오류가 조용히 사라집니다. 정리하는 일만 둡니다.
- **저절로 닫는 문법은 없습니다:** 파일이나 연결을 열었으면 `finally`에서 직접 닫습니다.

```dart
int read(String s) {
  try {
    return int.parse(s);
  } on FormatException {
    return -1;
  } finally {
    print("닫음");
  }
}

void main() {
  print(read("105"));
  print(read("미정"));
}
```

```text
닫음
105
닫음
-1
```

## 눈여겨볼 차이

- **Go의 `defer`:** 정리하는 코드를 여는 코드 바로 옆에 적습니다. 여러 개면 나중에 적은 것부터 실행됩니다.
- **파일을 닫을 때:** Python은 `with`, Kotlin은 `use`가 끝나면 저절로 닫아 줍니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `catch`
- 보기: `defer`
- 보기: `ensure`

### 빈칸 Go

- 보기: `go`
- 보기: `finally`
- 보기: `return`

### 없는 언어

- 물음: `finally`가 없어 `defer`로 정리하는 언어는?

### 출력 Go

```go
func main() {
	defer fmt.Print(1)
	defer fmt.Print(2)
	defer fmt.Print(3)
}
```

- 답: `321`
- 보기: `123`
- 보기: `1`
- 보기: `3`
- 풀이: `defer`는 쌓였다가 나중에 적은 것부터 실행됩니다.
