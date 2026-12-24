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
