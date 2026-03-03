# Code Walkthrough - Following the Execution Flow

This guide walks you through the code **exactly as it executes**, line by line.

## 🎬 The Complete Journey

### Step 1: You Run the Program

```bash
java -cp out net.therap.LogParserApplication log-parser-sample-file.log
```

---

### Step 2: Main Method Starts

**File**: `LogParserApplication.java`

```java
public static void main(String[] args) {
    // args = ["log-parser-sample-file.log"]
    
    LogParserController controller = new LogParserController();
    // Creates a new controller (the manager)
    
    String filePath = args[0];  // "log-parser-sample-file.log"
    boolean sortByCount = false;  // No --sort flag
    
    controller.processLogFile(filePath, sortByCount);
    // Tells controller: "Process this file, don't sort"
}
```

**What Happens:**
1. Program starts
2. Creates a controller
3. Gets filename from command line
4. Calls controller to process the file

---

### Step 3: Controller Validates

**File**: `LogParserController.java`

```java
public void processLogFile(String filePath, boolean sortByCount) {
    // filePath = "log-parser-sample-file.log"
    // sortByCount = false
    
    if (!validateFilePath(filePath)) {
        return;  // Stop if file is invalid
    }
    // Checks: Does file exist? Can I read it?
    
    List<LogEntry> logEntries = readLogEntries(filePath);
    // Read and parse the file (goes to Step 4)
}
```

**What Happens:**
1. Checks if file exists
2. If not, shows error and stops
3. If yes, continues to read file

---

### Step 4: Reading the File

**File**: `LogFileReader.java`

```java
public List<LogEntry> readLogFile(String filePath) throws IOException {
    List<LogEntry> logEntries = new ArrayList<>();
    // Create empty list to store results
    
    try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
        // Opens the file for reading
        
        String line;
        while ((line = reader.readLine()) != null) {
            // Read each line one by one
            
            LogEntry entry = logParser.parseLine(line);
            // Try to parse this line (goes to Step 5)
            
            if (entry != null) {
                logEntries.add(entry);
                // If parsing succeeded, add to list
            }
        }
    }
    
    return logEntries;  // Return all parsed entries
}
```

**What Happens:**
1. Opens the log file
2. Reads first line: `"2013-08-07 11:24:06,784 [...] [PROFILER:132] DEBUG - URI=[/ma/entry], G, time=9ms"`
3. Sends line to parser
4. Reads next line
5. Repeats until end of file
6. Returns list of all parsed entries

**Example Result:**
```java
logEntries = [
    LogEntry{timestamp=11:24:06, uri="/ma/entry", method="GET", time=9},
    LogEntry{timestamp=11:24:06, uri="/ma/admin2/renewPassword", method="GET", time=3},
    LogEntry{timestamp=11:24:30, uri="/ma/admin2/renewPassword", method="POST", time=13},
    // ... more entries
]
```

---

### Step 5: Parsing Each Line

**File**: `LogParser.java`

```java
public LogEntry parseLine(String line) {
    // line = "2013-08-07 11:24:06,784 [...] [PROFILER:132] DEBUG - URI=[/ma/entry], G, time=9ms"
    
    if (!line.contains("PROFILER")) {
        return null;  // Skip lines without PROFILER
    }
    
    // Find timestamp: "2013-08-07 11:24:06,784"
    Matcher timestampMatcher = timestampPattern.matcher(line);
    // Pattern: "\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2},\\d{3}"
    
    // Find URI, method, time: "URI=[/ma/entry], G, time=9ms"
    Matcher profilerMatcher = profilerPattern.matcher(line);
    // Pattern: "URI=\\[(.*?)\\],\\s+([GP]),\\s+time=(\\d+)ms"
    
    if (!timestampMatcher.find() || !profilerMatcher.find()) {
        return null;  // Can't parse, skip this line
    }
    
    // Extract values
    String timestampStr = timestampMatcher.group();  // "2013-08-07 11:24:06,784"
    LocalDateTime timestamp = LocalDateTime.parse(timestampStr, TIMESTAMP_FORMATTER);
    // Converts string to date/time object
    
    String uri = profilerMatcher.group(1);  // "/ma/entry"
    String httpMethodCode = profilerMatcher.group(2);  // "G"
    int responseTime = Integer.parseInt(profilerMatcher.group(3));  // 9
    
    String httpMethod = "G".equals(httpMethodCode) ? "GET" : "POST";
    // Converts "G" to "GET", "P" to "POST"
    
    return new LogEntry(timestamp, uri, httpMethod, responseTime);
    // Creates and returns a LogEntry object
}
```

**What Happens:**
1. Checks if line has "PROFILER"
2. Uses regex to find timestamp
3. Uses regex to find URI, method, time
4. Extracts each piece
5. Creates a `LogEntry` object
6. Returns it

**Example:**
```
Input:  "2013-08-07 11:24:06,784 [...] URI=[/ma/entry], G, time=9ms"
Output: LogEntry {
    timestamp = 2013-08-07 11:24:06
    uri = "/ma/entry"
    httpMethod = "GET"
    responseTimeMs = 9
}
```

---

### Step 6: Generating Summaries

**File**: `SummaryGenerator.java`

