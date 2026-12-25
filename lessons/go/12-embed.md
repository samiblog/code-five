# 상속 대신 품기

- 하는 일: `New` 함수로 객체를 만들고, 품기와 인터페이스로 상속이 하던 일을 나눠 합니다.
- 견줄 카드: constructor-check, inherit, override, super-method, composition

## 생성자 대신 New 함수

Go에는 생성자가 없습니다. 만들 때 확인하거나 준비할 것이 있으면 `New`로 시작하는 보통 함수를 둡니다.

```go
type Stock struct {
	name string
	logs map[string]int
}

func NewStock(name string) *Stock {
	return &Stock{
		name: name,
		logs: map[string]int{},
	}
}

func (s *Stock) Add(day string, n int) {
	s.logs[day] += n
}

func main() {
	s := NewStock("니켈")
	s.Add("월", 30)
	fmt.Println(s.name, s.logs["월"])
}
```

```text
니켈 30
```

`&Stock{…}`은 만들면서 그 포인터를 얻습니다. 여기서는 맵을 미리 만들어 두는 일이 중요합니다. 빼먹으면 `Add`에서 `nil` 맵에 넣다가 멈춥니다.

## 품기

구조체 안에 필드 이름 없이 타입만 적으면 품기(embedding)입니다. 품은 것의 필드와 메서드를 제 것처럼 바로 쓸 수 있습니다.

```go
type Material struct{ Name string }

func (m Material) Label() string {
	return "[" + m.Name + "]"
}

type Metal struct {
	Material
	Purity int
}

func main() {
	m := Metal{Material{"니켈"}, 99}
	fmt.Println(m.Name, m.Purity)
	fmt.Println(m.Label())
	fmt.Println(m.Material.Label())
}
```

```text
니켈 99
[니켈]
[니켈]
```

`m.Label()`은 `m.Material.Label()`을 줄인 말입니다. `Metal` 안에 `Material`이 하나 들어 있을 뿐입니다. 그래서 `Material`을 받는 함수에 `Metal`을 바로 넘길 수는 없습니다.

## 가리고 덧붙이기

바깥에 같은 이름의 메서드를 만들면 그것이 먼저 불립니다. 안의 것은 타입 이름을 적어 부릅니다. 다른 언어의 `super` 자리입니다.

```go
type Material struct{ Name string }

func (m Material) Unit() string {
	return "톤"
}

func (m Material) Label() string {
	return m.Name + "/" + m.Unit()
}

type Lithium struct{ Material }

func (l Lithium) Unit() string {
	return "kg"
}

func main() {
	li := Lithium{Material{"리튬"}}
	fmt.Println(li.Unit())
	fmt.Println(li.Material.Unit())
	fmt.Println(li.Label())
}
```

```text
kg
톤
리튬/톤
```

마지막 줄을 눈여겨봅니다. `Label`은 `Material`의 메서드라서 안에서 부른 `Unit`도 `Material`의 것입니다. 바깥에서 `Unit`을 새로 만든 것을 알지 못합니다. 상속과 가장 다른 점입니다.

## 바뀌는 부분은 인터페이스로

그러면 ‘틀은 같고 일부만 다른’ 코드는 어떻게 쓸까요. 틀은 함수로 만들고, 달라지는 부분을 인터페이스로 받습니다.

```go
type Material interface{ Unit() string }

func Label(name string, m Material) string {
	return name + "/" + m.Unit()
}

type Base struct{}

func (Base) Unit() string  { return "톤" }
func (Base) Check() string { return "정상" }

type Lithium struct{ Base }

func (Lithium) Unit() string { return "kg" }

func main() {
	fmt.Println(Label("석탄", Base{}))
	li := Lithium{}
	fmt.Println(Label("리튬", li))
	fmt.Println(li.Check())
}
```

```text
석탄/톤
리튬/kg
정상
```

`func (Base) Unit()`처럼 받는 이를 안에서 쓰지 않으면 이름을 빼도 됩니다.

이제 `리튬/kg`이 나옵니다. `Check`처럼 공통인 것은 품어서 나눠 쓰고, 종류를 묶는 일은 인터페이스가 합니다. 상속 하나가 하던 두 일을 따로 하는 것입니다.

처음에는 이름 붙은 필드로 시작합니다. 안의 메서드를 그대로 밖에 내놓고 싶을 때만 품습니다.

## 확인 문제

### 출력

```go
type A struct{}

func (A) Hi() string { return "A" }

type B struct{ A }

func (B) Hi() string { return "B" }

func main() {
	b := B{}
	fmt.Println(b.Hi() + b.A.Hi())
}
```

- 답: `BA`
- 보기: `BB`
- 보기: `AB`
- 보기: `AA`
- 풀이: 바깥의 `Hi`가 먼저 불리고, `b.A.Hi()`는 품은 것의 메서드입니다.

### 고르기

- 물음: `Metal`이 `Material`을 품었을 때, 맞는 말은?
- 답: `Material`의 메서드를 바로 부를 수 있다
- 보기: `Material`을 받는 함수에 그대로 넘긴다
- 보기: `Material` 안에서 `Metal`의 필드를 읽는다
- 보기: `Material`을 만들면 `Metal`도 생긴다
- 풀이: 품기는 안에 하나 두는 것입니다. `Metal`이 `Material`의 한 종류가 되지는 않습니다.

### 고르기

- 물음: `NewStock` 같은 함수를 두는 까닭으로 알맞은 것은?
- 답: 만들 때 확인하고 준비할 일이 있어서
- 보기: Go가 만들 때 저절로 불러 주어서
- 보기: 함수 없이는 구조체를 만들 수 없어서
- 보기: 메서드를 달려면 꼭 필요해서
- 풀이: 보통 함수라 저절로 불리지 않습니다. 준비할 것이 없으면 `Stock{}`으로 바로 만듭니다.
