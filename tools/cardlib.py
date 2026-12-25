"""카드 마크다운을 읽고, 다섯 언어로 실행하는 공통 함수."""
import concurrent.futures as cf
import os
import re
import shutil
import subprocess
import sys
import unicodedata
from pathlib import Path

LANGS = ["Python", "JavaScript", "Kotlin", "Go", "Dart"]
EXT = {"Python": "py", "JavaScript": "mjs", "Kotlin": "kt", "Go": "go", "Dart": "dart"}
ROOT = Path(__file__).resolve().parent.parent
KOTLIN_VERSION = "2.5.0"


def unquote(text):
    """`코드` 또는 `` 코드 `` 에서 코드만 꺼낸다."""
    m = re.fullmatch(r"(`+)(.*)\1", text.strip())
    if not m:
        raise ValueError(f"백틱으로 감싸지 않음: {text}")
    body = m[2]
    if len(m[1]) > 1 and body[:1] == " " and body[-1:] == " ":
        body = body[1:-1]
    return body


DETAIL = "### 자세히"


def read_detail(name, lines):
    """‘자세히’ 아래: 설명 여러 줄, 예제 코드, 그 출력"""
    detail, blocks = {"notes": []}, read_blocks(name, lines)
    for kind, text, _ in blocks:
        if kind == "항목" and re.match(r"\*\*[^*]+\*\* .", text):
            detail["notes"].append(text)
        elif kind not in ("코드", "출력"):
            raise ValueError(f"{name}: 자세히에 쓸 수 없는 줄: {text}")
    if [b[0] for b in blocks[len(detail["notes"]):]] != ["코드", "출력"]:
        raise ValueError(f"{name}: 자세히는 설명, 코드, 출력 순서여야 함")
    detail["code"], detail["output"], detail["fence"] = blocks[-2][1], blocks[-1][1], blocks[-2][2]
    return detail


def read_blocks(name, lines):
    """글을 [(종류, 내용, 울타리에 적은 언어)]로 나눈다. 종류: 제목, 문단, 항목, 코드, 출력"""
    blocks, fence, buf = [], None, []
    for line in lines:
        if fence is not None:
            if line == "```":
                blocks.append(("출력" if fence == "text" else "코드", "\n".join(buf), fence))
                fence = None
            else:
                buf.append(line)
        elif line.startswith("```"):
            fence, buf = line[3:], []
        elif line.startswith("## "):
            blocks.append(("제목", line[3:], ""))
        elif line.startswith("- "):
            blocks.append(("항목", line[2:], ""))
        elif line.startswith(("#", " ", "\t", ">", "|", "* ")) or re.match(r"\d+\. ", line):
            raise ValueError(f"{name}: 쓸 수 없는 줄: {line}")
        elif line:
            blocks.append(("문단", line, ""))
    if fence is not None:
        raise ValueError(f"{name}: 닫지 않은 코드")
    return blocks


def read_lesson(path):
    """lessons/언어/번호-이름.md 한 편"""
    name, lines = f"{path.parent.name}/{path.name}", path.read_text(encoding="utf-8").rstrip("\n").split("\n")
    lang = next(l for l in LANGS if l.lower() == path.parent.name)
    lesson = {"file": name, "lang": lang, "id": f"{path.parent.name}/{path.stem.split('-', 1)[1]}", "번호": int(path.stem.split("-")[0]),
              "title": lines[0].removeprefix("# "), "견줄 카드": "", "quiz": []}
    start = next(i for i, l in enumerate(lines) if l.startswith("## "))
    for l in lines[1:start]:
        if l:
            key, value = re.fullmatch(r"- (하는 일|견줄 카드): (.+)", l).groups()
            lesson[key] = value
    lesson["견줄 카드"] = [x for x in lesson["견줄 카드"].split(", ") if x]
    end = lines.index("## 확인 문제")
    lesson["blocks"] = read_blocks(name, lines[start:end])
    fence, buf = False, []
    for l in lines[end + 1:]:
        if fence:
            if l == "```":
                fence, lesson["quiz"][-1]["code"] = False, "\n".join(buf)
            else:
                buf.append(l)
        elif l.startswith("```"):
            fence, buf = True, []
        elif l in ("### 고르기", "### 출력"):
            lesson["quiz"].append({"kind": l[4:], "wrong": []})
        elif l:
            key, value = re.fullmatch(r"- (물음|답|보기|풀이): (.+)", l).groups()
            quiz = lesson["quiz"][-1]
            if key == "보기":
                quiz["wrong"].append(unquote(value) if quiz["kind"] == "출력" else value)
            else:
                quiz[key] = unquote(value) if quiz["kind"] == "출력" and key == "답" else value
    return lesson


def all_lessons():
    return [read_lesson(p) for l in LANGS for p in sorted((ROOT / "lessons" / l.lower()).glob("*.md"))]


def read_card(path):
    text = path.read_text(encoding="utf-8").split("\n")
    details = {}
    while DETAIL in text:
        at = text.index(DETAIL)
        lang = next(l[3:] for l in reversed(text[:at]) if l.startswith("## "))
        end = next(i for i in range(at, len(text)) if text[i].startswith("## "))
        details[lang] = read_detail(f"{path.name} {lang}", text[at + 1:end])
        del text[at:end]
    card = read_plain(path, text)
    for lang, detail in details.items():
        card["langs"][lang]["detail"] = detail
    return card


