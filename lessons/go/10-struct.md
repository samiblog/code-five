# 구조체와 메서드

- 하는 일: 값을 묶어 새 타입을 만들고, 그 타입에 할 일을 답니다.
- 견줄 카드: data-class, class-create, method-state, getter, to-string

## 묶음 만들기

구조체는 이름 붙은 값 여러 개를 묶은 타입입니다. 안의 값을 필드라고 합니다. Go에는 클래스가 없고, 자료를 담는 일은 구조체가 맡습니다.

```go
type Item struct {
	Name  string
	Price int
	Tons  int
}

func main() {
	a := Item{Name: "니켈", Price: 15}
	a.Tons = 30
	fmt.Println(a.Name, a.Price*a.Tons)

	b := a
	b.Name = "리튬"
	fmt.Println(a.Name, b.Name)
	fmt.Printf("%+v\n", b)
}
```

```text
니켈 450
니켈 리튬
{Name:리튬 Price:15 Tons:30}
```

적지 않은 필드는 제로 값입니다. 대입하면 통째로 복사되므로 `b`를 바꿔도 `a`는 그대로입니다. `%+v`는 필드 이름까지 보여 줍니다.

## 메서드 달기

`func`와 이름 사이에 받는 이(receiver)를 적으면 그 타입의 메서드가 됩니다. 다른 언어의 `self`나 `this`를 직접 이름 지어 적는 셈입니다.

```go
type Item struct {
	Name        string
	Price, Tons int
}

func (it Item) Total() int {
	return it.Price * it.Tons
}

func (it Item) Expensive() bool {
	return it.Total() > 100
}

func main() {
	it := Item{"니켈", 15, 30}
	fmt.Println(it.Total(), it.Expensive())
}
```

```text
450 true
```

`Item{"니켈", 15, 30}`처럼 필드 이름을 빼면 적힌 차례대로 채웁니다. 이때는 모든 필드를 적어야 합니다.

메서드는 구조체 밖에 적습니다. 받는 이의 이름은 타입 이름을 줄여 한두 글자로 짓습니다.

## 값으로 받기, 포인터로 받기

메서드도 받는 이를 복사해서 받습니다. 그래서 값을 바꾸는 메서드는 포인터로 받아야 합니다. `(s *Stock)`처럼 별표를 붙입니다.

```go
type Stock struct{ Tons int }

func (s Stock) AddCopy(n int) {
	s.Tons += n
}

func (s *Stock) Add(n int) {
	s.Tons += n
}

func main() {
	s := Stock{100}
	s.AddCopy(30)
	fmt.Println(s.Tons)
	s.Add(30)
	fmt.Println(s.Tons)
}
```

```text
100
130
```

`AddCopy`는 복사본만 바꾸고 끝났습니다. 오류도 나지 않으니 조심합니다.

부를 때는 둘 다 `s.Add(30)`처럼 씁니다. 주소를 넘기는 일은 Go가 대신 해 줍니다. 한 타입에서 하나라도 별표가 필요하면 나머지도 별표로 맞추는 것이 관례입니다.

## 구조체의 목록

구조체는 슬라이스나 맵에 담아 씁니다. 표의 한 줄이 구조체 하나라고 보면 됩니다.

```go
import (
	"cmp"
	"slices"
)

type Item struct {
	Name  string
	Price int
}

func byPrice(a, b Item) int {
	return cmp.Compare(a.Price, b.Price)
}

func main() {
	items := []Item{
		{"니켈", 15}, {"리튬", 9},
	}
	for i := range items {
		items[i].Price += 1
	}
	slices.SortFunc(items, byPrice)
	fmt.Println(items)
}
```

```text
[{리튬 10} {니켈 16}]
```

`[]Item{ … }` 안에서는 줄마다 `Item`을 적지 않아도 됩니다.

`for _, it := range items`로 돌면서 `it.Price`를 바꾸면 복사본만 바뀝니다. 고칠 때는 번호로 갑니다.

`SortFunc`에는 두 값을 견주는 함수를 넘깁니다. `cmp.Compare`는 앞이 작으면 음수, 같으면 0, 크면 양수를 돌려줍니다.

## 확인 문제

### 출력

```go
type Box struct{ N int }

func (b Box) Add() { b.N++ }

func main() {
	b := Box{1}
	b.Add()
	fmt.Println(b.N)
}
```

- 답: `1`
- 보기: `2`
- 보기: `0`
- 보기: `오류`
- 풀이: 별표 없이 받아 복사본만 늘었습니다. `(b *Box)`로 받아야 2가 됩니다.

### 고르기

- 물음: `Item{Name: "니켈"}`로 만들면 `Price int`는?
- 답: 0이 된다
- 보기: `nil`이 된다
- 보기: 실행 전에 오류가 난다
- 보기: 정해지지 않은 값이 남는다
- 풀이: 적지 않은 필드에는 타입의 제로 값이 들어갑니다.

### 출력

```go
type Item struct{ Price int }

func main() {
	items := []Item{{10}, {20}}
	for _, it := range items {
		it.Price = 0
	}
	fmt.Println(items[1].Price)
}
```

- 답: `20`
- 보기: `0`
- 보기: `10`
- 보기: `오류`
- 풀이: `it`은 복사본입니다. 목록의 값은 `items[i].Price`로 바꿉니다.
