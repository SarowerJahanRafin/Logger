#!/bin/bash
echo "Compiling LogParser.java..."
javac LogParser.java
if [ $? -eq 0 ]; then
    echo "Compilation successful!"
    echo ""
    echo "To run:"
    echo "  java LogParser log-parser-sample-file.log"
    echo "  java LogParser log-parser-sample-file.log --sort"
else
    echo "Compilation failed!"
    exit 1
fi

