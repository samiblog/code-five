"""서명한 APK들을 에뮬레이터에 깔고 판마다 지킬 기준을 확인한다.

쓰는 법: python tools/emulator_test.py APK-폴더 화면을-담을-폴더 갈래
폴더에는 old.apk(0.1.1), prev.apk(바로 앞 판), new.apk(새 판), trial.apk(새 판과 같고 카드만 이 컴퓨터에서 받는다)가 있어야 한다.
갈래: use(덮어 설치, 복습, 퀴즈), cover(접은 화면), inner-1과 inner-2(펼친 화면, 카드를 절반씩), lesson-언어(그 언어의 과정과 문법 모음), update(끊기거나 망가진 카드 받기), live(GitHub에서 진짜로 받기)
폴드 5의 두 화면 크기를 흉내 내므로, 실제 접힘 동작은 폰에서 따로 봐야 한다.
"""
import http.server
import re
import subprocess
import sys
import tempfile
import threading
import time
import xml.etree.ElementTree as ET
import zipfile
from pathlib import Path

import bundle_cards
import cardlib as c

APKS, SHOTS, PART = Path(sys.argv[1]), Path(sys.argv[2]), sys.argv[3]
OLD, PREV, NEW, TRIAL = (str(APKS / f"{n}.apk") for n in ("old", "prev", "new", "trial"))
APP = "io.github.samiblog.codefive"
COVER, INNER, DENSITY = (904, 2316), (1812, 2176), 420


def from_apk(apk):
    """시험할 앱에 담긴 카드와 과정을 꺼낸다. 저장소에 더 새로운 카드가 있어도 앱에 든 것과 견준다."""
    root = Path(tempfile.mkdtemp())
    with zipfile.ZipFile(apk) as z:
        for name in z.namelist():
            m = re.fullmatch(r"assets/(?:(python|javascript|kotlin|go|dart)/)?([\w-]+\.md|version\.txt)", name)
            if m:
                to = root / ("lessons/" + m[1] if m[1] else "cards") / m[2]
                to.parent.mkdir(parents=True, exist_ok=True)
                to.write_bytes(z.read(name))
    return root


# live는 저장소의 카드를 GitHub에서 받는 시험이라 저장소의 것과 견준다.
if PART != "live":
    c.ROOT = from_apk(NEW)
CARDS = c.all_cards()
LESSONS = c.all_lessons()
# 앱(Card.kt)이 주제를 놓는 순서
TOPICS = ["변수, 타입, 빈 값", "함수와 흐름", "목록과 사전", "문자열 다루기", "실패 다루기",
          "클래스와 구조체", "클래스와 상속", "동시에 처리하기", "핵심 라이브러리"]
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


def first_tap(text, then):
    """앱을 막 깔고 연 뒤의 첫 누르기. 갓 켜진 에뮬레이터는 바빠서 누르기를 흘릴 때가 있어, 그대로면 다시 누른다."""
    for n in range(4):
        tap(text)
        for _ in range(4):
            if any(t == then for t in texts()):
                return
            time.sleep(1)
        print(f"  ‘{text}’ 다시 누름 {n + 1}", flush=True)
    fail(f"‘{text}’을 눌러도 ‘{then}’이 나오지 않음")


def shot(name):
    (SHOTS / f"{name}.png").write_bytes(adb("exec-out", "screencap", "-p", binary=True))


def resize(to):
    global size
    size = to
    adb("shell", "wm", "size", f"{to[0]}x{to[1]}")
    time.sleep(2)


def launch():
    adb("shell", "am", "start", "-W", "-n", f"{APP}/.MainActivity")
    for _ in range(30):
        if re.search(rf"mCurrentFocus=.*{APP}/", adb("shell", "dumpsys", "window")):
            break
        time.sleep(1)
    time.sleep(1)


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
    # 화면 아래로 잘린 코드는 높이가 줄어 보이므로 뺀다.
    bar = min((b[1] for t, b in seen if t == "목록"), default=size[1])
    h = [(b[3] - b[1]) / (t.count("\n") + 1) for t, b in seen if t in codes and b[3] < bar - 100]
    need(h and max(h) - min(h) < 3, f"{what} 줄바꿈이 없어야 함 {h}")


def shown_code(v):
    return flat(v["code"].replace("\t", "    "))


def open_first_card():
    first_tap("카드", "없는 기능")
    tap(CARDS[0]["title"])


