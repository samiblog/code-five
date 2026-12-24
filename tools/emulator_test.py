"""서명한 APK 두 개(옛 판, 새 판)를 에뮬레이터에 깔고 첫 판의 기준을 확인한다.

쓰는 법: python tools/emulator_test.py 옛판.apk 새판.apk 화면을-담을-폴더
폴드 5의 두 화면 크기를 흉내 낸다. 실제 접힘 동작은 폰에서 따로 봐야 한다.
"""
import re
import subprocess
import sys
import time
import xml.etree.ElementTree as ET
from pathlib import Path

import cardlib as c

OLD, NEW, SHOTS = sys.argv[1], sys.argv[2], Path(sys.argv[3])
APP = "io.github.samiblog.codefive"
COVER, INNER, DENSITY = (904, 2316), (1812, 2176), 420
CARDS = c.all_cards()
size = COVER
passed = []


def adb(*args, check=True, binary=False):
    p = subprocess.run(["adb", *args], capture_output=True, timeout=90)
    if check and p.returncode:
        sys.exit(f"adb {args}: {p.stdout.decode()} {p.stderr.decode()}")
    return p.stdout if binary else p.stdout.decode("utf-8", "replace")


def nodes():
    for _ in range(8):
        out = adb("exec-out", "uiautomator", "dump", "/dev/tty", check=False)
        m = re.search(r"<\?xml.*</hierarchy>", out, re.S)
        if m:
            return [(n.get("text") or n.get("content-desc") or "", [int(x) for x in re.findall(r"\d+", n.get("bounds"))])
                    for n in ET.fromstring(m[0]).iter("node")]
        time.sleep(1)
    sys.exit("화면을 읽지 못함")


def wait(text, tries=12):
    for _ in range(tries):
        for t, b in nodes():
            if t == text and b[2] > b[0] and b[3] > b[1]:
                return b
        time.sleep(0.5)
    shot("fail")
    sys.exit(f"'{text}'이 보이지 않음. 보이는 글: {[t for t, _ in nodes() if t]}")


def tap(text):
    b = wait(text)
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


def ok(text):
    passed.append(text)
    print("확인:", text, flush=True)


def need(cond, text):
    if not cond:
        shot("fail")
        sys.exit(f"다름: {text}\n{[t for t, _ in nodes() if t]}")


def inside(seen):
    need(all(b[0] >= 0 and b[2] <= size[0] for _, b in seen), "글이 화면 옆으로 넘침")


def unwrapped(seen, codes, pad, what):
    """코드가 줄바꿈되지 않았는지: 한 줄의 높이가 언어마다 같아야 한다."""
    h = [(b[3] - b[1] - pad) / (t.count("\n") + 1) for t, b in seen if t in codes]
    need(len(h) > 0 and max(h) - min(h) < 3, f"{what} 줄바꿈 없음 {h}")


def browse_all(name, wide):
    tap(f"1. {CARDS[0]['title']}")
    pinned = 0
    for card in CARDS:
        wait(card["title"])
        seen = nodes()
        texts = [t for t, _ in seen]
        inside(seen)
        shot(f"{name}-{card['번호'].zfill(2)}")
        if wide:
            codes = [v["code"].replace("\t", "    ") for v in card["langs"].values()]
            unwrapped(seen, codes, 20 * DENSITY / 160, f"{card['번호']}번 코드")
        else:
            unwrapped(seen, [v["key"] for v in card["langs"].values()], 0, f"{card['번호']}번 핵심")
        for i, (lang, v) in enumerate(card["langs"].items()):
            if not wide:
                need(v["key"] in texts, f"{card['번호']}번 {lang} 핵심 줄")
                continue
            code = v["code"].replace("\t", "    ")
            if code not in texts:
                pinned += i == 2
                tap(lang)
                time.sleep(0.8)
                seen = nodes()
                inside(seen)
                unwrapped(seen, codes, 20 * DENSITY / 160, f"{card['번호']}번 {lang}")
                need(code in [t for t, _ in seen], f"{card['번호']}번 {lang} 코드 전체")
        if card is not CARDS[-1]:
            tap("다음 카드")
    tap("처음으로")
    ok(f"비행기 모드, {name}: 카드 20장이 모두 보이고 잘리거나 줄바꿈된 코드가 없음"
       + (f" (Python 고정 {pinned}장)" if wide else ""))


