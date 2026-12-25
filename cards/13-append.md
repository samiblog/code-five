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

### 자세히

- **읽는 법:** 점 앞의 목록 `names` 자체를 바꿔 끝에 하나를 더합니다. `names[-1]`은 뒤에서 첫째, `len(names)`는 개수입니다.
- **돌려주는 값은 없습니다:** `names = names.append("리튬")`이라고 쓰면 `names`가 `None`이 됩니다.
- **여러 개 더하기:** `extend(다른 목록)`이나 `+=`를 씁니다. `append`에 목록을 넘기면 목록이 통째로 한 칸에 들어갑니다.
- **꺼내기와 끼우기:** `pop()`은 마지막 값을 빼면서 돌려줍니다. `pop(0)`은 첫 값, `insert(0, 값)`은 맨 앞에 끼웁니다.
- **앞에서 자주 빼면:** 목록은 앞을 건드릴 때마다 나머지를 모두 옮깁니다. 길면 `collections`의 `deque`와 `popleft()`를 씁니다.

```python
names = ["철광석"]
names.append(["니켈", "구리"])
print(len(names))
names = ["철광석"]
names.extend(["니켈", "구리"])
print(names.pop(), names)
```

```text
2
구리 ['철광석', '니켈']
```

## JavaScript

```javascript
const names = ["철광석", "니켈"];
names.push("리튬");
console.log(names.at(-1));
console.log(names.length);
```

- 핵심: `names.push("리튬");`
- 가릴 곳: `push`

### 자세히

- **읽는 법:** `names.push("리튬")`은 배열 끝에 값을 넣습니다. `at(-1)`은 뒤에서 첫째이고, `length`는 메서드가 아니라 속성이라 괄호가 없습니다.
- **빼는 짝:** `pop()`은 맨 뒤를 빼서 돌려줍니다. 앞쪽은 `unshift`로 넣고 `shift`로 뺍니다. 네 가지 모두 그 배열을 직접 바꿉니다.
- **돌려주는 값:** `push`는 배열이 아니라 새 길이를 돌려줍니다. `const more = names.push("구리")`라고 적으면 `more`에는 배열이 아니라 숫자가 담깁니다.
- **`const`여도 됩니다:** 이름에 다른 배열을 넣는 것이 아니라 배열 안을 바꾸는 일이기 때문입니다. 원래 배열을 두고 싶으면 `[...names, "리튬"]`으로 새로 만듭니다.

```javascript
const names = ["철광석", "니켈"];
console.log(names.push("리튬"));
console.log(names.pop());
const more = [...names, "구리"];
console.log(names.length, more.length);
```

```text
3
리튬
2 3
```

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

### 자세히

- **읽는 법:** `mutableListOf(…)`는 바꿀 수 있는 목록을 만듭니다. `names.add("리튬")`은 맨 뒤에 하나를 더합니다. `names`가 `val`이어도 됩니다. 이름은 그대로이고 목록의 안만 바뀝니다.
- **넣고 바꾸고 빼기:** `add(0, "구리")`는 맨 앞에 끼웁니다. `names[1] = "코발트"`는 그 자리의 값을 바꿉니다. `removeAt(0)`은 자리로 뺍니다. 여럿을 더할 때는 `addAll`이나 `+=`를 씁니다.
- **꺼낼 때 조심할 것:** 빈 목록에 `last()`나 `first()`를 쓰면 `NoSuchElementException`이 납니다. `lastOrNull()`은 멈추지 않고 `null`을 줍니다. 없는 번호를 읽을 때는 `getOrNull(9)`가 안전합니다.
- **새 목록으로 더하기:** `listOf`로 만든 목록도 `names + "리튬"`은 됩니다. 원래 목록은 두고 하나 더 긴 새 목록을 만듭니다.

```kotlin
fun main() {
    val fixed = listOf("니켈", "리튬")
    val more = fixed + "구리"
    println(more)
    val names = fixed.toMutableList()
    names.add(0, "철광석")
    names[1] = "코발트"
    println(names)
    println(names.getOrNull(9))
}
```

```text
[니켈, 리튬, 구리]
[철광석, 코발트, 리튬]
null
```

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

### 자세히

- **읽는 법:** `append(names, "리튬")`은 끝에 하나를 더한 목록을 돌려줍니다. 그것을 다시 `names`에 담습니다. `names[len(names)-1]`은 길이에서 1을 뺀 자리, 곧 마지막입니다.
- **왜 다시 담을까:** 목록(슬라이스)은 뒤에 있는 배열을 가리키는 작은 묶음입니다. 자리가 모자라면 `append`가 더 큰 배열을 새로 만들고 옮깁니다. 그 새 자리와 길이를 받아야 합니다.
- **여럿 더하기:** `append(names, "구리", "석탄")`처럼 이어 적습니다. 다른 목록을 붙이려면 `append(names, more...)`로 점 세 개를 붙입니다.
- **빈 목록에서 시작:** `var names []string`은 아직 `nil`이지만 바로 `append`할 수 있습니다. 따로 만들 필요가 없습니다.
- **미리 자리 잡기:** 몇 개가 들어올지 알면 `make([]string, 0, 100)`으로 자리를 잡아 둡니다. 옮기는 일이 줄어듭니다. 가운데 0을 빼면 빈 문자열 100개가 먼저 들어 있게 됩니다.

```go
func main() {
	var names []string
	names = append(names, "니켈", "구리")
	more := []string{"석탄", "리튬"}
	names = append(names, more...)
	fmt.Println(names, len(names))

	last := names[len(names)-1]
	names = names[:len(names)-1]
	fmt.Println(last, len(names))
}
```

```text
[니켈 구리 석탄 리튬] 4
리튬 3
```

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

### 자세히

- **읽는 법:** `names.add("리튬")`은 목록 끝에 값을 하나 붙입니다. `last`와 `length`는 괄호 없이 읽는 속성입니다.
- **여럿을 한 번에:** `addAll([...])`은 다른 목록의 값을 모두 붙입니다. `add`에 목록을 넘기면 타입이 맞지 않아 실행 전에 막힙니다.
- **가운데에 넣기:** `insert(0, "석탄")`은 그 번호 자리에 넣고 뒤를 한 칸씩 밉니다.
- **빼면서 꺼내기:** `removeLast()`는 마지막 값을 목록에서 빼고 돌려줍니다. 보기만 하려면 `last`를 씁니다.
- **빈 목록 조심:** 빈 목록에서 `last`를 읽으면 오류가 납니다. 비었을 수 있으면 `lastOrNull`을 씁니다.

```dart
void main() {
  final names = ["철광석"];
  names.addAll(["니켈", "리튬"]);
  names.insert(0, "석탄");
  print(names.removeLast());
  print(names);
  print(<String>[].lastOrNull);
}
```

```text
리튬
[석탄, 철광석, 니켈]
null
```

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
