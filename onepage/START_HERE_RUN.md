# 🚀 START HERE - How to Run

## Windows - 3 Simple Steps

### Step 1: Open Command Prompt
Press `Win + R`, type `cmd`, press Enter

### Step 2: Go to Onepage Folder
```cmd
cd "C:\Users\User\Desktop\Therap\Assignment 01\onepage"
```

### Step 3: Compile and Run
```cmd
compile.bat
run.bat ..\log-parser-sample-file.log
```

**Done!** You should see the table output.

---

## Ubuntu - 3 Simple Steps

### Step 1: Open Terminal
Press `Ctrl + Alt + T`

### Step 2: Go to Onepage Folder
```bash
cd ~/Desktop/Therap/Assignment\ 01/onepage
```

### Step 3: Compile and Run
```bash
chmod +x compile.sh run.sh
./compile.sh
./run.sh ../log-parser-sample-file.log
```

**Done!** You should see the table output.

---

## 📋 What Each Command Does

| Command | What It Does |
|---------|-------------|
| `compile.bat` / `./compile.sh` | Compiles Java code to bytecode |
| `run.bat` / `./run.sh` | Runs the compiled program |
| `..\log-file.log` | Points to log file one folder up |

---

## ✅ Expected Output

```
| Time                      | GET / POST Count     | Unique URI Count     | Total Response Time       |
|--------------------------------------------------------------------------------------------------|
| 11.00 am - 12.00 pm       | 75/31                | 28                   | 5471ms                    |
```

---

## 🆘 Quick Troubleshooting

### "javac not found"
- **Windows**: Install Java JDK
- **Ubuntu**: `sudo apt install openjdk-21-jdk`

### "Class not found"
- Make sure you're in the `onepage` folder
- Use: `java -cp . LogParser` (note the `-cp .`)

### "File not found"
- Use: `..\log-parser-sample-file.log` (Windows)
- Use: `../log-parser-sample-file.log` (Ubuntu)
- Or use full path to the log file

---

**For detailed instructions, see RUN_INSTRUCTIONS.md**

