# Building Log Parser From Scratch - Step-by-Step Guide

This guide will walk you through building the entire project step by step, starting from nothing.

## 🎯 Development Philosophy

**Build Incrementally**: Start simple, add features one at a time, test after each step.

**Test Early, Test Often**: Don't wait until the end to test. Test after each small change.

**One Thing at a Time**: Focus on one feature/class at a time. Don't try to build everything at once.

---

## 📋 Phase 1: Setup and Planning (15 minutes)

### Step 1.1: Create Project Structure
```bash
mkdir Assignment01
cd Assignment01
mkdir -p src/main/java/net/therap
```

### Step 1.2: Understand the Requirements
- ✅ Read the assignment PDF carefully
- ✅ Understand what input you get (log file)
- ✅ Understand what output you need (table)
- ✅ Note the optional `--sort` flag

### Step 1.3: Plan Your Approach
**Think about:**
1. What data do I need to extract? (timestamp, URI, method, time)
2. How do I group data? (by hour)
3. What do I need to count? (GET, POST, unique URIs, total time)
4. How do I display it? (table format)

**Write down:**
- Input: Log file with lines like `[PROFILER:132] DEBUG - URI=[...], G, time=9ms`
- Output: Table with Time | GET/POST Count | Unique URI Count | Total Response Time

---

## 📋 Phase 2: Start with the Simplest Version (30 minutes)

### Step 2.1: Create the Main Class
**File**: `src/main/java/net/therap/LogParser.java`

```java
public class LogParser {
    public static void main(String[] args) {
        System.out.println("Log Parser Started!");
        System.out.println("File: " + args[0]);
    }
}
```

**Test it:**
```bash
javac src/main/java/net/therap/LogParser.java
java -cp src/main/java net.therap.LogParser test.log
```

**Goal**: Just get the program to run and accept a filename.

---

### Step 2.2: Read the File (Line by Line)
**Modify LogParser.java:**

```java
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LogParser {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java LogParser <filename>");
            return;
        }
        
        String filePath = args[0];
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            int lineCount = 0;
            
            while ((line = reader.readLine()) != null) {
                lineCount++;
                if (line.contains("PROFILER")) {
                    System.out.println("Line " + lineCount + ": " + line);
                }
            }
            
            System.out.println("Total lines read: " + lineCount);
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }
}
```

**Test it:**
- Run with your log file
- Verify it finds PROFILER lines
- Verify it prints them

**Goal**: Successfully read the file and identify PROFILER lines.

---

### Step 2.3: Extract Basic Information (Manual Parsing)
**Modify to extract timestamp and URI:**

```java
// Inside the while loop
if (line.contains("PROFILER")) {
    // Find timestamp (simple approach first)
    int timestampStart = line.indexOf("2013-");
    if (timestampStart >= 0) {
        String timestamp = line.substring(timestampStart, timestampStart + 23);
        System.out.println("Timestamp: " + timestamp);
    }
    
    // Find URI
    int uriStart = line.indexOf("URI=[");
    if (uriStart >= 0) {
        int uriEnd = line.indexOf("]", uriStart);
        if (uriEnd > uriStart) {
            String uri = line.substring(uriStart + 5, uriEnd);
            System.out.println("URI: " + uri);
        }
    }
}
```

**Test it:**
- Verify it extracts timestamp
- Verify it extracts URI
- Check a few lines manually

**Goal**: Extract at least timestamp and URI from one line.

---

## 📋 Phase 3: Build Data Structures (45 minutes)

### Step 3.1: Create LogEntry Class
**File**: `src/main/java/net/therap/model/LogEntry.java`

```java
package net.therap.model;

import java.time.LocalDateTime;

public class LogEntry {
    private LocalDateTime timestamp;
    private String uri;
    private String httpMethod;
    private int responseTimeMs;
    
    public LogEntry(LocalDateTime timestamp, String uri, String httpMethod, int responseTimeMs) {
        this.timestamp = timestamp;
        this.uri = uri;
        this.httpMethod = httpMethod;
        this.responseTimeMs = responseTimeMs;
    }
    
    // Add getters
    public LocalDateTime getTimestamp() { return timestamp; }
    public String getUri() { return uri; }
    public String getHttpMethod() { return httpMethod; }
    public int getResponseTimeMs() { return responseTimeMs; }
}
```

