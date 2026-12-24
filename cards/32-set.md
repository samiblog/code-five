# 겹치지 않게 모으기

- 번호: 32
- 주제: 목록과 사전
- 하는 일: 겹친 품목을 한 번씩만 남기고, 몇 가지인지와 리튬이 있는지 봅니다.

## 출력

```text
2
있음
```

## Python

```python
raw = ["니켈", "리튬", "니켈"]
kinds = set(raw)
print(len(kinds))
if "리튬" in kinds:
    print("있음")
```

- 핵심: `kinds = set(raw)`

## JavaScript

```javascript
const raw = ["니켈", "리튬", "니켈"];
const kinds = new Set(raw);
console.log(kinds.size);
if (kinds.has("리튬")) {
  console.log("있음");
}
```

- 핵심: `const kinds = new Set(raw);`
- 가릴 곳: `new Set(raw)`

## Kotlin

```kotlin
fun main() {
    val raw = listOf("니켈", "리튬", "니켈")
    val kinds = raw.toSet()
    println(kinds.size)
    if ("리튬" in kinds) {
        println("있음")
    }
}
```

- 핵심: `val kinds = raw.toSet()`
- 가릴 곳: `toSet()`

## Go

```go
package main

import "fmt"

func main() {
	raw := []string{"니켈", "리튬", "니켈"}
	kinds := map[string]bool{}
	for _, name := range raw {
		kinds[name] = true
	}
	fmt.Println(len(kinds))
	if kinds["리튬"] {
		fmt.Println("있음")
	}
}
```

- 핵심: `kinds := map[string]bool{}`
- 가릴 곳: `map[string]bool{}`
- 없음: 집합 타입이 없습니다. 값이 `bool`인 사전을 만들어 키만 씁니다.

## Dart

```dart
void main() {
  final raw = ["니켈", "리튬", "니켈"];
  final kinds = raw.toSet();
  print(kinds.length);
  if (kinds.contains("리튬")) {
    print("있음");
  }
}
```

- 핵심: `final kinds = raw.toSet();`
- 가릴 곳: `toSet()`

## 눈여겨볼 차이

- **있는지 묻기:** Python과 Kotlin은 `in`, JavaScript는 `has`, Dart는 `contains`입니다.
- **Go의 사전:** 없는 키를 읽으면 `false`가 나오므로 `if`에 바로 넣을 수 있습니다.
- **빈 집합 만들기:** Python의 `{}`는 집합이 아니라 빈 사전입니다. 빈 집합은 `set()`으로 만듭니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `Set(raw)`
- 보기: `raw.toSet()`
- 보기: `{...raw}`

### 빈칸 Go

- 보기: `set[string]{}`
- 보기: `[]string{}`
- 보기: `map[string]{}`

### 없는 언어

- 물음: 집합 타입이 따로 없어 사전으로 대신하는 언어는?

### 출력 Python

```python
print(type({}).__name__)
```

- 답: `dict`
- 보기: `set`
- 보기: `list`
- 보기: `오류`
- 풀이: 빈 `{}`는 사전입니다. 빈 집합은 `set()`으로 만듭니다.
