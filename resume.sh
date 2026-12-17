#!/usr/bin/env bash
# Prépare le texte de reprise : à coller dans une nouvelle conversation
cd "$(dirname "$0")" || exit 1
git pull --rebase -q 2>/dev/null
OUT=$(
  cat docs/REPRISE.md
  echo; echo "=== HANDOFF.md ==="; cat docs/HANDOFF.md
  echo; echo "=== PLAN.md ==="; cat docs/PLAN.md
  echo; echo "=== DERNIERS COMMITS ==="; git log --oneline -10
  echo; echo "=== FICHIERS MODIFIÉS NON COMMITÉS ==="; git status --short
)
if command -v termux-clipboard-set >/dev/null 2>&1; then
  printf '%s\n' "$OUT" | termux-clipboard-set
  echo "Copié dans le presse-papiers. Colle dans une nouvelle conversation."
else
  printf '%s\n' "$OUT"
fi
