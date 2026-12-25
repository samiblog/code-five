# 배열과 슬라이스

- 하는 일: 목록을 만들고 늘리고 자르며, 같은 배열을 나눠 쓰는 문제를 피합니다.
- 견줄 카드: append, slice, filter, sort, remove-item

## 배열과 슬라이스

배열은 길이가 정해진 목록입니다. `[3]int`는 정수 셋이고, 늘릴 수 없습니다. 실제로는 거의 늘 슬라이스 `[]int`를 씁니다. 대괄호 안이 비어 있습니다.

```go
func main() {
	var days [3]int
	days[0] = 105
	fmt.Println(days, len(days))

	prices := []int{105, 98}
	prices[1] = 99
	fmt.Println(prices, len(prices))
	fmt.Println(prices[len(prices)-1])
}
```

```text
[105 0 0] 3
[105 99] 2
99
```

번호는 0부터입니다. 마지막은 길이에서 1을 뺀 자리입니다. 없는 자리를 읽으면 실행 중에 멈춥니다.

## append로 늘리기

`append`는 끝에 값을 더한 슬라이스를 돌려줍니다. 결과를 꼭 다시 담습니다.

```go
func main() {
	var high []int
	for _, p := range []int{105, 98, 110} {
		if p > 100 {
			high = append(high, p)
		}
	}
	fmt.Println(high, len(high))

	more := []int{120, 130}
	high = append(high, more...)
	fmt.Println(high)
}
```

```text
[105 110] 2
[105 110 120 130]
```

`var high []int`는 아직 아무것도 없는 `nil` 슬라이스입니다. 길이는 0이고, 바로 `append`할 수 있습니다. 다른 슬라이스를 붙일 때는 뒤에 점 세 개를 적습니다.

골라내는 함수가 따로 없으니, 이렇게 돌면서 모으는 것이 Go의 정해진 꼴입니다.

## 자르기와 나눠 쓰기

`prices[1:3]`은 1번부터 3번 앞까지입니다. 여기서 꼭 알아야 할 것이 있습니다. 슬라이스는 값을 직접 담지 않고, 뒤에 있는 배열의 한 구간을 가리킵니다. 잘라 내도 배열은 그대로 함께 씁니다.

```go
func main() {
	prices := []int{105, 98, 110, 102}
	part := prices[1:3]
	part[0] = 0
	fmt.Println(prices)

	part = append(part, 999)
	fmt.Println(prices)
}
```

```text
[105 0 110 102]
[105 0 110 999]
```

`part`를 고쳤는데 `prices`가 바뀌었습니다. `append`도 뒤에 자리가 남아 있으면 그 자리를 덮어씁니다. 자리가 없을 때만 새 배열로 옮깁니다.

## 안전하게 복사하기

따로 두고 싶으면 `slices.Clone`으로 복사합니다. 정렬처럼 그 자리에서 바꾸는 함수를 쓰기 전에도 마찬가지입니다.

```go
import "slices"

func main() {
	prices := []int{105, 98, 110}
	sorted := slices.Clone(prices)
	slices.Sort(sorted)
	fmt.Println(sorted)
	fmt.Println(prices)

	fmt.Println(slices.Max(prices))
	fmt.Println(slices.Contains(prices, 98))
}
```

```text
[98 105 110]
[105 98 110]
110
true
```

`slices` 꾸러미에는 정렬, 찾기, 가장 큰 값 같은 함수가 모여 있습니다. 함수에 슬라이스를 넘길 때도 같은 배열을 보므로, 안에서 값을 고치면 밖에서도 바뀝니다.

## 확인 문제

### 출력

```go
func main() {
	a := []int{1, 2, 3}
	b := a[:2]
	b[0] = 9
	fmt.Println(a[0])
}
```

- 답: `9`
- 보기: `1`
- 보기: `2`
- 보기: `오류`
- 풀이: `b`는 `a`와 같은 배열을 봅니다. `b[0]`을 바꾸면 `a[0]`도 바뀝니다.

### 고르기

- 물음: `append(names, "구리")`의 결과를 다시 담아야 하는 까닭은?
- 답: 새 길이와 자리가 결과에 들어 있어서
- 보기: `append`가 언제나 배열을 새로 만들어서
- 보기: `names`가 상수로 바뀌어서
- 보기: 담지 않으면 순서가 섞여서
- 풀이: 자리가 남으면 같은 배열에, 모자라면 새 배열에 적습니다. 어느 쪽이든 새 길이는 결과에만 있습니다.

### 출력

```go
func main() {
	var list []string
	list = append(list, "니켈")
	fmt.Println(len(list))
}
```

- 답: `1`
- 보기: `0`
- 보기: `2`
- 보기: `오류`
- 풀이: `nil` 슬라이스에도 바로 더할 수 있습니다.
