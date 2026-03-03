# Development Roadmap - Visual Guide

## 🗺️ Complete Development Path

```
START
  │
  ▼
┌─────────────────────────────────────┐
│ PHASE 1: Setup                      │
│ - Create folders                    │
│ - Understand requirements            │
│ - Plan approach                     │
└──────────────┬──────────────────────┘
               │
               ▼
┌─────────────────────────────────────┐
│ PHASE 2: Read File                   │
│ - Create main() method               │
│ - Read file line by line             │
│ - Find PROFILER lines                │
│ ✅ Test: Can read file?              │
└──────────────┬──────────────────────┘
               │
               ▼
┌─────────────────────────────────────┐
│ PHASE 3: Extract Data                │
│ - Extract timestamp                  │
│ - Extract URI                        │
│ - Extract method (G/P)                │
│ - Extract time                       │
│ ✅ Test: Can parse one line?         │
└──────────────┬──────────────────────┘
               │
               ▼
┌─────────────────────────────────────┐
│ PHASE 4: Create Data Structures      │
│ - Create LogEntry class              │
│ - Store all entries                  │
│ ✅ Test: Can create LogEntry?        │
└──────────────┬──────────────────────┘
               │
               ▼
┌─────────────────────────────────────┐
│ PHASE 5: Group by Hour               │
│ - Create HourlySummary class         │
│ - Group entries by hour              │
│ - Count GET/POST                     │
│ - Track unique URIs                  │
│ ✅ Test: Grouping correct?          │
└──────────────┬──────────────────────┘
               │
               ▼
┌─────────────────────────────────────┐
│ PHASE 6: Display Results             │
│ - Format time ranges                 │
│ - Print table header                 │
│ - Print data rows                    │
│ ✅ Test: Output looks correct?      │
└──────────────┬──────────────────────┘
               │
               ▼
┌─────────────────────────────────────┐
│ PHASE 7: Add Features                │
│ - Add --sort flag                    │
│ - Improve error handling             │
│ ✅ Test: All features work?         │
└──────────────┬──────────────────────┘
               │
               ▼
            DONE! ✅
```

---

## 📝 Detailed Step-by-Step Checklist

### ✅ Phase 1: Foundation (15 min)

**Goal**: Get project structure ready

- [ ] Create folder: `Assignment01`
- [ ] Create subfolder: `src/main/java/net/therap`
- [ ] Read assignment PDF
- [ ] Understand input format (log file)
- [ ] Understand output format (table)
- [ ] Write down what you need to do

**Success**: You understand what to build

---

### ✅ Phase 2: Read File (30 min)

**Goal**: Read the log file successfully

- [ ] Create `LogParser.java` with `main()` method
- [ ] Accept filename from command line
- [ ] Open file with `BufferedReader`
- [ ] Read file line by line
- [ ] Print each line (for testing)
- [ ] Filter for lines containing "PROFILER"
- [ ] Count how many PROFILER lines found

**Test Command:**
```bash
javac src/main/java/net/therap/LogParser.java
java -cp src/main/java net.therap.LogParser log-file.log
```

**Success**: Program reads file and finds PROFILER lines

---

### ✅ Phase 3: Extract Basic Info (45 min)

**Goal**: Extract timestamp and URI from one line

- [ ] Extract timestamp using `indexOf()` and `substring()`
- [ ] Extract URI using `indexOf()` and `substring()`
- [ ] Print extracted values
- [ ] Test with 5-10 lines manually
- [ ] Verify extraction is correct

**Test:**
```java
// Should print:
// Timestamp: 2013-08-07 11:24:06,784
// URI: /ma/entry
```

**Success**: Can extract timestamp and URI from a line

---

### ✅ Phase 4: Complete Parsing (60 min)

**Goal**: Parse complete line into structured data

- [ ] Extract HTTP method (G or P)
- [ ] Extract response time
- [ ] Parse timestamp to `LocalDateTime`
- [ ] Create `LogEntry` class
- [ ] Create `LogEntry` objects
- [ ] Store all entries in `List<LogEntry>`
- [ ] Print count of entries

**Test:**
```java
// Should create LogEntry objects with all fields
// Should store them in a list
// Should print: "Parsed 106 entries"
```

**Success**: All entries parsed and stored

---

### ✅ Phase 5: Group by Hour (60 min)

**Goal**: Group entries by hour and count

- [ ] Create `HourlySummary` class
- [ ] Create 24 `HourlySummary` objects (one per hour)
- [ ] Loop through entries
- [ ] Get hour from timestamp
- [ ] Increment GET or POST count
- [ ] Add URI to unique set
- [ ] Add response time to total
- [ ] Print summary for each hour

**Test:**
```java
// Should print:
// Hour 11: GET=75, POST=31, Unique URIs=28, Total Time=5471ms
```

**Success**: Entries grouped by hour correctly

---

### ✅ Phase 6: Format Output (45 min)

**Goal**: Display formatted table

- [ ] Create `formatTimeRange()` method
- [ ] Create `formatHour()` method
- [ ] Create `printHeader()` method
- [ ] Create `printRow()` method
- [ ] Print table with all summaries
- [ ] Verify formatting looks correct

