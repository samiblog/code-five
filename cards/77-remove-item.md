# 목록에서 빼기

- 번호: 77
- 주제: 목록과 사전
- 하는 일: 세 원료 가운데 석탄을 찾아 빼고, 남은 개수를 봅니다.

## 출력

```text
2 리튬
```

## Python

```python
items = ["니켈", "석탄", "리튬"]
items.remove("석탄")
print(len(items), items[1])
```

- 핵심: `items.remove("석탄")`

### 자세히

- **읽는 법:** `items.remove("석탄")`은 값으로 찾아 목록에서 뺍니다. 뒤에 있던 것이 한 칸씩 당겨져 `items[1]`이 리튬이 됩니다. 돌려주는 값은 없습니다.
- **자리로 빼기:** `del items[1]`이나 `items.pop(1)`을 씁니다. `pop`은 뺀 값을 돌려줍니다.
- **조건에 맞는 것 모두 빼기:** 남길 것만 골라 새 목록을 만듭니다. `[x for x in items if x != "석탄"]`이면 됩니다. 없어도 오류가 나지 않습니다.
- **도는 중에 빼지 않습니다:** `for x in items:` 안에서 `items.remove(x)`를 하면 자리가 당겨져 다음 것을 건너뜁니다.

```python
items = ["석탄", "석탄", "니켈"]
for x in items:
    if x == "석탄":
        items.remove(x)
print(items)

items = ["석탄", "석탄", "니켈"]
print([x for x in items if x != "석탄"])
```

```text
['석탄', '니켈']
['니켈']
```

## JavaScript

```javascript
const items = ["니켈", "석탄", "리튬"];
const i = items.indexOf("석탄");
items.splice(i, 1);
console.log(items.length, items[1]);
```

- 핵심: `items.splice(i, 1);`
- 가릴 곳: `splice(i, 1)`
- 없음: 값으로 빼는 메서드가 없습니다. 자리를 찾아 `splice`로 빼거나, `filter`로 나머지만 새로 모읍니다.

### 자세히

- **읽는 법:** `indexOf("석탄")`이 자리 번호 1을 찾고, `splice(1, 1)`은 1번부터 한 개를 빼냅니다. 뒤의 값들이 앞으로 당겨져 `items[1]`이 리튬이 됩니다.
- **안전한 꼴:** `if (i !== -1) items.splice(i, 1);`로 적으면 못 찾았을 때 엉뚱한 값이 빠지지 않습니다.
- **새로 모으기:** `items.filter((x) => x !== "석탄")`은 원본을 두고 석탄을 모두 뺀 새 배열을 줍니다. 원본을 바꿀 까닭이 없으면 이쪽이 실수가 적습니다.
- **`delete`는 쓰지 않습니다:** `delete items[1]`은 자리를 당기지 않고 빈칸만 남겨 `length`가 그대로입니다.
- **돌면서 빼지 않기:** 앞으로 도는 `for` 안에서 `splice`를 하면 당겨진 값을 건너뜁니다. `filter`로 바꿉니다.

```javascript
const items = ["Ni", "석탄", "Li", "석탄"];
const left = items.filter(
  (x) => x !== "석탄",
);
console.log(left);

const i = items.indexOf("구리");
if (i !== -1) items.splice(i, 1);
console.log(items.length);

delete items[0];
console.log(items.length, items[0]);
```

```text
[ 'Ni', 'Li' ]
4
4 undefined
```

## Kotlin

```kotlin
fun main() {
    val items = mutableListOf(
        "니켈", "석탄", "리튬",
    )
    items.remove("석탄")
    println("${items.size} ${items[1]}")
}
```

- 핵심: `items.remove("석탄")`
- 가릴 곳: `remove`

### 자세히

- **읽는 법:** `items.remove("석탄")`은 값이 같은 것을 앞에서부터 찾아 하나 뺍니다. 뒤의 것들이 한 칸씩 당겨져서 `items[1]`이 `리튬`이 됩니다. 뺐으면 `true`를 돌려줍니다.
- **자리로 빼기:** `removeAt(0)`은 그 번호의 값을 빼고, 뺀 값을 돌려줍니다. 정수 목록에서 `remove(5)`는 다섯 번째가 아니라 값 5를 뺍니다.
- **조건으로 여럿 빼기:** `removeAll { it < 0 }`은 맞는 것을 모두 뺍니다. `retainAll { … }`은 맞는 것만 남깁니다.
- **돌면서 빼지 않습니다:** `for`로 돌고 있는 목록에서 `remove`를 부르면 `ConcurrentModificationException`이 날 수 있습니다. `removeAll`을 쓰거나 `filter`로 새 목록을 만듭니다.
- **원래 목록을 두고:** `items - "석탄"`은 하나를 뺀 새 목록입니다. `listOf`로 만든 목록에도 됩니다.

```kotlin
fun main() {
    val nums = mutableListOf(5, -1, 9, -3)
    nums.removeAll { it < 0 }
    println(nums)
    nums.remove(5)
    println(nums)
    val names = listOf("니켈", "석탄")
    println(names - "석탄")
    println(names.size)
}
```

