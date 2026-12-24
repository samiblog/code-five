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

## JavaScript

```javascript
const text =
  '{"name":"니켈","price":15}';
const item = JSON.parse(text);
console.log(item.name, item.price);
```

- 핵심: `const item = JSON.parse(text);`
- 가릴 곳: `JSON.parse`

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