**Test it:**
```java
// In main method, test creating one
LocalDateTime time = LocalDateTime.now();
LogEntry entry = new LogEntry(time, "/test", "GET", 10);
System.out.println("Created entry: " + entry.getUri());
```

**Goal**: Create LogEntry objects successfully.

---

### Step 3.2: Parse One Line Completely
**Modify main method to create LogEntry:**

```java
// After extracting timestamp and URI
try {
    LocalDateTime timestamp = LocalDateTime.parse(timestampStr, 
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss,SSS"));
    
    // Extract method (G or P)
    String methodCode = line.contains(", G,") ? "GET" : "POST";
    
    // Extract time
    int timeStart = line.indexOf("time=");
    int timeEnd = line.indexOf("ms", timeStart);
    int time = Integer.parseInt(line.substring(timeStart + 5, timeEnd));
    
    LogEntry entry = new LogEntry(timestamp, uri, methodCode, time);
    System.out.println("Created: " + entry.getUri() + " " + entry.getHttpMethod());
    
} catch (Exception e) {
    System.out.println("Failed to parse: " + e.getMessage());
}
```

**Test it:**
- Parse 5-10 lines
- Verify all fields are correct
- Handle errors gracefully

**Goal**: Successfully parse one complete line into a LogEntry.

---

### Step 3.3: Store All Entries
**Modify to collect all entries:**

```java
import java.util.ArrayList;
import java.util.List;

// In main method
List<LogEntry> entries = new ArrayList<>();

// Inside the loop, after creating entry:
entries.add(entry);

// After loop
System.out.println("Total entries parsed: " + entries.size());
```

**Test it:**
- Verify all entries are collected
- Print count matches expected

**Goal**: Store all parsed entries in a list.

---

## 📋 Phase 4: Group by Hour (60 minutes)

### Step 4.1: Create HourlySummary Class
**File**: `src/main/java/net/therap/model/HourlySummary.java`

```java
package net.therap.model;

import java.util.HashSet;
import java.util.Set;

public class HourlySummary {
    private int hour;
    private int getCount;
    private int postCount;
    private Set<String> uniqueUris;
    private long totalResponseTime;
    
    public HourlySummary(int hour) {
        this.hour = hour;
        this.getCount = 0;
        this.postCount = 0;
        this.uniqueUris = new HashSet<>();
        this.totalResponseTime = 0;
    }
    
    public void incrementGetCount() { this.getCount++; }
    public void incrementPostCount() { this.postCount++; }
    public void addUri(String uri) { this.uniqueUris.add(uri); }
    public void addResponseTime(long time) { this.totalResponseTime += time; }
    
    // Getters
    public int getHour() { return hour; }
    public int getGetCount() { return getCount; }
    public int getPostCount() { return postCount; }
    public int getUniqueUriCount() { return uniqueUris.size(); }
    public long getTotalResponseTime() { return totalResponseTime; }
}
```

**Test it:**
```java
HourlySummary summary = new HourlySummary(11);
summary.incrementGetCount();
summary.addUri("/test");
summary.addResponseTime(10);
System.out.println("Hour 11: " + summary.getGetCount() + " GET requests");
```

**Goal**: Create and manipulate HourlySummary objects.

---

### Step 4.2: Group Entries by Hour
**Modify main method:**

```java
// Create 24 summaries (one for each hour)
List<HourlySummary> summaries = new ArrayList<>();
for (int hour = 0; hour < 24; hour++) {
    summaries.add(new HourlySummary(hour));
}

// Group entries
for (LogEntry entry : entries) {
    int hour = entry.getTimestamp().getHour();
    HourlySummary summary = summaries.get(hour);
    
    if ("GET".equals(entry.getHttpMethod())) {
        summary.incrementGetCount();
    } else {
        summary.incrementPostCount();
    }
    
    summary.addUri(entry.getUri());
    summary.addResponseTime(entry.getResponseTimeMs());
}

// Print results
for (HourlySummary summary : summaries) {
    if (summary.getGetCount() > 0 || summary.getPostCount() > 0) {
        System.out.println("Hour " + summary.getHour() + 
            ": GET=" + summary.getGetCount() + 
            ", POST=" + summary.getPostCount());
    }
}
```

**Test it:**
- Verify grouping works
- Check counts are correct
- Verify unique URIs are tracked

**Goal**: Successfully group entries by hour and count them.

---

## 📋 Phase 5: Format and Display (45 minutes)

### Step 5.1: Format Time Range
**Add method to format hour:**

