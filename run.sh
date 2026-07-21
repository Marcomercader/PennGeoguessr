#!/usr/bin/env bash
# Compiles the game and launches it. Requires Java 11+ on your PATH.
set -e
cd "$(dirname "$0")"

mkdir -p out
javac -d out $(find src -name '*.java' ! -name 'TestEverything.java')
java -cp out org.cis1200.Game
