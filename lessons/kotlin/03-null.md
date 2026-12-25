# null 안전

- 하는 일: 값이 없을 수 있다는 것을 타입으로 나타내고, 안전하게 꺼냅니다.
- 견줄 카드: nullable, fallback-value, parse-number

## 물음표가 붙은 타입

자료에는 빈 칸이 있기 마련입니다. Kotlin은 ‘값이 없음’을 `null`로 나타냅니다.

보통 타입에는 `null`을 넣을 수 없습니다. 넣으려면 타입 뒤에 `?`를 붙입니다. `String`은 반드시 글이 있고, `String?`은 글이거나 `null`입니다.

```kotlin
fun main() {
    val name: String = null
    println(name)
}
```

```text
오류: null cannot be a value
```

그래서 `?`가 없는 값은 비었는지 걱정하지 않고 써도 됩니다. 이것이 Kotlin에서 말하는 **null 안전**입니다.

## 확인하지 않으면 못 씁니다

`"105".toIntOrNull()`은 글을 정수로 바꾸고, 못 바꾸면 `null`을 줍니다. 그래서 결과의 타입은 `Int?`입니다.

이 값에 바로 `+ 1`을 하면 컴파일러가 막습니다. `null`일 때 어떻게 할지 정하지 않았기 때문입니다.

`if`로 `null`이 아닌지 확인하면, 그 안에서는 컴파일러가 `Int`로 봐 줍니다. 타입이 저절로 좁혀진 것입니다.

```kotlin
fun main() {
    val n = "105".toIntOrNull()
    if (n != null) {
        println(n + 1)
    } else {
        println("숫자 아님")
    }
}
```

```text
106
```

## 물음표 점과 엘비스

매번 `if`를 쓰면 길어집니다. 그래서 짧은 기호가 둘 있습니다.

- `a?.b`는 `a`가 있으면 `b`를 읽고, `null`이면 전체가 `null`입니다.
- `a ?: b`는 `a`가 있으면 `a`, `null`이면 `b`입니다. 엘비스 연산자라고 부릅니다.

```kotlin
fun main() {
    val a = "105".toIntOrNull()
    val b = "미정".toIntOrNull()
    println(a ?: 0)
    println(b ?: 0)
    println(a?.toDouble())
    println(b?.toDouble())
    println(b?.toDouble() ?: -1.0)
}
```

```text
105
0
105.0
null
-1.0
```

마지막 줄이 가장 흔한 모양입니다. `?.`로 이어 가다가 끝에서 `?:`로 빈 경우를 정합니다. 왼쪽에서 오른쪽으로 ‘있으면 바꾸고, 없으면 -1.0’이라고 읽습니다.

## 느낌표 두 개

`n!!`은 ‘여기는 절대 `null`이 아니다’라고 컴파일러에게 우기는 말입니다. 틀리면 실행 중에 멈춥니다.

```kotlin
fun main() {
    val n = "미정".toIntOrNull()
    println(n!! + 1)
}
```

```text
오류: NullPointerException
```

컴파일러의 보호를 스스로 끄는 셈입니다. 남의 코드에서 `!!`를 보면 정말 `null`이 올 수 없는지 의심해 봅니다. 직접 쓸 때는 `?:`로 대신할 수 있는지 먼저 생각합니다.

## 확인 문제

### 고르기

- 물음: `Int?` 타입의 `n`이 비어 있으면 0을 쓰려고 한다. 알맞은 것은?
- 답: `n ?: 0`
- 보기: `n ?. 0`
- 보기: `n!! 0`
- 보기: `n ? 0`
- 풀이: 왼쪽이 `null`일 때 오른쪽을 쓰는 기호는 `?:`입니다.

### 출력

```kotlin
fun main() {
    val n = "15톤".toIntOrNull()
    println(n?.toDouble())
}
```

- 답: `null`
- 보기: `15.0`
- 보기: `0.0`
- 보기: `오류`
- 풀이: 숫자가 아닌 글자가 섞여 `null`이고, `?.`는 그대로 `null`을 냅니다. 멈추지 않습니다.

### 출력

```kotlin
fun main() {
    val n = "7".toIntOrNull()
    println((n ?: 1) * 2)
}
```

- 답: `14`
- 보기: `2`
- 보기: `7`
- 보기: `null`
- 풀이: `n`에 7이 있으므로 오른쪽의 1은 쓰지 않습니다.
