# Quick Start Guide

## Prerequisites

- Java 8 or higher installed
- Java compiler (javac) available in PATH

## Quick Start (Windows)

### Step 1: Compile the Application

```bash
compile.bat
```

This will compile all Java files and place the compiled classes in the `out` directory.

### Step 2: Run the Application

```bash
# Basic usage
run.bat log-parser-sample-file.log

# With sorting
run.bat log-parser-sample-file.log --sort
```

## Quick Start (Linux/Mac)

### Step 1: Make scripts executable

```bash
chmod +x compile.sh run.sh
```

### Step 2: Compile the Application

```bash
./compile.sh
```

### Step 3: Run the Application

```bash
# Basic usage
./run.sh log-parser-sample-file.log

# With sorting
./run.sh log-parser-sample-file.log --sort
```

## Manual Compilation and Execution

### Compile

```bash
javac -d out -sourcepath src/main/java \
    src/main/java/net/therap/LogParserApplication.java \
    src/main/java/net/therap/model/*.java \
    src/main/java/net/therap/service/*.java \
    src/main/java/net/therap/view/*.java \
    src/main/java/net/therap/controller/*.java
```

### Run

```bash
# Basic usage
java -cp out net.therap.LogParserApplication log-parser-sample-file.log

# With sorting by total request count
java -cp out net.therap.LogParserApplication log-parser-sample-file.log --sort

# Display usage information
java -cp out net.therap.LogParserApplication
```

## Expected Output

### Without Sorting

```
| Time                      | GET / POST Count     | Unique URI Count     | Total Response Time       |
|--------------------------------------------------------------------------------------------------|
| 11.00 am - 12.00 pm       | 75/31                | 28                   | 5471ms                    |
```

The output shows:
- **Time**: Hour range in 12-hour format
- **GET / POST Count**: Number of GET and POST requests
- **Unique URI Count**: Number of distinct URIs accessed
- **Total Response Time**: Sum of all response times in milliseconds

### With Sorting (--sort)

When using the `--sort` flag, hours are sorted by total request count (GET + POST) in descending order.

## Troubleshooting

### "javac is not recognized"

**Solution**: Add Java to your PATH environment variable or use the full path to javac.

### "Cannot read file"

**Solution**: 
- Verify the file exists
- Check file permissions
- Use absolute path if relative path doesn't work

### "No valid PROFILER entries found"

**Solution**: The log file must contain lines with `[PROFILER:...]` entries. Check the log file format.

## Log File Format

The application expects log files with this format:

```
2013-08-07 11:24:06,784 [...] [PROFILER:132] DEBUG - URI=[/ma/entry], G, time=9ms
```

Where:
- **Timestamp**: `yyyy-MM-dd HH:mm:ss,SSS`
- **HTTP Method**: `G` for GET, `P` for POST
- **Response Time**: Integer value followed by `ms`

## Project Structure

```
Assignment 01/
├── src/main/java/net/therap/       # Source code
│   ├── controller/                 # MVC Controller
│   ├── model/                      # Data models
│   ├── service/                    # Business logic
│   ├── view/                       # Display logic
│   └── LogParserApplication.java   # Main class
├── out/                            # Compiled classes (generated)
├── compile.bat / compile.sh        # Compilation scripts
├── run.bat / run.sh                # Execution scripts
├── README.md                       # Main documentation
├── DESIGN_DOCUMENT.md              # Design details
└── .gitignore                      # Git ignore rules
```

## Next Steps

1. Review the code in `src/main/java/net/therap/`
2. Read `DESIGN_DOCUMENT.md` for architecture details
3. Try parsing your own log files
4. Explore the MVC structure and separation of concerns

## Support

For issues or questions:
1. Check the README.md for detailed documentation
2. Review the DESIGN_DOCUMENT.md for architectural details
3. Examine the inline JavaDoc comments in the source code

