"""‘눈여겨볼 차이’ 가운데 코드로 확인할 수 있는 설명을 실제로 돌려 확인한다.

expect: 출력 전체가 같아야 함 / fail: 실행 전이나 실행 중에 멈추고, 오류에 이 말이 있어야 함
"""
import re
import subprocess
import sys
import tempfile
from pathlib import Path

import cardlib as c


def go(body, *imports):
    lines = "".join(f'import "{i}"\n' for i in ("fmt",) + imports)
    return f"package main\n{lines}func main() {{\n{body}\n}}"


def kt(body):
    return "fun main() {\n" + body + "\n}"


def dart(body):
    return "void main() {\n" + body + "\n}"


P, J, K, G, D = c.LANGS
# (카드, 설명, 언어, 코드, "expect" 또는 "fail", 값)
CLAIMS = [
    (1, "숫자 변수에 문자열은 실행 전 오류", K, kt('var p = 1\np = "a"'), "fail", "mismatch"),
    (1, "숫자 변수에 문자열은 실행 전 오류", G, go('p := 1\np = "a"\nfmt.Println(p)'), "fail", "cannot use"),
    (1, "숫자 변수에 문자열은 실행 전 오류", D, dart('var p = 1;\np = "a";'), "fail", "can't be assigned"),
    (1, "다른 타입도 들어감", P, 'p = 1\np = "a"\nprint(p)', "expect", "a"),
    (1, "다른 타입도 들어감", J, 'let p = 1;\np = "a";\nconsole.log(p);', "expect", "a"),
    (1, ":=는 함수 안에서만", G, "package main\np := 1\nfunc main() {}", "fail", "outside function"),
    (2, "Final은 실행을 막지 않음", P, "from typing import Final\nn: Final = 3\nn = 4\nprint(n)", "expect", "4"),
    (2, "const 다시 넣기는 그 줄을 실행할 때 TypeError", J,
     'console.log("시작");\nconst n = 3;\ntry { n = 4; } catch (e) { console.log(e.name); }', "expect", "시작\nTypeError"),
    (2, "val 다시 넣기는 실행 전 오류", K, kt("val n = 3\nn = 4"), "fail", "reassigned"),
    (2, "const 다시 넣기는 실행 전 오류", G, go("const n = 3\nn = 4\nfmt.Println(n)"), "fail", "cannot assign"),
    (2, "final 다시 넣기는 실행 전 오류", D, dart("final n = 3;\nn = 4;"), "fail", "final variable"),
    (2, "목록은 const로 못 만듦", G, go("const n = []int{1}\nfmt.Println(n)"), "fail", "not constant"),
    (2, "사전은 const로 못 만듦", G, go('const n = map[string]int{"a": 1}\nfmt.Println(n)'), "fail", "not constant"),
    (2, "목록 내용은 바뀜", J, "const a = [1];\na.push(2);\nconsole.log(a.length);", "expect", "2"),
    (2, "목록 내용은 바뀜", K, kt("val a = mutableListOf(1)\na.add(2)\nprintln(a.size)"), "expect", "2"),
    (2, "목록 내용은 바뀜", D, dart("final a = [1];\na.add(2);\nprint(a.length);"), "expect", "2"),
    (3, "$price달러는 오류", K, kt('val price = 1\nprintln("$price달러")'), "fail", "price달러"),
    (3, "Printf는 줄을 바꾸지 않음", G, go('fmt.Printf("%s%.1f", "a", 1.25)\nfmt.Printf("b")'), "expect", "a1.2b"),
    (4, "양쪽을 모두 바꿔야 함", G, go("a, b := 7, 2\nfmt.Println(float64(a) / b)"), "fail", "mismatched types"),
    (4, "음수 몫", P, "print(-7 // 2)", "expect", "-4"),
    (4, "음수 몫", J, "console.log(Math.trunc(-7 / 2));", "expect", "-3"),
    (4, "음수 몫", K, kt("println(-7 / 2)"), "expect", "-3"),
    (4, "음수 몫", G, go("a := -7\nfmt.Println(a / 2)"), "expect", "-3"),
    (4, "음수 몫", D, dart("print(-7 ~/ 2);"), "expect", "-3"),
    (5, "문자열은 조건에 못 넣음", K, kt('val s = "a"\nif (s) println(s)'), "fail", "Boolean"),
    (5, "문자열은 조건에 못 넣음", G, go('s := "a"\nif s {\nfmt.Println(s)\n}'), "fail", "non-boolean"),
    (5, "문자열은 조건에 못 넣음", D, dart('final s = "a";\nif (s) print(s);'), "fail", "bool"),
    (5, "빈 목록", P, "print(bool([]))", "expect", "False"),
    (5, "빈 배열", J, "console.log(Boolean([]));", "expect", "true"),
    (6, "확인하지 않고 쓰면 실행 전 오류", K, kt('val p = mapOf("a" to 1.5)\nprintln(p["a"] + 1)'), "fail", "nullable"),
    (6, "확인하지 않고 쓰면 실행 전 오류", D, dart('final p = {"a": 1.5};\nprint(p["a"] + 1);'), "fail", "null"),
    (6, "없는 키는 0", G, go('p := map[string]float64{}\nfmt.Println(p["a"])'), "expect", "0"),
    (6, "== null은 null과 undefined", J,
     'console.log(null == null, undefined == null, 0 == null, "" == null, new Map().get("a"));',
     "expect", "true true false false undefined"),
    (7, "타입 표시를 검사하지 않음", P,
     'def total(price: int, count: int) -> int:\n    return price * count\nprint(total("a", 3))', "expect", "aaa"),
    (8, "모든 값을 넘겨야 함", G,
     "package main\nfunc f(a int, b string) {}\nfunc main() { f(1) }", "fail", "not enough arguments"),
    (8, "이름을 붙여야만 넘김", D, 'void f(int a, {String b = "x"}) {}\n' + dart('f(1, "y");'), "fail", "arguments"),
    (9, "쓰지 않는 변수는 오류", G, go("a, b := 1, 2\nfmt.Println(b)"), "fail", "declared and not used: a"),
    (9, "_로 버림", G, go("_, b := 1, 2\nfmt.Println(b)"), "expect", "2"),
    (10, "0..3은 네 번", K, kt("print((0..3).count())\nprint((0..<3).count())"), "expect", "43"),
    (10, "for 조건", G, go("n := 0\nfor n < 3 {\nn++\n}\nfmt.Println(n)"), "expect", "3"),
    (12, "break가 없으면 이어서 실행", J,
     "switch (1) { case 1: console.log(1); case 2: console.log(2); }", "expect", "1\n2"),
    (12, "한 case만 실행", G, go("switch 1 {\ncase 1:\nfmt.Println(1)\ncase 2:\nfmt.Println(2)\n}"), "expect", "1"),
    (13, "append 결과를 받지 않으면 오류", G, go("a := []int{1}\nappend(a, 2)\nfmt.Println(a)"), "fail", "not used"),
    (13, "listOf에는 add가 없음", K, kt("val a = listOf(1)\na.add(2)"), "fail", "add"),
    (13, "[-1]은 undefined", J, "console.log([1, 2][-1]);", "expect", "undefined"),
    (13, "[-1]은 실행 중 오류", K, kt("println(listOf(1, 2)[-1])"), "fail", "IndexOutOfBounds"),
    (13, "[-1]은 실행 전 오류", G, go("a := []int{1, 2}\nfmt.Println(a[-1])"), "fail", "must not be negative"),
    (13, "[-1]은 실행 중 오류", D, dart("final a = [1, 2];\nprint(a[-1]);"), "fail", "RangeError"),
    (14, "where는 꺼낼 때마다 계산", D,
     dart("final a = [1, 200];\nvar n = 0;\nfinal b = a.where((x) { n++; return x > 100; });\n"
          "print(n);\nb.length;\nb.length;\nprint(n);\nprint(b is List);\nprint(b.toList() is List);"),
     "expect", "0\n4\nfalse\ntrue"),
    (16, "비교 방법이 없으면 글자처럼", J, 'console.log([105, 98, 110].toSorted().join(" "));', "expect", "105 110 98"),
    (16, "slices.Sort는 제자리", G, go("a := []int{2, 1}\nslices.Sort(a)\nfmt.Println(a[0])", "slices"), "expect", "1"),
    (16, "sort()는 돌려주는 값이 없음", D, dart("final a = [2, 1].sort();\nprint(a);"), "fail", "void"),
    (17, "사전 순서가 실행 중에도 달라짐", G,
     go("m := map[int]int{}\nfor i := range 50 {\nm[i] = i\n}\nseen := map[string]bool{}\nfor range 20 {\ns := \"\"\n"
        "for k := range m {\ns += fmt.Sprint(k, \" \")\n}\nseen[s] = true\n}\nfmt.Println(len(seen) > 1)"), "expect", "true"),
    (17, "대괄호로 넣으면 Map에 안 들어감", J, 'const m = new Map();\nm["a"] = 9;\nconsole.log(m.size, m.get("a"));',
     "expect", "0 undefined"),
    (17, "넣은 순서대로", P, 'd = {"b": 1}\nd["a"] = 2\nprint(*d)', "expect", "b a"),
    (17, "넣은 순서대로", J, 'const m = new Map([["b", 1]]);\nm.set("a", 2);\nconsole.log([...m.keys()].join(" "));', "expect", "b a"),
    (17, "넣은 순서대로", K, kt('val m = mutableMapOf("b" to 1)\nm["a"] = 2\nprintln(m.keys.joinToString(" "))'), "expect", "b a"),
    (17, "넣은 순서대로", D, dart('final m = {"b": 1};\nm["a"] = 2;\nprint(m.keys.join(" "));'), "expect", "b a"),
    (18, "없는 키에 바로 append", G, go('m := map[string][]int{}\nm["a"] = append(m["a"], 1)\nfmt.Println(len(m["a"]))'), "expect", "1"),
    (19, "Number 함정", J, 'console.log(Number(""), NaN === NaN, NaN ?? "x");', "expect", "0 false NaN"),
    (19, "toDouble은 예외", K, kt('"미정".toDouble()'), "fail", "NumberFormatException"),
    (19, "double.parse는 예외", D, dart('double.parse("미정");'), "fail", "FormatException"),
    (20, "require는 IllegalArgumentException", K, kt('require(false) { "x" }'), "fail", "IllegalArgumentException"),
    (20, "catch는 모두 잡음", J, "try { null.x; } catch (e) { console.log(e.name); }", "expect", "TypeError"),
    (21, "문자열 + 숫자는 이어 붙임", J, 'console.log("105" + 1);', "expect", "1051"),
    (21, "문자열 + 숫자는 오류", P, 'print("105" + 1)', "fail", "TypeError"),
    (21, "문자열 + 숫자는 오류", G, go('s := "105"\nfmt.Println(s + 1)'), "fail", "mismatched types"),
    (21, "문자열 + 숫자는 오류", D, dart('print("105" + 1);'), "fail", "can't be assigned"),
    (22, "앞줄에 세미콜론이 없으면 이어서 읽힘", J, "let a = 1\nlet b = 2\n[a, b] = [b, a]\n", "fail", "ReferenceError"),
    (23, "||는 0도 바꿈", J, 'console.log(0 || -1, "" || "x", 0 ?? -1);', "expect", "-1 x 0"),
    (23, "or는 0도 바꿈", P, "print(0 or -1)", "expect", "-1"),
    (24, "정하지 않은 값도 만들어짐", G,
     "package main\nimport \"fmt\"\ntype Metal int\nfunc main() { fmt.Println(Metal(9)) }", "expect", "9"),
    (24, "enum은 없음", J, "enum Metal { A }", "fail", "SyntaxError"),
    (25, "빠지면 undefined", J, "const f = ({ a, b }) => b;\nconsole.log(f({ a: 1 }));", "expect", "undefined"),
    (25, "{ }로 묶은 인자는 빼도 됨", D, "void f({int? a}) => print(a);\n" + dart("f();"), "expect", "null"),
    (25, "required는 뺄 수 없음", D, "void f({required int a}) => print(a);\n" + dart("f();"), "fail", "required"),
    (27, "마지막 함수는 괄호 안에도 적음", K, "fun f(n: Int, g: (Int) -> Int) = g(n)\n" + kt("println(f(2, { n -> n * 2 }))"), "expect", "4"),
    (27, "=>는 없음", G, go("f := (n) => n * 2\nfmt.Println(f(1))"), "fail", "syntax error"),
    (28, "값으로 쓰는 if에는 else가 필요", K, kt('val s = if (true) "a"\nprintln(s)'), "fail", "else"),
    (28, "? :가 없음", K, kt('val s = true ? "a" : "b"\nprintln(s)'), "fail", ""),
    (28, "? :가 없음", G, go('s := true ? "a" : "b"\nfmt.Println(s)'), "fail", "unexpected"),
    (28, "if는 값이 아님", G, go('s := if true { "a" }\nfmt.Println(s)'), "fail", "unexpected"),
    (29, "continue에도 이름표", J, "let n = 0;\nouter: for (const a of [1, 2]) {\n  for (const b of [1, 2]) { n++; continue outer; }\n}\nconsole.log(n);", "expect", "2"),
    (29, "continue에도 이름표", K, kt("var n = 0\nouter@ for (a in 1..2) { for (b in 1..2) { n++; continue@outer } }\nprintln(n)"), "expect", "2"),
    (29, "continue에도 이름표", D, dart("var n = 0;\nouter:\nfor (final a in [1, 2]) { for (final b in [1, 2]) { n++; continue outer; } }\nprint(n);"), "expect", "2"),
    (30, "복사본", P, "a = [1, 2]\nb = a[:1]\nb[0] = 9\nprint(a[0])", "expect", "1"),
    (30, "복사본", J, "const a = [1, 2];\nconst b = a.slice(0, 1);\nb[0] = 9;\nconsole.log(a[0]);", "expect", "1"),
    (30, "복사본", D, dart("final a = [1, 2];\nfinal b = a.sublist(0, 1);\nb[0] = 9;\nprint(a[0]);"), "expect", "1"),
    (30, "subList는 원래 목록을 보여 줌", K, kt("val a = mutableListOf(1, 2)\nval b = a.subList(0, 1)\nval c = a.slice(0..0)\na[0] = 9\nprintln(\"${b[0]} ${c[0]}\")"), "expect", "9 1"),
    (31, "sum이 없음", J, "[1].sum();", "fail", "not a function"),
    (31, "sum이 없음", D, dart("print([1].sum);"), "fail", "sum"),
    (31, "빈 목록의 reduce는 오류", D, dart("print(<int>[].reduce((a, b) => a + b));"), "fail", "No element"),
    (31, "빈 목록의 fold는 시작값", D, dart("final n = <int>[].fold(0, (a, b) => a + b);\nprint(n);"), "expect", "0"),
    (32, "없는 키는 false", G, go('fmt.Println(map[string]bool{}["a"])'), "expect", "false"),
    (32, "set()은 빈 집합", P, "print(type({}).__name__, type(set()).__name__)", "expect", "dict set"),
    (33, "짧은 쪽에서 멈춤", K, kt("println(listOf(1, 2, 3).zip(listOf(1)).size)"), "expect", "1"),
    (33, "두 번째가 짧으면 오류", G, go("p := []int{1}\nfor i := range 2 {\nfmt.Println(p[i])\n}"), "fail", "out of range"),
    (33, "두 번째가 짧으면 오류", D, dart("final p = [1];\nprint(p[1]);"), "fail", "RangeError"),
    (33, "zip이 없음", J, "console.log([1].zip, typeof Iterator.zip);", "expect", "undefined undefined"),
    (33, "zip이 없음", D, dart("[1].zip([2]);"), "fail", "zip"),
    (35, "Error()가 있으면 오류로 씀", G, "package main\nimport \"fmt\"\ntype E struct{}\nfunc (E) Error() string { return \"x\" }\nfunc main() { var e error = E{}; fmt.Println(e) }", "expect", "x"),
    (35, "Exception은 물려받지 못함", D, "class E extends Exception {}\n" + dart("print(E());"), "fail", ""),
    (36, "joinToString의 기본값", K, kt("println(listOf(1, 2).joinToString())"), "expect", "1, 2"),
    (37, "length는 5", J, 'console.log("철광석🚢".length, [..."👨‍👩‍👧"].length);', "expect", "5 5"),
    (37, "length는 5", K, kt('println("철광석🚢".length)'), "expect", "5"),
    (37, "length는 5", D, dart('print("철광석🚢".length);'), "expect", "5"),
    (37, "len은 13", G, go('fmt.Println(len("철광석🚢"))'), "expect", "13"),
    (37, "이어 만든 그림 글자", P, 'print(len("👨‍👩‍👧"))', "expect", "5"),
    (38, "소수 셋째 자리까지", J, 'console.log((1.23456).toLocaleString("ko-KR"));', "expect", "1.235"),
    (39, "백틱 안에는 값을 못 넣음", G, go("n := 1\nfmt.Println(`${n}`, n)"), "expect", "${n} 1"),
    (40, "보기 좋은 출력과 내용 비교", P, "from dataclasses import dataclass\n@dataclass\nclass I:\n    n: int\nprint(I(1), I(1) == I(1))", "expect", "I(n=1) True"),
    (40, "보기 좋은 출력과 내용 비교", K, "data class I(val n: Int)\n" + kt('println("${I(1)} ${I(1) == I(1)}")'), "expect", "I(n=1) true"),
    (41, "===는 같은 하나인지", K, "data class I(val n: Int)\n" + kt("val a = I(1)\nval b = I(1)\nprintln(\"${a == b} ${a === b}\")"), "expect", "true false"),
    (41, "클래스의 ==는 같은 하나인지", D, "class I { final int n; I(this.n); }\n" + dart("print(I(1) == I(1));"), "expect", "false"),
    (42, "대입하면 같은 묶음", J, "const a = { n: 1 };\nconst b = a;\nb.n = 2;\nconsole.log(a.n);", "expect", "2"),
    (42, "대입하면 같은 묶음", K, "class I(var n: Int)\n" + kt("val a = I(1)\nval b = a\nb.n = 2\nprintln(a.n)"), "expect", "2"),
    (42, "대입하면 같은 묶음", D, "class I { int n; I(this.n); }\n" + dart("final a = I(1);\nfinal b = a;\nb.n = 2;\nprint(a.n);"), "expect", "2"),
    (42, "뒤에 적은 값이 이김", J, "const a = { p: 1 };\nconsole.log({ p: 2, ...a }.p);", "expect", "1"),
    (43, "Protocol은 실행 때 검사하지 않음", P, "from typing import Protocol\nclass A(Protocol):\n    def f(self): ...\ndef g(x: A): return x\nprint(g(1))", "expect", "1"),
    (43, "메서드가 없으면 실행 전 오류", G, "package main\ntype A interface{ F() }\ntype B struct{}\nfunc main() { var a A = B{}; a.F() }", "fail", "does not implement"),
    (44, "기본 타입에 못 더함", G, "package main\nfunc (n int) Won() {}\nfunc main() {}", "fail", "cannot define new methods"),
    (44, "prototype을 고치면 됨", J, "Number.prototype.won = function () { return this + 1; };\nconsole.log((15).won());", "expect", "16"),
    (45, "operator를 붙여야 +로 씀", K, "class W(val n: Int) { fun plus(o: W) = W(n + o.n) }\n" + kt("println((W(1) + W(2)).n)"), "fail", "operator"),
    (46, "밖에서 읽힘", P, "class B:\n    _n = 5\nprint(B()._n)", "expect", "5"),
    (46, "밖에서 못 읽음", J, "class B { #n = 0; }\nconsole.log(new B().#n);", "fail", "SyntaxError"),
    (46, "밖에서 못 읽음", K, "class B { private var n = 0 }\n" + kt("println(B().n)"), "fail", "private"),
    (46, "같은 파일 안에서는 읽힘", D, "class B { int _n = 3; }\n" + dart("print(B()._n);"), "expect", "3"),
    (47, "await를 빼면 Promise", J, "const f = async () => 1;\nconsole.log(f() instanceof Promise);", "expect", "true"),
    (47, "await를 빼면 Future", D, "Future<int> f() async => 1;\n" + dart("print(f() is Future);"), "expect", "true"),
    (49, "Map에 담음", D, 'import "dart:convert";\n' + dart("print(jsonDecode('{\"a\":1}') is Map);"), "expect", "true"),
    (49, "JSON이 없음", K, 'import kotlin.json.*\n' + kt("println(1)"), "fail", ""),
    (14, "골라내는 함수가 없음", G, go("fmt.Println(slices.Filter([]int{1}))", "slices"), "fail", "undefined"),
    (15, "바꾸는 함수가 없음", G, go("fmt.Println(slices.Map([]int{1}))", "slices"), "fail", "undefined"),
    (31, "더하는 함수가 없음", G, go("fmt.Println(slices.Sum([]int{1}))", "slices"), "fail", "undefined"),
    (18, "groupBy가 없음", D, dart("[1].groupBy((x) => x);"), "fail", "groupBy"),
    (6, "float64에는 빈 값을 못 담음", G, go("var p float64 = nil\nfmt.Println(p)"), "fail", "cannot use nil"),
    (50, "1월이 0", J, "console.log(new Date(2026, 0, 5).getMonth());", "expect", "0"),
    (51, "g가 없으면 오류", J, 'for (const m of "1".matchAll(/\\d/)) console.log(m);', "fail", "TypeError"),
    (51, "역따옴표로 감싸면 역슬래시 그대로", G, go("fmt.Println(`\\d`)"), "expect", "\\d"),
    (51, "따옴표 셋이면 역슬래시 그대로", K, kt('println("""\\d""")'), "expect", "\\d"),
    (52, "[T]만 적으면 오류", G, "package main\nfunc f[T](x T) {}\nfunc main() { f(1) }", "fail", ""),
    (52, "다른 값도 실행됨", P, "def f[T](x: list[T]) -> T:\n    return x[-1]\nprint(f((1, 2)))", "expect", "2"),
    (53, "new는 적어도 됨", D, "class A { int n = 1; }\n" + dart("print(new A().n);"), "expect", "1"),
    (53, "new가 꼭 필요함", J, "class A {}\nA();", "fail", "TypeError"),
    (54, "val이어도 안의 값은 바뀜", K, "class S { var n = 1 }\n" + kt("val s = S()\ns.n = 2\nprintln(s.n)"), "expect", "2"),
    (54, "this를 빼면 오류", J, "class S { n = 1; add() { n += 1; } }\nnew S().add();", "fail", "ReferenceError"),
    (55, "같은 꾸러미에서는 바로 만들 수 있음", G, "package main\nimport \"fmt\"\ntype I struct{ p int }\nfunc main() { fmt.Println(I{-1}.p) }", "expect", "-1"),
    (55, "require는 IllegalArgumentException", K, kt("try { require(false) } catch (e: IllegalArgumentException) { println(1) }"), "expect", "1"),
    (56, "get()이 없으면 한 번만 계산", K, "class P(var w: Int) { val a = w * 2; val b get() = w * 2 }\n" + kt("val p = P(1)\np.w = 5\nprintln(\"${p.a} ${p.b}\")"), "expect", "2 10"),
    (58, "static이 없음", K, "class M { static fun f() = 1 }\n" + kt("println(1)"), "fail", ""),
    (59, "이름이 같으면 뒤의 것만 남음", P, "class A:\n    def __init__(self): self.n = 1\n    def __init__(self, n): self.n = n\nA()", "fail", "TypeError"),
    (59, "이름이 같은 생성자는 오류", D, "class A { A(); A(int n); }\n" + dart("A();"), "fail", "already declared"),
    (59, "받는 인자가 다르면 여러 개", K, "class A(val n: Int) { constructor(s: String) : this(s.length) }\n" + kt('println(A("abc").n)'), "expect", "3"),
    (59, "cls는 물려받은 클래스", P, "class A:\n    @classmethod\n    def make(cls): return cls()\nclass B(A): pass\nprint(type(B.make()).__name__)", "expect", "B"),
    (60, "console.log는 toString을 쓰지 않음", J, "class A { n = 1; toString() { return 'x'; } }\nconsole.log(new A());", "expect", "A { n: 1 }"),
    (61, "품어도 한 종류가 아님", G, "package main\ntype A struct{}\ntype B struct{ A }\nfunc main() { var a A = B{}; _ = a }", "fail", "cannot use"),
    (61, "부모를 여럿 둠", P, "class A: pass\nclass B: pass\nclass C(A, B): pass\nprint(len(C.__bases__))", "expect", "2"),
    (61, "부모는 하나", D, "class A {}\nclass B {}\nclass C extends A, B {}\n" + dart("C();"), "fail", ""),
    (61, "부모는 하나", K, "open class A\nopen class B\nclass C : A(), B()\n" + kt("C()"), "fail", "supertype"),
    (62, "super보다 this가 먼저면 오류", J, "class A {}\nclass B extends A { constructor() { this.n = 1; super(); } }\nnew B();", "fail", "ReferenceError"),
    (63, "override를 빼면 오류", K, "open class A { open fun f() = 1 }\nclass B : A() { fun f() = 2 }\n" + kt("println(1)"), "fail", "override"),
    (63, "부모에 open이 없으면 오류", K, "open class A { fun f() = 1 }\nclass B : A() { override fun f() = 2 }\n" + kt("println(1)"), "fail", "final"),
    (63, "@override는 빼도 됨", D, "class A { int f() => 1; }\nclass B extends A { int f() => 2; }\n" + dart("print(B().f());"), "expect", "2"),
    (65, "빼먹으면 실행 전 오류", K, "abstract class A { abstract fun f(): Int }\nclass B : A()\n" + kt("B()"), "fail", "abstract"),
    (65, "빼먹으면 실행 전 오류", D, "abstract class A { int f(); }\nclass B extends A {}\n" + dart("B();"), "fail", "missing implementations"),
    (67, "instanceof로 확인", J, "class A {}\nconsole.log(new A() instanceof A, typeof new A());", "expect", "true object"),
    (67, "type()은 자식을 놓침", P, "class A(int): pass\nprint(type(A()) == int, isinstance(A(), int))", "expect", "False True"),
    (68, "이름을 붙이면 바로 못 부름", G, "package main\ntype A struct{}\nfunc (A) F() {}\ntype B struct{ a A }\nfunc main() { B{}.F() }", "fail", "undefined"),
    (69, "인터페이스에는 값을 저장할 수 없음", K, "interface A { val n: Int = 1 }\n" + kt("println(1)"), "fail", "nitializer"),
    (70, "빠뜨리면 실행 전 오류", D, "sealed class R {}\nclass A extends R {}\nclass B extends R {}\nint f(R r) => switch (r) { A() => 1 };\n" + dart("print(f(A()));"), "fail", "exhaustive"),
    (71, "읽기만 할 때는 nonlocal이 필요 없음", P, "def f():\n    n = 1\n    def g(): return n\n    return g\nprint(f()())", "expect", "1"),
    (71, "바꿀 때 nonlocal이 없으면 오류", P, "def f():\n    n = 1\n    def g():\n        n += 1\n    return g\nf()()", "fail", "UnboundLocalError"),
    (74, "None을 빼면 오류", P, "next(p for p in [1] if p > 2)", "fail", "StopIteration"),
    (74, "없으면 null", D, dart("print([1].where((p) => p > 2).firstOrNull);"), "expect", "null"),
    (75, "빈 목록", P, "print(any([]), all([]))", "expect", "False True"),
    (76, "빈 목록이면 오류", K, kt("println(listOf<Int>().maxBy { it })"), "fail", "NoSuchElementException"),
    (76, "같으면 앞의 것", P, "print(max([(1, 'a'), (1, 'b')], key=lambda x: x[0])[1])", "expect", "a"),
    (76, "같으면 앞의 것", K, kt('println(listOf(1 to "a", 1 to "b").maxBy { it.first }.second)'), "expect", "a"),
    (76, "같으면 앞의 것", G, go('fmt.Println(slices.MaxFunc([]string{"a", "b"}, func(a, b string) int { return 0 }))', "slices"), "expect", "a"),
    (77, "없는 값을 빼면 ValueError", P, "[1].remove(2)", "fail", "ValueError"),
    (77, "없는 값을 빼면 false", D, dart("print([1].remove(2));"), "expect", "false"),
    (77, "없는 값을 빼면 false", K, kt('println(mutableListOf("a").remove("b"))'), "expect", "false"),
    (79, "replace는 첫 하나만", J, 'console.log("aa".replace("a", "b"));', "expect", "ba"),
    (79, "replace는 모두", K, kt('println("aa".replace("a", "b"))'), "expect", "bb"),
    (86, "넘치면 그대로", K, kt("println(\"1234\".padStart(3, '0'))"), "expect", "1234"),
    (84, "utf8을 빼면 바이트", J, 'import fs from "node:fs";\nconst p = "./t";\nfs.writeFileSync(p, "a");\nconsole.log(typeof fs.readFileSync(p));', "expect", "object"),
    (85, "딱 절반", J, "console.log(Math.round(2.5), Math.round(-2.5));", "expect", "3 -2"),
    (85, "딱 절반", K, "import kotlin.math.*\n" + kt('println("${2.5.roundToInt()} ${(-2.5).roundToInt()}")'), "expect", "3 -2"),
    (85, "딱 절반", G, go("fmt.Println(math.Round(2.5), math.Round(-2.5))", "math"), "expect", "3 -3"),
    (85, "딱 절반", D, dart('print("${2.5.round()} ${(-2.5).round()}");'), "expect", "3 -3"),
]

