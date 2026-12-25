# 맵

- 하는 일: 이름으로 값을 찾는 사전을 만들고, 있는지 없는지를 `ok`로 가립니다.
- 견줄 카드: dictionary, nullable, group, set

## 만들고 넣기

맵은 키로 값을 찾는 사전입니다. `map[string]int`는 문자열 키에 정수 값입니다. 대괄호 안이 키, 뒤가 값의 타입입니다.

```go
func main() {
	stock := map[string]int{
		"니켈": 30,
		"리튬": 12,
	}
	stock["구리"] = 50
	stock["니켈"] += 5
	delete(stock, "리튬")
	fmt.Println(stock["니켈"], len(stock))

	empty := make(map[string]int)
	fmt.Println(len(empty))
}
```

```text
35 2
0
```

여러 줄로 적을 때는 마지막 줄에도 쉼표를 붙입니다. 빼면 오류입니다. 빈 맵은 `make`로 만듭니다.

## 있는지 묻기

없는 키를 읽어도 오류가 나지 않습니다. 값 타입의 제로 값이 나옵니다. 그래서 0이 나왔을 때 정말 0인지, 없는 것인지 가려야 합니다.

두 번째 값 `ok`가 그것을 알려 줍니다. 4편에서 본 `if`의 앞머리 문장과 함께 씁니다.

```go
func main() {
	stock := map[string]int{"니켈": 0}
	fmt.Println(stock["석탄"])

	names := []string{"니켈", "석탄"}
	for _, name := range names {
		if n, ok := stock[name]; ok {
			fmt.Println(name, n, "톤")
		} else {
			fmt.Println(name, "자료 없음")
		}
	}
}
```

```text
0
니켈 0 톤
석탄 자료 없음
```

‘값과 `ok`’는 Go 곳곳에서 되풀이되는 모양입니다. 채널에서 받을 때와 타입을 확인할 때도 똑같이 씁니다.

## 순서대로 돌기

`range`로 돌면 키와 값이 나옵니다. 하지만 순서가 정해져 있지 않아 실행할 때마다 달라질 수 있습니다. 순서가 필요하면 키를 정렬해서 돕니다.

```go
import (
	"maps"
	"slices"
)

func main() {
	stock := map[string]int{
		"Ni": 30, "Cu": 50, "Li": 12,
	}
	total := 0
	for _, n := range stock {
		total += n
	}
	fmt.Println("합계", total)

	keys := slices.Sorted(maps.Keys(stock))
	for _, k := range keys {
		fmt.Println(k, stock[k])
	}
}
```

```text
합계 92
Cu 50
Li 12
Ni 30
```

합계처럼 순서와 상관없는 일은 그냥 돌아도 됩니다.

## 세고 묶기

없는 키가 제로 값에서 시작한다는 점을 살리면 세기와 묶기가 한 줄로 됩니다.

```go
func main() {
	from := []string{"호주", "칠레", "호주"}
	item := []string{"철", "리튬", "석탄"}

	count := map[string]int{}
	group := map[string][]string{}
	for i, c := range from {
		count[c]++
		group[c] = append(group[c], item[i])
	}
	fmt.Println(count["호주"])
	fmt.Println(group["호주"])
}
```

```text
2
[철 석탄]
```

처음 만난 나라의 개수는 0, 목록은 `nil`입니다. 둘 다 바로 더할 수 있습니다.

## 확인 문제

### 출력

```go
func main() {
	m := map[string]int{"니켈": 15}
	n, ok := m["리튬"]
	fmt.Println(n, ok)
}
```

- 답: `0 false`
- 보기: `nil false`
- 보기: `15 true`
- 보기: `오류`
- 풀이: 없는 키는 제로 값과 `false`를 줍니다.

### 고르기

- 물음: 맵을 `range`로 돌 때의 순서는?
- 답: 정해져 있지 않다
- 보기: 넣은 순서대로이다
- 보기: 키를 정렬한 순서이다
- 보기: 넣은 순서의 거꾸로이다
- 풀이: 순서가 필요하면 `slices.Sorted(maps.Keys(m))`로 키를 정렬해 씁니다.

### 출력

```go
func main() {
	c := map[string]int{}
	list := []string{"a", "b", "a"}
	for _, s := range list {
		c[s]++
	}
	fmt.Println(len(c), c["a"])
}
```

- 답: `2 2`
- 보기: `3 2`
- 보기: `2 1`
- 보기: `3 1`
- 풀이: 키는 `a`와 `b` 둘이고, `a`를 두 번 만났습니다.
