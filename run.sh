#!/bin/bash

# Compile
javac -d bin -cp "libs/biuoop-1.4.jar:src" src/SimpleGuiExample.java

# Run
java -cp "libs/biuoop-1.4.jar:bin" SimpleGuiExample
