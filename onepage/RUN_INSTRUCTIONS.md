# How to Run Onepage Project - Windows & Ubuntu

Complete instructions for running the simplified one-file Log Parser on both Windows and Ubuntu.

---

## 🪟 Windows Instructions

### Prerequisites
- Java installed (Java 8 or higher)
- Command Prompt or PowerShell

### Step 1: Check Java Installation

Open Command Prompt or PowerShell and run:
```cmd
java -version
javac -version
```

**Expected output:**
```
java version "1.8.0_xxx" or higher
javac 1.8.0_xxx or higher
```

**If not installed:**
- Download from: https://www.oracle.com/java/technologies/downloads/
- Or use: `winget install Microsoft.OpenJDK.21`

### Step 2: Navigate to Onepage Folder

```cmd
cd "C:\Users\User\Desktop\Therap\Assignment 01\onepage"
```

Or if you're already in the Assignment 01 folder:
```cmd
cd onepage
```

### Step 3: Compile the Program

**Option A: Using the batch script (Easiest)**
```cmd
compile.bat
```

**Option B: Manual compilation**
```cmd
javac LogParser.java
```

**Success if you see:**
- `LogParser.class` file created
- `LogParser$LogEntry.class` file created
- `LogParser$HourlySummary.class` file created
- No error messages

### Step 4: Run the Program

**Option A: Using the batch script (Easiest)**
```cmd
run.bat ..\log-parser-sample-file.log
```

**Option B: Manual execution**
```cmd
java -cp . LogParser ..\log-parser-sample-file.log
```

**With sorting:**
```cmd
run.bat ..\log-parser-sample-file.log --sort
```

Or manually:
```cmd
java -cp . LogParser ..\log-parser-sample-file.log --sort
```

### Step 5: Verify Output

You should see:
```
| Time                      | GET / POST Count     | Unique URI Count     | Total Response Time       |
|--------------------------------------------------------------------------------------------------|
| 11.00 am - 12.00 pm       | 75/31                | 28                   | 5471ms                    |
```

---

## 🐧 Ubuntu Instructions

### Prerequisites
- Java installed (Java 8 or higher, Java 21 recommended)
- Terminal access

### Step 1: Check Java Installation

Open Terminal and run:
```bash
java -version
javac -version
```

**Expected output:**
```
openjdk version "21.0.x" or higher
javac 21.0.x or higher
```

**If not installed:**
```bash
sudo apt update
sudo apt install openjdk-21-jdk
```

### Step 2: Navigate to Onepage Folder

```bash
cd ~/Desktop/Therap/Assignment\ 01/onepage
```

Or if you're already in the Assignment 01 folder:
```bash
cd onepage
```

### Step 3: Make Scripts Executable

```bash
chmod +x compile.sh run.sh
```

### Step 4: Compile the Program

**Option A: Using the shell script (Easiest)**
```bash
./compile.sh
```

**Option B: Manual compilation**
```bash
javac LogParser.java
```

**Success if you see:**
- `LogParser.class` file created
- `LogParser$LogEntry.class` file created
- `LogParser$HourlySummary.class` file created
- No error messages

### Step 5: Run the Program

**Option A: Using the shell script (Easiest)**
```bash
./run.sh ../log-parser-sample-file.log
```

**Option B: Manual execution**
```bash
java -cp . LogParser ../log-parser-sample-file.log
```

**With sorting:**
```bash
./run.sh ../log-parser-sample-file.log --sort
```

Or manually:
```bash
java -cp . LogParser ../log-parser-sample-file.log --sort
```

### Step 6: Verify Output

You should see the same table output as Windows.

---

## 📋 Quick Reference

### Windows Commands

```cmd
# Compile
compile.bat
# OR
javac LogParser.java

# Run (basic)
run.bat ..\log-parser-sample-file.log
# OR
java -cp . LogParser ..\log-parser-sample-file.log

# Run (with sorting)
run.bat ..\log-parser-sample-file.log --sort
# OR
java -cp . LogParser ..\log-parser-sample-file.log --sort
```

### Ubuntu Commands

```bash
# Make scripts executable (first time only)
chmod +x compile.sh run.sh

# Compile
./compile.sh
# OR
javac LogParser.java

# Run (basic)
./run.sh ../log-parser-sample-file.log
# OR
java -cp . LogParser ../log-parser-sample-file.log

# Run (with sorting)
./run.sh ../log-parser-sample-file.log --sort
# OR
java -cp . LogParser ../log-parser-sample-file.log --sort
```

---

## 🔧 Troubleshooting

### Windows Issues

#### Problem: "javac is not recognized"
**Solution:**
1. Java might not be in PATH
2. Install Java JDK (not just JRE)
3. Or use full path: `"C:\Program Files\Java\jdk-21\bin\javac.exe" LogParser.java`

#### Problem: "Could not find or load main class LogParser"
**Solution:**
- Make sure you're in the `onepage` folder
- Use: `java -cp . LogParser` (note the `-cp .` part)
- Check that `LogParser.class` exists in current folder

#### Problem: "File not found"
**Solution:**
- Use relative path: `..\log-parser-sample-file.log`
- Or absolute path: `"C:\Users\User\Desktop\Therap\Assignment 01\log-parser-sample-file.log"`
- Check file exists: `dir log-parser-sample-file.log`

### Ubuntu Issues

#### Problem: "javac: command not found"
**Solution:**
```bash
sudo apt update
sudo apt install openjdk-21-jdk
```

#### Problem: "Permission denied" when running scripts
**Solution:**
```bash
chmod +x compile.sh run.sh
```

