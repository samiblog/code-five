# 값을 보내고 받기

- 번호: 83
- 주제: 동시에 처리하기
- 하는 일: 한쪽은 가격을 하나씩 보내고, 다른 쪽은 오는 대로 받아 씁니다.

## 출력

```text
98
105
```

## Python

```python
import asyncio

async def send(queue):
    for price in [98, 105, None]:
        await queue.put(price)

async def main():
    queue = asyncio.Queue()
    task = asyncio.create_task(send(queue))
    while True:
        price = await queue.get()
        if price is None:
            break
        print(price)
    await task

asyncio.run(main())
```

- 핵심: `price = await queue.get()`

### 자세히

- **읽는 법:** `asyncio.Queue()`는 순서대로 넣고 빼는 줄입니다. `await queue.put(price)`로 넣고 `await queue.get()`으로 꺼냅니다. 비어 있으면 `get`이 새 값이 올 때까지 기다립니다.
- **`create_task`:** 보내는 일을 뒤에서 돌게 합니다. 돌려받은 `task`는 변수에 담아 두고, 끝에서 `await task`로 마무리합니다. 담지 않으면 도중에 사라질 수 있습니다.
- **줄의 길이:** `Queue(maxsize=2)`로 만들면 둘이 찼을 때 `put`이 기다립니다. 받는 쪽이 느릴 때 메모리가 넘치지 않습니다.
- **받는 쪽이 하나면:** `yield`를 쓴 `async def`와 `async for`가 더 간단합니다. 끝 표시도 필요 없습니다.
- **스레드끼리는:** `asyncio.Queue` 대신 `queue` 모듈의 `Queue`를 씁니다.

```python
import asyncio

async def prices():
    for p in [98, 105]:
        await asyncio.sleep(0.01)
        yield p

async def main():
    async for p in prices():
        print(p)

asyncio.run(main())
```

```text
98
105
```

## JavaScript

```javascript
async function* send() {
  for (const price of [98, 105]) {
    yield price;
  }
}

for await (const price of send()) {
  console.log(price);
}
```

- 핵심: `async function* send() {`
- 가릴 곳: `async function*`
- 없음: 채널이 없습니다. 값을 하나씩 내주는 `async function*`을 만들고 `for await`로 받습니다.

### 자세히

- **읽는 법:** `async function*`은 기다리는 일도 하고 `yield`로 하나씩 내주기도 하는 함수입니다. 받는 쪽의 `for await`는 다음 값이 올 때까지 기다렸다가 한 번씩 돕니다. 보내는 쪽 함수가 끝나면 반복도 끝납니다.
- **받을 때까지 만들지 않습니다:** 받는 쪽이 다음을 달라고 해야 보내는 쪽이 이어 갑니다. 받는 쪽이 느려도 값이 쌓이지 않습니다.
- **쓸 수 있는 자리:** `for await`는 `async` 함수 안이나 모듈 파일의 맨 바깥에서만 씁니다.
- **여러 곳에서 보낼 때:** 보내는 쪽이 여럿이면 배열에 쌓고 알리는 방식이 필요합니다. Node에서는 `node:events`의 `EventEmitter`로 `emit`해서 알리고 `on`으로 받습니다. 값이 생길 때마다 받는 함수가 불립니다.

```javascript
import { EventEmitter } from "node:events";

const market = new EventEmitter();
market.on("price", (name, price) => {
  console.log(name, price);
});

market.emit("price", "니켈", 15);
market.emit("price", "구리", 9);
```

```text
니켈 15
구리 9
```

## Kotlin

```kotlin
import kotlinx.coroutines.*
import kotlinx.coroutines.channels.Channel

fun main() = runBlocking {
    val channel = Channel<Int>()
    launch {
        channel.send(98)
        channel.send(105)
        channel.close()
    }
    for (p in channel) println(p)
}
```

- 핵심: `val channel = Channel<Int>()`
- 가릴 곳: `Channel<Int>()`

### 자세히

- **읽는 법:** `Channel<Int>()`은 정수가 지나가는 통로입니다. `launch { … }`가 보내는 일을 따로 시작하고, `send`로 하나씩 넣습니다. `for (p in channel)`은 값이 올 때마다 꺼내고, 통로가 닫히면 끝납니다.
- **서로 기다립니다:** 괄호를 비우면 담아 두는 자리가 없습니다. `send`는 누가 받아 갈 때까지 멈춥니다. `Channel<Int>(10)`이면 열 개까지 쌓아 두고 먼저 갈 수 있습니다.
- **하나는 한 곳으로만 갑니다:** 받는 쪽이 둘이면 같은 값을 둘 다 받는 것이 아니라 나눠 갖습니다. 일을 여러 일꾼에게 나눌 때 알맞습니다.
- **값의 흐름이라면 `Flow`:** 한 함수가 여러 값을 차례로 내주기만 하면 `flow { emit(값) }`과 `collect { }`가 간단합니다. 닫는 일을 잊을 염려도 없습니다. 앱에서는 이쪽을 더 많이 봅니다.

