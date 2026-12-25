#!/bin/sh
# 지금 cards 브랜치에 올라가 있는 묶음을 파일로 꺼낸다. 아직 없으면 빈 파일을 만든다. 쓰는 법: published.sh 파일
set -e
: > "$1"
found=$(git ls-remote origin refs/heads/cards)
[ -n "$found" ] || exit 0
git fetch -q --depth 1 origin cards
git show FETCH_HEAD:v2/cards.txt > "$1" 2>/dev/null || : > "$1"
