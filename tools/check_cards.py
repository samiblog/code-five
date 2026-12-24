"""카드의 형식을 살피고, 다섯 언어를 모두 실행해 출력이 같은지 확인한다."""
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
