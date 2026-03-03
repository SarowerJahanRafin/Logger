# Ubuntu Setup Guide (Java 21)

This guide will help you set up and run the Log Parser application on Ubuntu with Java 21.

## Prerequisites

### 1. Install Java 21

#### Option A: Using OpenJDK (Recommended)

```bash
# Update package list
sudo apt update

# Install OpenJDK 21
sudo apt install openjdk-21-jdk

# Verify installation
java -version
javac -version
```

You should see output like:
```
openjdk version "21.0.x" 2024-xx-xx
OpenJDK Runtime Environment (build 21.0.x+xx-Ubuntu-xx)
OpenJDK 64-Bit Server VM (build 21.0.x+xx-Ubuntu-xx, mixed mode, sharing)
```

#### Option B: Using Oracle JDK 21

```bash
# Download Oracle JDK 21 from Oracle website
# Extract and set JAVA_HOME
export JAVA_HOME=/path/to/jdk-21
export PATH=$JAVA_HOME/bin:$PATH
```

### 2. Verify Java Installation

```bash
# Check Java version (should be 21)
java -version

# Check Java compiler version
javac -version

# Check JAVA_HOME (if set)
echo $JAVA_HOME
```

## Setup Steps

### Step 1: Navigate to Project Directory

```bash
cd /path/to/Assignment\ 01
```

### Step 2: Make Scripts Executable

```bash
chmod +x compile.sh run.sh
```

### Step 3: Compile the Application

```bash
./compile.sh
```

Or manually:
```bash
javac -d out -sourcepath src/main/java \
    src/main/java/net/therap/LogParserApplication.java \
    src/main/java/net/therap/model/*.java \
    src/main/java/net/therap/service/*.java \
    src/main/java/net/therap/view/*.java \
    src/main/java/net/therap/controller/*.java
```

### Step 4: Run the Application

```bash
# Basic usage
./run.sh log-parser-sample-file.log

# With sorting
./run.sh log-parser-sample-file.log --sort
```

Or manually:
```bash
java -cp out net.therap.LogParserApplication log-parser-sample-file.log
java -cp out net.therap.LogParserApplication log-parser-sample-file.log --sort
```

## Troubleshooting

### Issue: "javac: command not found"

**Solution**: Install JDK (not just JRE):
```bash
sudo apt install openjdk-21-jdk
```

### Issue: "Permission denied" when running scripts

**Solution**: Make scripts executable:
```bash
chmod +x compile.sh run.sh
```

### Issue: "Wrong Java version"

**Solution**: Set JAVA_HOME explicitly:
```bash
# Find Java installation
sudo update-alternatives --config java

# Set JAVA_HOME (add to ~/.bashrc for persistence)
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
export PATH=$JAVA_HOME/bin:$PATH

# Reload shell configuration
source ~/.bashrc
```

### Issue: "No such file or directory" for log file

**Solution**: Use absolute path or check file location:
```bash
# Use absolute path
./run.sh /full/path/to/log-parser-sample-file.log

# Or check current directory
ls -la *.log
```

### Issue: "UnsupportedClassVersionError"

**Solution**: This means you're running with an older Java version. Ensure Java 21 is being used:
```bash
# Check which Java is being used
which java
java -version

# If wrong version, update alternatives
sudo update-alternatives --config java
sudo update-alternatives --config javac
```

## Java 21 Specific Features

The application is fully compatible with Java 21. While it doesn't use Java 21-specific features, it will benefit from:

- **Improved Performance**: Java 21 has better JVM optimizations
- **Enhanced Security**: Latest security patches
- **Better Memory Management**: Improved garbage collection
- **Pattern Matching**: Available if you want to enhance the code later

## File Permissions

Ensure proper permissions:

```bash
# Make scripts executable
chmod +x compile.sh run.sh

# Ensure log file is readable
chmod 644 log-parser-sample-file.log

# Ensure source files are readable
chmod 644 src/main/java/net/therap/**/*.java
```

## Environment Variables (Optional)

For convenience, you can set these in `~/.bashrc`:

```bash
# Add to ~/.bashrc
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
export PATH=$JAVA_HOME/bin:$PATH

# Reload
source ~/.bashrc
```

## Testing the Installation

Run these commands to verify everything works:

```bash
# 1. Check Java version
java -version
# Should show: openjdk version "21.0.x"

# 2. Compile
./compile.sh
# Should show: "Compilation successful!"

# 3. Run without arguments (should show usage)
./run.sh
# Should show usage information

# 4. Run with log file
./run.sh log-parser-sample-file.log
# Should display parsed results
```

## Cross-Platform Compatibility

The application works identically on:
- ✅ Windows (tested)
- ✅ Ubuntu/Linux (Java 21)
- ✅ macOS (with Java 21)

The only difference is the script files:
- Windows: `compile.bat`, `run.bat`
- Linux/Mac: `compile.sh`, `run.sh`

## Performance Notes

On Ubuntu with Java 21, you may notice:
- Faster compilation times
- Better memory efficiency
- Improved startup time

## Next Steps

1. ✅ Verify Java 21 is installed
2. ✅ Compile the application
3. ✅ Test with sample log file
4. ✅ Try with your own log files
5. ✅ Explore the code structure

## Additional Resources

- [OpenJDK 21 Documentation](https://openjdk.org/projects/jdk/21/)
- [Ubuntu Java Installation Guide](https://ubuntu.com/tutorials/install-jre#1-overview)

