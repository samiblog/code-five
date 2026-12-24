#!/bin/sh
# 폴더 하나를 기록 없는 브랜치로 올린다. 쓰는 법: push_branch.sh 폴더 브랜치 (GitHub Actions 안에서만)
set -e
cd "$1"
git init -q -b "$2"
git config user.name github-actions
git config user.email 41898282+github-actions[bot]@users.noreply.github.com
git add -A
git commit -qm "$GITHUB_WORKFLOW 산출물 ($GITHUB_SHA)"
git push -qf "https://x-access-token:$GH_TOKEN@github.com/$GITHUB_REPOSITORY" "$2"
