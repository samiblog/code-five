"""카드를 앱이 받을 한 묶음(cards.txt)으로 만든다.

쓰는 법: python3 tools/bundle_cards.py 만들-파일 [지금-올라가-있는-파일]
앱은 묶음을 통째로 받아 마지막 줄의 sha256과 형식을 확인하고, 하나라도 이상하면 쓰던 카드를 그대로 둔다.
지금 올라가 있는 묶음을 함께 주면, 카드를 고치고 판 번호(cards/version.txt)를 올리지 않은 실수와
기록이 이어지는 카드 이름을 없앤 실수를 잡는다.
"""
import datetime
import hashlib
import re
import sys
from pathlib import Path

import cardlib as c

FORMAT = 1
MARK = "==> "


def header(text):
    """묶음의 판 번호와 {파일 이름: 내용}"""
    body = text[:text.rindex("sha256 ")]
    parts = re.split(rf"^{MARK}(.+)\n", body, flags=re.M)
    return int(re.search(r"^version (\d+)$", parts[0], re.M)[1]), dict(zip(parts[1::2], parts[2::2]))


def build():
    version, date = (c.ROOT / "cards/version.txt").read_text().split()
    datetime.date.fromisoformat(date)
    paths = sorted((c.ROOT / "cards").glob("*.md"))
    text = f"code-five-cards {FORMAT}\nversion {int(version)}\ndate {date}\ncards {len(paths)}\n"
    for p in paths:
        card = p.read_text(encoding="utf-8")
        if any(l.startswith(MARK) for l in card.split("\n")) or "\r" in card or not card.endswith("\n"):
            sys.exit(f"{p.name}: 묶음에 담을 수 없는 줄이 있음")
        text += f"{MARK}{p.name}\n{card}"
    return text + f"sha256 {hashlib.sha256(text.encode()).hexdigest()}\n"


if __name__ == "__main__":
    out, new = Path(sys.argv[1]), build()
    if len(sys.argv) > 2 and Path(sys.argv[2]).is_file() and Path(sys.argv[2]).stat().st_size:
        published = Path(sys.argv[2]).read_text(encoding="utf-8")
        (old_version, old), (version, cards) = header(published), header(new)
        ids = lambda names: {n.split("-", 1)[1] for n in names}
        gone = ids(old) - ids(cards)
        if gone:
            sys.exit(f"이미 내보낸 카드의 이름이 없어짐(학습 기록이 끊김): {sorted(gone)}")
        if version < old_version:
            sys.exit(f"판 번호 {version}이 이미 내보낸 {old_version}보다 작음")
        if version == old_version and new != published:
            sys.exit(f"카드가 바뀌었으니 cards/version.txt의 판 번호를 {old_version + 1}로 올리고 날짜를 고쳐야 함")
    out.parent.mkdir(parents=True, exist_ok=True)
    out.write_text(new, encoding="utf-8")
    print(f"{out}: 판 {header(new)[0]}, 카드 {len(header(new)[1])}장, {len(new.encode())}바이트")
