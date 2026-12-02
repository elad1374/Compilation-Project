#!/usr/bin/env bash
# Runs SEMANT on every test input and compares the result with the expected output.
#
# Usage (from the project root, after make):
#   ./run_tests.sh [input_dir] [expected_dir]
# Defaults: input/ and expected_output/.
#
# For an input X.txt, the expected file is X_Expected_Output.txt.
# A test that hits an unimplemented part prints the TODO(owner) it reached.

IN_DIR="${1:-input}"
EXP_DIR="${2:-expected_output}"
JAR="${JAR:-SEMANT}"

if [ ! -f "$JAR" ]; then
  echo "No $JAR here. Run make first (from the project root)." >&2
  exit 2
fi

TMP_DIR="$(mktemp -d)"
trap 'rm -rf "$TMP_DIR"' EXIT

pass=0; fail=0; noexp=0
for in_file in "$IN_DIR"/*.txt; do
  name="$(basename "$in_file" .txt)"
  [ "$name" = "Input" ] && continue

  out_file="$TMP_DIR/$name.out"
  err_file="$TMP_DIR/$name.err"
  java -jar "$JAR" "$in_file" "$out_file" > /dev/null 2> "$err_file"
  actual="$(tr -d '\r' < "$out_file" 2>/dev/null)"

  exp_file="$EXP_DIR/${name}_Expected_Output.txt"
  if [ ! -f "$exp_file" ]; then
    printf 'NO EXPECTED  %-62s got: %s\n' "$name" "${actual:-<empty>}"
    noexp=$((noexp + 1))
    continue
  fi
  expected="$(tr -d '\r' < "$exp_file")"

  if [ "$actual" = "$expected" ]; then
    printf 'PASS         %s\n' "$name"
    pass=$((pass + 1))
  else
    reason="$(grep -o -m1 'TODO([ABC])[^"]*' "$err_file")"
    [ -z "$reason" ] && reason="$(grep -m1 -E 'Exception|Error' "$err_file")"
    printf 'FAIL         %-62s expected: %-10s got: %-10s %s\n' \
      "$name" "$expected" "${actual:-<empty>}" "$reason"
    fail=$((fail + 1))
  fi
done

echo
echo "passed: $pass  failed: $fail  no expected file: $noexp"
[ "$fail" -eq 0 ]
