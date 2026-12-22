#!/usr/bin/env bash
# Crea un issue de GitHub por cada ticket de docs/tickets/ (requiere GitHub CLI: gh auth login).
# Ejecútalo desde la raíz del repo, después de hacer el primer push a GitHub.
set -e
for f in docs/tickets/0*.md; do
  title=$(head -1 "$f" | sed 's/^# //')
  gh issue create --title "$title" --body-file "$f"
done
