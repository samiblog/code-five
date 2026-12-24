# 날짜 더하기

- 번호: 50
- 주제: 핵심 라이브러리
- 하는 일: 2026년 12월 24일에서 열흘 뒤 날짜를 구합니다.

## 출력

```text
2027-01-03
```

## Python

```python
from datetime import date, timedelta

d = date(2026, 12, 24)
print(d + timedelta(days=10))
```

- 핵심: `print(d + timedelta(days=10))`

## JavaScript

```javascript
const d =
  Temporal.PlainDate.from("2026-12-24");
const later = d.add({ days: 10 });
console.log(later.toString());
```

- 핵심: `const later = d.add({ days: 10 });`
- 가릴 곳: `d.add({ days: 10 })`

## Kotlin

```kotlin
import java.time.LocalDate

fun main() {
    val d = LocalDate.of(2026, 12, 24)
    println(d.plusDays(10))
}
```

- 핵심: `println(d.plusDays(10))`
- 가릴 곳: `d.plusDays(10)`

## Go

```go
package main

import (
	"fmt"
	"time"
)

func main() {
	d := time.Date(
		2026, 12, 24, 0, 0, 0, 0, time.UTC)
	later := d.AddDate(0, 0, 10)
	fmt.Println(later.Format("2006-01-02"))
}
```

- 핵심: `later := d.AddDate(0, 0, 10)`
- 가릴 곳: `d.AddDate(0, 0, 10)`

## Dart

```dart
void main() {
  final d = DateTime.utc(2026, 12, 24);
  final later = d.add(Duration(days: 10));
  print(later.toString().substring(0, 10));
}
```

- 핵심: `final later = d.add(Duration(days: 10));`
- 가릴 곳: `d.add(Duration(days: 10))`

## 눈여겨볼 차이

- **Go의 날짜 모양:** `YYYY` 같은 기호 대신 2006년 1월 2일이라는 정해진 날짜로 모양을 적습니다.
- **JavaScript의 `Temporal`:** 새로 들어온 기능입니다. 오래된 환경에는 없어서 `Date`를 쓰는데, `Date`는 1월을 `0`으로 셉니다.
- **Kotlin은 자바의 날짜를 씁니다:** `LocalDate`는 자바에 있는 타입입니다. 안드로이드에서도 그대로 씁니다.
- **날짜만 있는 타입:** Go와 Dart는 날짜에 늘 시각이 붙습니다. 그래서 세계 표준시로 맞추고 날짜 부분만 보여 줍니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `d.plus(10)`
- 보기: `d + 10`
- 보기: `d.addDays(10)`

### 빈칸 Dart

- 보기: `d + Duration(days: 10)`
- 보기: `d.addDays(10)`
- 보기: `d.add(days: 10)`

### 출력 JavaScript

```javascript
const d = new Date(2026, 1, 1);
console.log(d.getMonth() + 1);
```

- 답: `2`
- 보기: `1`
- 보기: `0`
- 보기: `오류`
- 풀이: `Date`는 1월을 `0`으로 세므로 `1`은 2월입니다. 거기에 1을 더해 사람이 읽는 달로 바꿨습니다.
