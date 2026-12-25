# JSON 읽기

- 번호: 49
- 주제: 핵심 라이브러리
- 하는 일: JSON 글에서 이름과 가격을 꺼냅니다.

## 출력

```text
니켈 15
```

## Python

```python
import json

text = '{"name":"니켈","price":15}'
item = json.loads(text)
print(item["name"], item["price"])
```

- 핵심: `item = json.loads(text)`

### 자세히

- **읽는 법:** `json.loads(text)`는 JSON 글을 Python 값으로 바꿉니다. 이름 끝의 `s`는 문자열이라는 뜻입니다. 파일에서 바로 읽을 때는 `s` 없는 `json.load(f)`를 씁니다.
- **글로 바꾸기:** `json.dumps(item, ensure_ascii=False)`로 씁니다. `ensure_ascii=False`가 없으면 한글이 `\ub2c8` 같은 기호로 나옵니다. `indent=2`를 넣으면 줄을 나눠 보기 좋게 적습니다.
- **타입이 어떻게 바뀌나:** `true`는 `True`, `null`은 `None`, 배열은 목록이 됩니다. 숫자는 `15`처럼 정수로 적었으면 `int`, `15.0`이나 `1e5`처럼 적었으면 `float`입니다.
- **빠진 항목:** `item["price"]`는 없으면 `KeyError`입니다. 없을 수 있으면 `item.get("price")`로 읽습니다.
- **틀린 글:** JSON이 아니면 `json.JSONDecodeError`가 납니다. 작은따옴표를 쓰거나 끝에 쉼표를 남긴 글도 틀린 JSON입니다.

```python
import json

item = json.loads('{"p": [15, null, true]}')
print(item)
print(json.dumps({"이름": "니켈"},
                 ensure_ascii=False))
try:
    json.loads("{'p': 15}")
except json.JSONDecodeError:
    print("틀린 JSON")
```

```text
{'p': [15, None, True]}
{"이름": "니켈"}
틀린 JSON
```

## JavaScript

```javascript
const text =
  '{"name":"니켈","price":15}';
const item = JSON.parse(text);
console.log(item.name, item.price);
```

- 핵심: `const item = JSON.parse(text);`
- 가릴 곳: `JSON.parse`

### 자세히

- **읽는 법:** `text`는 JSON 모양의 글이고, `JSON.parse`가 그 글을 객체로 바꿉니다. 그다음부터는 `item.name`처럼 여느 객체와 똑같이 씁니다.
- **글로 바꾸기:** 반대는 `JSON.stringify(item)`입니다. `JSON.stringify(item, null, 2)`는 두 칸씩 들여 써서 사람이 읽기 좋게 만듭니다.
- **사라지는 값:** 글로 바꿀 때 `undefined`와 함수는 빠지고, `NaN`은 `null`이 되고, `Map`은 `{}`가 됩니다. `Map`은 `Object.fromEntries`로 먼저 객체로 바꿉니다.
- **틀린 글이면:** `SyntaxError`가 납니다. JSON은 필드 이름도 큰따옴표로 감싸야 하고 끝에 남는 쉼표를 허락하지 않습니다. 밖에서 받은 글은 `try`로 감쌉니다.

```javascript
const item = { name: "니켈" };
item.memo = undefined;
item.stock = new Map([["부산", 30]]);
console.log(JSON.stringify(item));

item.stock = Object.fromEntries(item.stock);
console.log(JSON.stringify(item, null, 2));
```

```text
{"name":"니켈","stock":{}}
{
  "name": "니켈",
  "stock": {
    "부산": 30
  }
}
```

## Kotlin

```kotlin
fun pick(text: String, key: String) =
    Regex("\"$key\":\"?([^\",}]+)")
        .find(text)!!.groupValues[1]

fun main() {
    val t =
        """{"name":"니켈","price":15}"""
    val name = pick(t, "name")
    println("$name ${pick(t, "price")}")
}
```

- 핵심: `Regex("\"$key\":\"?([^\",}]+)")`
- 가릴 곳: `Regex("\"$key\":\"?([^\",}]+)")`
- 없음: 표준 라이브러리에 JSON이 없습니다. 실제로는 `kotlinx.serialization` 같은 라이브러리를 더합니다. 여기서는 정규식으로 꺼내 봤습니다.

### 자세히

- **읽는 법:** `Regex(…)`는 찾을 모양입니다. `\"$key\"` 뒤에 `:`이 오고, 따옴표가 있을 수도 있고(`\"?`), 그 뒤로 따옴표, 쉼표, 닫는 중괄호가 아닌 글자를 모읍니다. 소괄호로 묶은 부분이 `groupValues[1]`입니다.
- **`!!`가 붙은 까닭:** `find`는 못 찾으면 `null`을 줍니다. 여기서는 꼭 있다고 보고 `!!`를 붙였지만, 실제 코드라면 `?.`와 `?:`로 없을 때를 정합니다.
- **실제로는 라이브러리를 씁니다:** `kotlinx.serialization`을 쓰면 `Item` 클래스 앞에 `@Serializable`을 붙여 두고 `Json.decodeFromString<Item>(text)`로 한 번에 읽습니다. 클래스는 보통 `data class`로 만듭니다. 빌드 설정에 컴파일러 플러그인과 JSON 라이브러리를 둘 다 더해야 합니다.
- **만드는 쪽도 라이브러리로:** 글을 손으로 이어 붙이면 따옴표가 든 값에서 깨집니다. `Json.encodeToString(item)`이 알아서 처리합니다.
- **예제의 따옴표 네 개:** `""""price"`에서 앞의 셋은 글을 여는 표시이고, 넷째부터가 찾을 글 `"price"`입니다.