jobs = [(f"q{i:02d}", lang, code) for i, (_, _, lang, code, _, _) in enumerate(CLAIMS)]
kinds = {f"q{i:02d}": x[4] for i, x in enumerate(CLAIMS)}
with tempfile.TemporaryDirectory() as work:
    # 컴파일이 실패해야 하는 Kotlin 코드는 한 번에 컴파일해서 파일별 오류를 읽는다.
    results = c.run_all([j for j in jobs if j[1] != K or kinds[j[0]] == "expect"
                         or CLAIMS[int(j[0][1:])][5].endswith(("Exception", "OutOfBounds"))], work)
    srcs = []
    for name, lang, code in jobs:
        if name not in results:
            f = Path(work) / "bad" / f"{name}.kt"
            f.parent.mkdir(exist_ok=True)
            f.write_text(f"package {name}\n{code}\n", encoding="utf-8")
            srcs.append(f)
    cp = c.kotlin_classpath()
    p = subprocess.run([c.tool("java"), "-cp", cp, "org.jetbrains.kotlin.cli.jvm.K2JVMCompiler", "-no-stdlib",
                        "-no-reflect", "-cp", cp, "-d", str(Path(work) / "badout"), *map(str, srcs)],
                       capture_output=True, text=True, encoding="utf-8")
    for f in srcs:
        errs = "\n".join(re.findall(rf"{f.name}:\d+:\d+: error: .*", p.stderr))
        results[f.stem] = (1 if errs else 0, "", errs)

bad = 0
for i, (no, what, lang, _, kind, value) in enumerate(CLAIMS):
    code, out, err = results[f"q{i:02d}"]
    good = (code == 0 and out == value) if kind == "expect" else (code != 0 and value in err)
    if not good:
        bad += 1
        print(f"다름: 카드 {no} {lang} {what}: 종료 {code} {out!r} {err[:300]}")
print(f"설명 확인 {len(CLAIMS) - bad}/{len(CLAIMS)}")
sys.exit(bool(bad))
