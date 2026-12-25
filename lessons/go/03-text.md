# 글 다루기

- 하는 일: 문자열을 만들고, 자르고, 틀에 맞춰 출력합니다.
- 견줄 카드: interpolation, string-length, multiline-text, split-join, trim-case

## 문자열 만들기

큰따옴표로 감싸면 문자열입니다. `\n`은 줄바꿈입니다. 역따옴표로 감싸면 적은 그대로 글이 되고, 여러 줄도 됩니다.

```go
func main() {
	a := "니켈"
	b := a + " 가격"
	fmt.Println(b)
	fmt.Println("첫 줄\n둘째 줄")
	fmt.Println(`그대로 \n 나옵니다`)
}
```

```text
니켈 가격
첫 줄
둘째 줄
그대로 \n 나옵니다
```

`+`는 문자열끼리만 잇습니다. 숫자를 붙이려면 다음에 나오는 `Sprintf`를 씁니다.

## 틀에 맞춰 출력하기

`Printf`는 글 안의 자리 표시에 값을 차례로 넣습니다. `%s`는 문자열, `%d`는 정수, `%.1f`는 소수 첫째 자리까지, `%v`는 무엇이든 기본 모양입니다.

```go
func main() {
	name := "리튬"
	price := 9.256
	fmt.Printf("%s %.1f달러\n", name, price)
	fmt.Printf("[%5d] [%-5s]\n", 42, "Li")

	s := fmt.Sprintf("%s: %v", name, price)
	fmt.Println(s, len(s))
}
```

```text
리튬 9.3달러
[   42] [Li   ]
리튬: 9.256 13
```

`Printf`는 줄을 바꾸지 않으므로 끝에 `\n`을 적습니다. 퍼센트 기호 자체는 `%%`로 적습니다. `Sprintf`는 출력하지 않고 문자열로 돌려줍니다.

`%5d`는 다섯 칸을 잡고 오른쪽에 붙입니다. `%-5s`처럼 빼기를 넣으면 왼쪽에 붙습니다.

## 바이트와 룬

위에서 `리튬: 9.256`의 길이가 13이었습니다. 글자는 9개인데 왜 그럴까요. `len`이 글자가 아니라 바이트를 세기 때문입니다.

Go의 문자열은 바이트가 늘어선 것입니다. 영문과 숫자는 한 글자가 1바이트, 한글은 3바이트입니다. 문자 하나를 담는 타입은 룬(`rune`)이라고 합니다.

```go
func main() {
	s := "철광석"
	r := []rune(s)
	fmt.Println(len(s), len(r))
	fmt.Println(string(r[0]))
	fmt.Println(string(r[1:]))
}
```

```text
9 3
철
광석
```

`[]rune(s)`는 글자 하나씩 나눈 목록입니다. 한글을 글자 단위로 자르거나 셀 때는 먼저 이렇게 바꿉니다. `r[1:]`은 1번부터 끝까지라는 뜻입니다.

## 자주 쓰는 함수

문자열에는 메서드가 없습니다. 대신 `strings` 꾸러미의 함수에 글을 넘깁니다. 원래 글은 바뀌지 않고 새 글이 나옵니다.

```go
import "strings"

func main() {
	s := "  Ni,Li,Cu "
	s = strings.TrimSpace(s)
	fmt.Println(strings.Contains(s, "Li"))
	fmt.Println(strings.ToLower(s))

	parts := strings.Split(s, ",")
	fmt.Println(len(parts), parts[0])
	fmt.Println(strings.Join(parts, "-"))
}
```

```text
true
ni,li,cu
3 Ni
Ni-Li-Cu
```

## 확인 문제

### 출력

```go
func main() {
	fmt.Println(len("니켈"))
}
```

- 답: `6`
- 보기: `2`
- 보기: `4`
- 보기: `오류`
- 풀이: `len`은 바이트를 셉니다. 한글은 한 글자가 3바이트입니다.

### 고르기

- 물음: 출력하지 않고, 틀에 맞춘 문자열을 돌려받으려면?
- 답: `fmt.Sprintf`
- 보기: `fmt.Printf`
- 보기: `fmt.Println`
- 보기: `strings.Join`
- 풀이: 앞의 `S`는 문자열로 돌려준다는 표시입니다. 변수에 담아 씁니다.

### 출력

```go
func main() {
	fmt.Printf("%.1f%%\n", 3.24)
}
```

- 답: `3.2%`
- 보기: `3.24%`
- 보기: `3.2%%`
- 보기: `오류`
- 풀이: `%%`가 퍼센트 기호 하나입니다. `%.1f`는 소수 첫째 자리까지 반올림해 보여 줍니다.
