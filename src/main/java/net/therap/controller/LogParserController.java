/**
 * @author Sarower Jahan Rafin
 * @since 2026-03-03
 */

package net.therap.controller;

import net.therap.model.HourlySummary;
import net.therap.model.LogEntry;
import net.therap.service.LogFileReader;
import net.therap.service.SummaryGenerator;
import net.therap.view.SummaryFormatter;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class LogParserController {

    private static final String SORT_FLAG = "--sort";

    private LogFileReader logFileReader;
    private SummaryGenerator summaryGenerator;
    private SummaryFormatter summaryFormatter;

    public LogParserController() {
        this.logFileReader = new LogFileReader();
        this.summaryGenerator = new SummaryGenerator();
        this.summaryFormatter = new SummaryFormatter();
    }


    public void parseAndProcess(String[] args) {
        try {
            String filePath = sanitizeFilePath(extractFilePath(args));
            validateFilePathOrThrow(filePath);

            boolean sortOption = parseSortOption(args);

            processLogFile(filePath, sortOption);
        } catch (IllegalArgumentException e) {
            summaryFormatter.displayError(e.getMessage());
            displayUsage();
        } catch (Exception e) {
            summaryFormatter.displayError("An unexpected error occurred: " + e.getMessage());
        }
    }

    public void processLogFile(String filePath, boolean sortOption) {

        try {

            List<LogEntry> logEntries = readLogEntries(filePath);

            if (logEntries.isEmpty()) {
                summaryFormatter.displayError("No valid PROFILER entries found in the log file.");
                return;
            }

            List<HourlySummary> summaries = generateSummaries(logEntries, false);
            applySorting(summaries, sortOption);

            List<String[]> rows = buildDisplayRows(summaries);
            summaryFormatter.displaySummaries(rows);

        } catch (IOException e) {
            summaryFormatter.displayError("Failed to read log file: " + e.getMessage());
        } catch (IllegalArgumentException e) {

            summaryFormatter.displayError(e.getMessage());
            displayUsage();
        } catch (Exception e) {
            summaryFormatter.displayError("An unexpected error occurred: " + e.getMessage());
        }
    }

    private List<LogEntry> readLogEntries(String filePath) throws IOException {
        return logFileReader.readLogFile(filePath);
    }

    private List<HourlySummary> generateSummaries(List<LogEntry> logEntries, boolean sortByCount) {
        return summaryGenerator.generateSummaries(logEntries, sortByCount);
    }

    private List<String[]> buildDisplayRows(List<HourlySummary> summaries) {
        List<String[]> rows = new java.util.ArrayList<>();
        for (HourlySummary summary : summaries) {
            if (summary.getTotalCount() > 0) {
                rows.add(new String[] {
                        formatTimeRange(summary.getHour()),
                        summary.getGetCount() + "/" + summary.getPostCount(),
                        String.valueOf(summary.getUniqueUriCount()),
                        summary.getTotalResponseTime() + "ms"
                });
            }
        }
        return rows;
    }

    private String formatTimeRange(int hour) {
        int nextHour = (hour + 1) % 24;
        return formatHour(hour) + " - " + formatHour(nextHour);
    }

    private String formatHour(int hour) {
        int displayHour = hour % 12;
        if (displayHour == 0) {
            displayHour = 12;
        }
        String period = hour < 12 ? "am" : "pm";
        return String.format("%d.00 %s", displayHour, period);
    }

    private void applySorting(List<HourlySummary> summaries, boolean option) {
        if (!option) {
            return;
        }

        summaries.sort((b, a) -> {
            int cmp = Integer.compare(b.getTotalCount(), a.getTotalCount());
            if (cmp != 0)
                return cmp;
            cmp = Integer.compare(b.getGetCount(), a.getGetCount());
            if (cmp != 0)
                return cmp;
            return Integer.compare(b.getPostCount(), a.getPostCount());
        });
    }

    public void displayUsage() {
        summaryFormatter.displayUsage();
    }

    private String extractFilePath(String[] args) {
        if (args == null || args.length == 0) {
            throw new IllegalArgumentException("No file path provided.");
        }
        return args[0];
    }

    private String sanitizeFilePath(String raw) {
        if (raw == null) {
            throw new IllegalArgumentException("File path argument is missing.");
        }
        String s = raw.trim();
        // disallow accidental flag as file argument
        if (s.startsWith("-")) {
            throw new IllegalArgumentException("First argument appears to be a flag, expected a file path.");
        }
        if (s.isEmpty()) {
            throw new IllegalArgumentException("File path cannot be empty.");
        }
        return s;
    }

    private boolean parseSortOption(String[] args) {
        if (args == null || args.length < 2 ) {
            return false;
        }

        if(args.length == 2 && SORT_FLAG.equals(args[1])) {
            return true;
        }

        return false;
    }

    private void validateFilePathOrThrow(String filePath) {
        if (filePath == null || filePath.trim().isEmpty()) {
            throw new IllegalArgumentException("File path cannot be empty.");
        }

        Path p = Paths.get(filePath);
        if (!Files.exists(p) || !Files.isRegularFile(p) || !Files.isReadable(p)) {
            throw new IllegalArgumentException("Cannot read file: " + filePath
                    + "\nPlease check if the file exists and you have read permissions.");
        }

        try {
            long size = Files.size(p);
            if (size == 0L) {
                throw new IllegalArgumentException("File is empty: " + filePath);
            }

            boolean looksLikeLog = filePath.toLowerCase().endsWith(".log");
            if (!looksLikeLog) {
                try (BufferedReader r = Files.newBufferedReader(p)) {
                    String line;
                    int checked = 0;
                    while ((line = r.readLine()) != null && checked < 50) {
                        checked++;
                        if (line.contains("PROFILER") || line.contains("GET ") || line.contains("POST ")
                                || line.matches(".*\\d{4}-\\d{2}-\\d{2}.*")) {
                            looksLikeLog = true;
                            break;
                        }
                    }
                }
            }

            if (!looksLikeLog) {
                throw new IllegalArgumentException("The file does not appear to be a log file: " + filePath);
            }

        } catch (IOException e) {
            throw new IllegalArgumentException("Failed to inspect file: " + e.getMessage());
        }
    }
}
