# 꾸러미와 마무리

- 하는 일: 코드를 꾸러미로 나누는 법을 알고, 함정을 짚고, 작은 프로그램을 완성합니다.
- 견줄 카드: private, generic, static, append, dictionary

## 꾸러미와 모듈

한 폴더에 있는 Go 파일들이 꾸러미 하나입니다. 같은 꾸러미의 파일끼리는 불러오지 않고도 서로의 함수를 씁니다.

모듈은 꾸러미를 모은 프로젝트 하나입니다. 빈 폴더에서 `go mod init ores`라고 적으면 `go.mod` 파일이 생기고, 모듈 이름이 `ores`가 됩니다. 그 안의 `price` 폴더는 `import "ores/price"`로 불러옵니다.

남이 만든 꾸러미는 `go get`으로 더합니다. 어떤 버전을 쓰는지는 `go.mod`에 적힙니다.

이름의 첫 글자가 대문자면 다른 꾸러미에서 보이고, 소문자면 안 보입니다. 함수, 타입, 필드가 모두 같습니다. `fmt.Println`의 `P`가 대문자인 까닭입니다.

```go
import "strings"

type Report struct {
	Title string
	rows  []string
}

func (r *Report) Add(row string) {
	r.rows = append(r.rows, row)
}

func (r *Report) Text() string {
	return r.Title + ": " +
		strings.Join(r.rows, ", ")
}

func main() {
	r := Report{Title: "재고"}
	r.Add("니켈")
	r.Add("리튬")
	fmt.Println(r.Text())
}
```

```text
재고: 니켈, 리튬
```

이 타입을 다른 꾸러미에서 쓰면 `Title`, `Add`, `Text`만 보입니다. `rows`는 `Add`로만 늘릴 수 있습니다.

## 제네릭 한 입

타입만 다르고 코드가 같은 함수는 대괄호로 타입 자리를 비워 둡니다. `T`에는 부를 때 넣은 값의 타입이 들어갑니다.

```go
type Rule[T any] func(T) bool

func pick[T any](s []T, f Rule[T]) []T {
	var out []T
	for _, x := range s {
		if f(x) {
			out = append(out, x)
		}
	}
	return out
}

func main() {
	big := func(n int) bool {
		return n > 100
	}
	fmt.Println(pick([]int{105, 98}, big))

	short := func(s string) bool {
		return len(s) == 2
	}
	names := []string{"Ni", "Coal", "Li"}
	fmt.Println(pick(names, short))
}
```

```text
[105]
[Ni Li]
```

`Rule[T]`는 `T`를 받아 참·거짓을 주는 함수에 붙인 이름입니다. `any`는 어떤 타입이든 된다는 조건입니다. 더하기를 하려면 `int | float64`처럼 되는 타입을 적습니다. 직접 만들기 전에 `slices`와 `maps`에 있는지 먼저 봅니다.

## 자주 빠지는 함정

첫째, 만들지 않은 맵에 넣으면 멈춥니다. 읽기는 되지만 넣기는 안 됩니다. 구조체 안의 맵에서 자주 겪습니다. `make`로 만든 뒤 씁니다.

```go
func main() {
	var stock map[string]int
	fmt.Println(stock["니켈"])
	stock["니켈"] = 30
}
```

```text
오류: assignment to entry in nil map
```

둘째, 잘라 낸 슬라이스는 원래 배열을 함께 씁니다. 따로 두려면 `slices.Clone`을 합니다.

셋째, 안쪽 중괄호에서 `:=`를 쓰면 새 변수가 생깁니다. 바깥 값은 바뀌지 않습니다. 특히 `err`에서 많이 놓칩니다.

```go
import "slices"

func main() {
	all := []int{105, 98, 110}
	top := slices.Clone(all[:1])
	top = append(top, 0)
	fmt.Println(all)

	total := 0
	for _, p := range all {
		total := total + p
		_ = total
	}
	fmt.Println(total)
}
```

```text
[105 98 110]
0
```

`Clone` 덕분에 `all`은 무사합니다. 합계는 안쪽에서 새로 만든 `total`에만 더해져 0으로 남았습니다. `total += p`로 고치면 됩니다.

## 작은 프로그램 완성하기

지금까지 배운 것을 모읍니다. 한 줄에 하나씩 적힌 재고를 읽어, 품목별로 더하고, 잘못된 줄은 건너뛰며 알립니다. 구조체 없이 맵과 오류만으로 충분합니다.

```go
import (
	"maps"
	"slices"
	"strconv"
	"strings"
)

func main() {
	text := "Ni,30\nLi,12\nCu,?\nNi,5"
	sum := map[string]int{}
	rows := strings.Split(text, "\n")
	for _, row := range rows {
		name, s, _ := strings.Cut(row, ",")
		n, err := strconv.Atoi(s)
		if err != nil {
			fmt.Println("건너뜀:", row)
			continue
		}
		sum[name] += n
	}
	keys := slices.Sorted(maps.Keys(sum))
	for _, k := range keys {
		fmt.Println(k, sum[k])
	}
}
```

```text
건너뜀: Cu,?
Li 12
Ni 35
```

`strings.Cut`은 쉼표에서 한 번만 끊어 앞과 뒤를 줍니다. 셋째 결과는 쉼표를 찾았는지입니다. 쉼표가 없으면 뒤가 빈 글이라 `Atoi`가 실패하므로 여기서는 버려도 됩니다.

다음 걸음으로 이 프로그램에 `os.ReadFile`을 붙여 진짜 파일을 읽어 보거나, 결과를 구조체로 바꿔 정렬해 봅니다. 여기까지 왔으면 표준 라이브러리 문서도 읽을 수 있습니다.

## 확인 문제

### 고르기

- 물음: 다른 꾸러미에서 부를 수 있는 함수 이름은?
- 답: `Total`
- 보기: `total`
- 보기: `_Total`
- 보기: `toTal`
- 풀이: 첫 글자가 대문자여야 밖에서 보입니다.

### 출력

```go
func main() {
	n := 1
	if n == 1 {
		n := 5
		n++
	}
	fmt.Println(n)
}
```

- 답: `1`
- 보기: `6`
- 보기: `5`
- 보기: `2`
- 풀이: 안쪽의 `n := 5`는 새 변수입니다. 바깥의 `n`은 그대로 1입니다.

### 출력

```go
type Log struct{ days map[string]int }

func main() {
	var l Log
	l.days["월"] = 1
	fmt.Println(len(l.days))
}
```

- 답: `오류`
- 보기: `1`
- 보기: `0`
- 보기: `nil`
- 풀이: 필드 `days`가 `nil` 맵입니다. `make`로 만들어 넣은 뒤 써야 합니다.
