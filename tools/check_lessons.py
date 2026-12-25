"""언어별 과정(lessons)과 카드의 ‘자세히’에 있는 코드를 모두 실행해, 적어 둔 출력과 같은지 확인한다.

출력을 `오류: 말`로 적은 코드는 실행 전이나 실행 중에 멈추고, 오류에 그 말이 있어야 한다.
언어 이름을 적으면 그 언어만 본다: python3 tools/check_lessons.py kotlin go
"""
import re
import subprocess
import sys
import tempfile
from pathlib import Path

import cardlib as c

LIMIT, LESSON_LINES, DETAIL_LINES = 44, 26, 18
problems, jobs = [], []   # jobs: (이름, 언어, 코드, 어디, 바라는 출력)


def add(lang, code, want, where, lines):
    rows = code.split("\n")
    if len(rows) > lines:
        problems.append(f"{where}: 코드가 {len(rows)}줄 (한도 {lines})")
    for l in rows + want.split("\n"):
        if c.columns(l) > LIMIT:
            problems.append(f"{where}: {c.columns(l)}자 (한도 {LIMIT}): {l.strip()}")
    if lang == "Go" and re.search(r"^ ", code, re.M):
        problems.append(f"{where}: Go 코드는 탭으로 들여 씀")
    jobs.append((f"j{len(jobs):04d}", lang, c.runnable(lang, code), where, want))


def prose(text, where):
    if text.count("`") % 2 or text.count("**") % 2:
        problems.append(f"{where}: 짝이 맞지 않는 표시: {text}")
    if "—" in text or "](" in text or len(text) > 380:
        problems.append(f"{where}: 줄표나 링크가 있거나 너무 긴 글: {text[:60]}")


def check_detail(where, lang, detail):
    if not 3 <= len(detail["notes"]) <= 5:
        problems.append(f"{where}: 설명은 셋에서 다섯 줄")
    for n in detail["notes"]:
        prose(n, where)
    if detail["fence"] != lang.lower():
        problems.append(f"{where}: 코드 울타리에 {lang.lower()}라고 적어야 함")
    add(lang, detail["code"], detail["output"], where, DETAIL_LINES)


def check_lesson(lesson, ids):
    where, lang = lesson["file"], lesson["lang"]
    if not lesson.get("하는 일"):
        problems.append(f"{where}: 하는 일이 없음")
    for card in lesson["견줄 카드"]:
        if card not in ids:
            problems.append(f"{where}: 없는 카드 {card}")
    blocks = lesson["blocks"]
    if blocks[0][0] != "제목" or sum(b[0] == "코드" for b in blocks) < 2:
        problems.append(f"{where}: 제목으로 시작하고 코드가 둘은 있어야 함")
    for i, (kind, text, fence) in enumerate(blocks):
        if kind == "코드":
            if fence != lang.lower() or i + 1 == len(blocks) or blocks[i + 1][0] != "출력":
                problems.append(f"{where}: {lang.lower()} 코드 바로 뒤에 출력이 있어야 함: {text[:40]!r}")
                continue
            add(lang, text, blocks[i + 1][1], where, LESSON_LINES)
        elif kind != "출력":
            prose(text, where)
    if len(lesson["quiz"]) < 2 or "출력" not in [q["kind"] for q in lesson["quiz"]]:
        problems.append(f"{where}: 확인 문제는 둘 이상, 그 가운데 하나는 출력")
    for q in lesson["quiz"]:
        options = q["wrong"] + [q.get("답")]
        if len(set(options)) != 4 or len(options) != 4 or not q.get("풀이"):
            problems.append(f"{where}: 서로 다른 보기 넷과 풀이가 있어야 함: {q}")
        prose(q.get("풀이", ""), where)
        if q["kind"] == "출력":
            add(lang, q["code"], q["답"], f"{where} 확인 문제", LESSON_LINES)
            if q["답"] == "오류":
                jobs[-1] = (*jobs[-1][:4], "오류: ")
        else:
            if not q.get("물음"):
                problems.append(f"{where}: 물음이 없음")
            for text in options:
                prose(text or "", where)


def run_jobs():
    bad = [j for j in jobs if j[4].startswith("오류: ")]
    with tempfile.TemporaryDirectory() as work:
        results = c.run_all([j[:3] for j in jobs if j[1] != "Kotlin" or j not in bad], work)
        # 멈춰야 하는 Kotlin 코드는 하나씩 컴파일해 본다.
        for name, lang, code, _, _ in bad:
            if lang == "Kotlin":
                results[name] = c.run_kotlin(name, code, work)
    good = 0
    for name, lang, _, where, want in jobs:
        code, out, err = results[name]
        said = re.sub("\x1b\\[[0-9;]*m", "", f"{out}\n{err}")
        if code and want.removeprefix("오류: ") in said if want.startswith("오류: ") else code == 0 and out == want.strip() and not err:
            good += 1
        else:
            problems.append(f"{where}: 종료 {code}\n  바란 것 {want!r}\n  나온 것 {out!r}\n  {err[:600]}")
    print(f"실행 {good}/{len(jobs)}")


def finish():
    if problems:
        sys.exit("\n".join(problems))
    print("모두 같음")


if __name__ == "__main__":
    langs = [l for l in c.LANGS if not sys.argv[1:] or l.lower() in sys.argv[1:]]
    cards, lessons = c.all_cards(), c.all_lessons()
    ids = [k["file"][:-3].split("-", 1)[1] for k in cards]
    for lang in langs:
        mine = [l for l in lessons if l["lang"] == lang]
        if [l["번호"] for l in mine] != list(range(1, len(mine) + 1)) or len({l["id"] for l in mine}) != len(mine):
            problems.append(f"{lang}: 과정 번호나 이름이 겹치거나 빔")
        for l in mine:
            check_lesson(l, ids)
        for k in cards:
            if "detail" not in k["langs"][lang]:
                problems.append(f"{k['file']} {lang}: 자세히가 없음")
            else:
                check_detail(f"{k['file']} {lang}", lang, k["langs"][lang]["detail"])
        print(f"{lang}: 과정 {len(mine)}편, 확인 문제 {sum(len(l['quiz']) for l in mine)}개")
    run_jobs()
    finish()