```kotlin
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.runBlocking

fun prices(): Flow<Int> = flow {
    for (p in listOf(98, 105)) {
        delay(5)
        emit(p)
    }
}

fun main() = runBlocking {
    prices()
        .map { it * 2 }
        .collect { println(it) }
}
```

```text
196
210
```

## Go

```go
package main

import "fmt"

func send(ch chan int) {
	for _, p := range []int{98, 105} {
		ch <- p
	}
	close(ch)
}

func main() {
	ch := make(chan int)
	go send(ch)
	for p := range ch {
		fmt.Println(p)
	}
}
```

- 핵심: `ch <- p`
- 가릴 곳: `ch <- p`

### 자세히

- **읽는 법:** `make(chan int)`는 정수가 지나는 통로를 만듭니다. `send`는 고루틴에서 가격을 넣고 `close`로 닫습니다. `for p := range ch`는 닫힐 때까지 하나씩 꺼냅니다.
- **서로 만나야 지나갑니다:** 크기를 주지 않은 채널은 보내는 쪽과 받는 쪽이 함께 있어야 합니다. 받는 쪽이 없으면 보내는 줄에서 기다립니다. 모두가 기다리기만 하면 `deadlock` 오류로 멈춥니다.
- **자리 있는 채널:** `make(chan int, 3)`은 받는 쪽이 없어도 셋까지 넣어 둡니다. 꽉 차면 기다립니다.
- **닫는 쪽은 보내는 쪽:** 닫은 채널에 보내면 실행 중에 멈춥니다. 받는 쪽이 닫지 않습니다. 닫힌 채널에서는 남은 값을 다 받은 뒤부터 제로 값이 나오므로 `p, ok := <-ch`로 구별합니다.
- **방향 적기:** 인자를 `ch chan<- int`로 적으면 보내기만, `ch <-chan int`면 받기만 할 수 있습니다. 실수로 거꾸로 쓰면 실행 전에 막힙니다.

```go
func send(ch chan<- int) {
	ch <- 98
	ch <- 105
	close(ch)
}

func main() {
	ch := make(chan int, 2)
	send(ch)
	fmt.Println(<-ch, <-ch)

	p, ok := <-ch
	fmt.Println(p, ok)
}
```

```text
98 105
0 false
```

## Dart

```dart
Stream<int> send() async* {
  for (final price in [98, 105]) {
    yield price;
  }
}

void main() async {
  await for (final price in send()) {
    print(price);
  }
}
```

- 핵심: `Stream<int> send() async* {`
- 가릴 곳: `async*`

### 자세히

- **읽는 법:** `async*`가 붙은 함수는 값을 하나씩 흘려 보냅니다. 타입은 `Stream<int>`이고 `yield`로 보냅니다. 받는 쪽은 `await for`로 값이 올 때마다 중괄호를 실행합니다.
- **끝나면 반복도 끝:** 보내는 함수가 끝나면 `await for`도 끝나고 다음 줄로 갑니다. 끝이 없는 흐름이면 `break`로 나옵니다.
- **목록처럼 다룹니다:** `where`, `map`, `take`가 있고, `await send().toList()`로 모두 모을 수 있습니다.
- **`listen`:** 기다리지 않고 올 때마다 함수를 부르게 하려면 `send().listen((p) { ... })`을 씁니다. 그만 받을 때는 돌려받은 것에 `cancel()`을 부릅니다.
- **직접 밀어 넣기:** `dart:async`의 `StreamController`를 만들면 아무 곳에서나 `add`로 보내고 `close`로 끝냅니다.

```dart
import "dart:async";

void main() async {
  final box = StreamController<int>();
  box.add(98);
  box.add(105);
  box.close();
  final big = box.stream
      .where((p) => p > 100)
      .map((p) => "$p달러");
  await for (final s in big) {
    print(s);
  }
  print("끝");
}
```

```text
105달러
끝
```

## 눈여겨볼 차이

- **끝났다고 알리기:** Go와 Kotlin은 `close`로 닫아야 받는 쪽의 반복이 끝납니다. Python의 `Queue`는 이 카드처럼 끝 표시로 `None`을 보내면 됩니다.
- **Go의 화살표:** `ch <- p`는 보내기, `<-ch`는 받기입니다. 화살표가 값이 가는 쪽을 가리킵니다.
- **Dart의 `Stream`:** 여러 번에 걸쳐 오는 값입니다. 한 번 오는 `Future`를 여러 개로 늘린 것으로 보면 쉽습니다.

## 퀴즈

### 빈칸 Go

- 보기: `ch -> p`
- 보기: `<-ch`
- 보기: `ch = p`

### 빈칸 Dart

- 보기: `sync*`
- 보기: `async`
- 보기: `yield*`

### 출력 Go

```go
func main() {
	ch := make(chan int, 1)
	ch <- 7
	close(ch)
	<-ch
	v, ok := <-ch
	fmt.Println(v, ok)
}
```

- 답: `0 false`
- 보기: `7 true`
- 보기: `0 true`
- 보기: `오류`
- 풀이: 닫힌 채널에서 다 꺼내고 또 받으면, 0과 함께 ‘더 없다’는 뜻의 `false`가 옵니다.
