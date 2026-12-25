# 조건으로 나누기

- 하는 일: `if`와 `switch`로 경우를 나누고, 잘못된 경우를 먼저 내보냅니다.
- 견줄 카드: branch, choose-value, empty-string, fallback-value

## if의 모양

조건에 괄호를 두르지 않습니다. 대신 중괄호는 한 줄이어도 꼭 적습니다.

```go
func main() {
	price := 105
	if price > 110 {
		fmt.Println("높음")
	} else if price > 100 {
		fmt.Println("보통")
	} else {
		fmt.Println("낮음")
	}

	if price > 100 && price < 120 {
		fmt.Println("범위 안")
	}
}
```

```text
보통
범위 안
```

‘그리고’는 `&&`, ‘또는’은 `||`, ‘아니다’는 `!`입니다. 같은지는 `==`, 다른지는 `!=`로 묻습니다.

조건 자리에는 참·거짓만 들어갑니다. `if price`처럼 숫자를 그대로 넣으면 오류입니다. `if price != 0`이라고 뜻을 다 적습니다.

## 앞머리 문장

`if`에는 조건 앞에 짧은 문장 하나를 둘 수 있습니다. 쌍반점 `;`으로 나눕니다. 거기서 만든 변수는 그 `if` 안에서만 삽니다.

```go
func main() {
	in, out := 100, 130
	if left := in - out; left < 0 {
		fmt.Println("모자람", -left)
	} else {
		fmt.Println("남음", left)
	}
}
```

```text
모자람 30
```

잠깐 쓰고 버릴 값이 밖으로 새지 않아 좋습니다. 뒤에서 배울 오류 확인과 사전 읽기에서 아주 자주 나옵니다.

## 하나만 고르는 switch

값 하나를 여럿과 견줄 때는 `switch`가 읽기 쉽습니다. 맞는 `case` 하나만 실행하고 끝납니다. `break`를 적지 않아도 됩니다.

```go
func main() {
	code := "Li"
	switch code {
	case "Fe":
		fmt.Println("철광석")
	case "Ni", "Li", "Cu":
		fmt.Println("비철금속")
	default:
		fmt.Println("모름")
	}
}
```

```text
비철금속
```

쉼표로 이으면 그 가운데 하나만 맞아도 됩니다. `default`는 아무것도 맞지 않을 때입니다. 없어도 됩니다.

## 조건을 늘어놓는 switch

`switch` 뒤를 비우면 `case`마다 조건을 적습니다. 위에서부터 보고 처음 맞는 하나만 실행하므로, 좁은 조건을 먼저 적습니다.

`grade(price int) string`은 정수를 받아 문자열을 돌려주는 함수입니다. 함수는 6편에서 자세히 배웁니다.

```go
func grade(price int) string {
	switch {
	case price <= 0:
		return "잘못된 값"
	case price < 100:
		return "낮음"
	}
	return "높음"
}

func main() {
	fmt.Println(grade(-5))
	fmt.Println(grade(98))
	fmt.Println(grade(120))
}
```

```text
잘못된 값
낮음
높음
```

`return`은 함수를 끝내고 값을 돌려줍니다. 이렇게 잘못된 경우를 먼저 내보내면, 아래에는 정상인 경우만 남습니다. Go 코드에서 늘 보게 될 모양입니다.

## 확인 문제

### 출력

```go
func main() {
	p := 120
	switch {
	case p > 100:
		fmt.Println("A")
	case p > 110:
		fmt.Println("B")
	default:
		fmt.Println("C")
	}
}
```

- 답: `A`
- 보기: `B`
- 보기: `C`
- 보기: `오류`
- 풀이: 위에서부터 처음 맞는 하나만 실행합니다. 120은 둘 다 맞지만 `A`가 먼저입니다.

### 고르기

- 물음: `if n := 5; n > 3 { … }`에서 만든 `n`은 어디까지 쓸 수 있나?
- 답: 그 `if`와 `else` 안
- 보기: 함수가 끝날 때까지
- 보기: 조건을 적는 자리만
- 보기: 꾸러미 전체
- 풀이: 앞머리 문장에서 만든 변수는 그 `if` 문이 끝나면 사라집니다.