```kotlin
fun price(text: String): Int? =
    Regex(""""price":(\d+)""")
        .find(text)
        ?.groupValues?.get(1)
        ?.toInt()

fun main() {
    println(price("""{"price":15}"""))
    println(price("""{"name":"니켈"}"""))
}
```

```text
15
null
```

## Go

```go
package main

import (
	"encoding/json"
	"fmt"
)

type Item struct {
	Name  string `json:"name"`
	Price int    `json:"price"`
}

func main() {
	text := `{"name":"니켈","price":15}`
	var item Item
	json.Unmarshal([]byte(text), &item)
	fmt.Println(item.Name, item.Price)
}
```

- 핵심: `json.Unmarshal([]byte(text), &item)`
- 가릴 곳: `json.Unmarshal`

### 자세히

- **읽는 법:** `[]byte(text)`는 글을 바이트 목록으로 바꿉니다. `&item`은 `item`의 주소입니다. `Unmarshal`이 그 주소에 가서 필드를 채워 넣습니다. `&`를 빼면 채우지 못하고 오류를 돌려줍니다.
- **오류를 꼭 봅니다:** 카드는 짧게 하려고 뺐지만, `Unmarshal`은 `error`를 돌려줍니다. 글이 깨졌거나 숫자 자리에 글자가 있으면 거기 담깁니다. 받지 않아도 컴파일러가 알려 주지 않습니다.
- **없는 것과 남는 것:** JSON에 없는 필드는 원래 값 그대로라, 새로 만든 구조체면 제로 값입니다. 구조체에 없는 이름은 조용히 버려집니다. 0과 없음을 나눠야 하면 필드를 `*int`로 둡니다.
- **내보내기:** `json.Marshal(item)`은 바이트 목록을 돌려줍니다. `string(…)`으로 감싸 봅니다. 꼬리표에 `omitempty`를 더하면 0이나 빈 값인 필드를 뺍니다.
- **모양을 모를 때:** `map[string]any`에 담을 수 있습니다. 이때 숫자는 모두 `float64`로 들어옵니다.

```go
import "encoding/json"

type Item struct {
	Name  string `json:"name"`
	Price int    `json:"price,omitempty"`
}

func main() {
	item := Item{Name: "니켈"}
	out, _ := json.Marshal(item)
	fmt.Println(string(out))

	bad := []byte(`{"name":`)
	err := json.Unmarshal(bad, &item)
	fmt.Println(err != nil)
}
```

```text
{"name":"니켈"}
true
```

## Dart

```dart
import "dart:convert";

void main() {
  final text =
      '{"name":"니켈","price":15}';
  final item = jsonDecode(text);
  print("${item["name"]} ${item["price"]}");
}
```

- 핵심: `final item = jsonDecode(text);`
- 가릴 곳: `jsonDecode`

### 자세히

- **읽는 법:** `import "dart:convert";`로 JSON 도구를 불러옵니다. `jsonDecode(text)`는 글을 읽어 맵으로 바꾸고, `item["name"]`은 그 맵에서 키로 값을 꺼냅니다. 글을 작은따옴표로 감싸 안의 큰따옴표를 그대로 적었습니다.
- **타입은 `dynamic`입니다:** 무엇이 나올지 몰라 타입 검사가 풀린 값이 나옵니다. 키를 잘못 적어도 실행 전에 알려 주지 않고 `null`이 나옵니다.
- **바로 클래스로 옮기기:** 읽자마자 `fromJson` 생성자에서 클래스로 바꿔 두는 것이 보통입니다. 그 뒤로는 타입 검사를 받습니다.
- **소수 조심:** JSON의 `15`는 `int`, `15.5`는 `double`로 읽힙니다. 섞여 올 수 있으면 `num`으로 받아 `toDouble()`로 맞춥니다.
- **거꾸로 쓰기:** `jsonEncode(맵)`이 JSON 글을 만듭니다. 글이 틀렸으면 `jsonDecode`가 `FormatException`을 던집니다.

```dart
import "dart:convert";

class Item {
  final String name;
  final double price;
  Item(this.name, num p)
    : price = p.toDouble();
  Item.fromJson(Map<String, dynamic> j)
    : this(j["name"], j["price"]);
}

void main() {
  final j = jsonDecode(
    '{"name":"Ni","price":15}');
  final item = Item.fromJson(j);
  print(item.price);
  print(jsonEncode({"name": item.name}));
}
```

```text
15.0
{"name":"Ni"}
```

## 눈여겨볼 차이

- **담는 그릇:** Python은 사전, JavaScript는 객체, Dart는 `Map`에 담습니다. Go는 구조체를 미리 만들어 두고 채웁니다.
- **Go의 꼬리표:** 필드 옆의 `json:"name"`이 JSON의 어느 이름과 이을지 정합니다.
- **정규식은 연습용입니다:** 겹친 묶음이나 글 안의 따옴표를 만나면 틀립니다.

## 퀴즈

### 빈칸 JavaScript

- 보기: `JSON.loads`
- 보기: `JSON.decode`
- 보기: `json.parse`

### 빈칸 Go

- 보기: `json.Marshal`
- 보기: `json.Decode`
- 보기: `json.Parse`

### 없는 언어

- 물음: 표준 라이브러리만으로는 JSON을 읽을 수 없는 언어는?

### 출력 JavaScript

```javascript
const text = "{price: 15}";
console.log(JSON.parse(text).price);
```

- 답: `오류`
- 보기: `15`
- 보기: `undefined`
- 보기: `null`
- 풀이: JSON의 이름은 큰따옴표로 감싸야 합니다. 없으면 `SyntaxError`가 납니다.
