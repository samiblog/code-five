# 너무 오래 걸리면 그만두기

- 번호: 82
- 주제: 동시에 처리하기
- 하는 일: 오래 걸리는 일을 0.05초만 기다리고, 넘으면 포기합니다.

## 출력

```text
시간 초과
```

## Python

```python
import asyncio

async def main():
    try:
        async with asyncio.timeout(0.05):
            await asyncio.sleep(1)
    except TimeoutError:
        print("시간 초과")

asyncio.run(main())
```

- 핵심: `async with asyncio.timeout(0.05):`

### 자세히

- **읽는 법:** `async with asyncio.timeout(0.05):` 안의 일이 0.05초를 넘기면 취소되고 `TimeoutError`가 납니다. `except`는 `async with` 바깥에 둡니다. 안에 두면 잡지 못합니다.
- **일 하나만 제한하기:** `await asyncio.wait_for(일, 0.05)`는 결과까지 바로 받습니다. `asyncio.timeout`은 Python 3.11부터 있습니다.
- **취소될 때 정리하기:** 기다리던 자리에서 `CancelledError`가 납니다. 정리할 것은 `finally`에 적고, 이 오류를 삼키지 않습니다.
- **멈추지 않는 일:** `await`가 없는 긴 계산이나 `time.sleep`은 도중에 끊지 못합니다. 그 일이 끝나고 다음 `await`에서 기다릴 때에야 오류가 납니다. 뒤에 `await`가 없으면 시간을 넘겨도 그냥 지나갑니다.

```python
import asyncio

async def slow():
    try:
        await asyncio.sleep(1)
    finally:
        print("정리")

async def main():
    try:
        await asyncio.wait_for(slow(), 0.05)
    except TimeoutError:
        print("시간 초과")

asyncio.run(main())
```

```text
정리
시간 초과
```

## JavaScript

```javascript
const late = new Promise((done) => {
  setTimeout(() => done("시간 초과"), 50);
});
const work = new Promise(() => {});
const s = await Promise.race([work, late]);
console.log(s);
```

- 핵심: `const s = await Promise.race([work, late]);`
- 가릴 곳: `race`
- 없음: 기다리는 일을 멈추게 하는 기본 문법이 없습니다. 시간을 재는 약속과 겨루게 해서 먼저 끝난 쪽을 씁니다. 진 쪽의 일은 뒤에서 계속됩니다.

### 자세히

- **읽는 법:** `late`는 50밀리초 뒤에 끝나는 약속, `work`는 영영 끝나지 않는 약속입니다. `Promise.race`는 둘 가운데 먼저 끝난 쪽의 결과를 줍니다. 그래서 `late`의 글이 나옵니다.
- **오류로 알리기:** 시간 초과를 값이 아니라 오류로 받으려면 시간을 재는 쪽에서 둘째 인자 `reject`를 부릅니다. 그러면 `try`와 `catch`로 다룹니다.
- **타이머 치우기:** 일이 먼저 끝나도 타이머는 남아 프로그램이 그만큼 늦게 끝납니다. `setTimeout`이 돌려준 값을 `clearTimeout`에 넘겨 지웁니다.
- **정말 멈추기:** `AbortSignal.timeout(50)`은 시간이 되면 멈추라는 신호를 만듭니다. 서버에서 자료를 받는 `fetch`나 Node의 타이머처럼 이 신호를 받는 함수는 하던 일을 그만두고 오류를 냅니다. 오류의 `name`은 Node의 타이머에서는 `AbortError`, `fetch`에서는 `TimeoutError`입니다.

```javascript
import { setTimeout as wait }
  from "node:timers/promises";

const signal = AbortSignal.timeout(20);
try {
  await wait(5000, "가격", { signal });
  console.log("받음");
} catch (e) {
  console.log(e.name);
}
```

```text
AbortError
```

## Kotlin

```kotlin
import kotlinx.coroutines.*

fun main() = runBlocking {
    val got = withTimeoutOrNull(50) {
        delay(1000)
        "끝"
    }
    println(got ?: "시간 초과")
}
```

- 핵심: `val got = withTimeoutOrNull(50) {`
- 가릴 곳: `withTimeoutOrNull`

### 자세히

- **읽는 법:** `withTimeoutOrNull(50) { … }`는 중괄호를 최대 0.05초 기다립니다. 제때 끝나면 마지막 값 `"끝"`을, 넘으면 `null`을 돌려줍니다. 그래서 `?:`로 대신할 글을 고릅니다. 숫자의 단위는 천분의 일 초입니다.
- **예외로 받고 싶으면:** `withTimeout(50) { … }`은 넘었을 때 `TimeoutCancellationException`을 던집니다.
- **멈출 수 있는 곳에서만 멈춥니다:** 취소는 `delay`처럼 쉬어 가는 곳에서 이루어집니다. 쉬지 않고 계산만 하거나 `Thread.sleep`으로 막고 있으면 시간이 지나도 바로 끝나지 않습니다. 긴 계산에는 중간중간 `ensureActive()`를 둡니다.
- **넓은 `catch`를 조심합니다:** 코루틴의 취소도 예외로 전해집니다. 안에서 `catch (e: Exception)`으로 모두 삼키면 취소가 막힐 수 있습니다.

