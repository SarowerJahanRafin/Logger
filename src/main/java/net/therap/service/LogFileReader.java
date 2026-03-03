/**
 * @author User
 * @since 2026-03-03
 */

package net.therap.service;

import net.therap.model.LogEntry;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Reads and processes log files.
 * Responsible for file I/O operations and delegating parsing to LogParser.
 */
public class LogFileReader {

    private LogParser logParser;

    /**
     * Constructor
     */
    public LogFileReader() {
        this.logParser = new LogParser();
    }

    /**
     * Reads a log file and returns a list of parsed LogEntry objects.
     *
     * @param filePath the path to the log file
     * @return a list of LogEntry objects
     * @throws IOException if there's an error reading the file
     */
    public List<LogEntry> readLogFile(String filePath) throws IOException {
        List<LogEntry> logEntries = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = reader.readLine()) != null) {
                LogEntry entry = logParser.parseLine(line);

                if (entry != null) {
                    logEntries.add(entry);
                }
            }
        }

        return logEntries;
    }

    /**
     * Checks if a file exists and is readable
     *
     * @param filePath the path to the file
     * @return true if the file exists and is readable, false otherwise
     */
    public boolean isFileReadable(String filePath) {
        if (filePath == null || filePath.trim().isEmpty()) {
            return false;
        }

        java.io.File file = new java.io.File(filePath);
        return file.exists() && file.isFile() && file.canRead();
    }
}

