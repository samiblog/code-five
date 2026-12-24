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
