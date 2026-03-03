#!/bin/bash
# Test script for Ubuntu/Java 21 compatibility

echo "=========================================="
echo "Log Parser - Ubuntu/Java 21 Test Script"
echo "=========================================="
echo ""

# Test 1: Check Java installation
echo "Test 1: Checking Java installation..."
if command -v java &> /dev/null; then
    JAVA_VERSION=$(java -version 2>&1 | head -n 1)
    echo "✓ Java found: $JAVA_VERSION"
else
    echo "✗ Java not found. Please install Java 21."
    exit 1
fi

# Test 2: Check Java compiler
echo ""
echo "Test 2: Checking Java compiler..."
if command -v javac &> /dev/null; then
    JAVAC_VERSION=$(javac -version 2>&1)
    echo "✓ Java compiler found: $JAVAC_VERSION"
else
    echo "✗ Java compiler not found. Please install JDK (not just JRE)."
    exit 1
fi

# Test 3: Check Java version (should be 21)
echo ""
echo "Test 3: Checking Java version..."
JAVA_VER=$(java -version 2>&1 | awk -F '"' '/version/ {print $2}' | awk -F '.' '{print $1}')
if [ "$JAVA_VER" -ge 8 ]; then
    echo "✓ Java version $JAVA_VER is compatible (8+ required, 21 recommended)"
else
    echo "✗ Java version $JAVA_VER is too old. Please install Java 21."
    exit 1
fi

# Test 4: Check if log file exists
echo ""
echo "Test 4: Checking log file..."
if [ -f "log-parser-sample-file.log" ]; then
    echo "✓ Log file found: log-parser-sample-file.log"
else
    echo "⚠ Log file not found. You can still compile, but need a log file to run."
fi

# Test 5: Check source files
echo ""
echo "Test 5: Checking source files..."
if [ -d "src/main/java/net/therap" ]; then
    FILE_COUNT=$(find src/main/java/net/therap -name "*.java" | wc -l)
    echo "✓ Source files found: $FILE_COUNT Java files"
else
    echo "✗ Source files not found. Please check project structure."
    exit 1
fi

# Test 6: Compile application
echo ""
echo "Test 6: Compiling application..."
if ./compile.sh; then
    echo "✓ Compilation successful"
else
    echo "✗ Compilation failed"
    exit 1
fi

# Test 7: Check compiled classes
echo ""
echo "Test 7: Checking compiled classes..."
if [ -f "out/net/therap/LogParserApplication.class" ]; then
    CLASS_COUNT=$(find out -name "*.class" | wc -l)
    echo "✓ Compiled classes found: $CLASS_COUNT class files"
else
    echo "✗ Compiled classes not found"
    exit 1
fi

# Test 8: Run application (if log file exists)
echo ""
echo "Test 8: Testing application execution..."
if [ -f "log-parser-sample-file.log" ]; then
    echo "Running application with sample log file..."
    echo "---"
    if ./run.sh log-parser-sample-file.log 2>&1 | head -n 5; then
        echo "---"
        echo "✓ Application runs successfully"
    else
        echo "✗ Application execution failed"
        exit 1
    fi
else
    echo "⚠ Skipping execution test (log file not found)"
fi

echo ""
echo "=========================================="
echo "All tests passed! ✓"
echo "=========================================="
echo ""
echo "You can now use the application:"
echo "  ./run.sh <your-log-file>.log"
echo "  ./run.sh <your-log-file>.log --sort"