```kotlin
import kotlinx.coroutines.*

suspend fun load(ms: Long): String {
    delay(ms)
    return "$ms 완료"
}

fun main() = runBlocking {
    for (ms in listOf(1L, 2000L)) {
        val got = withTimeoutOrNull(100) {
            load(ms)
        }
        println(got ?: "포기")
    }
}
```

```text
1 완료
포기
```

## Go

```go
package main

import (
	"context"
	"fmt"
	"time"
)

func main() {
	ctx, stop := context.WithTimeout(
		context.Background(),
		50*time.Millisecond,
	)
	defer stop()

	select {
	case <-time.After(time.Second):
		fmt.Println("끝")
	case <-ctx.Done():
		fmt.Println("시간 초과")
	}
}
```

- 핵심: `ctx, stop := context.WithTimeout(`
- 가릴 곳: `WithTimeout`

### 자세히

- **읽는 법:** `WithTimeout`은 0.05초 뒤에 꺼지는 신호 `ctx`와, 미리 끄는 함수 `stop`을 줍니다. `select`는 여러 채널 가운데 먼저 온 쪽을 실행합니다. 여기서는 1초보다 0.05초가 먼저라 ‘시간 초과’입니다.
- **`defer stop()`을 꼭 적습니다:** 일이 일찍 끝나도 안에서 돌던 시계를 치워 줍니다. 만든 바로 다음 줄에 적어 둡니다.
- **함수의 첫 인자로 넘깁니다:** 오래 걸리는 함수는 `func load(ctx context.Context, …)`로 받는 것이 관례입니다. 인터넷이나 데이터베이스를 쓰는 표준 함수도 `ctx`를 받아 스스로 멈춥니다.
- **왜 끝났는지:** `ctx.Err()`가 이유를 줍니다. 시간이 다 됐으면 `context.DeadlineExceeded`, `stop`을 불렀으면 `context.Canceled`입니다. `errors.Is`로 견줍니다.
- **간단히 한 번만이면:** `ctx` 없이 `case <-time.After(…)`만으로도 기다림을 끊을 수 있습니다. 다만 일하던 고루틴은 계속 남으므로, 멈추게 하려면 `ctx`가 필요합니다.

```go
import "context"
import "time"

func load(ctx context.Context) error {
	select {
	case <-time.After(time.Second):
		return nil
	case <-ctx.Done():
		return ctx.Err()
	}
}
func main() {
	bg := context.Background()
	ms := time.Millisecond
	ctx, stop := context.WithTimeout(bg, ms)
	defer stop()
	fmt.Println(load(ctx))
}
```

```text
context deadline exceeded
```

## Dart

```dart
import "dart:async";

void main() async {
  final work = Completer<String>().future;
  try {
    await work.timeout(
      const Duration(milliseconds: 50),
    );
  } on TimeoutException {
    print("시간 초과");
  }
}
```

- 핵심: `await work.timeout(`
- 가릴 곳: `timeout`

### 자세히

- **읽는 법:** `work.timeout(시간)`은 그 시간 안에 끝나지 않으면 `TimeoutException`을 던지는 새 `Future`입니다. `Completer`는 끝나는 때를 직접 정하는 도구이고, 여기서는 일부러 끝내지 않았습니다.
- **오류 대신 값:** `timeout(시간, onTimeout: () => "없음")`이라고 적으면 던지지 않고 그 값을 씁니다.
- **`import`가 필요합니다:** `Future`는 그냥 쓸 수 있지만 `TimeoutException`과 `Completer`는 `dart:async`에 있습니다.
- **뒤늦게 끝난 일:** 원래 일이 나중에 끝나도 그 결과는 버려집니다. 파일을 쓰는 일이었다면 쓰기는 그대로 일어날 수 있습니다.
- **`const Duration`:** 정해진 시간이라 `const`로 적었습니다. 빼도 똑같이 돌아갑니다.

```dart
Future<String> load(int ms) async {
  await Future.delayed(
    Duration(milliseconds: ms),
  );
  return "니켈";
}

void main() async {
  final limit = Duration(milliseconds: 40);
  for (final ms in [1, 90]) {
    print(await load(ms).timeout(
      limit,
      onTimeout: () => "없음",
    ));
  }
}
```

```text
니켈
없음
```

## 눈여겨볼 차이

- **정말 멈추나:** Python과 Kotlin은 기다리던 일을 취소합니다. JavaScript의 `race`와 Dart의 `timeout`은 기다리기만 그만둡니다.
- **Go의 `context`:** 신호만 보냅니다. 일하는 쪽이 `ctx.Done()`을 보고 스스로 멈춰야 합니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `all`
- 보기: `allSettled`
- 보기: `first`

### 빈칸 Kotlin

- 보기: `withTimeout`
- 보기: `timeoutOrNull`
- 보기: `delay`

### 출력 Kotlin

```kotlin
import kotlinx.coroutines.*

fun main() = runBlocking {
    println(withTimeoutOrNull(10) {
        delay(500)
        "끝"
    })
}
```

- 답: `null`
- 보기: `끝`
- 보기: `오류`
- 보기: `0`
- 풀이: 시간이 넘으면 오류 대신 `null`을 돌려줍니다. `withTimeout`이었다면 오류가 납니다.
