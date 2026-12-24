"""서명한 APK 두 개(폰에 깔린 옛 판, 새 판)를 에뮬레이터에 깔고 판마다 지킬 기준을 확인한다.

쓰는 법: python tools/emulator_test.py 옛판.apk 새판.apk 화면을-담을-폴더 갈래
갈래는 use(덮어 설치, 복습, 퀴즈), cover(접은 화면), inner(펼친 화면) 가운데 하나다.
옛 판은 0.1.1이어야 한다. 폴드 5의 두 화면 크기를 흉내 내므로, 실제 접힘 동작은 폰에서 따로 봐야 한다.
"""
import re
import subprocess
import sys
import time
import xml.etree.ElementTree as ET
from pathlib import Path

import cardlib as c

OLD, NEW, SHOTS, PART = sys.argv[1], sys.argv[2], Path(sys.argv[3]), sys.argv[4]
APP = "io.github.samiblog.codefive"
COVER, INNER, DENSITY = (904, 2316), (1812, 2176), 420
CARDS = c.all_cards()
TOPICS = list(dict.fromkeys(k["주제"] for k in CARDS))
CARDS.sort(key=lambda k: TOPICS.index(k["주제"]))
size = COVER
passed = []


def adb(*args, check=True, binary=False):
    p = subprocess.run(["adb", *args], capture_output=True, timeout=90)
    if check and p.returncode:
        sys.exit(f"adb {args}: {p.stdout.decode()} {p.stderr.decode()}")
    return p.stdout if binary else p.stdout.decode("utf-8", "replace")


def flat(text):
    """견주기 쉽게 줄 이음표와 그림 글자를 뺀다. 그림 글자는 화면을 읽는 도구가 다른 글자로 바꾸기도 한다."""
    return re.sub("[\u2060\U00010000-\U0010ffff\ufffd]", "", text).replace("&#128674;", "")


