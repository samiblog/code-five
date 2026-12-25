# 인터페이스

- 하는 일: 필요한 메서드만 약속으로 정해, 여러 타입을 한 함수로 다룹니다.
- 견줄 카드: interface, polymorphism, type-check, to-string, abstract

## 할 수 있는 일로 묶기

인터페이스는 메서드 이름과 모양만 적은 약속입니다. 어떤 타입인지는 묻지 않고, 무엇을 할 수 있는지만 봅니다.

```go
type Coster interface{ Cost() int }

type Ore struct{ Price, Tons int }
type Ship struct{ Fee int }

func (o Ore) Cost() int {
	return o.Price * o.Tons
}
func (s Ship) Cost() int { return s.Fee }

func sum(list []Coster) int {
	total := 0
	for _, c := range list {
		total += c.Cost()
	}
	return total
}

func main() {
	list := []Coster{Ore{10, 30}, Ship{100}}
	fmt.Println(sum(list))
}
```

```text
400
```

원료와 운임은 전혀 다른 구조체입니다. 그래도 둘 다 `Cost() int`가 있으니 `Coster`로 다룰 수 있습니다.

## 저절로 맞습니다

‘이 약속을 지킨다’고 적는 줄이 없습니다. 메서드가 맞으면 그것으로 끝입니다. 그래서 남이 만든 타입에도 내 약속을 맞춰 볼 수 있습니다.

가장 흔한 약속은 `fmt`의 `Stringer`입니다. `String() string`이 있으면 출력할 때 그 글이 쓰입니다.

```go
type Metal struct {
	Name  string
	Grade float64
}

func (m Metal) String() string {
	return fmt.Sprintf("%s(%.1f%%)",
		m.Name, m.Grade)
}

func main() {
	m := Metal{"니켈", 99.8}
	fmt.Println(m)
	fmt.Println([]Metal{m, {"구리", 99.9}})
}
```

```text
니켈(99.8%)
[니켈(99.8%) 구리(99.9%)]
```

약속은 작을수록 쓸모가 많습니다. 메서드 하나짜리가 아주 흔합니다. 받는 함수가 정말로 부르는 메서드만 적습니다.

## 담긴 것 꺼내기

인터페이스에 담으면 약속에 있는 메서드만 부를 수 있습니다. 실제 타입이 필요하면 `x.(타입)`으로 꺼냅니다. 맵처럼 `ok`를 함께 받습니다.

`any`는 메서드를 하나도 요구하지 않는 약속입니다. 그래서 무엇이든 담깁니다.

```go
func main() {
	var x any = 15
	n, ok := x.(int)
	fmt.Println(n+1, ok)

	s, ok := x.(string)
	fmt.Printf("%q %v\n", s, ok)
}
```

```text
16 true
"" false
```

둘째 `:=`에서 `ok`는 이미 있지만 `s`가 새 이름이라 쓸 수 있습니다. `ok`에는 새 값이 담깁니다.

`ok` 없이 꺼내다가 타입이 다르면 프로그램이 멈춥니다.

## 타입 스위치

여러 타입으로 나눌 때는 `switch v := x.(type)`을 씁니다. 각 `case` 안에서 `v`는 그 타입의 값입니다.

```go
func describe(x any) string {
	switch v := x.(type) {
	case nil:
		return "없음"
	case int:
		return fmt.Sprintf("정수 %d", v)
	case string:
		return "글 " + v
	default:
		return fmt.Sprintf("모름 %T", v)
	}
}

func main() {
	fmt.Println(describe(15))
	fmt.Println(describe("니켈"))
	fmt.Println(describe(nil))
	fmt.Println(describe(1.5))
}
```

```text
정수 15
글 니켈
없음
모름 float64
```

`any`와 타입 스위치는 무엇이 올지 정말 모를 때만 씁니다. 하는 일이 같다면 메서드를 약속으로 묶는 편이 안전합니다.

## 확인 문제

### 고르기

- 물음: 구조체가 인터페이스를 지킨다고 알리려면?
- 답: 필요한 메서드를 모두 만든다
- 보기: `implements`로 이름을 적는다
- 보기: 구조체 이름 옆에 약속 이름을 적는다
- 보기: `import`로 약속을 불러온다
- 풀이: 메서드의 이름과 모양이 맞으면 저절로 그 약속을 지키는 타입이 됩니다.

### 출력

```go
type Namer interface{ Name() string }

type Ni struct{}

func main() {
	var n Namer = Ni{}
	fmt.Println(n.Name())
}
```

- 답: `오류`
- 보기: `Ni`
- 보기: `Name`
- 보기: `nil`
- 풀이: `Ni`에 `Name` 메서드가 없습니다. 담는 줄에서 실행 전에 막힙니다.

### 출력

```go
func main() {
	var x any = "15"
	_, ok := x.(int)
	fmt.Println(ok)
}
```

- 답: `false`
- 보기: `true`
- 보기: `15`
- 보기: `오류`
- 풀이: 담긴 것은 문자열입니다. `x.(int)`는 글을 숫자로 바꿔 주지 않습니다.
