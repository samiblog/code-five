# 파일에 쓰고 읽기

- 번호: 84
- 주제: 핵심 라이브러리
- 하는 일: 임시 폴더에 두 줄을 적고, 다시 읽어 한 줄씩 출력합니다.

## 출력

```text
니켈
리튬
```

## Python

```python
import tempfile
from pathlib import Path

path = Path(tempfile.mkdtemp()) / "a.txt"
path.write_text("니켈\n리튬", "utf-8")
text = path.read_text("utf-8")
for line in text.splitlines():
    print(line)
```

- 핵심: `text = path.read_text("utf-8")`

### 자세히

- **읽는 법:** `Path(...) / "a.txt"`의 빗금은 나누기가 아니라 경로를 잇는 기호입니다. `write_text`는 파일을 새로 쓰고, `read_text`는 통째로 읽어 글로 돌려줍니다.
- **덮어씁니다:** `write_text`는 이미 있던 내용을 지웁니다. 덧붙이려면 `path.open("a", encoding="utf-8")`로 엽니다.
- **한 줄씩 읽기:** `with path.open(encoding="utf-8") as f:` 안에서 `for line in f:`로 돕니다. 줄 끝에 `\n`이 붙어 있어 `rstrip()`으로 뗍니다. `with`가 끝나면 파일이 닫힙니다.
- **경로 다루기:** `path.name`은 파일 이름, `path.suffix`는 확장자, `path.parent`는 폴더입니다. `path.exists()`로 있는지 보고, `folder.glob("*.csv")`로 파일을 찾습니다.
- **표 자료는:** 쉼표로 나눈 파일은 직접 `split`하지 않고 `csv` 모듈로 읽습니다. 값 안에 쉼표가 있어도 맞게 나눕니다.

```python
import tempfile
from pathlib import Path

with tempfile.TemporaryDirectory() as d:
    path = Path(d) / "a.txt"
    path.write_text("니켈\n", "utf-8")
    add = path.open("a", encoding="utf-8")
    with add as f:
        f.write("리튬\n")
    with path.open(encoding="utf-8") as f:
        for line in f:
            print(line.rstrip())
    print(path.name, path.suffix)
```

```text
니켈
리튬
a.txt .txt
```

## JavaScript

```javascript
import fs from "node:fs";
import os from "node:os";

const tmp = os.tmpdir() + "/a-";
const path = fs.mkdtempSync(tmp) + "/a.txt";
fs.writeFileSync(path, "니켈\n리튬");
const text = fs.readFileSync(path, "utf8");
for (const line of text.split("\n")) {
  console.log(line);
}
```

- 핵심: `const text = fs.readFileSync(path, "utf8");`
- 가릴 곳: `readFileSync(path, "utf8")`

### 자세히

- **읽는 법:** `node:fs`는 파일, `node:os`는 컴퓨터 정보를 다루는 모듈입니다. `writeFileSync(path, 글)`이 쓰고, `readFileSync(path, "utf8")`이 글로 읽습니다. `mkdtempSync`는 겹치지 않는 임시 폴더를 만듭니다.
- **덮어씁니다:** `writeFileSync`는 있던 내용을 지우고 새로 씁니다. 뒤에 붙이려면 `appendFileSync`를 쓰고, 줄바꿈 `\n`도 직접 넣습니다.
- **없는 파일:** 읽을 때 오류가 던져지고, `e.code`가 `"ENOENT"`입니다. 이 값으로 파일이 없어서인지 구별합니다.
- **기다리는 짝:** `node:fs/promises`에는 `Sync`가 없는 `readFile`, `writeFile`이 있어 `await`로 씁니다.
- **브라우저에는 없습니다:** 웹 페이지의 코드는 이 모듈로 컴퓨터의 파일을 읽을 수 없습니다.

```javascript
import fs from "node:fs";

try {
  fs.readFileSync("없는파일.txt", "utf8");
} catch (e) {
  console.log(e.code);
}
console.log(fs.existsSync("없는파일.txt"));
```