def nodes():
    for _ in range(8):
        out = adb("exec-out", "uiautomator", "dump", "/dev/tty", check=False)
        m = re.search(r"<\?xml.*</hierarchy>", out, re.S)
        if m:
            seen = [(flat(n.get("text") or n.get("content-desc") or ""), [int(x) for x in re.findall(r"\d+", n.get("bounds"))])
                    for n in ET.fromstring(m[0]).iter("node")]
            # 느린 에뮬레이터에서 기본 홈 앱이 멈췄다는 창이 뜨면 닫는다. 이 앱이 멈춘 것이면 그대로 두어 시험이 실패한다.
            stuck = any("Launcher isn't responding" in t for t, _ in seen)
            button = next((b for t, b in seen if t == "Wait"), None)
            if not (stuck and button):
                return seen
            adb("shell", "input", "tap", str((button[0] + button[2]) // 2), str((button[1] + button[3]) // 2))
        time.sleep(1)
    sys.exit("화면을 읽지 못함")


def texts():
    return [t for t, _ in nodes() if t]


def fail(text):
    shot("fail")
    sys.exit(f"다름: {text}\n보이는 글: {texts()}")


def need(cond, text):
    if not cond:
        fail(text)


def wait(text, tries=12, area=None):
    """[text]가 보일 때까지 기다린다. area는 가로 자리의 범위(왼쪽, 오른쪽)."""
    for _ in range(tries):
        for t, b in nodes():
            if t == text and b[2] > b[0] and b[3] > b[1] and (not area or area[0] <= b[0] < area[1]):
                return b
        time.sleep(0.5)
    fail(f"‘{text}’이 보이지 않음")


def tap(text, area=None):
    b = wait(text, area=area)
    adb("shell", "input", "tap", str((b[0] + b[2]) // 2), str((b[1] + b[3]) // 2))
    time.sleep(0.4)


def shot(name):
    (SHOTS / f"{name}.png").write_bytes(adb("exec-out", "screencap", "-p", binary=True))


def resize(to):
    global size
    size = to
    adb("shell", "wm", "size", f"{to[0]}x{to[1]}")
    time.sleep(2)


def launch():
    adb("shell", "am", "start", "-W", "-n", f"{APP}/.MainActivity")


def restart():
    adb("shell", "am", "force-stop", APP)
    launch()


def ok(text):
    passed.append(text)
    print("확인:", text, flush=True)


def inside(seen):
    need(all(b[0] >= 0 and b[2] <= size[0] for _, b in seen), "글이 화면 옆으로 넘치지 않아야 함")


def unwrapped(seen, codes, what):
    """코드가 줄바꿈되지 않았는지: 글자 크기가 같은 코드끼리는 한 줄의 높이가 같아야 한다."""
    h = [(b[3] - b[1]) / (t.count("\n") + 1) for t, b in seen if t in codes]
    need(h and max(h) - min(h) < 3, f"{what} 줄바꿈이 없어야 함 {h}")


def shown_code(v):
    return flat(v["code"].replace("\t", "    "))


def open_first_card():
    tap("카드")
    tap(CARDS[0]["title"])


def browse_narrow():
    open_first_card()
    for i, card in enumerate(CARDS):
        wait(card["title"])
        wait(f"{i + 1} / {len(CARDS)}")
        seen = nodes()
        inside(seen)
        shot(f"cover-{card['번호'].zfill(2)}")
        keys = {lang: flat(v["key"]) for lang, v in card["langs"].items()}
        unwrapped(seen, keys.values(), f"{card['번호']}번 핵심에")
        have = [t for t, _ in seen]
        for lang, key in keys.items():
            need(key in have, f"{card['번호']}번 {lang} 핵심 줄이 보여야 함")
        lacks = sum("lack" in v for v in card["langs"].values())
        need(have.count("없음") == lacks, f"{card['번호']}번 ‘없음’ 표시는 {lacks}개여야 함")
        if card["번호"] in ("20", "29", "40", "43", "49"):
            for lang, v in card["langs"].items():
                tap(lang)
                wait("핵심 보기")
                time.sleep(0.6)
                seen = nodes()
                inside(seen)
                need(shown_code(v) in [t for t, _ in seen], f"{card['번호']}번 {lang} 코드 전체가 보여야 함")
                if lang == "Go":
                    shot(f"code-{card['번호']}")
                tap("핵심 보기")
        if card is not CARDS[-1]:
            tap("다음")
    tap("목록")
    ok(f"비행기 모드, 접은 화면: 카드 {len(CARDS)}장의 핵심 줄이 모두 보이고, 넘치거나 줄바꿈된 코드가 없음")


def browse_wide():
    open_first_card()
    pairs = 0
    for i, card in enumerate(CARDS):
        wait(card["title"])
        wait(f"{i + 1} / {len(CARDS)}")
        seen = nodes()
        inside(seen)
        shot(f"inner-{card['번호'].zfill(2)}")
        have = [t for t, _ in seen]
        codes = {lang: shown_code(v) for lang, v in card["langs"].items()}
        missing = [lang for lang in codes if codes[lang] not in have]
        if missing:
            pairs += 1
        for lang in missing:
            tap(lang, area=(size[0] // 2, size[0]))
            seen = nodes()
            inside(seen)
            unwrapped(seen, codes.values(), f"{card['번호']}번 {lang}에")
            need(codes[lang] in [t for t, _ in seen], f"{card['번호']}번 {lang} 코드 전체가 보여야 함")
        if not missing:
            unwrapped(seen, codes.values(), f"{card['번호']}번에")
        if card is not CARDS[-1]:
            tap("다음")
    tap("목록")
    ok(f"비행기 모드, 펼친 화면: 카드 {len(CARDS)}장의 다섯 언어 코드가 모두 보임 (두 언어씩 견주는 카드 {pairs}장)")


def plain(text):
    return flat(text.replace("`", ""))


def right_answer(seen):
    """화면의 글로 어느 문제인지 찾아 카드에 적힌 답을 돌려준다."""
    have = [t for t, _ in seen]
    for card in CARDS:
        for q in card["quiz"]:
            if q["kind"] == "없는 언어" and plain(q["ask"]) in have:
                return next(lang for lang, v in card["langs"].items() if "lack" in v)
            if q["kind"] == "출력" and flat(q["code"].replace("\t", "    ")) in have:
                return "오류가 납니다" if q["answer"] == "오류" else q["answer"]
            if q["kind"] == "빈칸" and f"빈칸에 들어갈 {q['lang']} 코드는?" in have and plain(card["하는 일"]) in have:
                return card["langs"][q["lang"]]["hide"]
    fail("어느 문제인지 찾지 못함")


def marked(seen, tag):
    """‘정답’이나 ‘오답’ 표시와 같은 줄에 있는 보기"""
    at = [b for t, b in seen if t == tag]
    if not at:
        return None
    x, y = at[0][0], (at[0][1] + at[0][3]) / 2
    row = [(b[0], t) for t, b in seen if t and t != tag and b[1] <= y <= b[3] and b[0] < x <= b[0] + (b[2] - b[0]) + 200]
    return max(row)[1] if row else None


def solve(n, total, how):
    wait(f"{n} / {total}")
    seen = nodes()
    inside(seen)
    want = right_answer(seen)
    if how == "모르겠음":
        tap("모르겠음")
    else:
        low = min(b[1] for t, b in seen if t == want)
        options = [t for t, b in seen if t and b[1] >= low - 1000]
        others = {plain_option(o) for card in CARDS for q in card["quiz"] for o in q["wrong"]} | set(c.LANGS)
        pick = want if how == "정답" else [t for t in options if t in others and t != want][-1]
        b = [b for t, b in seen if t == pick][-1]
        adb("shell", "input", "tap", str((b[0] + b[2]) // 2), str((b[1] + b[3]) // 2))
    wait({"정답": "맞았습니다", "오답": "틀렸습니다", "모르겠음": "답을 확인해 보세요"}[how])
    seen = nodes()
    inside(seen)
    need(marked(seen, "정답") == want, f"정답 표시는 ‘{want}’에 있어야 함: {marked(seen, '정답')}")
    return want


def plain_option(text):
    return "오류가 납니다" if text == "오류" else flat(text)


SHOTS.mkdir(parents=True, exist_ok=True)
for name in ("window_animation_scale", "transition_animation_scale", "animator_duration_scale"):
    adb("shell", "settings", "put", "global", name, "0")
# 느린 에뮬레이터에서는 기본 홈 앱이 멈췄다는 창이 이 앱을 덮어 누르기를 가로챈다. 창은 숨기고, 이 앱이 멈췄는지는 끝에 기록으로 본다.
adb("shell", "settings", "put", "global", "hide_error_dialogs", "1")
adb("shell", "cmd", "connectivity", "airplane-mode", "enable")
need(adb("shell", "settings", "get", "global", "airplane_mode_on").strip() == "1", "비행기 모드")
adb("shell", "wm", "density", str(DENSITY))
resize(COVER)
adb("uninstall", APP, check=False)


def use():
    """옛 판에서 쓰던 기록을 이어받고, 복습과 퀴즈가 끝까지 되는지"""
    # 옛 판에서 한 장을 보고, 두 번째 카드를 보다가 새 판을 덮어 깐다.
    adb("install", OLD)
    launch()
    tap("시작하기")
    tap("가려 맞히기")
    tap("JavaScript 답 확인하기")
    tap("알겠음")
    wait("2 / 3")
    adb("install", "-r", NEW)
    code = int(re.search(r"versionCode=(\d+)", adb("shell", "dumpsys", "package", APP))[1])
    need(code >= 2, f"새 판이 깔려야 함: {code}")
    need("android.permission.INTERNET" not in adb("shell", "dumpsys", "package", APP), "인터넷 권한이 없어야 함")
    launch()
    wait("이어 보기")
    wait("보던 카드가 2장 남아 있습니다.")
    shot("home-today")
    tap("카드")
    wait("3일 뒤 복습")
    shot("home-cards")
    ok("폰에 깔린 0.1.1 위에 덮어 설치해도 학습 기록과 보던 자리가 남음")

    tap("오늘")
    tap("이어 보기")
    wait("2 / 3")
    second = next(k for k in CARDS if k["번호"] == "2")
    wait(second["title"])
    tap("가려 맞히기")
    wait("답 확인하기")
    hidden = second["langs"]["Kotlin"]["key"]
    need(hidden not in texts(), "가린 답이 보이지 않아야 함")
    shot("fold-1-cover")
    resize(INNER)
    wait("답 확인하기")
    wait(second["title"])
    need(not any(hidden in t for t in texts()), "펼친 화면에서도 답을 가려야 함")
    shot("fold-2-inner")
    tap("답 확인하기")
    wait("알겠음")
    resize(COVER)
    wait("헷갈림")
    need(hidden in texts(), "답이 보여야 함")
    restart()
    tap("이어 보기")
    wait("2 / 3")
    wait("알겠음")
    ok("카드를 보다가 접고 펴거나 앱이 꺼져도 같은 카드, 같은 단계가 이어짐")
    tap("헷갈림")
    wait("3 / 3")
    tap("가려 맞히기")
    tap("답 확인하기")
    tap("알겠음")
    wait("이번 묶음을 다 봤습니다")
    shot("study-done")
    tap("처음으로")

    tap("퀴즈")
    shot("home-quiz")
    tap("10문제 풀기")
    plan = ["정답", "오답", "모르겠음", "정답", "정답", "오답", "정답", "정답", "정답", "정답"]
    for n, how in enumerate(plan, 1):
        want = solve(n, 10, how)
        shot(f"quiz-{n:02d}")
        if n == 4:
            resize(INNER)
            wait("4 / 10")
            need(marked(nodes(), "정답") == want, "펼쳐도 같은 문제와 답이 이어져야 함")
            shot("quiz-04-inner")
            resize(COVER)
            restart()
            tap("퀴즈")
            tap("이어 풀기")
            wait("4 / 10")
            wait("맞았습니다")
        tap("결과 보기" if n == 10 else "다음 문제")
        if n == 5:
            resize(INNER)
            shot("quiz-06-inner")
            solve(6, 10, plan[5])
            resize(COVER)
            plan[5] = None
            tap("다음 문제")
            break
    for n in range(7, 11):
        solve(n, 10, plan[n - 1])
        tap("결과 보기" if n == 10 else "다음 문제")
    wait("10문제 중 7문제를 맞혔습니다")
    shot("quiz-done")
    tap("오답 다시")
    for n in range(1, 4):
        solve(n, 3, "정답")
        tap("결과 보기" if n == 3 else "다음 문제")
    wait("3문제 중 3문제를 맞혔습니다")
    ok("퀴즈: 고른 답을 카드에 적힌 정답과 똑같이 채점하고, 접고 펴거나 앱이 꺼져도 풀던 문제가 이어짐")
    tap("나가기")
    tap("오늘")

    adb("root")
    time.sleep(3)
    adb("wait-for-device")
    adb("shell", "settings", "put", "global", "auto_time", "0")
    now = int(adb("shell", "date", "+%s"))
    adb("shell", "date", f"@{now + 86400}")
    restart()
    wait(f"복습할 카드 1장, 새 카드 {len(CARDS) - 3}장이 있습니다.")
    tap("시작하기")
    wait("1 / 4")
    wait(second["title"])
    ok("헷갈린 카드가 다음 날 가장 먼저 나옴")
    tap("나가기")


def cover():
    install_new()
    browse_narrow()
    tap("없는 기능")
    time.sleep(1)
    shot("home-lacks")
    inside(nodes())
    tap("전체")

    resize(COVER)
    adb("shell", "settings", "put", "system", "font_scale", "1.3")
    time.sleep(2)
    restart()
    for tab in ("카드", "퀴즈"):
        tap(tab)
        inside(nodes())
        shot(f"font130-{tab}")
    tap("10문제 풀기")
    solve(1, 10, "오답")
    shot("font130-quiz")
    adb("shell", "cmd", "uimode", "night", "yes")
    time.sleep(2)
    shot("dark-quiz")
    tap("나가기")
    open_first_card()
    inside(nodes())
    shot("dark-card")
    ok("글자 크기를 1.3배로 키워도 화면 밖으로 나간 글이 없음")


def inner():
    install_new()
    resize(INNER)
    shot("home-inner")
    browse_wide()


def install_new():
    adb("install", NEW)
    launch()
    wait("시작하기")


def healthy():
    """이 앱이 멈추거나 꺼진 기록이 없는지"""
    log = adb("logcat", "-d", "-b", "main,system,crash")
    bad = [x for x in log.splitlines() if re.search(rf"ANR in {APP}|Process: {APP}", x)]
    need(not bad, f"앱이 멈추거나 꺼진 기록이 없어야 함: {bad[:3]}")
    ok("앱이 멈추거나 저절로 꺼진 기록이 없음")


{"use": use, "cover": cover, "inner": inner}[PART]()
healthy()
print(f"\n모두 통과: {len(passed)}가지")
