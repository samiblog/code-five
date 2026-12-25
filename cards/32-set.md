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

### 자세히

- **읽는 법:** `set(raw)`는 목록을 읽어 같은 값을 하나로 합친 집합을 만듭니다. `len`으로 가짓수를, `in`으로 있는지를 봅니다.
- **순서가 없습니다:** 집합을 돌 때 나오는 순서를 믿지 않습니다. 순서가 필요하면 `sorted(kinds)`로 목록을 만듭니다. 처음 나온 순서로 겹침만 없애려면 `list(dict.fromkeys(raw))`를 씁니다.
- **집합끼리 셈하기:** `a & b`는 둘 다 있는 것, `a | b`는 모두, `a - b`는 `a`에만 있는 것입니다. 두 자료의 차이를 볼 때 편합니다.
- **넣고 빼기:** `add`로 넣고 `discard`로 뺍니다. `remove`는 없으면 오류가 납니다.
- **담을 수 있는 것:** 기본 타입 가운데서는 숫자, 글, 튜플처럼 바뀌지 않는 값만 담습니다. 목록이나 목록이 든 튜플을 넣으면 `TypeError`가 납니다.

```python
old = {"니켈", "리튬", "구리"}
new = {"니켈", "아연"}
print(sorted(old & new))
print(sorted(old - new))
raw = ["니켈", "리튬", "니켈"]
print(list(dict.fromkeys(raw)))
```

```text
['니켈']
['구리', '리튬']
['니켈', '리튬']
```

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

### 자세히

- **읽는 법:** `new Set(raw)`는 배열의 값을 하나씩 넣으며 이미 있는 것은 무시합니다. `size`가 가짓수, `has`가 있는지 묻는 메서드입니다.
- **배열로 되돌리기:** `[...new Set(raw)]`는 겹친 값을 지운 배열을 만드는 짧은 꼴입니다. 처음 나온 순서가 남습니다.
- **넣고 빼기:** `add`와 `delete`를 씁니다. `Set`에는 번호가 없어서 `kinds[0]`은 `undefined`입니다.
- **집합끼리:** Node 22부터 `a.intersection(b)`(둘 다 있는 것), `a.union(b)`(합친 것), `a.difference(b)`(a에만 있는 것)가 있습니다.
- **객체는 따로 셉니다:** 내용이 같은 객체라도 따로 만들었으면 둘 다 들어갑니다. 이름이나 번호 같은 글자나 숫자를 넣어야 겹침이 걸러집니다.

```javascript
const korea = new Set(["니켈", "리튬"]);
const japan = new Set(["리튬", "구리"]);
console.log([...korea.intersection(japan)]);
console.log([...korea.difference(japan)]);
const two = new Set([{ a: 1 }, { a: 1 }]);
console.log(two.size);
```

```text
[ '리튬' ]
[ '니켈' ]
2
```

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

### 자세히

- **읽는 법:** `raw.toSet()`은 겹친 값을 하나로 줄인 집합을 만듭니다. `"리튬" in kinds`는 들어 있으면 `true`입니다. 없는지 볼 때는 `!in`을 씁니다.
- **처음부터 만들기:** `setOf("니켈", "리튬")`은 읽기만 하는 집합, `mutableSetOf()`는 더할 수 있는 집합입니다. `add`는 새로 들어갔으면 `true`, 이미 있었으면 `false`를 돌려줍니다.
- **집합끼리 셈하기:** `a intersect b`는 둘 다 있는 것, `a union b`는 합친 것, `a subtract b`는 `a`에만 있는 것입니다. 마지막 것은 `a - b`로도 적습니다. 두 달의 품목을 견줄 때 좋습니다.
- **목록과 다른 점:** 번호로 꺼낼 수 없습니다. 겹친 것만 없애고 목록으로 계속 쓰려면 `raw.distinct()`가 알맞습니다. 있는지 자주 물을 때는 집합이 빠릅니다.

```kotlin
fun main() {
    val nov = setOf("니켈", "리튬", "구리")
    val dec = setOf("리튬", "석탄")
    println(nov intersect dec)
    println(nov - dec)
    val seen = mutableSetOf<String>()
    println(seen.add("니켈"))
    println(seen.add("니켈"))
}
```

```text
[리튬]
[니켈, 구리]
true
false
```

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

### 자세히

- **읽는 법:** `map[string]bool{}`은 문자열마다 참·거짓을 담는 사전입니다. 같은 키에 `true`를 두 번 넣어도 하나만 남습니다. `len(kinds)`가 겹치지 않는 개수입니다.
- **더하고 빼기:** 더하는 것은 `kinds["구리"] = true`, 빼는 것은 `delete(kinds, "구리")`입니다. `false`를 넣으면 빠지지 않고 개수에 그대로 잡힙니다.
- **`struct{}`로 쓰는 꼴:** `map[string]struct{}`도 자주 보입니다. 자리를 차지하지 않는 빈 값을 담습니다. 대신 넣을 때 `struct{}{}`라고 적고, 있는지는 `_, ok :=`로 물어야 합니다. 처음에는 `bool`이 편합니다.
- **합치기와 겹치는 것:** `maps.Copy(a, b)`가 `b`의 것을 `a`에 모두 넣으니 합집합이 됩니다. 겹치는 것만 고르는 함수는 없어서, 한쪽을 돌며 다른 쪽에도 있는 것을 모읍니다.
- **꺼낼 때:** 순서가 정해져 있지 않습니다. 보여 줄 때는 `slices.Sorted(maps.Keys(kinds))`로 정렬합니다.

```go
func main() {
	a := map[string]bool{"Ni": true}
	a["Li"] = true
	b := map[string]bool{"Li": true}
	both := map[string]bool{}
	for k := range a {
		if b[k] {
			both[k] = true
		}
	}
	fmt.Println(both)
	delete(a, "Ni")
	fmt.Println(len(a), a["Ni"])
}
```

```text
map[Li:true]
1 false
```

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

### 자세히

- **읽는 법:** `raw.toSet()`은 목록의 값을 집합에 담습니다. 집합은 같은 값을 하나만 갖습니다. `contains`는 들어 있는지를 참·거짓으로 답합니다.
- **바로 만들기:** `{"니켈", "리튬"}`처럼 중괄호에 값만 적습니다. 콜론이 있으면 맵입니다. 빈 집합은 `<String>{}`로 적습니다.
- **`add`가 알려 줍니다:** `add`는 새로 들어갔으면 `true`, 이미 있었으면 `false`를 돌려줍니다. 겹친 값을 찾을 때 씁니다.
- **집합끼리:** `union`은 합치고, `intersection`은 겹친 것만, `difference`는 뺀 나머지를 새 집합으로 줍니다.
- **순서와 번호:** 넣은 순서대로 나옵니다. 하지만 `kinds[0]`처럼 번호로 읽지는 못합니다. `elementAt(0)`이나 `.toList()`를 씁니다.

```dart
void main() {
  final lme = {"니켈", "구리", "아연"};
  final battery = {"리튬", "니켈"};
  print(lme.intersection(battery));
  print(battery.difference(lme));
  print(lme.add("구리"));
}
```

```text
{니켈}
{리튬}
false
```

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
