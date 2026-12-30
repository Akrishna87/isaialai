#!/usr/bin/env bash
# Fails if a test script uses one of its own helpers above the line that defines it. Bash only
# notices when it gets there ("command not found", exit code 127), many minutes into the
# emulator test. Calls inside other helpers are fine: those run later.
# Usage: check-helpers.sh <script>...
set -euo pipefail

for f in "$@"; do
  awk '
    FNR == NR { if (match($0, /^[a-z_0-9]+\(\)/)) defined[substr($0, 1, RLENGTH - 2)] = FNR; next }
    /^[a-z_0-9]+\(\) *\{/ { if ($0 !~ /\}[ \t]*(#.*)?$/) inside = 1; next }
    inside { if (/^\}/) inside = 0; next }
    heredoc { if ($0 == heredoc) heredoc = ""; next } # another language, such as Python
    match($0, /<<\047?[A-Z]+/) { heredoc = substr($0, RSTART, RLENGTH); gsub(/[^A-Z]/, "", heredoc) }
    /^[ \t]*#/ { next }
    {
      line = $0
      gsub(/"[^"]*"|\047[^\047]*\047/, "", line)
      n = split(line, words, /[^A-Za-z_0-9-]+/)
      for (i = 1; i <= n; i++) if (defined[words[i]] > FNR) {
        printf "%s:%d: %s is used here but defined later, on line %d\n", FILENAME, FNR, words[i], defined[words[i]]
        bad = 1
      }
    }
    END { exit bad }
  ' "$f" "$f"
done
