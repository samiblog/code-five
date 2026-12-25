# 이름과 값

- 하는 일: 변수를 만드는 두 방법과 기본 타입, 제로 값을 익힙니다.
- 견줄 카드: variable, constant, division, convert-type, swap

## 변수 만들기

함수 안에서는 `:=`로 변수를 만듭니다. 이미 있는 변수를 바꿀 때는 `=`를 씁니다.

```go
func main() {
	price := 100
	price = price + 5
	price += 10
	fmt.Println(price)

	name, tons := "니켈", 30
	fmt.Println(name, tons)
}
```

```text
115
니켈 30
```

`price += 10`은 `price = price + 10`을 줄인 말입니다. 쉼표로 이으면 한 줄에 여러 개를 만듭니다.

타입을 적지 않아도 값을 보고 정해집니다. 한번 정해진 타입은 바뀌지 않습니다. `price`에 문자열을 넣으면 실행되지 않습니다.

## 기본 타입 넷

처음에는 네 가지만 알면 됩니다. 정수 `int`, 소수 `float64`, 문자열 `string`, 참·거짓 `bool`입니다.

`Printf`는 글 안의 `%` 표시 자리에 값을 넣어 출력합니다. `%T`는 값의 타입을 보여 주고, `\n`은 줄을 바꿉니다. 3편에서 자세히 봅니다.

```go
func main() {
	tons := 30
	price := 15.5
	fmt.Printf("%T %T\n", tons, price)
	fmt.Printf("%T %T\n", "니켈", tons > 20)

	total := float64(tons) * price
	fmt.Println(total)
}
```

```text
int float64
string bool
465
```

정수와 소수를 바로 곱할 수 없습니다. `float64(tons)`로 타입을 맞춘 뒤 계산합니다. 저절로 바꿔 주지 않으니, 어디서 값이 달라지는지 코드에 다 보입니다.

정수끼리 나누면 몫만 남습니다. `7 / 2`는 3입니다.

## 처음 값, 제로 값

`var`로 타입만 적고 값을 주지 않아도 변수는 비어 있지 않습니다. 타입마다 정해진 값이 들어갑니다. 이것을 제로 값이라고 합니다.

```go
func main() {
	var tons int
	var price float64
	var name string
	var sold bool
	fmt.Println(tons, price, sold)
	fmt.Println(name == "")

	tons += 5
	fmt.Println(tons)
}
```

```text
0 0 false
true
5
```

숫자는 0, 문자열은 빈 문자열, 참·거짓은 `false`입니다. 그래서 `var tons int`로 만든 뒤 바로 더해 나갈 수 있습니다.

처음 값이 있으면 `:=`, 0부터 시작하면 `var`를 쓰는 것이 흔한 습관입니다. 함수 밖에서는 `:=`를 쓸 수 없어 `var`로 만듭니다.

## 바뀌지 않는 값

바꾸지 않을 값은 `const`로 적습니다. 다시 넣으면 실행 전에 막힙니다.

```go
const rate = 1300

func main() {
	dollar := 15
	price := 15.5
	fmt.Println(dollar * rate)
	fmt.Println(price * rate)
}
```

```text
19500
20150
```

타입을 적지 않은 상수는 쓰이는 자리에 맞춰집니다. 그래서 `rate`를 정수에도 소수에도 바로 곱할 수 있습니다.

## 확인 문제

### 출력

```go
func main() {
	var count int
	count += 3
	fmt.Println(count)
}
```

- 답: `3`
- 보기: `0`
- 보기: `오류`
- 보기: `nil`
- 풀이: 값을 주지 않은 정수는 0입니다. 거기에 3을 더합니다.

### 출력

```go
func main() {
	tons := 3
	price := 1.5
	fmt.Println(tons * price)
}
```

- 답: `오류`
- 보기: `4.5`
- 보기: `4`
- 보기: `3`
- 풀이: `int`와 `float64`는 바로 곱할 수 없습니다. `float64(tons)`로 바꿔야 합니다.

### 고르기

- 물음: 이미 만든 변수 `price`에 새 값을 넣는 줄은?
- 답: `price = 20`
- 보기: `price := 20`
- 보기: `var price = 20`
- 보기: `const price = 20`
- 풀이: `:=`와 `var`는 새로 만들 때 씁니다. 같은 곳에서 다시 만들면 오류입니다.
