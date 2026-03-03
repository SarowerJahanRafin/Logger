# Log Parser Application

A Java console application to parse log files and display hourly summaries of HTTP requests.

## Features

- Parses log files with PROFILER entries
- Displays hourly summaries with:
  - Time range (12-hour format)
  - GET and POST request counts
  - Unique URI count
  - Total response time
- Optional sorting by total request count
- Object-oriented design with MVC architecture
- Regular expression-based parsing

## Project Structure

```
src/main/java/net/therap/
├── model/
│   ├── LogEntry.java          # Represents a single log entry
│   └── HourlySummary.java     # Represents hourly aggregated data
├── service/
│   ├── LogParser.java         # Parses individual log lines
│   ├── LogFileReader.java     # Reads log files
│   └── SummaryGenerator.java  # Generates hourly summaries
├── view/
│   └── SummaryFormatter.java  # Formats and displays output
├── controller/
│   └── LogParserController.java  # Coordinates application flow
└── LogParserApplication.java  # Main application entry point
```

## Compilation

To compile the application:

```bash
javac -d out src/main/java/net/therap/**/*.java src/main/java/net/therap/*.java
```

## Usage

```bash
# Basic usage
java -cp out net.therap.LogParserApplication <filename>

# With sorting by total request count
java -cp out net.therap.LogParserApplication <filename> --sort
```

### Example

```bash
java -cp out net.therap.LogParserApplication log-parser-sample-file.log

java -cp out net.therap.LogParserApplication log-parser-sample-file.log --sort
```

## Output Format

```
| Time                      | GET / POST Count     | Unique URI Count     | Total Response Time       |
|------------------------------------------------------------------------------------------|
| 11.00 am - 12.00 pm       | 54/32                | 10                   | 152ms                     |
| 12.00 pm - 1.00 pm        | 4/52                 | 58                   | 544ms                     |
```

## Log File Format

The application parses log files with the following format:

```
2013-08-07 11:24:06,784 [...] [PROFILER:132] DEBUG - URI=[/ma/entry], G, time=9ms
```

Where:
- Timestamp: `yyyy-MM-dd HH:mm:ss,SSS`
- HTTP Method: `G` (GET) or `P` (POST)
- Response Time: integer value in milliseconds

## Design Principles

- **Model-View-Controller (MVC)**: Separates concerns for better maintainability
- **Object-Oriented Programming**: Uses proper encapsulation and abstraction
- **Regular Expressions**: Efficiently extracts data from log lines
- **Best Practices**:
  - Magic numbers extracted as constants
  - Private fields with getters/setters
  - Proper error handling
  - Clean code with meaningful names

## Requirements

- Java 8 or higher
- No external dependencies required

## Author

Created as per Therap coding assignment requirements.