```java
private static String formatTimeRange(int hour) {
    int nextHour = (hour + 1) % 24;
    String start = formatHour(hour);
    String end = formatHour(nextHour);
    return start + " - " + end;
}

private static String formatHour(int hour) {
    int displayHour = hour % 12;
    if (displayHour == 0) displayHour = 12;
    String period = hour < 12 ? "am" : "pm";
    return String.format("%d.00 %s", displayHour, period);
}
```

**Test it:**
```java
System.out.println(formatTimeRange(11));  // Should print "11.00 am - 12.00 pm"
System.out.println(formatTimeRange(0));    // Should print "12.00 am - 1.00 am"
```

**Goal**: Format hours correctly.

---

### Step 5.2: Print Table Header
**Add method:**

```java
private static void printHeader() {
    System.out.println("| Time                      | GET / POST Count     | " +
                      "Unique URI Count     | Total Response Time       |");
    System.out.println("|--------------------------------------------------------------------------------------------------|");
}
```

**Test it:**
- Print header
- Verify formatting looks correct

**Goal**: Display table header.

---

### Step 5.3: Print Data Rows
**Add method:**

```java
private static void printRow(HourlySummary summary) {
    String timeRange = formatTimeRange(summary.getHour());
    String counts = summary.getGetCount() + "/" + summary.getPostCount();
    String uniqueUris = String.valueOf(summary.getUniqueUriCount());
    String responseTime = summary.getTotalResponseTime() + "ms";
    
    System.out.printf("| %-25s | %-20s | %-20s | %-25s |%n",
        timeRange, counts, uniqueUris, responseTime);
}
```

**Test it:**
- Print a few rows
- Verify alignment
- Check formatting

**Goal**: Display formatted data rows.

---

### Step 5.4: Complete Display
**Modify main to use display methods:**

```java
printHeader();
for (HourlySummary summary : summaries) {
    if (summary.getGetCount() > 0 || summary.getPostCount() > 0) {
        printRow(summary);
    }
}
```

**Test it:**
- Run complete program
- Verify output matches expected format
- Check all hours with data are shown

**Goal**: Complete working version with formatted output.

---

## 📋 Phase 6: Add Features (30 minutes)

### Step 6.1: Add --sort Flag
**Modify main method:**

```java
boolean sortByCount = false;
for (int i = 1; i < args.length; i++) {
    if ("--sort".equals(args[i])) {
        sortByCount = true;
        break;
    }
}

// Before displaying
if (sortByCount) {
    Collections.sort(summaries, (a, b) -> {
        int totalA = a.getGetCount() + a.getPostCount();
        int totalB = b.getGetCount() + b.getPostCount();
        return Integer.compare(totalB, totalA);  // Descending
    });
}
```

**Test it:**
- Run without --sort (should be chronological)
- Run with --sort (should be by count)
- Verify sorting works

**Goal**: Implement sorting feature.

---

### Step 6.2: Improve Error Handling
**Add validation:**

```java
// At start of main
if (args.length == 0) {
    System.out.println("Usage: java LogParser <filename> [--sort]");
    System.exit(1);
}

// Check file exists
File file = new File(args[0]);
if (!file.exists()) {
    System.err.println("Error: File not found: " + args[0]);
    System.exit(1);
}
```

**Test it:**
- Run without arguments
- Run with non-existent file
- Verify error messages

**Goal**: Handle errors gracefully.

---

## 📋 Phase 7: Refactor and Improve (Optional)

### Step 7.1: Use Regular Expressions
**Replace manual parsing with regex:**

```java
import java.util.regex.Pattern;
import java.util.regex.Matcher;

Pattern timestampPattern = Pattern.compile("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2},\\d{3}");
Pattern profilerPattern = Pattern.compile("URI=\\[(.*?)\\],\\s+([GP]),\\s+time=(\\d+)ms");

Matcher timestampMatcher = timestampPattern.matcher(line);
Matcher profilerMatcher = profilerPattern.matcher(line);

if (timestampMatcher.find() && profilerMatcher.find()) {
    String timestampStr = timestampMatcher.group();
    String uri = profilerMatcher.group(1);
    String methodCode = profilerMatcher.group(2);
    int time = Integer.parseInt(profilerMatcher.group(3));
    // ... create entry
}
```

**Test it:**
- Verify regex works correctly
- Compare with manual parsing
- Ensure all entries still parse

