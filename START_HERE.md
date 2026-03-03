# 🚀 START HERE - Your First Steps

## Quick Start Guide for Building from Scratch

### Step 1: Read This First (5 minutes)
1. Read the assignment PDF
2. Understand: Input = log file, Output = table
3. Note the `--sort` flag requirement

### Step 2: Create Your First Working Version (30 minutes)

**Create this file**: `LogParser.java`

```java
import java.io.BufferedReader;
import java.io.FileReader;

public class LogParser {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java LogParser <filename>");
            return;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(args[0]))) {
            String line;
            int count = 0;
            
            while ((line = reader.readLine()) != null) {
                if (line.contains("PROFILER")) {
                    count++;
                    System.out.println("Found PROFILER line: " + line.substring(0, 50) + "...");
                }
            }
            
            System.out.println("Total PROFILER lines: " + count);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
```

**Compile and run:**
```bash
javac LogParser.java
java LogParser log-parser-sample-file.log
```

**✅ Success if**: You see "Found PROFILER line: ..." messages

---

### Step 3: Extract One Piece of Data (20 minutes)

**Modify to extract URI:**

```java
// Inside the while loop, after checking for PROFILER
int uriStart = line.indexOf("URI=[");
if (uriStart >= 0) {
    int uriEnd = line.indexOf("]", uriStart);
    if (uriEnd > uriStart) {
        String uri = line.substring(uriStart + 5, uriEnd);
        System.out.println("URI: " + uri);
    }
}
```

**✅ Success if**: You see URIs printed

---

### Step 4: Extract All Data (30 minutes)

**Add extraction for all fields:**

```java
// Extract timestamp
String timestamp = line.substring(0, 23);  // First 23 characters

// Extract URI (already done)

// Extract method
String method = line.contains(", G,") ? "GET" : "POST";

// Extract time
int timeStart = line.indexOf("time=");
int timeEnd = line.indexOf("ms", timeStart);
int time = Integer.parseInt(line.substring(timeStart + 5, timeEnd));

System.out.println("Timestamp: " + timestamp);
System.out.println("URI: " + uri);
System.out.println("Method: " + method);
System.out.println("Time: " + time + "ms");
```

**✅ Success if**: All fields extracted correctly

---

### Step 5: Store in Objects (30 minutes)

**Create a simple class:**

```java
class LogEntry {
    String timestamp;
    String uri;
    String method;
    int time;
    
    LogEntry(String t, String u, String m, int ti) {
        timestamp = t;
        uri = u;
        method = m;
        time = ti;
    }
}
```

**Store entries:**
```java
import java.util.ArrayList;
import java.util.List;

List<LogEntry> entries = new ArrayList<>();

// After extracting, create and store:
LogEntry entry = new LogEntry(timestamp, uri, method, time);
entries.add(entry);

System.out.println("Stored " + entries.size() + " entries");
```

**✅ Success if**: Entries are stored in list

---

### Step 6: Group by Hour (45 minutes)

**Create summary class:**
```java
class HourSummary {
    int hour;
    int getCount = 0;
    int postCount = 0;
    java.util.Set<String> uris = new java.util.HashSet<>();
    long totalTime = 0;
    
    HourSummary(int h) { hour = h; }
}
```

**Group entries:**
```java
HourSummary[] summaries = new HourSummary[24];
for (int i = 0; i < 24; i++) {
    summaries[i] = new HourSummary(i);
}

for (LogEntry entry : entries) {
    // Parse hour from timestamp (simplified)
    int hour = Integer.parseInt(entry.timestamp.substring(11, 13));
    HourSummary summary = summaries[hour];
    
    if ("GET".equals(entry.method)) {
        summary.getCount++;
    } else {
        summary.postCount++;
    }
    
    summary.uris.add(entry.uri);
    summary.totalTime += entry.time;
}
```

**✅ Success if**: Data grouped by hour

---

### Step 7: Display Table (30 minutes)

**Print formatted output:**
```java
System.out.println("| Time                      | GET / POST Count     | Unique URI Count     | Total Response Time       |");
System.out.println("|--------------------------------------------------------------------------------------------------|");

for (HourSummary summary : summaries) {
    if (summary.getCount > 0 || summary.postCount > 0) {
        String timeRange = formatTime(summary.hour);
        System.out.printf("| %-25s | %-20s | %-20s | %-25s |%n",
            timeRange,
            summary.getCount + "/" + summary.postCount,
            summary.uris.size(),
            summary.totalTime + "ms");
    }
}

static String formatTime(int hour) {
    int h = hour % 12;
    if (h == 0) h = 12;
    String ampm = hour < 12 ? "am" : "pm";
    int nextHour = (hour + 1) % 24;
    int nh = nextHour % 12;
    if (nh == 0) nh = 12;
    String nextAmpm = nextHour < 12 ? "am" : "pm";
    return String.format("%d.00 %s - %d.00 %s", h, ampm, nh, nextAmpm);
}
```

**✅ Success if**: Table displays correctly

---

### Step 8: Add --sort (15 minutes)

**Add sorting:**
```java
import java.util.Arrays;
import java.util.Comparator;

// Before displaying
if (args.length > 1 && "--sort".equals(args[1])) {
    Arrays.sort(summaries, (a, b) -> {
        int totalA = a.getCount + a.postCount;
        int totalB = b.getCount + b.postCount;
        return Integer.compare(totalB, totalA);
    });
}
```

**✅ Success if**: --sort works

---

## 🎯 Your Development Order

1. **Read file** → See lines
2. **Find PROFILER** → Filter lines
3. **Extract URI** → Get one piece of data
4. **Extract all** → Get all data
5. **Store objects** → Organize data
6. **Group by hour** → Aggregate data
7. **Display table** → Show results
8. **Add --sort** → Add feature

---

## 💡 Key Principles

1. **One thing at a time**
2. **Test after each step**
3. **Start simple, improve later**
4. **Print everything to debug**
5. **Don't skip steps**

---

## 🆘 If You Get Stuck

1. **Read the error message** - It tells you what's wrong
2. **Add print statements** - See what values you have
3. **Test with one line** - Simplify the problem
4. **Google the error** - Someone else had this problem
5. **Take a break** - Come back fresh

---

## ✅ Success Looks Like

```
| Time                      | GET / POST Count     | Unique URI Count     | Total Response Time       |
|--------------------------------------------------------------------------------------------------|
| 11.00 am - 12.00 pm       | 75/31                | 28                   | 5471ms                    |
```

If you see this, you're done! 🎉

---

**Now go to BUILD_FROM_SCRATCH.md for detailed instructions!**