```text
ENOENT
false
```

## Kotlin

```kotlin
import kotlin.io.path.createTempFile

fun main() {
    val file = createTempFile().toFile()
    file.writeText("니켈\n리튬")
    for (line in file.readLines()) {
        println(line)
    }
    file.delete()
}
```

- 핵심: `for (line in file.readLines()) {`
- 가릴 곳: `readLines()`

### 자세히

- **읽는 법:** `writeText`는 글을 파일에 씁니다. 이미 내용이 있으면 지우고 새로 씁니다. `readLines()`는 줄마다 나눈 문자열 목록을 주며, 줄바꿈 글자는 빠져 있습니다. `createTempFile().toFile()`은 연습용 임시 파일을 만든 것입니다.
- **정해진 파일 열기:** `import java.io.File`을 적고 `File("prices.csv")`로 가리킵니다. 이것만으로는 파일이 생기지 않습니다. 있는지는 `exists()`로 봅니다.
- **뒤에 덧붙이기:** `appendText("구리\n")`를 씁니다. 줄바꿈은 직접 적어야 합니다. 통째로 한 문자열로 읽을 때는 `readText()`입니다.
- **아주 큰 파일은 한 줄씩:** `file.useLines { lines -> … }`는 줄을 하나씩 읽고, 끝나면 저절로 닫습니다.
- **글자 방식:** 따로 적지 않으면 읽을 때도 쓸 때도 UTF-8입니다.

```kotlin
import kotlin.io.path.createTempFile

fun main() {
    val file = createTempFile().toFile()
    file.writeText("니켈,15\n")
    file.appendText("리튬,9\n")
    val sum = file.useLines { lines ->
        lines.sumOf {
            it.substringAfter(",").toInt()
        }
    }
    println(sum)
    file.delete()
    println(file.exists())
}
```

```text
24
false
```

## Go

```go
package main

import (
	"fmt"
	"os"
	"strings"
)

func main() {
	dir, _ := os.MkdirTemp("", "a")
	defer os.RemoveAll(dir)
	path := dir + "/a.txt"
	body := []byte("니켈\n리튬")
	os.WriteFile(path, body, 0o644)
	data, err := os.ReadFile(path)
	if err != nil {
		panic(err)
	}
	text := string(data)
	for _, s := range strings.Fields(text) {
		fmt.Println(s)
	}
}
```

- 핵심: `data, err := os.ReadFile(path)`
- 가릴 곳: `ReadFile`

### 자세히

- **읽는 법:** `os.WriteFile`은 바이트 목록을 통째로 적습니다. `0o644`는 새로 만들 파일의 권한으로, 주인은 읽고 쓰고 다른 사람은 읽기만 한다는 뜻입니다. `os.ReadFile`은 내용과 오류를 주고, `string(data)`로 글로 바꿉니다.
- **있던 내용은 지워집니다:** `WriteFile`은 이미 있으면 내용을 비우고 새로 적습니다. 뒤에 이어 적으려면 `os.OpenFile`에 `os.O_APPEND`를 넘깁니다.
- **없는 파일인지 알기:** `errors.Is(err, os.ErrNotExist)`로 묻습니다. 없으면 새로 만들고, 다른 오류면 알리는 식으로 나눕니다.
- **한 줄씩 읽기:** `os.Open`으로 열고 `defer f.Close()`를 적은 뒤, `bufio.NewScanner(f)`를 만들어 `for sc.Scan()`으로 돕니다. 한 줄은 `sc.Text()`입니다. 끝난 뒤 `sc.Err()`도 봅니다. 아주 긴 줄에서는 멈출 수 있습니다.
- **나누는 함수 고르기:** 카드의 `Fields`는 빈칸에서도 끊습니다. 줄 안에 빈칸이 있으면 `strings.Split(text, "\n")`으로 줄마다 나눕니다. 경로는 `filepath.Join`으로 잇습니다.

