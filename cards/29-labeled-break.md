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

### 자세히

- **읽는 법:** `return n`은 함수 전체를 끝냅니다. 그래서 `for`가 몇 겹이든 한 번에 빠져나옵니다. 끝까지 못 찾으면 `return`을 만나지 못해 `None`이 나옵니다.
- **반복의 `else`:** `for` 뒤에 붙인 `else`는 `break` 없이 끝났을 때만 실행됩니다. 못 찾았을 때 할 일을 적습니다.
- **한 겹으로 바꾸기:** 두 겹을 하나로 이은 뒤 `break` 하나로 끝내는 방법도 있습니다. `itertools`의 `product`나 `chain`이 이 일을 합니다.
- **표시 변수:** `found = True`를 두고 바깥에서 다시 확인할 수도 있지만, 함수로 나누는 쪽이 짧고 덜 헷갈립니다.

```python
from itertools import product

for port, name in product(
    ["부산", "광양"], ["구리", "니켈"]
):
    if port == "광양":
        print(port, name)
        break
else:
    print("없음")
```

```text
광양 구리
```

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

### 자세히

- **읽는 법:** `outer:`는 바로 뒤 `for`에 붙인 이름표입니다. `break outer;`는 그 이름이 붙은 반복, 여기서는 바깥 반복까지 끝냅니다. 이름은 마음대로 짓습니다.
- **바깥의 다음 차례로:** `continue outer;`는 안쪽 반복을 그만두고 바깥 반복의 다음 값으로 넘어갑니다. 한 줄이라도 걸리면 그 줄을 통째로 건너뛸 때 씁니다.
- **함수로 빼기:** 찾는 일이라면 겹친 반복을 함수로 만들고, 찾는 순간 `return`하는 편이 더 읽기 쉽습니다. 이름표가 필요 없어집니다.
- **`switch` 안에서:** 반복문 안의 `switch`에서 그냥 `break`를 쓰면 `switch`만 끝납니다. 반복까지 끝내려면 이때도 이름표를 붙입니다.

```javascript
const rows = [[95, -1, 98], [105, 110]];
next: for (const row of rows) {
  for (const n of row) {
    if (n < 0) continue next;
  }
  console.log("정상", row);
}
```

```text
정상 [ 105, 110 ]
```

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

### 자세히

- **읽는 법:** `outer@`는 바깥 `for`에 붙인 이름표입니다. `break@outer`는 그 이름의 반복을 끝냅니다. `@`는 이름을 붙일 때는 뒤에, 쓸 때는 앞에 옵니다. `outer`라는 이름은 마음대로 짓습니다.
- **다음 차례로 넘기기:** `continue@outer`는 안쪽 반복을 버리고 바깥의 다음 줄로 갑니다. ‘이 줄에 나쁜 값이 있으면 줄째 건너뛰기’에 알맞습니다.
- **함수로 빼는 방법:** 찾는 일을 함수로 만들면 `return`이 겹친 반복을 모두 끝냅니다. 이름표보다 읽기 쉬울 때가 많습니다.
- **람다 안에서는:** `forEach { }`의 중괄호 안에서 이번 차례만 건너뛰려면 `return@forEach`라고 적습니다. 그냥 `return`은 바깥 함수까지 끝냅니다.

```kotlin
fun main() {
    val rows = listOf(
        listOf(95, 97),
        listOf(105, -1),
        listOf(120, 118),
    )
    outer@ for (row in rows) {
        for (n in row) {
            if (n < 0) continue@outer
        }
        println(row.sum())
    }
}
```

```text
192
238
```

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

### 자세히

- **읽는 법:** `outer:`는 바로 아래 반복문에 붙인 이름표입니다. `break outer`는 안쪽에 있어도 이름표가 붙은 바깥 반복을 끝냅니다. 이름은 마음대로 짓습니다.
- **이름표의 자리:** `for` 바로 앞에 둡니다. 관례로 한 칸 덜 들여 씁니다. 붙여 놓고 쓰지 않으면 오류가 납니다.
- **`switch`와 `select` 안에서:** 여기서도 `break`는 가장 안쪽 것만 끝냅니다. 그래서 `for` 안에 `switch`가 있으면 이름표가 필요합니다. 이 경우가 가장 흔합니다.
- **함수로 빼면 필요 없습니다:** 찾는 일을 함수로 만들면 `return`이 모든 반복을 한 번에 끝냅니다. 찾은 값과 찾았는지를 함께 돌려주면 이름표보다 읽기 쉽습니다.

```go
func main() {
	codes := []string{"Ni", "끝", "Li"}
loop:
	for _, c := range codes {
		switch c {
		case "끝":
			break loop
		default:
			fmt.Println(c)
		}
	}
	fmt.Println("마침")
}
```

```text
Ni
마침
```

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

### 자세히

- **읽는 법:** `outer:`는 바로 아래 반복문에 붙인 이름표입니다. `break outer;`는 그 이름의 반복까지 끝내라는 뜻입니다. 이름은 마음대로 짓습니다.
- **`break`와 `continue`:** `break`는 반복을 끝내고, `continue`는 이번 차례만 건너뜁니다. 둘 다 이름표를 붙일 수 있습니다.
- **함수로 바꾸기:** 겹친 반복을 함수로 빼면 이름표 없이 `return`으로 한 번에 빠져나옵니다. 찾은 값을 돌려주기도 쉬워서 이쪽을 더 자주 씁니다.
- **`forEach`에서는 못 씁니다:** `forEach`에 넘긴 함수 안에서는 `break`를 쓸 수 없습니다. 중간에 멈출 일이 있으면 `for (... in ...)`으로 돕니다.

```dart
int? firstOver(List<List<int>> rows) {
  for (final row in rows) {
    for (final n in row) {
      if (n > 100) return n;
    }
  }
  return null;
}

void main() {
  print(firstOver([[95], [105, 110]]));
  print(firstOver([[95]]));
}
```

```text
105
null
```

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
