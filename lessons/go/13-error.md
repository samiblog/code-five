# 오류 다루기

- 하는 일: 오류를 값으로 돌려받아 확인하고, 이유를 덧붙이고, 종류를 가립니다.
- 견줄 카드: throw-catch, custom-error, wrap-error, parse-number, cleanup

## 오류는 값입니다

Go에는 `try`와 `catch`가 없습니다. 실패할 수 있는 함수는 결과와 함께 `error`를 돌려줍니다. `nil`이면 잘된 것입니다. 부른 쪽은 바로 다음 줄에서 확인합니다.

```go
import (
	"errors"
	"strconv"
)

func main() {
	n, err := strconv.Atoi("15")
	if err != nil {
		fmt.Println("실패:", err)
		return
	}
	fmt.Println(n * 2)

	_, err = strconv.Atoi("미정")
	fmt.Println(err != nil)
	fmt.Println(errors.Unwrap(err))
}
```

```text
30
true
invalid syntax
```

`err`를 그대로 출력하면 어느 함수가 어떤 글에서 막혔는지까지 길게 나옵니다. 여기서는 `errors.Unwrap`으로 안쪽 원인만 꺼내 보였습니다.

잘못된 경우를 먼저 내보내고, 잘된 경우를 아래에 이어 적습니다. 같은 세 줄이 되풀이되지만, 어디서 실패할 수 있는지가 코드에 다 보입니다.

## 오류 만들기

`errors.New`는 글 하나로 오류를 만듭니다. `fmt.Errorf`는 틀에 값을 넣어 만듭니다. 오류는 늘 마지막 결과로 돌려줍니다.

```go
func cost(p, tons int) (int, error) {
	if p < 0 {
		return 0, fmt.Errorf("음수 %d", p)
	}
	return p * tons, nil
}

func main() {
	for _, p := range []int{15, -3} {
		c, err := cost(p, 10)
		if err != nil {
			fmt.Println("건너뜀:", err)
			continue
		}
		fmt.Println(c)
	}
}
```

```text
150
건너뜀: 음수 -3
```

오류가 있을 때 함께 온 결과는 믿지 않습니다. 보통 제로 값을 돌려줍니다.

## 감싸서 이유 더하기

받은 오류를 위로 넘길 때는 무엇을 하다 그랬는지 덧붙입니다. `%w`로 넣으면 원래 오류를 품은 새 오류가 됩니다. 안에 무엇이 있는지는 `errors.Is`로 묻습니다.

```go
import "errors"

var ErrNone = errors.New("자료 없음")

func find(name string) error {
	return ErrNone
}

func report(s string) error {
	if err := find(s); err != nil {
		return fmt.Errorf("%s: %w", s, err)
	}
	return nil
}

func main() {
	err := report("리튬")
	fmt.Println(err)
	fmt.Println(err == ErrNone)
	fmt.Println(errors.Is(err, ErrNone))
}
```

```text
리튬: 자료 없음
false
true
```

감싼 오류는 다른 값이라 `==`로는 못 찾습니다. `errors.Is`는 안쪽까지 한 겹씩 들여다봅니다.

## 값이 든 오류

`Error() string` 메서드가 있으면 무엇이든 오류가 됩니다. 구조체로 만들면 품목이나 값을 함께 담을 수 있습니다. 꺼낼 때는 `errors.As`를 씁니다.

```go
import "errors"

type PriceError struct {
	Name  string
	Price int
}

func (e PriceError) Error() string {
	return e.Name + " 가격 이상"
}

func main() {
	var err error = PriceError{"니켈", -3}
	err = fmt.Errorf("점검: %w", err)

	var pe PriceError
	if errors.As(err, &pe) {
		fmt.Println(err)
		fmt.Println(pe.Name, pe.Price)
	}
}
```

```text
점검: 니켈 가격 이상
니켈 -3
```

`Is`는 정해 둔 그 오류인지, `As`는 그 종류의 오류인지 묻습니다. `As`에는 채워 넣을 변수의 주소를 줍니다.

## panic은 마지막에

`panic`은 프로그램을 멈춥니다. 있을 수 없는 일, 곧 코드가 잘못된 경우에만 씁니다. 슬라이스의 없는 자리를 읽어도 `panic`이 납니다.

```go
func main() {
	prices := []int{105, 98}
	i := 5
	fmt.Println(prices[i])
}
```

```text
오류: index out of range
```

`defer` 안에서 `recover()`를 부르면 멈추는 것을 붙잡을 수 있습니다. 서버가 요청 하나 때문에 죽지 않게 할 때 쓰는 장치이고, 보통의 오류 처리에는 쓰지 않습니다.

## 확인 문제

### 고르기

- 물음: `err`를 품은 새 오류를 만드는 줄은?
- 답: `fmt.Errorf("읽기: %w", err)`
- 보기: `fmt.Errorf("읽기: %v", err)`
- 보기: `errors.New("읽기: err")`
- 보기: `fmt.Sprintf("읽기: %w", err)`
- 풀이: `%w`만 원래 오류를 품습니다. `%v`는 글만 옮겨 적습니다.

### 출력

```go
import "strconv"

func main() {
	n, err := strconv.Atoi("12톤")
	fmt.Println(n, err == nil)
}
```

- 답: `0 false`
- 보기: `12 true`
- 보기: `12 false`
- 보기: `0 true`
- 풀이: 글자가 섞이면 앞의 숫자만 읽지 않고 실패합니다.

### 고르기

- 물음: 파일이 없을 때 Go 함수가 보통 하는 일은?
- 답: 마지막 결과로 `error`를 돌려준다
- 보기: 예외를 던져 위에서 잡게 한다
- 보기: `panic`으로 프로그램을 멈춘다
- 보기: 결과로 빈 문자열만 돌려준다
- 풀이: 일어날 수 있는 실패는 값으로 알립니다. `panic`은 코드가 잘못된 경우에 씁니다.