#### Problem: "Could not find or load main class LogParser"
**Solution:**
- Make sure you're in the `onepage` folder
- Use: `java -cp . LogParser` (note the `-cp .` part)
- Check that `LogParser.class` exists: `ls -la LogParser.class`

#### Problem: "File not found"
**Solution:**
- Use relative path: `../log-parser-sample-file.log`
- Or absolute path: `/home/user/Desktop/Therap/Assignment 01/log-parser-sample-file.log`
- Check file exists: `ls -la ../log-parser-sample-file.log`

---

## 📁 File Locations

### Windows
```
C:\Users\User\Desktop\Therap\Assignment 01\
├── onepage\
│   ├── LogParser.java          ← Source code
│   ├── LogParser.class         ← Compiled (after compilation)
│   ├── compile.bat             ← Compile script
│   └── run.bat                  ← Run script
└── log-parser-sample-file.log  ← Log file (one level up)
```

### Ubuntu
```
~/Desktop/Therap/Assignment 01/
├── onepage/
│   ├── LogParser.java          ← Source code
│   ├── LogParser.class         ← Compiled (after compilation)
│   ├── compile.sh              ← Compile script
│   └── run.sh                  ← Run script
└── log-parser-sample-file.log  ← Log file (one level up)
```

---

## 🎯 Complete Example - Windows

```cmd
C:\Users\User\Desktop\Therap\Assignment 01> cd onepage

C:\Users\User\Desktop\Therap\Assignment 01\onepage> compile.bat
Compiling LogParser.java...
Compilation successful!

C:\Users\User\Desktop\Therap\Assignment 01\onepage> run.bat ..\log-parser-sample-file.log
| Time                      | GET / POST Count     | Unique URI Count     | Total Response Time       |
|--------------------------------------------------------------------------------------------------|
| 11.00 am - 12.00 pm       | 75/31                | 28                   | 5471ms                    |

C:\Users\User\Desktop\Therap\Assignment 01\onepage> run.bat ..\log-parser-sample-file.log --sort
| Time                      | GET / POST Count     | Unique URI Count     | Total Response Time       |
|--------------------------------------------------------------------------------------------------|
| 11.00 am - 12.00 pm       | 75/31                | 28                   | 5471ms                    |
| 8.00 am - 9.00 am         | 1/0                  | 1                    | 123ms                     |
| 10.00 am - 11.00 am       | 1/0                  | 1                    | 15ms                      |
```

---

## 🎯 Complete Example - Ubuntu

```bash
user@ubuntu:~/Desktop/Therap/Assignment 01$ cd onepage

user@ubuntu:~/Desktop/Therap/Assignment 01/onepage$ chmod +x compile.sh run.sh

user@ubuntu:~/Desktop/Therap/Assignment 01/onepage$ ./compile.sh
Compiling LogParser.java...
Compilation successful!

user@ubuntu:~/Desktop/Therap/Assignment 01/onepage$ ./run.sh ../log-parser-sample-file.log
| Time                      | GET / POST Count     | Unique URI Count     | Total Response Time       |
|--------------------------------------------------------------------------------------------------|
| 11.00 am - 12.00 pm       | 75/31                | 28                   | 5471ms                    |

user@ubuntu:~/Desktop/Therap/Assignment 01/onepage$ ./run.sh ../log-parser-sample-file.log --sort
| Time                      | GET / POST Count     | Unique URI Count     | Total Response Time       |
|--------------------------------------------------------------------------------------------------|
| 11.00 am - 12.00 pm       | 75/31                | 28                   | 28                   | 5471ms                    |
| 8.00 am - 9.00 am         | 1/0                  | 1                    | 123ms                     |
| 10.00 am - 11.00 am       | 1/0                  | 1                    | 15ms                      |
```

---

## 🔍 Verification Steps

### After Compilation, Check:
```bash
# Windows
dir LogParser*.class

# Ubuntu
ls -la LogParser*.class
```

**Should see:**
- `LogParser.class`
- `LogParser$LogEntry.class`
- `LogParser$HourlySummary.class`

### Test the Program:
```bash
# Windows
java -cp . LogParser

# Ubuntu
java -cp . LogParser
```

**Should see:** Usage message (because no filename provided)

---

## 💡 Pro Tips

### Windows:
1. **Use PowerShell** for better experience
2. **Tab completion** works for file names
3. **Copy path**: Right-click folder → "Copy as path"

### Ubuntu:
1. **Use Tab completion** for file names
2. **Use `ls`** to see files before running
3. **Use `pwd`** to see current directory

### Both:
1. **Keep terminal in onepage folder** while working
2. **Use relative paths** (`../filename.log`) for portability
3. **Recompile** if you change the code

---

## 📝 Notes

- The `-cp .` flag tells Java to look for classes in current directory
- The `..` means "parent folder" (one level up)
- Scripts are just shortcuts - you can always run commands manually
- On Ubuntu, scripts need execute permission (`chmod +x`)

---

## ✅ Quick Checklist

### Windows:
- [ ] Java installed (`java -version` works)
- [ ] In `onepage` folder
- [ ] Compiled (`compile.bat` or `javac LogParser.java`)
- [ ] Run (`run.bat` or `java -cp . LogParser`)

### Ubuntu:
- [ ] Java installed (`java -version` works)
- [ ] In `onepage` folder
- [ ] Scripts executable (`chmod +x *.sh`)
- [ ] Compiled (`./compile.sh` or `javac LogParser.java`)
- [ ] Run (`./run.sh` or `java -cp . LogParser`)

---

**That's it! You're ready to run on both platforms!** 🚀