```java
public List<HourlySummary> generateSummaries(List<LogEntry> logEntries, boolean sortByCount) {
    // logEntries = [entry1, entry2, entry3, ...]
    // sortByCount = false
    
    List<HourlySummary> summaries = initializeSummaries();
    // Creates 24 HourlySummary objects (one for each hour 0-23)
    
    for (LogEntry entry : logEntries) {
        // Loop through each entry
        
        int hour = entry.getTimestamp().getHour();
        // Get hour: 11 (for 11:24:06)
        
        HourlySummary summary = summaries.get(hour);
        // Get the summary for hour 11
        
        if ("GET".equals(entry.getHttpMethod())) {
            summary.incrementGetCount();
            // Add 1 to GET count
        } else if ("POST".equals(entry.getHttpMethod())) {
            summary.incrementPostCount();
            // Add 1 to POST count
        }
        
        summary.addUri(entry.getUri());
        // Add URI to unique set: ["/ma/entry", ...]
        
        summary.addResponseTime(entry.getResponseTimeMs());
        // Add 9ms to total: 0 + 9 = 9
    }
    
    // After processing all entries:
    // summaries[11] = {
    //     hour = 11
    //     getCount = 75
    //     postCount = 31
    //     uniqueUris = Set with 28 URIs
    //     totalResponseTime = 5471
    // }
    
    if (sortByCount) {
        Collections.sort(summaries);
        // Sort by total count (if --sort flag was used)
    }
    
    return summaries;
}
```

**What Happens:**
1. Creates 24 empty summaries (one per hour)
2. For each log entry:
   - Gets the hour (11)
   - Gets that hour's summary
   - Increments GET or POST count
   - Adds URI to unique set
   - Adds response time to total
3. Returns all summaries

**Visual Example:**
```
Before processing:
summaries[11] = {hour=11, getCount=0, postCount=0, ...}

After processing entry 1 (GET, /ma/entry, 9ms):
summaries[11] = {hour=11, getCount=1, postCount=0, uniqueUris=[/ma/entry], totalTime=9}

After processing entry 2 (GET, /ma/admin2/renewPassword, 3ms):
summaries[11] = {hour=11, getCount=2, postCount=0, uniqueUris=[/ma/entry, /ma/admin2/renewPassword], totalTime=12}

... continues for all entries ...

Final:
summaries[11] = {hour=11, getCount=75, postCount=31, uniqueUris=[28 items], totalTime=5471}
```

---

### Step 7: Formatting the Output

**File**: `SummaryFormatter.java`

```java
public void displaySummaries(List<HourlySummary> summaries) {
    // summaries = [summary0, summary1, ..., summary11, ...]
    
    printHeader();
    // Prints: "| Time | GET / POST Count | Unique URI Count | Total Response Time |"
    
    printSeparator();
    // Prints: "|-------------------------------------------------------------------|"
    
    for (HourlySummary summary : summaries) {
        if (summary.getTotalCount() > 0) {
            // Only show hours with activity
            printSummaryRow(summary);
            // Prints one row of data
        }
    }
}
```

**What Happens:**
1. Prints table header
2. Prints separator line
3. For each summary with data:
   - Formats the time range
   - Formats the counts
   - Prints one row

**Example:**
```java
printSummaryRow(summary11) {
    timeRange = formatTimeRange(11);  // "11.00 am - 12.00 pm"
    counts = "75/31";                  // "75/31"
    uniqueUris = "28";                 // "28"
    responseTime = "5471ms";           // "5471ms"
    
    // Prints:
    // | 11.00 am - 12.00 pm | 75/31 | 28 | 5471ms |
}
```

---

## 🔄 Complete Flow Diagram

```
User runs: java LogParserApplication log-parser-sample-file.log
    │
    ▼
main() in LogParserApplication
    │
    ▼
processLogFile() in LogParserController
    │
    ├─► validateFilePath() ──► Checks if file exists
    │
    ├─► readLogEntries() in LogFileReader
    │   │
    │   ├─► Opens file
    │   │
    │   └─► For each line:
    │       │
    │       └─► parseLine() in LogParser
    │           │
    │           ├─► Check for PROFILER
    │           ├─► Extract timestamp (regex)
    │           ├─► Extract URI (regex)
    │           ├─► Extract method (regex)
    │           ├─► Extract time (regex)
    │           │
    │           └─► Return LogEntry object
    │
    ├─► generateSummaries() in SummaryGenerator
    │   │
    │   ├─► Create 24 HourlySummary objects
    │   │
    │   └─► For each LogEntry:
    │       ├─► Get hour
    │       ├─► Increment GET or POST count
    │       ├─► Add URI to unique set
    │       └─► Add to total response time
    │
    └─► displaySummaries() in SummaryFormatter
        │
        ├─► Print header
        ├─► Print separator
        └─► For each summary:
            └─► Print formatted row
```

---

## 🎯 Key Points to Remember

1. **Everything starts from `main()`**
2. **Data flows**: File → Parse → Group → Display
3. **Each class has ONE job**
4. **Controller coordinates everything**
5. **Model holds data, Service processes, View displays**

---

## 🧪 Try This Exercise

Add this to `LogParserController.java` to see the flow:

```java
private List<LogEntry> readLogEntries(String filePath) throws IOException {
    System.out.println("📖 Reading file: " + filePath);
    List<LogEntry> entries = logFileReader.readLogFile(filePath);
    System.out.println("✅ Parsed " + entries.size() + " entries");
    return entries;
}
```

Run it and you'll see:
```
📖 Reading file: log-parser-sample-file.log
✅ Parsed 106 entries
```

This helps you understand what's happening at each step!

