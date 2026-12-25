# 포인터

- 하는 일: 값이 복사되는 때를 알고, 포인터로 원본을 고칩니다.
- 견줄 카드: copy-with, method-state, nullable

## 대입은 복사입니다

Go에서 `b := a`는 값을 복사합니다. 함수에 넘길 때도 복사됩니다. 그래서 받은 쪽이 바꿔도 원본은 그대로입니다.

```go
func raise(price int) {
	price += 10
	fmt.Println("안", price)
}

func main() {
	a := 100
	b := a
	b = 50
	raise(a)
	fmt.Println("밖", a, b)
}
```

```text
안 110
밖 100 50
```

안심이 되는 규칙입니다. 하지만 함수가 원본을 고쳐야 할 때도 있습니다. 그때 값 대신 값이 있는 자리를 넘깁니다. 이 자리를 담는 것이 포인터입니다.

## 주소를 얻고 따라가기

`&a`는 `a`가 있는 자리, 곧 주소입니다. `*p`는 그 주소를 따라가 만나는 값입니다. `*int`는 정수를 가리키는 포인터 타입입니다.

```go
func raise(p *int) {
	*p += 10
}

func main() {
	price := 100
	p := &price
	fmt.Println(*p)

	*p = 105
	fmt.Println(price)

	raise(&price)
	fmt.Println(price)
}
```

```text
100
105
115
```

별표가 두 군데서 쓰입니다. 타입 앞의 `*int`는 ‘정수를 가리키는 것’, 변수 앞의 `*p`는 ‘`p`가 가리키는 값’입니다.

부르는 줄에 `&price`라고 적혀 있으면, 이 함수가 값을 바꿀 수 있다는 것이 바로 보입니다.

## 비어 있는 포인터

아무것도 가리키지 않는 포인터는 `nil`입니다. 포인터의 제로 값이기도 합니다. `nil`을 따라가면 프로그램이 멈춥니다. 컴파일러가 막아 주지 않습니다.

```go
func show(p *int) {
	if p == nil {
		fmt.Println("자료 없음")
		return
	}
	fmt.Println(*p, "달러")
}

func main() {
	price := 0
	show(&price)
	show(nil)
}
```

```text
0 달러
자료 없음
```

이 성질을 살려 ‘0’과 ‘없음’을 나누는 데도 씁니다. 다만 확인을 빼먹으면 멈추므로, 간단한 곳에서는 `ok`를 함께 돌려주는 편이 낫습니다.

아래는 확인하지 않은 경우입니다.

```go
func main() {
	var p *int
	fmt.Println(*p)
}
```

```text
오류: nil pointer dereference
```

## 복사되지 않는 것처럼 보이는 것

슬라이스와 맵은 넘기면 함께 바뀝니다. 규칙이 다른 것이 아닙니다. 슬라이스는 뒤의 배열을, 맵은 뒤의 자료를 가리키는 작은 값이라서, 그 작은 값이 복사되어도 가리키는 곳은 같습니다.

```go
func fill(prices []int, m map[string]int) {
	prices[0] = 99
	m["니켈"] = 99
	prices = append(prices, 1)
}

func main() {
	prices := []int{105, 98}
	m := map[string]int{}
	fill(prices, m)
	fmt.Println(prices, m["니켈"])
}
```

```text
[99 98] 99
```

값을 고친 것은 보이지만, `append`한 것은 보이지 않습니다. 새 길이가 함수 안의 복사본에만 담겼기 때문입니다. 늘린 슬라이스는 돌려주어야 합니다.

포인터는 원본을 고쳐야 할 때, 또는 큰 자료를 복사하지 않으려 할 때 씁니다. 숫자나 짧은 자료는 그냥 값으로 넘깁니다.

## 확인 문제

### 출력

```go
func main() {
	a := 10
	p := &a
	a = 20
	fmt.Println(*p)
}
```

- 답: `20`
- 보기: `10`
- 보기: `0`
- 보기: `오류`
- 풀이: `p`는 값이 아니라 `a`의 자리를 담습니다. 따라가면 지금 값이 나옵니다.

### 고르기

- 물음: 함수가 부른 쪽의 `int` 변수를 바꾸게 하려면?
- 답: `*int`로 받고 `&n`을 넘긴다
- 보기: `int`로 받고 `*n`을 넘긴다
- 보기: `&int`로 받고 `n`을 넘긴다
- 보기: `int`로 받고 안에서 `=`로 넣는다
- 풀이: 받는 쪽 타입에는 별표, 넘기는 쪽 변수에는 `&`를 붙입니다.