**Test:**
```bash
# Should display:
# | Time                      | GET / POST Count     | ...
# |-------------------------------------------------------------------|
# | 11.00 am - 12.00 pm       | 75/31                | ...
```

**Success**: Formatted table displays correctly

---

### ✅ Phase 7: Add Features (30 min)

**Goal**: Add --sort flag and error handling

- [ ] Check for `--sort` in arguments
- [ ] Sort summaries by total count
- [ ] Add file existence check
- [ ] Add usage message
- [ ] Handle errors gracefully
- [ ] Test with and without --sort

**Test:**
```bash
java LogParser file.log        # Chronological order
java LogParser file.log --sort # Sorted by count
java LogParser                 # Shows usage
java LogParser missing.log     # Shows error
```

**Success**: All features work correctly

---

## 🎯 Mini-Milestones

### Milestone 1: "Hello File" (30 min)
- Can read file and print lines
- **Celebrate**: You're reading files! 🎉

### Milestone 2: "I Can Parse" (1.5 hours)
- Can extract data from one line
- **Celebrate**: You're parsing data! 🎉

### Milestone 3: "Data Structures" (2.5 hours)
- Can create LogEntry objects
- **Celebrate**: You're using OOP! 🎉

### Milestone 4: "Grouping Works" (3.5 hours)
- Can group entries by hour
- **Celebrate**: You're aggregating data! 🎉

### Milestone 5: "It Works!" (4.5 hours)
- Complete working program
- **Celebrate**: You built it! 🎉🎉🎉

---

## 🔄 Iterative Development Pattern

For each feature, follow this pattern:

```
1. Write minimal code
   ↓
2. Test immediately
   ↓
3. Fix if broken
   ↓
4. Add next small piece
   ↓
5. Test again
   ↓
6. Repeat
```

**Example:**
```
Step 1: Read one line
  Test: ✅ Prints line
  
Step 2: Extract timestamp
  Test: ✅ Prints timestamp
  
Step 3: Extract URI
  Test: ✅ Prints timestamp + URI
  
Step 4: Extract method
  Test: ✅ Prints all fields
  
Step 5: Create LogEntry
  Test: ✅ Creates object
```

---

## 📊 Progress Tracking

### Day 1: Foundation
- [ ] Phase 1: Setup
- [ ] Phase 2: Read File
- [ ] Phase 3: Extract Basic Info

### Day 2: Core Logic
- [ ] Phase 4: Complete Parsing
- [ ] Phase 5: Group by Hour

### Day 3: Polish
- [ ] Phase 6: Format Output
- [ ] Phase 7: Add Features
- [ ] Testing and bug fixes

---

## 🎓 Learning Objectives

By the end, you should understand:

1. ✅ **File I/O**: How to read files in Java
2. ✅ **String Manipulation**: How to extract data from strings
3. ✅ **Collections**: How to use Lists and Sets
4. ✅ **Object-Oriented Programming**: How to create and use classes
5. ✅ **Data Aggregation**: How to group and count data
6. ✅ **Formatting**: How to format output
7. ✅ **Command-Line Arguments**: How to handle user input

---

## 🆘 When You Get Stuck

### Problem: "I don't know how to read a file"
**Solution**: 
1. Google: "Java read file line by line"
2. Find simple example
3. Copy and understand it
4. Adapt to your needs

### Problem: "My parsing doesn't work"
**Solution**:
1. Print the line first: `System.out.println("Line: " + line);`
2. Print each step: `System.out.println("Found at: " + index);`
3. Test with one known line
4. Fix one issue at a time

### Problem: "I get compilation errors"
**Solution**:
1. Read the error message carefully
2. Check line number mentioned
3. Common issues:
   - Missing import statements
   - Typos in variable names
   - Missing semicolons
   - Wrong method names

### Problem: "My output is wrong"
**Solution**:
1. Add print statements to see values
2. Check each step manually
3. Compare with expected output
4. Fix one issue at a time

---

## 💪 Practice Exercises

### Exercise 1: Parse One Line
**Goal**: Extract all fields from one log line
**Time**: 30 minutes

### Exercise 2: Parse All Lines
**Goal**: Parse all PROFILER lines in file
**Time**: 30 minutes

### Exercise 3: Count Total Requests
**Goal**: Count total GET + POST requests
**Time**: 15 minutes

### Exercise 4: Find Busiest Hour
**Goal**: Find hour with most requests
**Time**: 20 minutes

### Exercise 5: Add Average Time
**Goal**: Calculate average response time per hour
**Time**: 30 minutes

---

## 🎯 Final Checklist

Before considering it "done":

- [ ] Reads log file successfully
- [ ] Parses all PROFILER entries
- [ ] Groups by hour correctly
- [ ] Counts GET and POST
- [ ] Tracks unique URIs
- [ ] Sums response times
- [ ] Displays formatted table
- [ ] --sort flag works
- [ ] Error handling works
- [ ] Code is readable
- [ ] Tested with sample file
- [ ] Output matches requirements

---

**Remember**: The journey of a thousand miles begins with a single step. Start with Phase 1, and take it one step at a time! 🚀

