# 되풀이하기

- 하는 일: `for` 하나로 횟수, 조건, 목록을 도는 세 가지 반복을 씁니다.
- 견줄 카드: count-loop, indexed-loop, while-loop, labeled-break, sum

## 횟수만큼

Go의 반복은 `for` 하나뿐입니다. 뒤에 무엇을 적느냐에 따라 모양이 달라집니다. 가장 쉬운 것은 `range`에 숫자를 주는 것입니다.

```go
func main() {
	for i := range 3 {
		fmt.Println("번호", i)
	}

	for n := 10; n > 0; n -= 5 {
		fmt.Println("남은 날", n)
	}
}
```

```text
번호 0
번호 1
번호 2
남은 날 10
남은 날 5
```

`range 3`은 0부터 2까지입니다. 거꾸로 세거나 건너뛸 때는 세 칸짜리 꼴을 씁니다. 시작, 계속할 조건, 한 바퀴 뒤에 할 일을 쌍반점으로 나눕니다.

## 조건이 맞는 동안

조건만 적으면 참인 동안 계속 돕니다. 몇 번 돌지 미리 모를 때 씁니다.

```go
func main() {
	stock := 100
	days := 0
	for stock >= 30 {
		stock -= 30
		days++
	}
	fmt.Println(days, "일 뒤", stock, "톤")
}
```

```text
3 일 뒤 10 톤
```

`days++`는 1을 더하는 문장입니다. 조건에 쓰는 값을 안에서 바꾸지 않으면 영영 끝나지 않습니다.

## 목록 돌기

목록에 `range`를 쓰면 번호와 값이 함께 나옵니다. 목록은 `[]int{105, 98, 110}`처럼 만듭니다. 자세한 것은 7편에서 배웁니다.

```go
func main() {
	prices := []int{105, 98, 110}
	total := 0
	for i, p := range prices {
		fmt.Println(i, p)
		total += p
	}
	fmt.Println("합계", total)

	for _, p := range prices {
		fmt.Print(p, " ")
	}
	fmt.Println()
}
```

```text
0 105
1 98
2 110
합계 313
105 98 110 
```

번호가 필요 없으면 `_`로 버립니다. 쓰지 않는 변수는 오류이기 때문입니다. 하나만 받으면 값이 아니라 번호가 나오니 조심합니다.

`Print`는 줄을 바꾸지 않습니다.

## 건너뛰고 멈추기

`continue`는 이번 바퀴를 건너뛰고 다음으로 갑니다. `break`는 반복을 끝냅니다.

```go
func main() {
	prices := []int{105, -1, 98, 0, 110}
	for _, p := range prices {
		if p < 0 {
			continue
		}
		if p == 0 {
			fmt.Println("자료 끝")
			break
		}
		fmt.Println(p)
	}
}
```

```text
105
98
자료 끝
```

`for { … }`처럼 조건을 아예 비우면 끝없이 돕니다. 안에서 `break`나 `return`으로 나옵니다.

## 확인 문제

### 출력

```go
func main() {
	total := 0
	for i := range 4 {
		total += i
	}
	fmt.Println(total)
}
```

- 답: `6`
- 보기: `10`
- 보기: `4`
- 보기: `3`
- 풀이: `i`는 0, 1, 2, 3입니다. 모두 더하면 6입니다.

### 출력

```go
func main() {
	total := 0
	for p := range []int{100, 200} {
		total += p
	}
	fmt.Println(total)
}
```

- 답: `1`
- 보기: `300`
- 보기: `3`
- 보기: `오류`
- 풀이: 하나만 받으면 값이 아니라 번호입니다. 0과 1을 더해 1입니다.

### 고르기

- 물음: 조건이 참인 동안 도는 반복은 어떻게 적나?
- 답: `for stock > 0 { … }`
- 보기: `while stock > 0 { … }`
- 보기: `loop stock > 0 { … }`
- 보기: `for range stock > 0 { … }`
- 풀이: Go에는 `while`이 없습니다. `for` 뒤에 조건만 적습니다.