def read_plain(path, text):
    card = {"file": path.name, "langs": {}, "notes": [], "quiz": []}
    section, fence, buf = None, False, []
    for line in text:
        if fence:
            if line == "```":
                fence = False
                if section == "출력":
                    card["output"] = "\n".join(buf)
                elif section == "퀴즈":
                    card["quiz"][-1]["code"] = "\n".join(buf)
                else:
                    card["langs"][section] = {"code": "\n".join(buf)}
            else:
                buf.append(line)
        elif line.startswith("```"):
            fence, buf = True, []
        elif line.startswith("## "):
            section = line[3:]
        elif line.startswith("# "):
            card["title"] = line[2:]
        elif line.startswith("- ") and section is None:
            key, value = line[2:].split(": ", 1)
            card[key] = value
        elif line.startswith("- 핵심: "):
            card["langs"][section]["key"] = unquote(line[len("- 핵심: "):])
        elif line.startswith("- 가릴 곳: "):
            card["langs"][section]["hide"] = unquote(line[len("- 가릴 곳: "):])
        elif line.startswith("- 없음: ") and section in LANGS:
            card["langs"][section]["lack"] = line[len("- 없음: "):]
        elif line.startswith("### ") and section == "퀴즈":
            kind, _, lang = line[4:].partition(" ")
            if line[4:] == "없는 언어":
                kind, lang = "없는 언어", ""
            card["quiz"].append({"kind": kind, "lang": lang, "wrong": []})
        elif line.startswith("- ") and section == "퀴즈":
            quiz, (key, value) = card["quiz"][-1], line[2:].split(": ", 1)
            if key == "보기":
                quiz["wrong"].append(unquote(value))
            else:
                quiz[{"답": "answer", "풀이": "why", "물음": "ask"}[key]] = unquote(value) if key == "답" else value
        elif line.startswith("- ") and section == "눈여겨볼 차이":
            card["notes"].append(line[2:])
        elif line.strip():
            raise ValueError(f"{path.name}: 알 수 없는 줄: {line}")
    return card


def all_cards():
    return [read_card(p) for p in sorted((ROOT / "cards").glob("*.md"))]


def columns(line):
    line = line.replace("\t", "    ")
    return sum(2 if unicodedata.east_asian_width(c) in "WF" else 1 for c in line)


def kotlin_classpath():
    """Maven Central에서 받아 둔 코틀린 컴파일러 jar 폴더(KOTLIN_LIB)."""
    lib = Path(os.environ["KOTLIN_LIB"])
    return os.pathsep.join(str(p) for p in sorted(lib.glob("*.jar")))


def tool(name):
    return os.environ.get(name.upper()) or shutil.which(name) or sys.exit(f"{name} 없음")


def run(cmd, cwd):
    p = subprocess.run([str(c) for c in cmd], cwd=cwd, capture_output=True, text=True, encoding="utf-8", timeout=300)
    err = "\n".join(l for l in p.stderr.splitlines() if not l.startswith("Picked up JAVA_TOOL_OPTIONS"))
    return p.returncode, p.stdout.strip(), err


def runnable(lang, code):
    """퀴즈의 Go 코드는 짧게 보이려고 package와 import를 뺐다. 실행할 때만 붙인다."""
    return f'package main\n\nimport "fmt"\n\n{code}' if lang == "Go" and "package main" not in code else code


def run_kotlin(name, code, work):
    """오류가 날 수도 있는 Kotlin 코드 하나를 따로 컴파일해서 실행한다."""
    d, cp = Path(work) / name, kotlin_classpath()
    d.mkdir(parents=True)
    (d / "Main.kt").write_text(code + "\n", encoding="utf-8")
    bad, out, err = run([tool("java"), "-XX:TieredStopAtLevel=1", "-cp", cp,
                         "org.jetbrains.kotlin.cli.jvm.K2JVMCompiler", "-no-stdlib", "-no-reflect",
                         "-cp", cp, "-d", d, d / "Main.kt"], d)
    return (bad, out, err) if bad else run([tool("java"), "-cp", f"{d}{os.pathsep}{cp}", "MainKt"], d)


def run_all(jobs, work):
    """jobs: [(이름, 언어, 코드)] → {이름: (종료값, 출력, 오류)}"""
    work = Path(work)
    kotlin = [(n, c) for n, l, c in jobs if l == "Kotlin"]
    results = {}

    def compile_kotlin(items, out):
        srcs = []
        for name, code in items:
            d = work / "kt" / name
            d.mkdir(parents=True)
            (d / "Main.kt").write_text(f"package {name}\n\n{code}\n", encoding="utf-8")
            srcs.append(d / "Main.kt")
        return run([tool("java"), "-cp", kotlin_classpath(), "org.jetbrains.kotlin.cli.jvm.K2JVMCompiler",
                    "-no-stdlib", "-no-reflect", "-cp", kotlin_classpath(), "-d", out, *srcs], work)

    def one(name, lang, code):
        if lang == "Kotlin":
            return run([tool("java"), "-cp", f"{work / 'ktout'}{os.pathsep}{kotlin_classpath()}", f"{name}.MainKt"], work)
        d = work / name
        d.mkdir(parents=True)
        f = d / f"main.{EXT[lang]}"
        f.write_text(code + "\n", encoding="utf-8")
        cmd = {"Python": [tool("python3"), "-X", "utf8", f], "JavaScript": [tool("node"), f],
               "Go": [tool("go"), "run", f], "Dart": [tool("dart"), "run", f]}[lang]
        return run(cmd, d)

    if kotlin:
        code, out, err = compile_kotlin(kotlin, work / "ktout")
        if code:
            sys.exit(f"Kotlin 컴파일 실패\n{err}")
        if err:
            print(err)
    with cf.ThreadPoolExecutor(os.cpu_count()) as pool:
        futures = {pool.submit(one, *j): j[0] for j in jobs}
        for f in cf.as_completed(futures):
            results[futures[f]] = f.result()
    return results
