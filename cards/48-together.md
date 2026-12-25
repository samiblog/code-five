# 여러 일 함께 시키기

- 번호: 48
- 주제: 동시에 처리하기
- 하는 일: 두 일을 한꺼번에 시작하고, 둘 다 끝나면 결과를 더합니다.

## 출력

```text
24
```

## Python

```python
import asyncio

async def load(n):
    await asyncio.sleep(0.01)
    return n

async def main():
    both = asyncio.gather(load(15), load(9))
    print(sum(await both))

asyncio.run(main())
```

- 핵심: `both = asyncio.gather(load(15), load(9))`

### 자세히

- **읽는 법:** `gather`에 할 일 둘을 넘기면 둘 다 시작합니다. `await both`는 모두 끝난 뒤 결과를 목록으로 줍니다. 순서는 끝난 차례가 아니라 넘긴 차례입니다.
- **개수가 정해지지 않으면:** `asyncio.gather(*[load(n) for n in nums])`처럼 별표로 풀어 넘깁니다.
- **하나가 실패하면:** `gather`는 첫 오류를 바로 올리지만 나머지 일은 계속 돌게 둡니다. `return_exceptions=True`를 넘기면 오류도 결과 목록에 담깁니다.
- **`TaskGroup`:** Python 3.11부터 있습니다. 하나가 실패하면 나머지를 취소하고, 모두 끝나야 블록을 벗어납니다. 새로 쓰는 코드에는 이쪽이 안전합니다.
- **기다리는 일에만 빨라집니다:** 계산은 한 번에 하나씩 하므로 빨라지지 않습니다. 계산을 나누려면 `concurrent.futures`의 `ProcessPoolExecutor`를 씁니다.

```python
import asyncio

async def load(n):
    await asyncio.sleep(0.01)
    return n

async def main():
    async with asyncio.TaskGroup() as tg:
        tasks = [tg.create_task(load(n))
                 for n in [15, 9]]
    print([t.result() for t in tasks])

asyncio.run(main())
```

```text
[15, 9]
```

## JavaScript

```javascript
const wait = (ms) =>
  new Promise((r) => setTimeout(r, ms));

async function load(n) {
  await wait(10);
  return n;
}

const both = [load(15), load(9)];
const [a, b] = await Promise.all(both);
console.log(a + b);
```

- 핵심: `const [a, b] = await Promise.all(both);`
- 가릴 곳: `Promise.all`

### 자세히

- **읽는 법:** `load(15)`처럼 부르는 순간 일이 시작됩니다. `both`에는 결과가 아니라 진행 중인 `Promise` 둘이 담깁니다. `Promise.all`은 모두 끝나기를 기다려 결과를 넣은 순서대로 배열에 담아 줍니다.
- **차례로 기다리면 느립니다:** `await load(15); await load(9);`는 첫 일이 끝나야 둘째가 시작됩니다. 서로 상관없는 일은 먼저 모두 시작하고 함께 기다립니다.
- **하나라도 실패하면:** `Promise.all`은 그 즉시 오류를 던집니다. 다른 일의 결과는 받지 못합니다.
- **실패도 모아 보기:** `Promise.allSettled`는 끝까지 기다려 일마다 `status`를 알려 줍니다. 성공이면 `value`, 실패면 `reason`이 들어 있습니다.
- **배열에 대고 시키기:** `Promise.all(names.map((n) => load(n)))`이 가장 흔한 꼴입니다.

```javascript
async function load(name) {
  if (name === "석탄") throw Error("없음");
  return name + " 도착";
}

const jobs = ["니켈", "석탄"].map(load);
const all = await Promise.allSettled(jobs);
for (const r of all) {
  console.log(r.status, r.value ?? "실패");
}
```

```text
fulfilled 니켈 도착
rejected 실패
```

## Kotlin

```kotlin
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

suspend fun load(n: Int): Int {
    delay(10)
    return n
}

fun main() = runBlocking {
    val a = async { load(15) }
    val b = async { load(9) }
    println(a.await() + b.await())
}
```

- 핵심: `val a = async { load(15) }`
- 가릴 곳: `async { load(15) }`

### 자세히

- **읽는 법:** `async { … }`는 중괄호의 일을 시작해 두고 바로 다음 줄로 갑니다. 돌려받은 `a`는 나중에 올 결과를 맡아 둔 표이고, 타입은 `Deferred<Int>`입니다. `a.await()`가 결과를 받을 때까지 기다립니다.
- **`await`를 어디에 두나:** 모두 시작한 다음에 부릅니다. `async { load(15) }.await()`처럼 바로 붙이면 하나씩 차례로 하는 것과 같아집니다.
- **여러 개를 한꺼번에:** 목록에서 `map { async { load(it) } }`로 모두 시작하고 `awaitAll()`로 결과 목록을 받습니다. 순서는 처음 목록과 같습니다.
- **결과가 필요 없으면 `launch`:** `launch { … }`는 시작만 시킵니다. 끝나기를 기다리려면 돌려받은 것에 `join()`을 부릅니다.
- **하나가 실패하면:** 예외가 나면 같은 묶음의 나머지 일도 취소되고, 예외가 바깥으로 올라갑니다.