**Goal**: Use regex for more robust parsing.

---

### Step 7.2: Extract to Separate Classes (If Needed)
**Only if you want better organization:**

1. Move parsing logic to `LogParser` class
2. Move file reading to `LogFileReader` class
3. Move formatting to `SummaryFormatter` class
4. Keep main method simple

**Goal**: Better code organization (optional).

---

## 🎯 Complete Development Checklist

### Phase 1: Setup ✅
- [ ] Create project structure
- [ ] Understand requirements
- [ ] Plan approach

### Phase 2: Basic Reading ✅
- [ ] Create main class
- [ ] Read file line by line
- [ ] Identify PROFILER lines
- [ ] Extract basic info (timestamp, URI)

### Phase 3: Data Structures ✅
- [ ] Create LogEntry class
- [ ] Parse complete line
- [ ] Store all entries in list

### Phase 4: Grouping ✅
- [ ] Create HourlySummary class
- [ ] Group entries by hour
- [ ] Count GET/POST requests
- [ ] Track unique URIs
- [ ] Sum response times

### Phase 5: Display ✅
- [ ] Format time ranges
- [ ] Print table header
- [ ] Print data rows
- [ ] Complete formatted output

### Phase 6: Features ✅
- [ ] Add --sort flag
- [ ] Improve error handling
- [ ] Add usage message

### Phase 7: Refinement ✅
- [ ] Use regex for parsing
- [ ] Extract to classes (optional)
- [ ] Add comments
- [ ] Test edge cases

---

## 💡 Pro Tips

### 1. **Start Small**
Don't try to build everything at once. Get one thing working, then move to the next.

### 2. **Test Frequently**
After each small change, test it. Don't wait until the end.

### 3. **Print Everything**
Use `System.out.println()` liberally to see what's happening:
```java
System.out.println("Debug: hour=" + hour + ", uri=" + uri);
```

### 4. **Handle One Line First**
Get one line parsing perfectly before trying to parse all lines.

### 5. **Use Simple Approaches First**
- Start with `indexOf()` and `substring()` for parsing
- Upgrade to regex later if needed
- Simple code that works > complex code that doesn't

### 6. **Incremental Development**
```
Working version 1: Just read file
Working version 2: Read + extract timestamp
Working version 3: Read + extract timestamp + URI
Working version 4: Read + parse complete entry
... and so on
```

### 7. **Don't Worry About Perfect Code**
- Get it working first
- Make it pretty later
- Refactor after it works

---

## 🐛 Common Mistakes to Avoid

### ❌ Trying to Build Everything at Once
**Do this instead**: Build one feature, test it, then move on.

### ❌ Not Testing After Each Step
**Do this instead**: Test after every small change.

### ❌ Overthinking the Solution
**Do this instead**: Start with the simplest approach that works.

### ❌ Ignoring Errors
**Do this instead**: Read error messages carefully, they tell you what's wrong.

### ❌ Copying Code Without Understanding
**Do this instead**: Type it yourself, understand each line.

---

## 📚 Learning Resources

### When You Get Stuck:

1. **Java Basics**
   - How to read files: `BufferedReader`, `FileReader`
   - How to parse strings: `substring()`, `indexOf()`
   - How to use collections: `ArrayList`, `HashSet`

2. **Regular Expressions**
   - Start simple: `\\d` for digit, `.*` for any characters
   - Test patterns online: https://regex101.com/

3. **Date/Time**
   - `LocalDateTime` for timestamps
   - `DateTimeFormatter` for parsing

---

## 🎓 Expected Timeline

- **Beginner**: 4-6 hours (following this guide step by step)
- **Intermediate**: 2-3 hours (knowing Java basics)
- **Advanced**: 1-2 hours (experienced with Java)

**Remember**: Take your time! Learning is more important than speed.

---

## ✅ Success Criteria

You'll know you're done when:

1. ✅ Program reads log file successfully
2. ✅ Parses all PROFILER entries
3. ✅ Groups data by hour correctly
4. ✅ Displays formatted table
5. ✅ --sort flag works
6. ✅ Handles errors gracefully
7. ✅ Code is readable and organized

---

## 🚀 Next Steps After Building

1. **Test with different log files**
2. **Add new features** (filtering, statistics)
3. **Improve error messages**
4. **Add logging**
5. **Optimize performance**

---

**Good luck! Remember: Every expert was once a beginner. Take it one step at a time!** 🎯

