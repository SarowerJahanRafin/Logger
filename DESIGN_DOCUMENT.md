# Log Parser - Design Document

## Overview

This document explains the design decisions, architecture, and best practices implemented in the Log Parser application.

## Architecture

The application follows the **Model-View-Controller (MVC)** design pattern, which separates concerns and makes the code maintainable and testable.

### Architecture Diagram

```
┌─────────────────────────────────────────────┐
│         LogParserApplication (Main)         │
│              Entry Point                    │
└────────────────┬────────────────────────────┘
                 │
                 ▼
┌─────────────────────────────────────────────┐
│        LogParserController                  │
│     (Coordinates application flow)          │
└──┬──────────────┬──────────────┬────────────┘
   │              │              │
   ▼              ▼              ▼
┌──────────┐  ┌──────────┐  ┌──────────┐
│ Service  │  │  Model   │  │   View   │
│  Layer   │  │  Layer   │  │  Layer   │
└──────────┘  └──────────┘  └──────────┘
```

## Package Structure

```
net.therap
├── LogParserApplication.java       # Main entry point
├── controller/
│   └── LogParserController.java    # MVC Controller
├── model/
│   ├── LogEntry.java               # Data model for log entries
│   └── HourlySummary.java          # Data model for hourly summaries
├── service/
│   ├── LogParser.java              # Parses individual log lines
│   ├── LogFileReader.java          # Handles file I/O
│   └── SummaryGenerator.java       # Aggregates data by hour
└── view/
    └── SummaryFormatter.java       # Formats and displays output
```

## Design Patterns & Principles

### 1. Model-View-Controller (MVC)

**Model**: Represents data and business logic
- `LogEntry`: Encapsulates a single log entry
- `HourlySummary`: Encapsulates hourly aggregated data

**View**: Handles presentation logic
- `SummaryFormatter`: Formats and displays data to console

**Controller**: Coordinates between Model and View
- `LogParserController`: Orchestrates the parsing process

**Service**: Business logic layer
- `LogParser`: Parses log lines using regex
- `LogFileReader`: Reads files
- `SummaryGenerator`: Generates summaries

### 2. Single Responsibility Principle (SRP)

Each class has a single, well-defined purpose:
- `LogParser`: Only parses log lines
- `LogFileReader`: Only reads files
- `SummaryGenerator`: Only generates summaries
- `SummaryFormatter`: Only formats output
- `LogParserController`: Only coordinates components

### 3. Dependency Injection

The controller creates and manages dependencies, making the code more testable:

```java
public LogParserController() {
    this.logFileReader = new LogFileReader();
    this.summaryGenerator = new SummaryGenerator();
    this.summaryFormatter = new SummaryFormatter();
}
```

### 4. Encapsulation

All fields are private with proper getters/setters:

```java
private String uri;
private String httpMethod;

public String getUri() {
    return uri;
}

public void setUri(String uri) {
    this.uri = uri;
}
```

## Best Practices Implemented

### 1. Magic Numbers as Constants

```java
private static final int HOURS_IN_DAY = 24;
private static final String SORT_FLAG = "--sort";
```

### 2. Meaningful Variable Names

- `logEntries` instead of `list`
- `responseTimeMs` instead of `time`
- `uniqueUris` instead of `uris`

### 3. Comprehensive Documentation

Every class and public method has JavaDoc comments explaining:
- Purpose
- Parameters
- Return values

### 4. Error Handling

Proper exception handling with user-friendly error messages:

```java
try {
    // ... file operations
} catch (IOException e) {
    summaryFormatter.displayError("Failed to read log file: " + e.getMessage());
} catch (Exception e) {
    summaryFormatter.displayError("An unexpected error occurred: " + e.getMessage());
}
```

### 5. Line Length Limit

All lines are kept under 120 characters as per coding standards.

### 6. Consistent Formatting

- Always use braces for if/else statements
- Proper indentation
- Consistent spacing

