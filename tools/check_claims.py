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