SHOTS.mkdir(parents=True, exist_ok=True)
adb("shell", "settings", "put", "global", "window_animation_scale", "0")
adb("shell", "settings", "put", "global", "transition_animation_scale", "0")
adb("shell", "settings", "put", "global", "animator_duration_scale", "0")
adb("shell", "cmd", "connectivity", "airplane-mode", "enable")
need(adb("shell", "settings", "get", "global", "airplane_mode_on").strip() == "1", "비행기 모드")
adb("shell", "wm", "density", str(DENSITY))
resize(COVER)
adb("uninstall", APP, check=False)
adb("install", OLD)
perms = adb("shell", "dumpsys", "package", APP)
need("android.permission.INTERNET" not in perms, "인터넷 권한이 없어야 함")
launch()
wait("시작하기")
shot("cover-home")
browse_all("접은 화면", wide=False)

tap("시작하기")
wait("1 / 3")
tap("가려 맞히기")
wait("JavaScript 답 확인하기")
need(not any("let price" in t for t, _ in nodes()), "가린 답이 보이지 않아야 함")
shot("fold-1-guess-cover")
resize(INNER)
wait("JavaScript 답 확인하기")
wait(CARDS[0]["title"])
need(not any("let price" in t for t, _ in nodes()), "펼친 화면에서도 답을 가려야 함")
shot("fold-2-guess-inner")
tap("JavaScript 답 확인하기")
wait("알겠음")
resize(COVER)
wait("헷갈림")
wait(CARDS[0]["title"])
need("let price = 100;" in [t for t, _ in nodes()], "답이 보여야 함")
shot("fold-3-check-cover")
ok("카드를 보다가 화면을 넓히고 좁혀도 같은 카드, 같은 단계가 이어짐")
tap("Kotlin")
wait("핵심 보기")
resize(INNER)
wait(CARDS[0]["title"])
resize(COVER)
wait("핵심 보기")
need(CARDS[0]["langs"]["Kotlin"]["code"] in [t for t, _ in nodes()], "보던 언어의 코드 전체")
adb("shell", "input", "keyevent", "BACK")
tap("알겠음")
wait("2 / 3")
tap("가려 맞히기")

adb("shell", "am", "force-stop", APP)
launch()
tap("이어 보기")
wait("2 / 3")
wait(CARDS[1]["title"])
ok("앱이 꺼졌다 켜져도 보던 카드에서 이어짐")

adb("install", "-r", NEW)
code = re.search(r"versionCode=(\d+)", adb("shell", "dumpsys", "package", APP))[1]
need(code == "2", f"새 판이 깔려야 함: {code}")
launch()
wait("이어 보기")
wait("3일 뒤 복습")
wait("보던 카드가 2장 남아 있습니다.")
shot("update-home")
ok("새 APK를 덮어 설치해도 학습 기록과 보던 자리가 남음")

tap("이어 보기")
for n, answer in ((2, "헷갈림"), (3, "알겠음")):
    wait(f"{n} / 3")
    texts = [t for t, _ in nodes()]
    if "가려 맞히기" in texts:
        tap("가려 맞히기")
    tap(next(t for t, _ in nodes() if t.endswith(" 답 확인하기")))
    tap(answer)
wait("더 보기")
shot("done")
tap("처음으로")
wait("내일 복습")
adb("root")
time.sleep(3)
adb("wait-for-device")
adb("shell", "settings", "put", "global", "auto_time", "0")
now = int(adb("shell", "date", "+%s"))
adb("shell", "date", f"@{now + 86400}")
adb("shell", "am", "force-stop", APP)
launch()
wait("복습할 카드 1장, 새 카드 17장이 있습니다.")
tap("시작하기")
wait("1 / 4")
wait(CARDS[1]["title"])
ok("헷갈린 카드가 다음 날 가장 먼저 나옴")
tap("처음으로")

resize(INNER)
shot("inner-home")
browse_all("펼친 화면", wide=True)
resize(COVER)
adb("shell", "settings", "put", "system", "font_scale", "1.3")
time.sleep(2)
for n in (7, 18):
    adb("shell", "am", "force-stop", APP)
    launch()
    for _ in range(6):
        if f"{n}. {CARDS[n - 1]['title']}" in [t for t, _ in nodes()]:
            break
        adb("shell", "input", "swipe", "450", "1500", "450", "900", "400")
        time.sleep(1)
    tap(f"{n}. {CARDS[n - 1]['title']}")
    wait(CARDS[n - 1]["title"])
    inside(nodes())
    shot(f"font130-{n:02d}")
adb("shell", "cmd", "uimode", "night", "yes")
time.sleep(2)
shot("dark-18")
ok("글자 크기를 1.3배로 키워도 화면 밖으로 나간 글이 없음")
print(f"\n모두 통과: {len(passed)}가지")
