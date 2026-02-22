#!/bin/bash
set -e
SRC_DIR=src
OUT_DIR=out
LIB_JAR=lib/mysql-connector-j-9.6.0.jar
javac -cp "$LIB_JAR" -d "$OUT_DIR" $(find "$SRC_DIR" -name "*.java")
java -cp "$OUT_DIR:$LIB_JAR" app.Main