```kotlin
import kotlinx.coroutines.*

suspend fun load(n: Int): Int {
    delay(20L * n)
    return n * 10
}

fun main() = runBlocking {
    val jobs = listOf(3, 1, 2).map {
        async { load(it) }
    }
    println(jobs.awaitAll())
}
```

```text
[30, 10, 20]
```

## Go

```go
package main

import (
	"fmt"
	"time"
)

func load(n int, out chan int) {
	time.Sleep(10 * time.Millisecond)
	out <- n
}

func main() {
	out := make(chan int)
	go load(15, out)
	go load(9, out)
	fmt.Println(<-out + <-out)
}
```

- 핵심: `go load(15, out)`
- 가릴 곳: `go`

### 자세히

- **읽는 법:** `go load(15, out)`은 그 함수를 고루틴으로 돌립니다. 고루틴은 아주 가벼운 실행 줄기입니다. `out <- n`이 결과를 채널에 넣고, `<-out`이 하나를 꺼냅니다. 두 번 꺼내므로 둘 다 끝나야 더해집니다.
- **`main`이 끝나면 모두 끝납니다:** 받는 코드가 없으면 고루틴이 일하기 전에 프로그램이 끝날 수 있습니다. 반드시 기다리는 코드를 둡니다.
- **`sync.WaitGroup`:** 결과를 받을 필요 없이 다 끝나기만 기다릴 때 씁니다. `wg.Go(함수)`로 시작하고 `wg.Wait()`로 기다립니다. `wg.Go`는 Go 1.25부터이고, 옛 코드는 `Add`와 `Done`을 직접 적습니다.
- **차례가 필요하면:** 미리 만든 목록의 자기 자리에 `out[i] = …`로 적게 합니다. 서로 다른 자리라 부딪히지 않고, 결과의 순서도 지켜집니다.
- **같은 변수를 함께 바꾸지 않기:** 여러 고루틴이 `total += n`을 하면 값이 틀어질 수 있습니다. 채널로 모으거나 `sync.Mutex`로 잠급니다.

```go
import "sync"

func main() {
	tons := []int{10, 20, 30}
	costs := make([]int, len(tons))
	var wg sync.WaitGroup
	for i, t := range tons {
		wg.Go(func() {
			costs[i] = t * 15
		})
	}
	wg.Wait()
	fmt.Println(costs)
}
```

```text
[150 300 450]
```

## Dart

```dart
Future<int> load(int n) async {
  await Future.delayed(
    Duration(milliseconds: 10),
  );
  return n;
}

void main() async {
  final both = [load(15), load(9)];
  final done = await Future.wait(both);
  print(done[0] + done[1]);
}
```

- 핵심: `final done = await Future.wait(both);`
- 가릴 곳: `Future.wait`

### 자세히

- **읽는 법:** `load(15)`를 부르는 순간 일이 시작됩니다. `both`에는 아직 끝나지 않은 `Future` 둘이 들어 있습니다. `Future.wait(both)`는 둘이 다 끝나면 결과 목록을 줍니다.
- **순서는 넣은 대로:** 먼저 끝난 순서가 아니라 목록에 넣은 순서로 결과가 나옵니다.
- **타입이 다르면 레코드로:** `await (loadPrice(), loadName()).wait`처럼 레코드에 `.wait`를 붙이면 칸마다 제 타입이 살아 있습니다. Dart 3.0부터 됩니다.
- **하나씩 기다리면 느립니다:** `await load(15)` 다음 줄에 `await load(9)`라고 적으면 앞일이 끝나야 뒷일이 시작됩니다. 서로 상관없는 일이면 함께 시킵니다.
- **하나가 실패하면:** `Future.wait`는 나머지 일도 끝나기를 기다린 뒤 첫 오류를 던집니다. 바로 알고 싶으면 `eagerError: true`를 넘깁니다. 어느 쪽이든 나머지 일이 취소되지는 않습니다.

```dart
Future<int> price() async => 15;
Future<String> name() async => "니켈";

void main() async {
  final both = (name(), price());
  final (n, p) = await both.wait;
  print("$n ${p + 1}");
  final all = await Future.wait([
    for (final n in [3, 1, 2])
      Future.value(n * 10),
  ]);
  print(all);
}
```

```text
니켈 16
[30, 10, 20]
```

## 눈여겨볼 차이

- **함께 기다리는 이름:** Python은 `gather`, JavaScript는 `Promise.all`, Dart는 `Future.wait`입니다.
- **Kotlin의 짝:** `async`로 시작하고 `await()`로 결과를 받습니다. 여기서 `await`는 문법이 아니라 메서드입니다.
- **Go의 통로:** `go`를 붙여 시작하고, `chan`이라는 통로로 결과를 받습니다. 먼저 끝난 일의 결과가 먼저 나옵니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `Promise.race`
- 보기: `Promise.any`
- 보기: `Future.wait`

### 빈칸 Go

- 보기: `defer`
- 보기: `async`
- 보기: `await`

### 출력 JavaScript

```javascript
const wait = (n, ms) =>
  new Promise((r) => setTimeout(r, ms, n));
const all = [wait(1, 30), wait(2, 5)];
const out = await Promise.all(all);
console.log(out.join());
```

- 답: `1,2`
- 보기: `2,1`
- 보기: `1`
- 보기: `2`
- 풀이: 먼저 끝난 순서가 아니라 넣은 순서대로 결과가 담깁니다.
