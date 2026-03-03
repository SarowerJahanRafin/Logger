
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LogParser {

    private static final String SORT_FLAG = "--sort";
    private static final int HOURS_IN_DAY = 24;
    private static final String TIMESTAMP_PATTERN = "\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2},\\d{3}";
    private static final String PROFILER_PATTERN = "\\[PROFILER:\\d+\\]\\s+DEBUG\\s+-\\s+URI=\\[(.*?)\\],\\s+([GP]),\\s+time=(\\d+)ms";
    private static final DateTimeFormatter TIMESTAMP_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss,SSS");

    public static void main(String[] args) {
        if (args.length == 0) {
            displayUsage();
            System.exit(1);
        }

        String filePath = args[0];
        boolean sortByCount = false;

        for (int i = 1; i < args.length; i++) {
            if (SORT_FLAG.equals(args[i])) {
                sortByCount = true;
                break;
            }
        }

        processLogFile(filePath, sortByCount);
    }

    private static void processLogFile(String filePath, boolean sortByCount) {
        if (!isFileReadable(filePath)) {
            System.err.println("Error: Cannot read file: " + filePath);
            return;
        }

        try {
            List<LogEntry> logEntries = readLogFile(filePath);

            if (logEntries.isEmpty()) {
                System.err.println("Error: No valid PROFILER entries found in the log file.");
                return;
            }

            List<HourlySummary> summaries = generateSummaries(logEntries, sortByCount);
            displaySummaries(summaries);

        } catch (IOException e) {
            System.err.println("Error: Failed to read log file: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error: An unexpected error occurred: " + e.getMessage());
        }
    }

    private static boolean isFileReadable(String filePath) {
        if (filePath == null || filePath.trim().isEmpty()) {
            return false;
        }
        java.io.File file = new java.io.File(filePath);
        return file.exists() && file.isFile() && file.canRead();
    }

    private static List<LogEntry> readLogFile(String filePath) throws IOException {
        List<LogEntry> logEntries = new ArrayList<>();
        Pattern timestampPattern = Pattern.compile(TIMESTAMP_PATTERN);
        Pattern profilerPattern = Pattern.compile(PROFILER_PATTERN);

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.contains("PROFILER")) {
                    LogEntry entry = parseLine(line, timestampPattern, profilerPattern);
                    if (entry != null) {
                        logEntries.add(entry);
                    }
                }
            }
        }

        return logEntries;
    }

    private static LogEntry parseLine(String line, Pattern timestampPattern, Pattern profilerPattern) {
        Matcher timestampMatcher = timestampPattern.matcher(line);
        Matcher profilerMatcher = profilerPattern.matcher(line);

        if (!timestampMatcher.find() || !profilerMatcher.find()) {
            return null;
        }

        try {
            String timestampStr = timestampMatcher.group();
            LocalDateTime timestamp = LocalDateTime.parse(timestampStr, TIMESTAMP_FORMATTER);

            String uri = profilerMatcher.group(1);
            String httpMethodCode = profilerMatcher.group(2);
            int responseTime = Integer.parseInt(profilerMatcher.group(3));

            String httpMethod = "G".equals(httpMethodCode) ? "GET" : "POST";

            return new LogEntry(timestamp, uri, httpMethod, responseTime);
        } catch (Exception e) {
            return null;
        }
    }

    private static List<HourlySummary> generateSummaries(List<LogEntry> logEntries, boolean sortByCount) {
        List<HourlySummary> summaries = new ArrayList<>();

        for (int hour = 0; hour < HOURS_IN_DAY; hour++) {
            summaries.add(new HourlySummary(hour));
        }

        for (LogEntry entry : logEntries) {
            int hour = entry.getTimestamp().getHour();
            HourlySummary summary = summaries.get(hour);

            if ("GET".equals(entry.getHttpMethod())) {
                summary.incrementGetCount();
            } else if ("POST".equals(entry.getHttpMethod())) {
                summary.incrementPostCount();
            }

            summary.addUri(entry.getUri());
            summary.addResponseTime(entry.getResponseTimeMs());
        }

        if (sortByCount) {
            Collections.sort(summaries);
        }

        return summaries;
    }

    private static void displaySummaries(List<HourlySummary> summaries) {
        if (summaries == null || summaries.isEmpty()) {
            System.out.println("No data to display.");
            return;
        }

        printHeader();
        printSeparator();

        for (HourlySummary summary : summaries) {
            if (summary.getTotalCount() > 0) {
                printSummaryRow(summary);
            }
        }
    }

    private static void printHeader() {
        System.out.println(
                "| Time                      | GET / POST Count     | Unique URI Count     | Total Response Time       |");
    }

    private static void printSeparator() {
        System.out.println(
                "|--------------------------------------------------------------------------------------------------|");
    }

    private static void printSummaryRow(HourlySummary summary) {
        String timeRange = formatTimeRange(summary.getHour());
        String counts = summary.getGetCount() + "/" + summary.getPostCount();
        String uniqueUris = String.valueOf(summary.getUniqueUriCount());
        String responseTime = summary.getTotalResponseTime() + "ms";

        System.out.printf("| %-25s | %-20s | %-20s | %-25s |%n",
                timeRange, counts, uniqueUris, responseTime);
    }

    private static String formatTimeRange(int hour) {
        int nextHour = (hour + 1) % 24;
        return formatHour(hour) + " - " + formatHour(nextHour);
    }

    private static String formatHour(int hour) {
        int displayHour = hour % 12;
        if (displayHour == 0) {
            displayHour = 12;
        }
        String period = hour < 12 ? "am" : "pm";
        return String.format("%d.00 %s", displayHour, period);
    }

    private static void displayUsage() {
        System.out.println("Usage: java LogParser <filename> [--sort]");
        System.out.println();
        System.out.println("Arguments:");
        System.out.println("  <filename>  Path to the log file to parse");
        System.out.println("  --sort      Optional flag to sort output by total GET and POST count");
    }

    static class LogEntry {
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

        public LocalDateTime getTimestamp() {
            return timestamp;
        }

        public String getUri() {
            return uri;
        }

        public String getHttpMethod() {
            return httpMethod;
        }

        public int getResponseTimeMs() {
            return responseTimeMs;
        }
    }

    static class HourlySummary implements Comparable<HourlySummary> {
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

        public void incrementGetCount() {
            this.getCount++;
        }

        public void incrementPostCount() {
            this.postCount++;
        }

        public void addUri(String uri) {
            this.uniqueUris.add(uri);
        }

        public void addResponseTime(long responseTime) {
            this.totalResponseTime += responseTime;
        }

        public int getTotalCount() {
            return this.getCount + this.postCount;
        }

        public int getHour() {
            return hour;
        }

        public int getGetCount() {
            return getCount;
        }

        public int getPostCount() {
            return postCount;
        }

        public int getUniqueUriCount() {
            return uniqueUris.size();
        }

        public long getTotalResponseTime() {
            return totalResponseTime;
        }

        @Override
        public int compareTo(HourlySummary other) {
            return Integer.compare(other.getTotalCount(), this.getTotalCount());
        }
    }
}
