/**
 * @author Sarower Jahan Rafin
 * @since 2026-03-03
 */

package net.therap.service;

import net.therap.model.LogEntry;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class LogParser {

    private static final String TIMESTAMP_PATTERN = "\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2},\\d{3}";
    private static final String PROFILER_PATTERN =
            "\\[PROFILER:\\d+\\]\\s+DEBUG\\s+-\\s+URI=\\[(.*?)\\],\\s+([GP]),\\s+time=(\\d+)ms";
    private static final DateTimeFormatter TIMESTAMP_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss,SSS");

    private Pattern timestampPattern;
    private Pattern profilerPattern;

    /**
     * Constructor - initializes regex patterns
     */
    public LogParser() {
        this.timestampPattern = Pattern.compile(TIMESTAMP_PATTERN);
        this.profilerPattern = Pattern.compile(PROFILER_PATTERN);
    }

    /**
     * Parses a single line from the log file and creates a LogEntry if it's a valid PROFILER entry.
     *
     * @param line the log line to parse
     * @return a LogEntry object if the line is a valid PROFILER entry, null otherwise
     */
    public LogEntry parseLine(String line) {
        if (line == null || line.trim().isEmpty()) {
            return null;
        }

        if (!line.contains("PROFILER")) {
            return null;
        }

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


    public boolean isProfilerLine(String line) {
        return line != null && line.contains("PROFILER");
    }
}