def swipe(up):
    """화면의 절반쯤 민다. up이면 아래쪽 글이 올라온다."""
    x, a, b = size[0] // 2, size[1] * 68 // 100, size[1] * 36 // 100
    adb("shell", "input", "swipe", str(x), str(a if up else b), str(x), str(b if up else a), "900")
    time.sleep(0.7)


def to_top():
    for _ in range(2):
        for _ in range(4):
            adb("shell", "input", "swipe", str(size[0] // 2), str(size[1] * 30 // 100), str(size[0] // 2), str(size[1] * 80 // 100), "80")
        time.sleep(1)


def read_down(want, what, limit=30):
    """아래로 밀면서 want의 글을 모두 만나는지 본다."""
    left, before = [flat(w) for w in want], None
    for _ in range(limit):
        seen = nodes()
        inside(seen)
        have = [t for t, _ in seen]
        left = [w for w in left if w not in have]
        if not left or seen == before:
            break
        before = seen
        swipe(True)
    need(not left, f"{what}: 보이지 않는 글 {left[:2]}")


def detail_texts(v):
    d = v["detail"]
    return [plain(n) for n in d["notes"]] + [tabs(d["code"]), d["output"].removeprefix("오류: ")]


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
        if card["번호"] in ("1", "49", "61", "70"):
            for lang, v in card["langs"].items():
                tap(lang)
                read_down([shown_code(v)] + detail_texts(v), f"{card['번호']}번 {lang} 펼침")
                if lang == "Go":
                    shot(f"open-{card['번호']}")
                to_top()
                tap(lang)
                need(shown_code(v) not in texts() or shown_code(v) == flat(v["key"]), f"{card['번호']}번 {lang} 다시 접혀야 함")
        if card is not CARDS[-1]:
            tap("다음")
    tap("목록")
    ok(f"비행기 모드, 접은 화면: 카드 {len(CARDS)}장의 핵심 줄이 모두 보이고, 넘치거나 줄바꿈된 코드가 없음. 언어를 누르면 코드와 자세한 설명이 끝까지 펼쳐짐")


def browse_wide(half):
    open_first_card()
    pairs, middle = 0, len(CARDS) // 2
    for i, card in enumerate(CARDS):
        if half == 2 and i < middle:
            adb("shell", "input", "tap", str(size[0] * 3 // 4), str(sum(NEXT[1::2]) // 2)) if i else NEXT.extend(wait("다음"))
            if not i:
                tap("다음")
            time.sleep(0.6)
            continue
        if half == 1 and i == middle:
            break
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
        if card["번호"] in ("1", "61"):
            tap("자세히 ▾")
            read_down(detail_texts(card["langs"]["Python"]), f"{card['번호']}번 펼친 화면의 자세히")
            shot(f"inner-open-{card['번호']}")
            to_top()
        if card is not CARDS[-1]:
            tap("다음")
    tap("목록")
    ok(f"비행기 모드, 펼친 화면: 카드 {len(CARDS)}장의 {half}번째 절반에서 다섯 언어 코드가 모두 보임 (두 언어씩 견주는 카드 {pairs}장)")


def plain(text):
    """화면에 나오는 모양: 코드 표시와 굵은 글자 표시를 뺀다. 코드 안의 별표는 남긴다."""
    return flat("".join(p if i % 2 else p.replace("**", "") for i, p in enumerate(text.split("`"))))


def tabs(code):
    return code.replace("\t", "    ")


def lesson_answer(q):
    if q["kind"] == "고르기":
        return plain(q["답"])
    return "오류가 납니다" if q["답"] == "오류" else flat(q["답"])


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
    for lesson in LESSONS:
        for q in lesson["quiz"]:
            if f"{lesson['lang']} 과정" in have and (flat(tabs(q["code"])) in have if q.get("code") else plain(q["물음"]) in have):
                if q["kind"] == "출력" or plain(q["물음"]) in have:
                    return lesson_answer(q)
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
        others |= {plain(o) if q["kind"] == "고르기" else plain_option(o) for l in LESSONS for q in l["quiz"] for o in q["wrong"]}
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
    first_tap("시작하기", "가려 맞히기")
    tap("가려 맞히기")
    tap("JavaScript 답 확인하기")
    tap("알겠음")
    wait("2 / 3")
    adb("install", "-r", NEW)
    code = int(re.search(r"versionCode=(\d+)", adb("shell", "dumpsys", "package", APP))[1])
    need(code >= 4, f"새 판이 깔려야 함: {code}")
    asked = set(re.findall(r"(android\.permission\.\w+)", adb("shell", "dumpsys", "package", APP)))
    need(asked == {"android.permission.INTERNET"}, f"권한은 인터넷 하나여야 함: {asked}")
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
    for tab in ("카드", "언어", "퀴즈"):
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


NEXT = []


def inner(half):
    install_new()
    resize(INNER)
    shot("home-inner")
    browse_wide(half)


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


MODE = {"now": "down", "hits": 0, "done": 0}


class Cards(http.server.BaseHTTPRequestHandler):
    """카드를 내보내는 흉내를 낸다. MODE["now"]에 따라 끊거나, 멈추거나, 망가진 것을 준다."""

    def do_GET(self):
        kind, body = MODE["now"], MODE.get("body", b"")
        MODE["hits"] += 1
        if kind == "error":
            self.send_error(503)
        else:
            if kind == "slow":
                time.sleep(8)
            self.send_response(200)
            self.send_header("Content-Length", str(len(body)))
            self.end_headers()
            try:
                self.wfile.write(body[: len(body) // 2] if kind in ("cut", "stall") else body)
                self.wfile.flush()
                if kind == "stall":
                    time.sleep(15)
            except OSError:
                pass
        self.close_connection = True
        MODE["done"] += 1

    def log_message(self, *args):
        pass


def bundle(version, change=lambda body: body, extra=(), lessons=()):
    """지금 카드로 판 번호가 [version]인 묶음을 만든다. change로 내용을 바꾸고, sha256은 다시 맞춘다."""
    text = bundle_cards.build()
    body = text[: text.rindex("sha256 ")]
    body = re.sub(r"^version .*$", f"version {version}", body, count=1, flags=re.M)
    body = re.sub(r"^date .*$", "date 2026-12-31", body, count=1, flags=re.M)
    body = re.sub(r"^cards .*$", f"cards {len(CARDS) + len(extra)}", body, count=1, flags=re.M) + "".join(extra)
    body = re.sub(r"^lessons .*$", f"lessons {len(LESSONS) + len(lessons)}", body, count=1, flags=re.M) + "".join(lessons)
    body = change(body)
    return (body + f"sha256 {bundle_cards.hashlib.sha256(body.encode()).hexdigest()}\n").encode()


def extra_card(number):
    first = next(k for k in CARDS if k["번호"] == "1")
    text = (c.ROOT / "cards" / first["file"]).read_text(encoding="utf-8")
    return f"==> {number}-trial-{number}.md\n" + text.replace("- 번호: 1\n", f"- 번호: {number}\n").replace(first["title"], f"시험 카드 {number}", 1)


def extra_lesson():
    last = [l for l in LESSONS if l["lang"] == "Python"][-1]
    text = (c.ROOT / "lessons" / last["file"]).read_text(encoding="utf-8")
    return f"==> python/{last['번호'] + 1}-trial.md\n" + text.replace(last["title"], "시험 과정", 1)


def airplane(on):
    adb("shell", "cmd", "connectivity", "airplane-mode", "enable" if on else "disable")
    if on:
        time.sleep(2)
        return
    for _ in range(40):
        if "1 received" in adb("shell", "ping", "-c", "1", "-W", "1", "10.0.2.2", check=False):
            time.sleep(3)
            return
        time.sleep(1)
    fail("에뮬레이터가 인터넷에 이어지지 않음")


def look(part, tries=40):
    for _ in range(tries):
        if any(part in plain_line(t) for t in texts()):
            return
        time.sleep(0.5)
    fail(f"‘{part}’이 들어간 글이 보이지 않음")


def plain_line(text):
    return text.replace("\u00a0", " ")


FAILED = "지금은 확인하지 못했습니다."


def before_update(apk):
    """앞 판에서 카드 한 장을 외우고 퀴즈 한 문제를 틀린 뒤, 새 판을 덮어 깐다."""
    adb("install", PREV)
    launch()
    first_tap("시작하기", "가려 맞히기")
    tap("가려 맞히기")
    tap("답 확인하기")
    tap("알겠음")
    wait("2 / 3")
    tap("나가기")
    tap("퀴즈")
    tap("10문제 풀기")
    solve(1, 10, "오답")
    tap("다음 문제")
    wait("2 / 10")
    adb("install", "-r", apk)
    launch()


def records_kept(total):
    """앞 판에서 남긴 기록이 모두 그대로인지"""
    tap("오늘")
    wait("보던 카드가 2장 남아 있습니다.")
    tap("카드")
    wait("3일 뒤 복습")
    look(f"모두 {total}장입니다")
    tap("퀴즈")
    wait("틀린 문제만")
    look("문제 가운데 1문제를 풀었고, 푼 답의 0%가 맞았습니다")
    wait("이어 풀기")
    tap("카드")


def ask(kind, body, answer):
    MODE.update(now=kind, body=body)
    hits = MODE["hits"]
    tap("새 카드 확인")
    look(answer, tries=60)
    need(kind == "down" or MODE["hits"] > hits, f"{kind}: 앱이 카드를 물어봤어야 함")


def update():
    threading.Thread(target=http.server.ThreadingHTTPServer(("0.0.0.0", 8000), Cards).serve_forever, daemon=True).start()
    total, now = len(CARDS), int((c.ROOT / "cards/version.txt").read_text().split()[0])
    before_update(TRIAL)
    records_kept(total)
    look("확인 전")
    ask("down", b"", FAILED)
    records_kept(total)
    ok("비행기 모드: 앞 판의 기록이 남고, 새 카드를 확인하지 못해도 폰의 카드가 그대로임")

    airplane(False)
    good = bundle(now + 1)
    bad = {
        "반쯤 받다가 끊김": ("cut", good),
        "반쯤 받다가 멈춤": ("stall", good),
        "서버 오류": ("error", b""),
        "와이파이 로그인 화면": ("body", "<html>로그인하세요</html>".encode()),
        "한 글자가 달라짐": ("body", good.replace("가격".encode(), "가객".encode(), 1)),
        "앱이 모르는 항목": ("body", bundle(now + 1, lambda b: b.replace("- 가릴 곳: ", "- 새 항목: 값\n- 가릴 곳: ", 1))),
        "그림이 든 과정": ("body", bundle(now + 1, lambda b: b.replace("\n## 확인 문제\n", "\n![그림](https://example.com/a.png)\n\n## 확인 문제\n", 1))),
        "빠진 언어": ("body", bundle(now + 1, lambda b: re.sub(r"## Dart\n.*?(?=## 눈여겨볼)", "", b, count=1, flags=re.S))),
    }
    for name, (kind, body) in bad.items():
        ask(kind, body, FAILED)
        look(f"모두 {total}장입니다")
        print("  버림:", name, flush=True)
    shot("update-failed")
    restart()
    records_kept(total)
    ok(f"끊기거나 망가진 카드 {len(bad)}가지를 모두 버리고, 쓰던 카드와 기록을 지킴")

    ask("body", bundle(now), "이미 가장 새 카드입니다.")
    ask("body", b"code-five-cards 3\nlater\n", "앱을 새 판으로 설치해야")
    shot("update-needs-app")
    restart()
    records_kept(total)
    look("앱을 새 판으로 설치해야")
    ok("이 앱이 못 읽는 새 형식이면 앱을 새로 깔라고 알리고, 쓰던 카드를 지킴")

    # 받는 동안 퀴즈를 풀면 푸는 동안에는 카드가 바뀌지 않고, 나온 뒤에 바뀐다.
    second = next(k for k in CARDS if k["번호"] == "2")
    newer = bundle(now + 1, lambda b: b.replace(f"# {second['title']}\n", "# 고친 카드\n", 1), [extra_card(901)], [extra_lesson()])
    MODE.update(now="slow", body=newer)
    done = MODE["done"]
    tap("새 카드 확인")
    tap("퀴즈")
    tap("이어 풀기")
    wait("2 / 10")
    seen = texts()
    while MODE["done"] == done:
        time.sleep(0.5)
    time.sleep(3)
    need([t for t in texts() if ":" not in t] == [t for t in seen if ":" not in t], "푸는 동안에는 화면이 바뀌지 않아야 함")
    solve(2, 10, "정답")
    tap("나가기")
    tap("오늘")
    look("오늘 새 카드 1장, 새 과정 1편을 받고, 카드 1장을 고쳤습니다.")
    wait("보던 카드가 2장 남아 있습니다.")
    wait("고친 카드")
    shot("update-news")
    tap("카드")
    look(f"모두 {total + 1}장입니다")
    look("12월 31일 카드")
    python = sum(l["lang"] == "Python" for l in LESSONS)
    tap("언어")
    wait(f"0 / {python + 1}편")
    tap("카드")
    wait("3일 뒤 복습")
    shot("update-cards")
    airplane(True)
    restart()
    tap("카드")
    look(f"모두 {total + 1}장입니다")
    wait("3일 뒤 복습")
    tap("퀴즈")
    look("문제 가운데 2문제를 풀었고, 푼 답의 50%가 맞았습니다")
    ok("받는 동안에도 풀던 퀴즈가 그대로이고, 나온 뒤에 카드가 바뀌며, 신호 없이 다시 열어도 받은 카드와 기록이 남음")

    # 카드를 보는 동안 받아 두고 앱이 꺼지면, 다음에 열 때 바뀐다. 받는 도중에 꺼져도 괜찮다.
    airplane(False)
    tap("카드")
    MODE.update(now="slow", body=bundle(now + 2, extra=[extra_card(901), extra_card(902)]))
    done = MODE["done"]
    tap("새 카드 확인")
    tap("오늘")
    tap("이어 보기")
    wait("2 / 3")
    while MODE["done"] == done:
        time.sleep(0.5)
    time.sleep(3)
    wait("고친 카드")
    airplane(True)
    restart()
    wait("보던 카드가 2장 남아 있습니다.")
    wait(second["title"])
    tap("카드")
    look(f"모두 {total + 2}장입니다")
    airplane(False)
    MODE.update(now="stall", body=bundle(now + 3))
    tap("새 카드 확인")
    time.sleep(2)
    restart()
    tap("카드")
    look(f"모두 {total + 2}장입니다")
    wait("3일 뒤 복습")
    ok("받아 둔 채 앱이 꺼지면 다음에 열 때 바뀌고, 받는 도중에 꺼지면 쓰던 카드가 남음")


def lesson(lang):
    """한 언어의 과정을 처음부터 끝까지 읽고 풀고, 문법 모음을 연다."""
    install_new()
    mine = [l for l in LESSONS if l["lang"] == lang]
    first_tap("언어", f"0 / {len(mine)}편")
    shot(f"langs-{lang}")
    tap(lang)
    wait("문법 모음")
    shot(f"course-{lang}")
    tap(mine[0]["title"])
    for n, one in enumerate(mine):
        wait(f"{n + 1} / {len(mine)}")
        wait(plain(one["title"]))
        shot(f"lesson-{lang}-{n + 1:02d}")
        body = [plain(t) for kind, t, _ in one["blocks"] if kind in ("제목", "문단", "항목")]
        body += [tabs(t) for kind, t, _ in one["blocks"] if kind == "코드"]
        body += [t.removeprefix("오류: ") for kind, t, _ in one["blocks"] if kind == "출력"]
        read_down(body, one["file"])
        for at, q in enumerate(one["quiz"]):
            solve_inline(one, q, wrong=n == 0 and at == 0)
        if n == 1:
            # 문제를 풀다가 펼쳐도 같은 과정이 이어지고, 앱을 껐다 켜면 ‘이어 배우기’로 돌아온다.
            resize(INNER)
            wait(f"2 / {len(mine)}")
            inside(nodes())
            shot(f"lesson-{lang}-inner")
            resize(COVER)
            restart()
            wait(plain(f"2. {one['title']}"))
            tap("언어")
            wait(f"1 / {len(mine)}편")
            tap(f"{lang} 이어 배우기")
            wait(f"2 / {len(mine)}")
        tap("다 배웠음" if n == len(mine) - 1 else "다 배웠음, 다음")
    wait("언어 목록")
    need("배움" in texts(), "배운 과정에 표시가 있어야 함")
    ok(f"{lang}: 과정 {len(mine)}편의 글, 코드, 출력이 모두 보이고 넘치지 않으며, 확인 문제 {sum(len(l['quiz']) for l in mine)}개를 바르게 채점함")

    tap("문법 모음")
    first = CARDS[0]
    v = first["langs"][lang]
    tap(first["title"])
    read_down([shown_code(v)] + detail_texts(v), f"문법 모음 {lang}")
    read_down(["다섯 언어로 견주기"], "견주기 단추")
    tap("다섯 언어로 견주기")
    wait("Python")
    wait("Dart")
    shot(f"compare-{lang}")
    adb("shell", "input", "keyevent", "BACK")
    time.sleep(1)
    need("Python" not in texts() or lang == "Python", "뒤로 가면 한 언어만 보던 화면이어야 함")
    tap("목록")
    tap("언어 목록")
    wait(f"{len(mine)} / {len(mine)}편")
    restart()
    tap("언어")
    wait(f"{len(mine)} / {len(mine)}편")
    ok(f"{lang}: 문법 모음에서 견주기로 갔다가 돌아오고, 배운 기록이 껐다 켜도 남음")


def solve_inline(one, q, wrong):
    """과정 안의 문제 하나를 찾아 답을 누른다."""
    want = lesson_answer(q)
    pick = want if not wrong else plain(q["wrong"][0]) if q["kind"] == "고르기" else plain_option(q["wrong"][0])
    head = flat(tabs(q["code"])) if q.get("code") else plain(q["물음"])
    before = None
    for _ in range(12):
        seen = nodes()
        at = [b for t, b in seen if t == head]
        options = [b for t, b in seen if at and t == pick and b[1] >= at[0][3] - 4]
        bar = next(b[1] for t, b in seen if t == "목록")
        if options and (options[0][3] < bar - 60 or seen == before):
            break
        before = seen
        swipe(True)
    else:
        fail(f"{one['file']}: 문제를 찾지 못함 {head!r}")
    b = options[0]
    adb("shell", "input", "tap", str((b[0] + b[2]) // 2), str((b[1] + b[3]) // 2))
    time.sleep(0.5)
    verdict = "틀렸습니다" if wrong else "맞았습니다"
    for _ in range(4):
        seen = nodes()
        inside(seen)
        why = [b for t, b in seen if t == plain(q["풀이"])]
        if why:
            need(any(t == verdict and b[1] < why[0][1] + 4 for t, b in seen), f"{one['file']}: ‘{verdict}’이 나와야 함")
            return
        swipe(True)
    fail(f"{one['file']}: 풀이가 보이지 않음 {q['풀이'][:30]!r}")


def live():
    """진짜 새 판이 진짜 GitHub에서 새 카드를 받는다. new.apk에는 지금 저장소보다 적은 카드가 들어 있어야 한다."""
    # 앞 판은 카드 대신 ‘앱을 새로 깔라’는 표시를 받고, 새 판을 깔면 그 표시가 사라진다.
    adb("install", PREV)
    launch()
    airplane(False)
    first_tap("카드", "없는 기능")
    tap("새 카드 확인")
    look("앱을 새 판으로 설치해야", tries=60)
    shot("live-old-app")
    airplane(True)
    adb("install", "-r", NEW)
    launch()
    first_tap("카드", "없는 기능")
    look("확인 전")
    need(not any("앱을 새 판으로" in plain_line(t) for t in texts()), "새 판에서는 표시가 없어야 함")
    adb("uninstall", APP)
    ok("0.3.0은 앱을 새로 깔라고 알리고, 새 판을 덮어 깔면 그 표시가 사라짐")
    before_update(NEW)
    tap("카드")
    line = next(t for t in texts() if t.startswith("모두 "))
    had = int(re.search(r"\d+", line)[0])
    need(had < len(CARDS), f"앱에 담긴 카드 {had}장이 저장소의 {len(CARDS)}장보다 적어야 함")
    records_kept(had)
    airplane(False)
    # 단추를 누르지 않고, 앱을 다시 열기만 해도 받는다.
    adb("shell", "am", "force-stop", APP)
    launch()
    look(f"오늘 새 카드 {len(CARDS) - had}장을 받았습니다.", tries=60)
    shot("live-news")
    records_kept(len(CARDS))
    look("오늘 확인함")
    shot("live-cards")
    airplane(True)
    restart()
    records_kept(len(CARDS))
    adb("shell", "am", "force-stop", APP)
    print("  받은 카드로 여는 시간:", re.search(r"TotalTime: \d+", adb("shell", "am", "start", "-W", "-n", f"{APP}/.MainActivity"))[0], flush=True)
    tap("카드")
    newest = max(CARDS, key=lambda k: int(k["번호"]))
    tap(CARDS[0]["title"])
    for _ in range(CARDS.index(newest)):
        tap("다음")
    wait(newest["title"])
    shot("live-new-card")
    ok(f"앞 판 위에 깐 새 판이 GitHub에서 새 카드 {len(CARDS) - had}장을 받고, 비행기 모드로 다시 열어도 카드와 기록이 남음")


PARTS = {"use": use, "cover": cover, "inner-1": lambda: inner(1), "inner-2": lambda: inner(2), "update": update, "live": live}
PARTS |= {f"lesson-{lang.lower()}": lambda lang=lang: lesson(lang) for lang in c.LANGS}
PARTS[PART]()
healthy()
print(f"\n모두 통과: {len(passed)}가지")
