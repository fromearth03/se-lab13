#!/usr/bin/env bash
# compiles everything and runs the junit tests (-ea so checkRep asserts run)
set -euo pipefail
cd -- "$(dirname -- "$0")"
mkdir -p bin
javac --release 8 -Xlint:-options -cp 'lib/*' -d bin src/graph/*.java test/graph/*.java
java -ea -cp 'bin:lib/*' org.junit.runner.JUnitCore \
  graph.GraphStaticTest graph.ConcreteEdgesGraphTest graph.ConcreteVerticesGraphTest
