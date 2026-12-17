#!/usr/bin/env bash
# Usage : ./save.sh "message"
cd "$(dirname "$0")" || exit 1
git add -A && git commit -m "${1:-wip}" && git pull --rebase -q && git push
