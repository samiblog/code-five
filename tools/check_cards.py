"""카드의 형식을 살피고, 다섯 언어를 모두 실행해 출력이 같은지 확인한다.

카드 번호를 적으면 그 카드만 실행한다: python3 tools/check_cards.py 53 54
"""
import subprocess
import sys
import tempfile

import cardlib as c

TARGET, LIMIT = 40, 44   # 한 줄 글자 수: 목표와 한도 (한글은 두 자)
MAX_LINES = 24

cards, problems = c.all_cards(), []
for i, card in enumerate(cards, 1):
    f = card["file"]
    if int(card["번호"]) != i:
        problems.append(f"{f}: 번호가 {i}이 아님")
    if list(card["langs"]) != c.LANGS:
        problems.append(f"{f}: 언어 순서가 다름")
    if not card["notes"]:
        problems.append(f"{f}: 눈여겨볼 차이가 없음")
    lacks = [l for l, v in card["langs"].items() if "lack" in v]
    kinds = [q["kind"] for q in card["quiz"]]
    if "빈칸" not in kinds or "출력" not in kinds:
        problems.append(f"{f}: 빈칸과 출력 문제가 하나씩은 있어야 함")
    if "없는 언어" in kinds and len(lacks) != 1:
        problems.append(f"{f}: ‘없는 언어’ 문제의 답이 하나가 아님: {lacks}")
    for q in card["quiz"]:
        options = [q["answer"]] if q["kind"] == "출력" else [card["langs"][q["lang"]]["hide"]] if q["lang"] else []
        options += q["wrong"]
        if q["kind"] != "없는 언어" and (len(options) != 4 or len(set(options)) != 4):
            problems.append(f"{f} {q}: 보기는 서로 다른 넷이어야 함")
        if q["kind"] == "출력" and not q.get("why"):
            problems.append(f"{f} {q}: 풀이가 없음")
        for l in q.get("code", "").split("\n"):
            if c.columns(l) > LIMIT:
                problems.append(f"{f} 퀴즈: {c.columns(l)}자: {l.strip()}")
    for lang, v in card["langs"].items():
        lines = v["code"].split("\n")
        if [l.strip() for l in lines].count(v["key"]) != 1:
            problems.append(f"{f} {lang}: 핵심이 코드에 한 번 나오는 줄이 아님")
        if lang != "Python" and v["key"].count(v.get("hide") or "\0") != 1:
            problems.append(f"{f} {lang}: 가릴 곳이 핵심에 한 번 나오지 않음")
        if len(lines) > MAX_LINES:
            problems.append(f"{f} {lang}: {len(lines)}줄")
        for l in lines:
            if c.columns(l) > LIMIT:
                problems.append(f"{f} {lang}: {c.columns(l)}자: {l.strip()}")
            elif c.columns(l) > TARGET:
                print(f"참고 {f} {lang}: {c.columns(l)}자: {l.strip()}")

for name, args in [("python3", ["--version"]), ("node", ["--version"]), ("go", ["version"]), ("dart", ["--version"])]:
    print(subprocess.run([c.tool(name), *args], capture_output=True, text=True).stdout.strip())
print("Kotlin", c.KOTLIN_VERSION)

cards = [k for k in cards if not sys.argv[1:] or k["번호"] in sys.argv[1:]]
jobs = [(f"c{int(k['번호']):02d}_{l.lower()}", l, v["code"]) for k in cards for l, v in k["langs"].items()]
with tempfile.TemporaryDirectory() as work:
    results = c.run_all(jobs, work)
ok = 0
for card in cards:
    for lang in c.LANGS:
        code, out, err = results[f"c{int(card['번호']):02d}_{lang.lower()}"]
        if code == 0 and out == card["output"] and not err:
            ok += 1
        else:
            problems.append(f"{card['file']} {lang}: 종료 {code}, 출력 {out!r}\n{err}")
print(f"실행 {ok}/{len(cards) * 5}, 카드 {len(cards)}장")
if problems:
    sys.exit("\n".join(problems))
print("모두 같음")
