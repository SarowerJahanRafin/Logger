#!/bin/bash
# Run script for Log Parser Application

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "Error: java is not installed or not in PATH."
    echo "Please install Java 21: sudo apt install openjdk-21-jdk"
    exit 1
fi

# Check if compiled classes exist
if [ ! -d "out" ] || [ ! -f "out/net/therap/LogParserApplication.class" ]; then
    echo "Error: Application not compiled. Please run ./compile.sh first."
    exit 1
fi

if [ $# -eq 0 ]; then
    echo "Usage: ./run.sh <log-file> [--sort]"
    echo ""
    echo "Examples:"
    echo "  ./run.sh log-parser-sample-file.log"
    echo "  ./run.sh log-parser-sample-file.log --sort"
    exit 1
fi

# Run the application
java -cp out net.therap.LogParserApplication "$@"