```text
[5, 9]
[9]
[니켈]
2
```

## Go

```go
package main

import (
	"fmt"
	"slices"
)

func main() {
	items := []string{
		"니켈", "석탄", "리튬",
	}
	i := slices.Index(items, "석탄")
	items = slices.Delete(items, i, i+1)
	fmt.Println(len(items), items[1])
}
```

- 핵심: `items = slices.Delete(items, i, i+1)`
- 가릴 곳: `Delete(items, i, i+1)`
- 없음: 값으로 빼는 함수가 없습니다. 자리를 찾아 `slices.Delete`에 처음과 끝을 줍니다. 결과를 다시 담아야 합니다.

### 자세히

- **읽는 법:** `slices.Index`가 석탄의 자리 1을 줍니다. `slices.Delete(items, 1, 2)`는 1번부터 2번 앞까지, 곧 하나를 뺍니다. 뒤의 것이 앞으로 당겨집니다.
- **못 찾으면 멈춥니다:** 자리가 `-1`이면 `Delete`가 실행 중에 멈춥니다. `if i >= 0`으로 확인한 뒤 뺍니다.
- **모두 빼기:** 같은 값을 다 빼거나 조건으로 뺄 때는 `slices.DeleteFunc`를 씁니다. 자리를 찾을 필요도, 못 찾을 걱정도 없습니다.
- **원래 배열이 바뀝니다:** 새 목록을 만들지 않고 그 자리에서 당깁니다. 남은 끝자리는 제로 값으로 지워집니다. 같은 배열을 보던 다른 목록도 달라지니, 따로 두려면 먼저 `slices.Clone`을 합니다.
- **옛 코드의 꼴:** `append(items[:i], items[i+1:]...)`도 하나를 뺍니다. 앞부분에 뒷부분을 붙인다고 읽습니다. 다만 남은 끝자리를 지워 주지는 않습니다.

```go
import "slices"

func main() {
	items := []string{"Ni", "X", "Li", "X"}
	keep := slices.DeleteFunc(items,
		func(s string) bool {
			return s == "X"
		})
	fmt.Println(keep, len(keep))
	fmt.Printf("%q\n", items)
}
```

```text
[Ni Li] 2
["Ni" "Li" "" ""]
```

## Dart

```dart
void main() {
  final items = ["니켈", "석탄", "리튬"];
  items.remove("석탄");
  print("${items.length} ${items[1]}");
}
```

- 핵심: `items.remove("석탄");`
- 가릴 곳: `remove`

### 자세히

- **읽는 법:** `items.remove("석탄")`은 같은 값을 찾아 뺍니다. 뒤의 값이 한 칸씩 당겨져서 `items[1]`이 리튬이 됩니다.
- **번호로 빼기:** `removeAt(1)`은 그 자리의 값을 빼고 돌려줍니다. 정수 목록에서 `remove(1)`은 1이라는 값을, `removeAt(1)`은 1번 자리를 뺍니다.
- **조건으로 빼기:** `removeWhere((s) => s == "석탄")`은 맞는 것을 모두 뺍니다. `retainWhere`는 반대로 맞는 것만 남깁니다.
- **돌면서 빼지 않기:** `for`로 도는 목록에서 값을 빼면 실행 중에 오류가 납니다. `removeWhere`를 쓰거나 `where`로 새 목록을 만듭니다.
- **비우기:** `clear()`가 모두 뺍니다.

```dart
void main() {
  final prices = [105, 98, 110, 1];
  prices.remove(1);
  print(prices);
  print(prices.removeAt(1));
  prices.removeWhere((p) => p > 108);
  print(prices);
}
```

```text
[105, 98, 110]
98
[105]
```

## 눈여겨볼 차이

- **없는 값을 빼면:** Python은 `ValueError`를 냅니다. Kotlin과 Dart는 조용히 `false`를 돌려줍니다.
- **JavaScript의 함정:** 못 찾으면 `indexOf`가 `-1`이고, `splice(-1, 1)`은 맨 뒤의 것을 뺍니다. 먼저 확인해야 합니다.
- **하나만 빠집니다:** 같은 값이 여러 개면 맨 앞의 하나만 빠집니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `slice(i, 1)`
- 보기: `splice(i)`
- 보기: `pop(i)`

### 빈칸 Go

- 보기: `Delete(items, i, i)`
- 보기: `Delete(items, i)`
- 보기: `Remove(items, i)`

### 출력 JavaScript

```javascript
const items = ["니켈", "석탄", "리튬"];
items.splice(items.indexOf("구리"), 1);
console.log(items.join());
```

- 답: `니켈,석탄`
- 보기: `니켈,석탄,리튬`
- 보기: `석탄,리튬`
- 보기: `오류`
- 풀이: 못 찾아서 자리가 `-1`이고, `splice(-1, 1)`은 맨 뒤의 리튬을 뺍니다.
