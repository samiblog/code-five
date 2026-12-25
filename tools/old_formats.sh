#!/bin/sh
# 옛 형식을 읽는 앱(0.3.0)에는 카드 대신 ‘앱을 새 판으로 설치해야 한다’는 표시만 남긴다. 쓰는 법: old_formats.sh 폴더
set -e
mkdir -p "$1/v1"
printf 'code-five-cards 2\n새 카드와 언어별 과정은 코드 다섯 0.4.0부터 받습니다.\n' > "$1/v1/cards.txt"
