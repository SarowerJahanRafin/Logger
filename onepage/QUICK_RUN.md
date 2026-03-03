# Quick Run Guide - Copy & Paste Commands

## 🪟 Windows - Quick Commands

### First Time Setup
```cmd
cd "C:\Users\User\Desktop\Therap\Assignment 01\onepage"
```

### Compile
```cmd
compile.bat
```

### Run
```cmd
run.bat ..\log-parser-sample-file.log
run.bat ..\log-parser-sample-file.log --sort
```

### Manual (if scripts don't work)
```cmd
javac LogParser.java
java -cp . LogParser ..\log-parser-sample-file.log
java -cp . LogParser ..\log-parser-sample-file.log --sort
```

---

## 🐧 Ubuntu - Quick Commands

### First Time Setup
```bash
cd ~/Desktop/Therap/Assignment\ 01/onepage
chmod +x compile.sh run.sh
```

### Compile
```bash
./compile.sh
```

### Run
```bash
./run.sh ../log-parser-sample-file.log
./run.sh ../log-parser-sample-file.log --sort
```

### Manual (if scripts don't work)
```bash
javac LogParser.java
java -cp . LogParser ../log-parser-sample-file.log
java -cp . LogParser ../log-parser-sample-file.log --sort
```

---

## ✅ Test Commands

### Check Java (Both Platforms)
```bash
java -version
javac -version
```

### Check Files (Windows)
```cmd
dir LogParser.java
dir LogParser.class
```

### Check Files (Ubuntu)
```bash
ls -la LogParser.java
ls -la LogParser.class
```

---

## 🆘 Quick Fixes

### Windows: "javac not found"
```cmd
# Install Java JDK, then:
set PATH=%PATH%;C:\Program Files\Java\jdk-21\bin
```

### Ubuntu: "javac not found"
```bash
sudo apt update
sudo apt install openjdk-21-jdk
```

### Both: "Class not found"
```bash
# Make sure you're in onepage folder
# Use: java -cp . LogParser (note the -cp .)
```

---

**That's it! Just copy and paste these commands!** 🚀

