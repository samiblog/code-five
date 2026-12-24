# 겹친 반복 한 번에 빠져나오기

- 번호: 29
- 주제: 함수와 흐름
- 하는 일: 두 겹 목록에서 100보다 큰 첫 값을 찾으면 반복을 모두 끝냅니다.

## 출력

```text
105
```

## Python

```python
def find(rows):
    for row in rows:
        for n in row:
            if n > 100:
                return n

print(find([[95], [105, 110], [120]]))
```

- 핵심: `return n`
- 없음: 바깥 반복에 이름표를 붙이는 문법이 없습니다. 함수로 감싸고 `return`으로 빠져나옵니다.

## JavaScript

```javascript
const rows = [[95], [105, 110], [120]];
outer: for (const row of rows) {
  for (const n of row) {
    if (n > 100) {
      console.log(n);
      break outer;
    }
  }
}
```

- 핵심: `break outer;`
- 가릴 곳: `break outer`

## Kotlin

```kotlin
fun main() {
    val rows = listOf(
        listOf(95),
        listOf(105, 110),
        listOf(120),
    )
    outer@ for (row in rows) {
        for (n in row) {
            if (n > 100) {
                println(n)
                break@outer
            }
        }
    }
}
```

- 핵심: `break@outer`
- 가릴 곳: `break@outer`

## Go

```go
package main

import "fmt"

func main() {
	rows := [][]int{{95}, {105, 110}, {120}}
outer:
	for _, row := range rows {
		for _, n := range row {
			if n > 100 {
				fmt.Println(n)
				break outer
			}
		}
	}
}
```

- 핵심: `break outer`
- 가릴 곳: `break outer`

## Dart

```dart
void main() {
  final rows = [[95], [105, 110], [120]];
  outer:
  for (final row in rows) {
    for (final n in row) {
      if (n > 100) {
        print(n);
        break outer;
      }
    }
  }
}
```

- 핵심: `break outer;`
- 가릴 곳: `break outer`

## 눈여겨볼 차이

- **이름표:** 나머지 넷은 반복문 앞에 이름을 붙이고 `break 이름`으로 끝냅니다. Kotlin만 `@`를 붙여 `break@outer`로 씁니다.
- **이름 없이 쓰면:** `break`만 쓰면 안쪽 반복 하나만 끝나고 바깥 반복은 계속 돕니다.
- **건너뛰기:** `continue outer`처럼 `continue`에도 이름을 붙일 수 있습니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `break`
- 보기: `break@outer`
- 보기: `exit outer`

### 빈칸 Kotlin

- 보기: `break`
- 보기: `break outer`
- 보기: `break(outer)`

### 없는 언어

- 물음: 바깥 반복에 이름표를 붙여 빠져나오는 문법이 없는 언어는?

### 출력 JavaScript

```javascript
let n = 0;
for (const a of [1, 2]) {
  for (const b of [1, 2]) {
    n++;
    break;
  }
}
console.log(n);
```

- 답: `2`
- 보기: `1`
- 보기: `4`
- 보기: `0`
- 풀이: `break`는 안쪽 반복만 끝내서, 바깥 반복은 두 번 다 돕니다.
