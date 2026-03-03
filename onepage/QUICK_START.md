# Quick Start - One File Version

## What's in This Folder?

- **LogParser.java** - Everything in one file! (Main class + all helper classes)
- **compile.bat / compile.sh** - Compilation scripts
- **run.bat / run.sh** - Execution scripts

## Super Simple Usage

### Step 1: Compile
```bash
# Windows
compile.bat

# Linux/Mac
chmod +x compile.sh
./compile.sh
```

Or manually:
```bash
javac LogParser.java
```

### Step 2: Run
```bash
# Windows
run.bat log-parser-sample-file.log

# Linux/Mac
./run.sh log-parser-sample-file.log
```

Or manually:
```bash
java -cp . LogParser log-parser-sample-file.log
java -cp . LogParser log-parser-sample-file.log --sort
```

## File Structure

```
onepage/
├── LogParser.java          ← ONE FILE with everything!
├── compile.bat / .sh       ← Compile script
├── run.bat / .sh           ← Run script
└── README.md               ← This file
```

## What's Different from Main Project?

| Main Project | One File Version |
|-------------|------------------|
| 8 Java files | 1 Java file |
| Package structure | No packages |
| Multiple classes | Inner classes |
| MVC separation | All in one place |

## Benefits

✅ **Easier to understand** - See everything at once
✅ **Easier to modify** - One file to edit
✅ **Easier to share** - Just one file
✅ **Same functionality** - Works exactly the same

## Perfect For

- Learning the complete flow
- Quick modifications
- Understanding how everything connects
- Simple deployments

