# Simplified Log Parser - One File Version

This is a simplified version of the Log Parser with all code in a single file.

## Files

- `LogParser.java` - Contains all classes and logic in one file

## Compilation

```bash
javac LogParser.java
```

## Usage

```bash
# Basic usage
java LogParser log-parser-sample-file.log

# With sorting
java LogParser log-parser-sample-file.log --sort
```

## What's Different?

- **Single File**: All classes (LogEntry, HourlySummary, parsing, formatting) in one file
- **No Packages**: Uses default package (no package declaration)
- **Static Methods**: All helper methods are static
- **Inner Classes**: LogEntry and HourlySummary are inner classes
- **Simplified Structure**: Easier to understand for beginners

## Same Functionality

- ✅ Parses log files
- ✅ Extracts PROFILER entries
- ✅ Groups by hour
- ✅ Displays formatted table
- ✅ Supports --sort flag

## For Learning

This version is perfect for:
- Understanding the complete flow in one place
- Learning how everything connects
- Seeing all code at once
- Easy debugging and modification

