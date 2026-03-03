#!/bin/bash
# Compilation script for Log Parser Application

echo "Compiling Log Parser Application..."

# Check if Java is installed
if ! command -v javac &> /dev/null; then
    echo "Error: javac (Java compiler) is not installed or not in PATH."
    echo "Please install Java 21 JDK: sudo apt install openjdk-21-jdk"
    exit 1
fi

# Display Java version
echo "Using Java compiler:"
javac -version
echo ""

# Create output directory if it doesn't exist
mkdir -p out

# Compile the application
javac -d out -sourcepath src/main/java \
    src/main/java/net/therap/LogParserApplication.java \
    src/main/java/net/therap/model/*.java \
    src/main/java/net/therap/service/*.java \
    src/main/java/net/therap/view/*.java \
    src/main/java/net/therap/controller/*.java

if [ $? -eq 0 ]; then
    echo ""
    echo "Compilation successful!"
    echo "Compiled classes are in the 'out' directory."
    echo ""
    echo "To run the application:"
    echo "  ./run.sh log-parser-sample-file.log"
    echo "  ./run.sh log-parser-sample-file.log --sort"
    echo ""
    echo "Or manually:"
    echo "  java -cp out net.therap.LogParserApplication log-parser-sample-file.log"
    echo "  java -cp out net.therap.LogParserApplication log-parser-sample-file.log --sort"
else
    echo ""
    echo "Compilation failed! Please check the error messages above."
    exit 1
fi

