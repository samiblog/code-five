"""퀴즈의 답과 틀린 보기를 모두 실제로 돌려 확인한다.

빈칸: 틀린 보기를 넣은 코드는 오류가 나거나 다른 결과를 내야 한다. 같은 결과를 내면 그 보기도 맞는 답이다.
출력: 코드를 돌린 결과가 답과 같아야 한다. 답이 ‘오류’면 실행 전이나 실행 중에 멈춰야 한다.
카드 번호를 적으면 그 카드만 본다: python3 tools/check_quiz.py 21 35
"""
import concurrent.futures as cf
import os
import sys
import tempfile
from pathlib import Path

import cardlib as c

jobs = []  # (이름, 언어, 코드, 설명, 맞는지 보는 함수)
for card in c.all_cards():
    if sys.argv[1:] and card["번호"] not in sys.argv[1:]:
        continue
    for q in card["quiz"]:
        name, lang = f"{card['번호']} {q['kind']} {q['lang']}", q["lang"]
        if q["kind"] == "출력":
            def good(code, out, want=q["answer"]):
                return code != 0 if want == "오류" else code == 0 and out == want
            jobs.append((lang, q["code"], name, good))
        elif q["kind"] == "빈칸":
            v = card["langs"][lang]
            lines = v["code"].split("\n")
            at = next(i for i, l in enumerate(lines) if l.strip() == v["key"])
            for wrong in q["wrong"]:
                changed = [*lines[:at], lines[at].replace(v["key"], v["key"].replace(v["hide"], wrong)), *lines[at + 1:]]

                def differs(code, out, same=card["output"]):
                    return code != 0 or out != same
                jobs.append((lang, "\n".join(changed), f"{name} 보기 {wrong}", differs))


def one(i, lang, code, work):
    code = c.runnable(lang, code)
    if lang == "Kotlin":
        return c.run_kotlin(f"k{i}", code, work)
    return c.run_all([(f"q{i}", lang, code)], work)[f"q{i}"]


bad = 0
with tempfile.TemporaryDirectory() as work, cf.ThreadPoolExecutor(os.cpu_count()) as pool:
    runs = [pool.submit(one, i, lang, code, Path(work)) for i, (lang, code, _, _) in enumerate(jobs)]
    for (lang, code, name, good), run in zip(jobs, runs):
        status, out, err = run.result()
        if os.environ.get("VERBOSE"):
            print(f"{name}: {status} {out!r} {err.strip().splitlines()[:1]}")
        if not good(status, out):
            bad += 1
            print(f"다름: 카드 {name}: 종료 {status}, 출력 {out!r} {err[:300]}")
print(f"퀴즈 확인 {len(jobs) - bad}/{len(jobs)}")
sys.exit(bool(bad))
