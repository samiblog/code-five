# 기다렸다가 이어 하기

- 번호: 47
- 주제: 동시에 처리하기
- 하는 일: 시간이 걸리는 일을 부르고, 끝나면 결과를 출력합니다.

## 출력

```text
15
```

## Python

```python
import asyncio

async def load():
    await asyncio.sleep(0.01)
    return 15

async def main():
    price = await load()
    print(price)

asyncio.run(main())
```

- 핵심: `price = await load()`

### 자세히

- **읽는 법:** `async def`는 중간에 기다릴 수 있는 함수입니다. `await load()`는 끝날 때까지 기다렸다가 값을 받습니다. 기다리는 동안 다른 일이 돌 수 있습니다.
- **시작하는 문:** `asyncio.run(main())`은 보통 코드에서 비동기 코드로 들어가는 문입니다. 프로그램에 한 번만 둡니다.
- **부르기만 하면 실행되지 않습니다:** `load()`는 ‘할 일’을 만들 뿐입니다. `await`를 붙이거나 일로 등록해야 움직입니다. 빼먹으면 `never awaited`라는 경고가 나옵니다.
- **`await`는 `async def` 안에서만:** 보통 함수에 적으면 문법 오류입니다.
- **멈추는 함수를 섞지 않습니다:** `time.sleep`이나 오래 걸리는 계산은 다른 일까지 모두 세웁니다. 그런 함수는 `await asyncio.to_thread(함수)`로 넘깁니다.

```python
import asyncio
import time

def slow():
    time.sleep(0.01)
    return 15

async def main():
    price = await asyncio.to_thread(slow)
    print(price)

asyncio.run(main())
```

```text
15
```

## JavaScript

```javascript
const wait = (ms) =>
  new Promise((r) => setTimeout(r, ms));

async function load() {
  await wait(10);
  return 15;
}

const price = await load();
console.log(price);
```

- 핵심: `const price = await load();`
- 가릴 곳: `await load()`

### 자세히

- **읽는 법:** `wait`는 정한 시간이 지나면 끝나는 `Promise`를 돌려줍니다. `Promise`는 나중에 끝날 일을 나타내는 객체입니다. `await`는 그것이 끝날 때까지 그 함수를 멈췄다가 결과를 꺼냅니다.
- **`async`가 하는 일:** `async`를 붙인 함수는 안에서 `await`를 쓸 수 있고, 무엇을 돌려주든 `Promise`로 감쌉니다. 그래서 `load()`의 결과도 `await`로 꺼냅니다.
- **쓸 수 있는 자리:** `await`는 `async` 함수 안과 모듈 파일(`.mjs`)의 맨 바깥에서만 씁니다. 보통 함수 안에 적으면 문법 오류입니다.
- **실패하면:** 기다리던 일이 실패하면 `await` 자리에서 오류가 던져집니다. 그래서 `try`와 `catch`로 똑같이 잡습니다.
- **`setTimeout`:** 밀리초 뒤에 함수를 한 번 불러 달라는 부탁입니다. 1000이 1초입니다.

```javascript
async function load(ok) {
  if (!ok) throw new Error("연결 끊김");
  return 15;
}

console.log(load(true) instanceof Promise);
console.log(await load(true));
try {
  await load(false);
} catch (e) {
  console.log(e.message);
}
```

```text
true
15
연결 끊김
```

## Kotlin

```kotlin
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

suspend fun load(): Int {
    delay(10)
    return 15
}

fun main() = runBlocking {
    val price = load()
    println(price)
}
```

- 핵심: `val price = load()`
- 가릴 곳: `load()`
- 없음: `await`를 붙이는 문법이 없습니다. `suspend` 함수를 그냥 부르면 끝날 때까지 기다립니다.

### 자세히

- **읽는 법:** `suspend fun`은 중간에 멈췄다가 이어 갈 수 있는 함수입니다. `delay(10)`은 0.01초 쉬는데, 그동안 스레드는 다른 일을 할 수 있습니다. `load()`가 끝나야 `price`에 값이 담기고 다음 줄로 갑니다.
- **아무 데서나 부를 수 없습니다:** `suspend` 함수는 다른 `suspend` 함수나 코루틴 안에서만 부릅니다. `runBlocking`은 보통 함수에서 코루틴을 여는 문이고, 안의 일이 다 끝날 때까지 기다립니다.
- **`runBlocking`은 자리를 가립니다:** 부른 스레드를 붙잡으므로 `main`이나 시험 코드에서만 씁니다. 화면을 그리는 스레드에서 쓰면 화면이 멈춥니다.
- **`delay`와 `Thread.sleep`:** `sleep`은 스레드를 통째로 재웁니다. 코루틴 안에서는 `delay`를 씁니다.
- **차례대로 실행됩니다:** 두 번 부르면 하나가 끝난 뒤 다음이 시작합니다. 함께 하려면 `async`를 씁니다.

