package net.therap.Helper;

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
import java.util.ArrayList;
import java.util.List;

/**
 * Helper class for LogParserController to handle utility tasks and logic.
 *
 * @author Sarower Jahan Rafin
 * @since 2026-03-11
 */
public class LogParserHelper {

    private static final String SORT_FLAG = "--sort";

    private LogFileReader logFileReader;
    private SummaryGenerator summaryGenerator;
    private SummaryFormatter summaryFormatter;

    public List<String> processLogFile(String filePath, boolean sortOption) {
        List<String> errors = new ArrayList<>();
        try {
            List<LogEntry> logEntries = readLogEntries(filePath);

            if (logEntries.isEmpty()) {
                errors.add("No valid PROFILER entries found in the log file.");
                return errors;
            }

            List<HourlySummary> summaries = generateSummaries(logEntries, false);
            applySorting(summaries, sortOption);

            List<String[]> rows = buildDisplayRows(summaries);
            displaySummaries(rows);

        } catch (IOException e) {
            errors.add("Failed to read log file: " + e.getMessage());
        } catch (Exception e) {
            errors.add("An unexpected error occurred: " + e.getMessage());
        }
        return errors;
    }

    public LogParserHelper(LogFileReader logFileReader, SummaryGenerator summaryGenerator,
            SummaryFormatter summaryFormatter) {
        this.logFileReader = logFileReader;
        this.summaryGenerator = summaryGenerator;
        this.summaryFormatter = summaryFormatter;
    }

    public void displayError(String message) {
        summaryFormatter.displayError(message);
    }

    public void displaySummaries(List<String[]> rows) {
        summaryFormatter.displaySummaries(rows);
    }

    public void displayUsage() {
        summaryFormatter.displayUsage();
    }

    public List<String> validateArgs(String[] args) {
        List<String> errors = new ArrayList<>();
        if (args == null || args.length == 0) {
            errors.add("No file path provided.");
        }
        return errors;
    }

    public String extractFilePath(String[] args) {
        return (args != null && args.length > 0) ? args[0] : null;
    }

    public List<String> validatePathSanity(String raw) {
        List<String> errors = new ArrayList<>();
        if (raw == null) {
            errors.add("File path argument is missing.");
            return errors;
        }
        String s = raw.trim();
        if (s.startsWith("-")) {
            errors.add("First argument appears to be a flag, expected a file path.");
        }
        if (s.isEmpty()) {
            errors.add("File path cannot be empty.");
        }
        return errors;
    }

    public String sanitizeFilePath(String raw) {
        return (raw != null) ? raw.trim() : null;
    }

    public boolean parseSortOption(String[] args) {
        if (args == null || args.length < 2) {
            return false;
        }
        return args.length == 2 && SORT_FLAG.equals(args[1]);
    }

    public List<String> validateFilePath(String filePath) {
        List<String> errors = new ArrayList<>();
        if (filePath == null || filePath.trim().isEmpty()) {
            errors.add("File path cannot be empty.");
            return errors;
        }

        Path p = Paths.get(filePath);
        if (!Files.exists(p) || !Files.isRegularFile(p) || !Files.isReadable(p)) {
            errors.add("Cannot read file: " + filePath
                    + "\nPlease check if the file exists and you have read permissions.");
            return errors;
        }

        try {
            long size = Files.size(p);
            if (size == 0L) {
                errors.add("File is empty: " + filePath);
                return errors;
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
                errors.add("The file does not appear to be a log file: " + filePath);
            }

        } catch (IOException e) {
            errors.add("Failed to inspect file: " + e.getMessage());
        }
        return errors;
    }

    public List<LogEntry> readLogEntries(String filePath) throws IOException {
        return logFileReader.readLogFile(filePath);
    }

    public List<HourlySummary> generateSummaries(List<LogEntry> logEntries, boolean sortByCount) {
        return summaryGenerator.generateSummaries(logEntries, sortByCount);
    }


    public void displayErrorsAndUsage(List<String> errors) {
        displayErrors(errors);
        displayUsage();
    }

    public void displayErrors(List<String> errors) {
        for (String error : errors) {
            displayError(error);
        }
    }

    public void applySorting(List<HourlySummary> summaries, boolean option) {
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

    public List<String[]> buildDisplayRows(List<HourlySummary> summaries) {
        List<String[]> rows = new ArrayList<>();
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
}