```go
import (
	"bufio"
	"errors"
	"os"
	"strings"
)

func main() {
	_, err := os.ReadFile("없는파일.txt")
	none := errors.Is(err, os.ErrNotExist)
	fmt.Println(none)

	r := strings.NewReader("니켈 15\n리튬")
	sc := bufio.NewScanner(r)
	for sc.Scan() {
		fmt.Println("줄:", sc.Text())
	}
}
```

```text
true
줄: 니켈 15
줄: 리튬
```

## Dart

```dart
import "dart:io";

void main() {
  final tmp = Directory.systemTemp;
  final dir = tmp.createTempSync();
  final file = File("${dir.path}/a.txt");
  file.writeAsStringSync("니켈\n리튬");
  final lines = file.readAsLinesSync();
  lines.forEach(print);
  dir.deleteSync(recursive: true);
}
```

- 핵심: `final lines = file.readAsLinesSync();`
- 가릴 곳: `readAsLinesSync()`

### 자세히

- **읽는 법:** `dart:io`가 파일 도구입니다. `File(경로)`는 파일을 가리키는 객체일 뿐, 아직 열지 않습니다. `writeAsStringSync`가 쓰고 `readAsLinesSync`가 줄 목록으로 읽습니다. 파일을 여닫는 일은 메서드가 알아서 합니다.
- **통째로 읽기:** 줄로 나누지 않으려면 `readAsStringSync()`입니다. 둘 다 UTF-8로 읽습니다.
- **덧붙이기:** 쓰면 원래 내용이 지워집니다. 뒤에 더하려면 `mode: FileMode.append`를 넘깁니다.
- **없을 수 있는 파일:** `existsSync()`로 보거나 `PathNotFoundException`을 잡습니다.
- **기다리는 짝:** `Sync`를 뗀 `readAsLines()`는 `Future`를 줍니다. 앱에서는 화면이 멈추지 않게 `await`와 함께 이쪽을 씁니다. 웹에서는 `dart:io`를 쓸 수 없습니다.

```dart
import "dart:io";

void main() async {
  final dir = await Directory.systemTemp
      .createTemp();
  final file = File("${dir.path}/log.txt");
  await file.writeAsString("니켈\n");
  await file.writeAsString(
    "리튬\n",
    mode: FileMode.append,
  );
  print(await file.readAsLines());
  await dir.delete(recursive: true);
  print(await file.exists());
}
```

```text
[니켈, 리튬]
false
```

## 눈여겨볼 차이

- **한글과 인코딩:** Python 3.15부터는 적지 않아도 UTF-8이지만, 그전 윈도우에서는 달랐습니다. `"utf-8"`을 적어 두면 안전합니다.
- **JavaScript의 `"utf8"`:** 빼면 글이 아니라 바이트 덩어리를 돌려줍니다.
- **`Sync`:** JavaScript와 Dart에서 이름에 `Sync`가 붙으면 다 읽을 때까지 멈춰 기다립니다. 서버에서는 `await`로 기다리는 쪽을 씁니다.
- **큰 파일:** 이 방법은 파일을 통째로 읽습니다. 아주 크면 한 줄씩 읽는 방법을 씁니다.

## 퀴즈

### 빈칸 Kotlin

- 보기: `readLine()`
- 보기: `lines()`
- 보기: `readText()`

### 빈칸 Go

- 보기: `Open`
- 보기: `ReadAll`
- 보기: `Read`

### 출력 Python

```python
import tempfile
from pathlib import Path

path = Path(tempfile.mkdtemp()) / "a.txt"
path.write_text("A")
path.write_text("B")
print(path.read_text())
```

- 답: `B`
- 보기: `AB`
- 보기: `A`
- 보기: `오류`
- 풀이: `write_text`는 이어 적지 않고, 있던 내용을 지우고 새로 적습니다.
