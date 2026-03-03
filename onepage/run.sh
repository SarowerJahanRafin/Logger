#!/bin/bash
if [ $# -eq 0 ]; then
    echo "Usage: ./run.sh <log-file> [--sort]"
    echo ""
    echo "Example:"
    echo "  ./run.sh log-parser-sample-file.log"
    echo "  ./run.sh log-parser-sample-file.log --sort"
    exit 1
fi
java -cp . LogParser "$@"

