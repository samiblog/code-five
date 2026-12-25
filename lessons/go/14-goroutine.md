# 고루틴과 채널

- 하는 일: 여러 일을 함께 돌리고, 끝나기를 기다리고, 채널로 결과를 받습니다.
- 견줄 카드: await, together, channel, timeout

## go를 붙이면 따로 돕니다

함수 부르기 앞에 `go`를 붙이면 따로 돌려 놓고 바로 다음 줄로 갑니다. 이렇게 도는 줄기를 고루틴이라고 합니다. 아주 가벼워서 수천 개를 띄워도 됩니다.

문제는 `main`이 끝나면 다른 고루틴도 함께 끝난다는 것입니다. 그래서 기다리는 장치가 필요합니다. `sync.WaitGroup`은 맡긴 일이 모두 끝날 때까지 기다립니다.

```go
import "sync"

func main() {
	tons := []int{10, 20, 30}
	costs := make([]int, len(tons))

	var wg sync.WaitGroup
	for i, t := range tons {
		wg.Go(func() {
			costs[i] = t * 15
		})
	}
	wg.Wait()
	fmt.Println(costs)
}
```

```text
[150 300 450]
```

어느 것이 먼저 끝날지는 정해져 있지 않습니다. 그래도 각자 자기 자리에만 적으니 결과는 늘 같습니다.

`wg.Go`는 Go 1.25부터 있습니다. 옛 코드는 `wg.Add(1)`과 `defer wg.Done()`을 직접 적습니다.

## 채널로 건네받기

채널은 고루틴 사이의 통로입니다. `ch <- 값`이 보내기, `<-ch`가 받기입니다. 받을 것이 없으면 올 때까지 기다립니다.

```go
func load(name string, ch chan string) {
	ch <- name + " 읽음"
}

func main() {
	ch := make(chan string)
	go load("니켈", ch)
	fmt.Println("기다리는 중")
	msg := <-ch
	fmt.Println(msg)
}
```

```text
기다리는 중
니켈 읽음
```

받는 줄이 기다려 주므로 따로 `WaitGroup`을 쓰지 않아도 됩니다. 변수를 함께 고치는 대신 값을 건네는 것이 Go의 방식입니다. 여러 고루틴이 한 변수를 같이 고치면 값이 틀어질 수 있습니다.

## 여러 개를 차례로 받기

보낼 것이 끝났으면 보내는 쪽이 `close`로 닫습니다. 받는 쪽은 `range`로 닫힐 때까지 받습니다.

```go
func send(prices []int, ch chan<- int) {
	for _, p := range prices {
		ch <- p
	}
	close(ch)
}

func main() {
	ch := make(chan int)
	go send([]int{105, 98, 110}, ch)

	total := 0
	for p := range ch {
		total += p
	}
	fmt.Println(total)
}
```

```text
313
```

`chan<- int`는 보내기만 하는 채널이라는 뜻입니다. 닫지 않으면 `range`가 끝나지 않고 계속 기다립니다. 이렇게 모두가 기다리기만 하는 상태를 교착이라고 하고, 프로그램이 오류를 내며 멈춥니다.

```go
func main() {
	ch := make(chan int)
	ch <- 1
	fmt.Println(<-ch)
}
```

```text
오류: all goroutines are asleep
```

받는 고루틴이 없는데 보냈기 때문입니다. `make(chan int, 1)`처럼 자리를 하나 두면 넣어 두고 다음 줄로 갑니다.

## 먼저 온 것 고르기

`select`는 여러 채널을 한꺼번에 기다리다가 먼저 준비된 쪽을 실행합니다. 모양은 `switch`와 비슷합니다. 시간 제한을 걸 때 자주 씁니다.

```go
import "time"

func main() {
	price := make(chan int)
	go func() {
		time.Sleep(time.Second)
		price <- 105
	}()

	limit := 20 * time.Millisecond
	select {
	case p := <-price:
		fmt.Println(p)
	case <-time.After(limit):
		fmt.Println("시간 초과")
	}
}
```

```text
시간 초과
```

`time.After`는 정한 시간이 지나면 값을 하나 보내는 채널을 줍니다. 1초 걸리는 일보다 0.02초가 먼저 왔습니다.

기다리기를 그만둬도 일하던 고루틴이 저절로 멈추지는 않습니다. 실제 프로그램에서는 `context`로 멈추라는 신호를 함께 보냅니다.

## 확인 문제

### 고르기

- 물음: `go` 뒤에 부른 함수가 아직 도는데 `main`이 끝나면?
- 답: 그 함수도 함께 끝난다
- 보기: 끝날 때까지 `main`이 기다린다
- 보기: 뒤에서 혼자 계속 돈다
- 보기: 실행 전에 오류로 막힌다
- 풀이: 그래서 `WaitGroup`이나 채널로 기다려야 합니다.

### 출력

```go
func main() {
	ch := make(chan int, 2)
	ch <- 98
	ch <- 105
	fmt.Println(<-ch)
}
```

- 답: `98`
- 보기: `105`
- 보기: `203`
- 보기: `오류`
- 풀이: 자리가 둘이라 기다리지 않고 넣습니다. 먼저 넣은 것이 먼저 나옵니다.

### 고르기

- 물음: 채널을 닫는 쪽은?
- 답: 보내는 쪽
- 보기: 받는 쪽
- 보기: 먼저 끝난 쪽
- 보기: 늘 `main` 함수
- 풀이: 닫힌 채널에 보내면 프로그램이 멈춥니다. 더 보낼 것이 없는지는 보내는 쪽이 압니다.
