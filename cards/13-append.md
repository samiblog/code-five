# 목록에 더하고 꺼내기

- 번호: 13
- 주제: 목록과 사전
- 하는 일: 목록 끝에 품목을 더한 뒤, 마지막 품목과 개수를 출력합니다.

## 출력

```text
리튬
3
```

## Python

```python
names = ["철광석", "니켈"]
names.append("리튬")
print(names[-1])
print(len(names))
```

- 핵심: `names.append("리튬")`

## JavaScript

```javascript
const names = ["철광석", "니켈"];
names.push("리튬");
console.log(names.at(-1));
console.log(names.length);
```

- 핵심: `names.push("리튬");`
- 가릴 곳: `push`

## Kotlin

```kotlin
fun main() {
    val names =
        mutableListOf("철광석", "니켈")
    names.add("리튬")
    println(names.last())
    println(names.size)
}
```

- 핵심: `names.add("리튬")`
- 가릴 곳: `add`

## Go

```go
package main

import "fmt"

func main() {
	names := []string{"철광석", "니켈"}
	names = append(names, "리튬")
	fmt.Println(names[len(names)-1])
	fmt.Println(len(names))
}
```

- 핵심: `names = append(names, "리튬")`
- 가릴 곳: `names = append`

## Dart

```dart
void main() {
  final names = ["철광석", "니켈"];
  names.add("리튬");
  print(names.last);
  print(names.length);
}
```

- 핵심: `names.add("리튬");`
- 가릴 곳: `add`

## 눈여겨볼 차이

- **Go의 `append`:** 더한 결과를 새 값으로 돌려주므로 `names =`로 다시 받아야 합니다. 받지 않으면 실행 전에 오류가 납니다.
- **Kotlin의 두 목록:** `listOf`로 만든 목록에는 `add`가 없습니다. 더하거나 빼려면 `mutableListOf`를 씁니다.
- **마지막 값:** Python의 `[-1]`은 다른 언어에서 통하지 않습니다. JavaScript는 `at(-1)`, Kotlin은 `last()`, Dart는 `last`를 쓰고, Go는 길이에서 1을 뺍니다.
- **개수:** `len()`, `length`, `size`로 이름이 갈립니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `append`
- 보기: `add`
- 보기: `insert`

### 빈칸 Go

- 보기: `append`
- 보기: `names.append`
- 보기: `names += append`

### 출력 JavaScript

```javascript
console.log([1, 2, 3][-1]);
```

- 답: `undefined`
- 보기: `3`
- 보기: `1`
- 보기: `오류`
- 풀이: JavaScript에서 `[-1]`은 마지막 값이 아닙니다. 마지막 값은 `at(-1)`로 읽습니다.
