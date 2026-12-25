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

### 자세히

- **읽는 법:** `date(2026, 12, 24)`는 연, 월, 일입니다. `timedelta(days=10)`은 열흘이라는 길이이고, 날짜에 더하면 새 날짜가 됩니다. 달과 해가 넘어가는 것은 알아서 합니다.
- **날짜끼리 빼기:** 결과는 `timedelta`이고 `.days`로 날 수를 읽습니다. 앞뒤는 `<`로 견줍니다.
- **글과 바꾸기:** `date.fromisoformat("2026-12-24")`로 읽고, `d.strftime("%Y.%m.%d")`로 적습니다. 다른 모양의 글은 `datetime.strptime(글, 모양)`으로 읽습니다.
- **한 달 뒤:** `timedelta`에는 달이 없습니다. 달마다 날 수가 다르기 때문입니다. 이달 첫날은 `d.replace(day=1)`로 구합니다.
- **시각과 시간대:** 시각까지 필요하면 `datetime`을 씁니다. 시간대는 `zoneinfo`의 `ZoneInfo("Asia/Seoul")`을 붙입니다.

```python
from datetime import date

d = date.fromisoformat("2026-12-24")
end = date(2026, 12, 31)
print((end - d).days, d < end)
print(d.strftime("%Y.%m.%d"))
print("월화수목금토일"[d.weekday()])
print(d.replace(day=1))
```

```text
7 True
2026.12.24
목
2026-12-01
```

## JavaScript

```javascript
const d =
  Temporal.PlainDate.from("2026-12-24");
const later = d.add({ days: 10 });
console.log(later.toString());
```

- 핵심: `const later = d.add({ days: 10 });`
- 가릴 곳: `d.add({ days: 10 })`

### 자세히

- **읽는 법:** `Temporal.PlainDate`는 시각 없이 날짜만 담는 타입입니다. `from`이 글을 날짜로 바꾸고, `add({ days: 10 })`이 열흘 뒤의 새 날짜를 돌려줍니다. `d`는 그대로입니다.
- **빼기와 견주기:** `subtract({ months: 1 })`로 한 달 전을 구하고, `a.until(b).days`로 며칠 사이인지 봅니다. `Temporal.PlainDate.compare(a, b)`는 앞이면 `-1`입니다.
- **필드:** `year`, `month`, `day`로 꺼냅니다. `month`는 1월이 `1`입니다. `dayOfWeek`는 월요일이 `1`입니다.
- **달 끝:** 1월 31일에 한 달을 더하면 2월의 마지막 날로 맞춰집니다.
- **어디서 되나:** Node는 26부터 바로 쓸 수 있습니다. 브라우저에서 쓸 때는 지원하는지 먼저 확인합니다.

```javascript
const PD = Temporal.PlainDate;
const a = PD.from("2026-12-24");
const b = PD.from("2027-01-03");
console.log(a.until(b).days, a.dayOfWeek);
const end = PD.from("2026-01-31");
const next = end.add({ months: 1 });
console.log(next.toString());
console.log(PD.compare(a, b));
```

```text
10 4
2026-02-28
-1
```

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

### 자세히

- **읽는 법:** `LocalDate.of(2026, 12, 24)`는 연, 월, 일로 날짜를 만듭니다. `plusDays(10)`은 열흘 뒤의 새 날짜를 돌려주고 `d`는 그대로 둡니다. 달과 해가 넘어가는 것은 알아서 맞춥니다.
- **더하고 빼기:** `plusMonths(1)`, `minusYears(1)` 등이 있습니다. 1월 31일에 한 달을 더하면 2월의 마지막 날이 됩니다.
- **사이의 날수:** `ChronoUnit.DAYS.between(a, b)`가 `a`에서 `b`까지 며칠인지 줍니다. 앞뒤는 `a < b`로 바로 견줍니다.
- **글에서 읽고 글로 쓰기:** `LocalDate.parse("2026-12-24")`는 연-월-일 모양을 읽습니다. 다른 모양은 `DateTimeFormatter.ofPattern("yyyy.MM.dd")`로 정합니다. `MM`은 달이고, 소문자 `mm`은 분입니다.
- **오늘:** `LocalDate.now()`입니다.

