#!/usr/bin/env bash
# Builds SEMANT from src/ and runs the cases from Tables 1-10 of the ex3 PDF.
#
# Usage, from the project root:
#   bash run_table_tests.sh
# From PowerShell:
#   & "C:\Program Files\Git\bin\bash.exe" run_table_tests.sh
#
# The cases are in tests/tables/input, named T<table>_<case>_<what it checks>.txt,
# and their expected results are in tests/tables/expected_output.
# A FAIL line ends with TODO(A), TODO(B) or TODO(C) when the test reached a part
# that is not written yet, or with the exception the program crashed with.
#
# The build uses the JDK in ~/.jdks/openjdk-25.0.2 if it is there, and javac
# from the PATH otherwise. Set JDK_BIN to use another JDK's bin folder.

cd "$(dirname "$0")" || exit 2

JDK_BIN="${JDK_BIN:-$HOME/.jdks/openjdk-25.0.2/bin}"
if [ -e "$JDK_BIN/javac.exe" ] || [ -e "$JDK_BIN/javac" ]; then
  JAVAC="$JDK_BIN/javac"; JAR_TOOL="$JDK_BIN/jar"; RELEASE="--release 8"
else
  JAVAC="javac"; JAR_TOOL="jar"; RELEASE=""
fi

echo "Building SEMANT..."
mkdir -p bin
"$JAVAC" $RELEASE -nowarn -cp external_jars/java-cup-11b-runtime.jar -d bin $(find src -name '*.java') \
  2>&1 | grep -v '^Note:'
if [ "${PIPESTATUS[0]}" -ne 0 ]; then
  echo "Build failed: fix the compile errors above." >&2
  exit 2
fi
"$JAR_TOOL" cfm SEMANT manifest/MANIFEST.MF -C bin . || exit 2
echo

bash run_tests.sh tests/tables/input tests/tables/expected_output
