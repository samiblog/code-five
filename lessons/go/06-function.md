# 함수

- 하는 일: 값을 받고 돌려주는 함수를 만들고, 결과 둘과 `defer`를 씁니다.
- 견줄 카드: function, two-results, varargs, function-value, cleanup

## 받고 돌려주기

`func` 뒤에 이름, 괄호 안에 받는 값, 괄호 뒤에 돌려주는 타입을 적습니다. 타입은 이름 뒤에 옵니다.

```go
func cost(price, tons int) int {
	return price * tons
}

func hello(name string) {
	fmt.Println(name, "보고")
}

func main() {
	hello("니켈")
	fmt.Println(cost(15, 30))
}
```

```text
니켈 보고
450
```

이어진 인자의 타입이 같으면 끝에 한 번만 적습니다. 돌려줄 것이 없으면 괄호 뒤를 비웁니다.

인자는 빠짐없이, 적은 차례대로 넘겨야 합니다. 받은 값은 복사본이라 함수 안에서 바꿔도 부른 쪽의 변수는 그대로입니다.

## 결과 둘

Go의 함수는 값을 여러 개 돌려줄 수 있습니다. 괄호로 묶어 타입을 적고, 받을 때도 차례대로 받습니다.

```go
func split(total, size int) (int, int) {
	return total / size, total % size
}

func main() {
	ships, rest := split(170, 50)
	fmt.Println(ships, "척", rest, "톤")

	ships, _ = split(100, 50)
	fmt.Println(ships, "척")
}
```

```text
3 척 20 톤
2 척
```

필요 없는 쪽은 `_`로 버립니다. 이 기능은 ‘결과와 오류’를 함께 돌려줄 때 가장 많이 씁니다. 13편에서 자세히 봅니다.

## 함수도 값입니다

함수를 변수에 담거나 다른 함수에 넘길 수 있습니다. 이름 없는 함수는 `func(…) … { }`로 그 자리에 적습니다.

```go
func each(prices []int, f func(int) int) {
	for _, p := range prices {
		fmt.Print(f(p), " ")
	}
	fmt.Println()
}

func main() {
	fee := 3
	add := func(p int) int {
		return p + fee
	}
	each([]int{15, 9}, add)
	fee = 10
	each([]int{15, 9}, add)
}
```

```text
18 12 
25 19 
```

`f func(int) int`는 정수를 받아 정수를 돌려주는 함수라는 뜻입니다. 안쪽 함수는 바깥 변수 `fee`를 계속 볼 수 있습니다. `fee`를 바꾸자 결과도 달라졌습니다.

## 끝날 때 할 일, defer

`defer`를 붙이면 그 부르기를 함수가 끝날 때로 미룹니다. 어디서 `return`하든 실행됩니다.

```go
func load(ok bool) {
	fmt.Println("열기")
	defer fmt.Println("닫기")
	if !ok {
		fmt.Println("중간에 그만")
		return
	}
	fmt.Println("읽기")
}

func main() {
	load(true)
	load(false)
}
```

```text
열기
읽기
닫기
열기
중간에 그만
닫기
```

파일을 열었으면 닫아야 합니다. 여는 줄 바로 아래에 닫는 줄을 `defer`로 적어 두면 잊지 않습니다. 여러 개면 나중에 적은 것부터 실행됩니다.

## 확인 문제

### 출력

```go
func change(n int) {
	n = 99
}

func main() {
	n := 5
	change(n)
	fmt.Println(n)
}
```

- 답: `5`
- 보기: `99`
- 보기: `0`
- 보기: `오류`
- 풀이: 함수는 복사본을 받습니다. 안에서 바꿔도 바깥의 `n`은 그대로입니다.

### 출력

```go
func work() {
	defer fmt.Print("C")
	defer fmt.Print("B")
	fmt.Print("A")
}

func main() {
	work()
}
```

- 답: `ABC`
- 보기: `ACB`
- 보기: `CBA`
- 보기: `BCA`
- 풀이: `A`가 먼저 나오고, 미뤄 둔 것은 나중에 적은 `B`부터 실행됩니다.

### 고르기

- 물음: `func f(a, b int) (int, bool)`이 돌려주는 것은?
- 답: 정수 하나와 참·거짓 하나
- 보기: 정수 둘과 참·거짓 하나
- 보기: 정수나 참·거짓 가운데 하나
- 보기: 두 값이 든 목록 하나
- 풀이: 뒤쪽 괄호가 돌려주는 타입입니다. 앞쪽 괄호는 받는 값입니다.