```kotlin
import kotlinx.coroutines.*

suspend fun load(name: String): Int {
    println("$name 시작")
    delay(10)
    println("$name 끝")
    return name.length
}

fun main() = runBlocking {
    val a = load("니켈")
    val b = load("철광석")
    println(a + b)
}
```

```text
니켈 시작
니켈 끝
철광석 시작
철광석 끝
5
```

## Go

```go
package main

import (
	"fmt"
	"time"
)

func load() int {
	time.Sleep(10 * time.Millisecond)
	return 15
}

func main() {
	price := load()
	fmt.Println(price)
}
```

- 핵심: `price := load()`
- 가릴 곳: `load()`
- 없음: `async`와 `await`가 없습니다. 함수를 그냥 부르면 끝날 때까지 기다립니다.

### 자세히

- **읽는 법:** `load()`는 보통 함수입니다. 안에서 0.01초를 쉬고 15를 돌려줍니다. `price := load()`는 그것이 끝날 때까지 기다렸다가 결과를 담습니다.
- **함수에 표시가 없습니다:** 오래 걸리는 함수라고 따로 적지 않습니다. 그래서 어떤 함수에서든 부를 수 있습니다. 인터넷에서 받아 오는 `http.Get`이나 파일을 읽는 `os.ReadFile`도 그냥 부릅니다.
- **기다리지 않으려면 부르는 쪽이 정합니다:** `go load()`라고 적으면 따로 돌려 놓고 바로 다음 줄로 갑니다. 이때 결과는 받을 수 없으므로 채널로 건네받습니다.
- **나중에 받기:** 채널을 하나 만들어 `go`로 돌린 함수가 결과를 넣게 하고, 필요할 때 `<-ch`로 꺼냅니다. 아직 안 끝났으면 그 줄에서 기다립니다.
- **`time.Sleep`:** 연습할 때 시간이 걸리는 일을 흉내 내는 데만 씁니다. 다른 일이 끝나기를 기다리는 데 쓰면 빠르거나 느린 컴퓨터에서 틀어집니다.

```go
func load() int { return 15 }

func main() {
	ch := make(chan int)
	go func() {
		ch <- load()
	}()

	fmt.Println("다른 일")
	price := <-ch
	fmt.Println(price)
}
```

```text
다른 일
15
```

## Dart

```dart
Future<int> load() async {
  await Future.delayed(
    Duration(milliseconds: 10),
  );
  return 15;
}

void main() async {
  final price = await load();
  print(price);
}
```

- 핵심: `final price = await load();`
- 가릴 곳: `await load()`

### 자세히

- **읽는 법:** `Future<int>`는 나중에 정수가 나온다는 타입입니다. `async`를 붙인 함수 안에서 `await`를 쓰면 값이 나올 때까지 기다렸다가 다음 줄로 갑니다. `load`는 `return 15`라고 적었지만 받는 쪽에는 `Future<int>`가 옵니다.
- **기다리는 동안:** 멈추는 것은 그 함수뿐입니다. 프로그램은 그사이 다른 일을 합니다.
- **`async`가 번집니다:** `await`를 쓰는 함수에는 `async`를 붙이고, 돌려주는 타입은 `Future`로 바꿉니다. 돌려줄 값이 없으면 `Future<void>`입니다. 맨 처음 시작하는 `main`은 `void`로 두어도 됩니다.
- **오류는 그대로 잡습니다:** 기다리던 일이 오류를 던지면 `await` 자리에서 나옵니다. 보통 코드처럼 `try`와 `catch`로 감쌉니다.
- **잊은 `await`:** 빼먹으면 값 대신 `Instance of 'Future<int>'`가 찍히고, 오류도 `try`에 잡히지 않습니다.

```dart
Future<int> load(String name) async {
  if (name == "구리") {
    throw StateError("자료 없음");
  }
  return 15;
}

void main() async {
  try {
    print(await load("니켈"));
    print(await load("구리"));
  } on StateError catch (e) {
    print(e.message);
  }
}
```

```text
15
자료 없음
```

## 눈여겨볼 차이

- **빠뜨리면:** JavaScript에서 `await`를 빼면 값이 아니라 아직 끝나지 않은 `Promise`가 들어옵니다. Dart는 `Future`가 들어옵니다.
- **Kotlin은 라이브러리가 필요합니다:** `suspend`는 언어에 있지만, `delay`와 `runBlocking`은 `kotlinx.coroutines`에 있습니다.
- **Go가 기다리는 동안:** 멈추는 것은 그 고루틴 하나뿐이라, 다른 고루틴은 계속 일합니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `await load()`
- 보기: `load().await()`
- 보기: `async load()`

### 빈칸 Dart

- 보기: `load()`
- 보기: `load().wait()`
- 보기: `async load()`

### 출력 JavaScript

```javascript
const load = async () => 15;
console.log(typeof load());
```

- 답: `object`
- 보기: `number`
- 보기: `undefined`
- 보기: `오류`
- 풀이: `await`를 빼면 숫자가 아니라 `Promise` 객체를 받습니다.