### 7. Regular Expressions

Uses regex for efficient and accurate parsing:

```java
private static final String PROFILER_PATTERN =
    "\\[PROFILER:\\d+\\]\\s+DEBUG\\s+-\\s+URI=\\[(.*?)\\],\\s+([GP]),\\s+time=(\\d+)ms";
```

## Data Flow

1. **Input**: User provides log file path and optional --sort flag
2. **Validation**: Controller validates file exists and is readable
3. **Reading**: LogFileReader reads the file line by line
4. **Parsing**: LogParser extracts data from PROFILER entries
5. **Aggregation**: SummaryGenerator groups data by hour
6. **Sorting** (Optional): Summaries sorted by total request count
7. **Formatting**: SummaryFormatter creates table output
8. **Display**: Results shown in console

## Time Complexity

- **Reading**: O(n) where n = number of lines
- **Parsing**: O(n) with regex matching
- **Aggregation**: O(n)
- **Sorting** (optional): O(k log k) where k = 24 (hours with data)
- **Display**: O(k) where k = hours with data

**Overall**: O(n) without sorting, O(n + k log k) with sorting

Since k ≤ 24, the sorting overhead is minimal.

## Space Complexity

- **Log Entries**: O(n) where n = number of PROFILER entries
- **Hourly Summaries**: O(24) = O(1)
- **Unique URIs**: O(u) where u = unique URIs per hour

**Overall**: O(n + u)

## Extensibility

The design allows for easy extensions:

### Adding New Log Formats
Modify or extend `LogParser` class:
```java
public LogEntry parseNewFormat(String line) {
    // New parsing logic
}
```

### Adding New Output Formats
Create new formatters implementing a common interface:
```java
public interface Formatter {
    void display(List<HourlySummary> summaries);
}
```

### Adding Filters
Extend `SummaryGenerator` with filter methods:
```java
public List<HourlySummary> filterByMinimumRequests(
    List<HourlySummary> summaries, int minRequests) {
    // Filter logic
}
```

## Testing Considerations

The modular design enables easy unit testing:

- **LogParser**: Test with various log line formats
- **SummaryGenerator**: Test aggregation logic with sample data
- **SummaryFormatter**: Test output formatting
- **LogParserController**: Test workflow integration

## Standards Compliance

### Therap Coding Standards

✅ Standard project layout (src/main/java)
✅ Base package: net.therap
✅ File headers with @author and @since
✅ Magic numbers extracted as constants
✅ Private fields with getters/setters
✅ Braces for all if/else statements
✅ Line length under 120 characters
✅ Self-explanatory code (minimal comments)
✅ .gitignore for build artifacts

### Java Best Practices

✅ Proper exception handling
✅ Resource management (try-with-resources)
✅ Immutable data where appropriate
✅ Clear separation of concerns
✅ DRY (Don't Repeat Yourself) principle
✅ Meaningful naming conventions

## Performance Optimizations

1. **HashSet for Unique URIs**: O(1) insertion and lookup
2. **Single-pass Processing**: File read only once
3. **Lazy Evaluation**: Only processes PROFILER lines
4. **Buffered Reading**: Efficient file I/O
5. **String Formatting**: Uses efficient printf-style formatting

## Future Enhancements

Potential improvements:
- **Multi-threading**: Parallel processing for large files
- **Database Integration**: Store results in database
- **Web Interface**: REST API for remote access
- **Real-time Monitoring**: Watch log files for changes
- **Advanced Filtering**: Filter by URI, method, time range
- **JSON/XML Output**: Support multiple output formats
- **Configuration Files**: Externalize settings
- **Logging Framework**: Use Log4j or SLF4J

## Conclusion

This implementation demonstrates professional Java development practices with:
- Clean, maintainable code
- Proper architecture (MVC)
- Comprehensive documentation
- Error handling
- Extensibility
- Standards compliance

The design is scalable, testable, and ready for production use.