```kotlin
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

fun main() {
    val a = LocalDate.parse("2027-01-31")
    val b = a.plusMonths(1)
    println(b)
    println(ChronoUnit.DAYS.between(a, b))
    val f = DateTimeFormatter
        .ofPattern("yyyy.MM.dd")
    println(b.format(f))
    println(b.dayOfWeek)
}
```

```text
2027-02-28
28
2027.02.28
SUNDAY
```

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

### 자세히

- **읽는 법:** `time.Date`는 해, 달, 날, 시, 분, 초, 나노초, 시간대를 차례로 받습니다. `AddDate(0, 0, 10)`은 더할 해, 달, 날입니다. 음수를 넣으면 앞 날짜로 갑니다. 원래 `d`는 바뀌지 않습니다.
- **모양 외우기:** `2006-01-02 15:04:05`가 기준입니다. 달 1, 날 2, 시 3(15), 분 4, 초 5, 해 6으로 이어진다고 외우면 쉽습니다. 날짜만 필요하면 `time.DateOnly`라는 상수를 써도 됩니다.
- **글에서 읽기:** `time.Parse("2006-01-02", "2026-12-24")`가 날짜와 오류를 돌려줍니다. 앞이 모양, 뒤가 읽을 글입니다.
- **날수 세기:** `b.Sub(a)`는 두 시각의 차이를 `Duration`으로 줍니다. `.Hours() / 24`로 날수를 구합니다. 앞뒤는 `Before`, `After`로 묻습니다.
- **달을 더할 때:** 1월 31일에 한 달을 더하면 2월 31일이 없어서 3월 3일로 넘어갑니다. 달의 끝 날을 다룰 때 조심합니다.

```go
import "time"

func main() {
	day := time.DateOnly
	a, _ := time.Parse(day, "2026-12-24")
	b, _ := time.Parse(day, "2027-01-03")
	fmt.Println(b.Sub(a).Hours() / 24)
	fmt.Println(a.Before(b))

	end, _ := time.Parse(day, "2026-01-31")
	next := end.AddDate(0, 1, 0)
	fmt.Println(next.Format(day))
}
```

```text
10
true
2026-03-03
```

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

### 자세히

- **읽는 법:** `DateTime.utc(2026, 12, 24)`는 세계 표준시로 그날 0시입니다. `Duration(days: 10)`은 열흘이라는 길이이고, `add`는 더한 새 날짜를 돌려줍니다.
- **나눠 읽기:** `d.year`, `d.month`, `d.day`로 꺼냅니다. `d.weekday`는 월요일이 1, 일요일이 7입니다.
- **두 날짜 사이:** `b.difference(a).inDays`가 며칠 차이인지 줍니다. 앞뒤는 `isBefore`와 `isAfter`로 봅니다.
- **한 달 더하기:** `Duration`에는 달이 없습니다. `DateTime.utc(d.year, d.month + 1, d.day)`로 새로 만듭니다. 13월은 다음 해 1월로 넘어가고, 2월 31일처럼 없는 날은 3월로 밀립니다.
- **글에서 읽기:** `DateTime.parse("2026-12-24")`가 됩니다. 이때는 컴퓨터가 있는 곳의 시각으로 읽습니다.

```dart
void main() {
  final a = DateTime.utc(2026, 12, 24);
  final b = DateTime.utc(2027, 1, 3);
  print(b.difference(a).inDays);
  print(a.weekday);
  final next = DateTime.utc(
    a.year, a.month + 1, a.day);
  print("${next.year}-${next.month}");
}
```

```text
10
4
2027-1
```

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
