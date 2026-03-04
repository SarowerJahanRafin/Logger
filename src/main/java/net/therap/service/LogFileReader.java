/**
 * @author Sarower Jahan Rafin
 * @since 2026-03-03
 */

package net.therap.service;

import net.therap.model.LogEntry;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class LogFileReader {

    private LogParser logParser;


    public LogFileReader() {
        this.logParser = new LogParser();
    }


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


    public boolean isFileReadable(String filePath) {
        if (filePath == null || filePath.trim().isEmpty()) {
            return false;
        }

        java.io.File file = new java.io.File(filePath);
        return file.exists() && file.isFile() && file.canRead();
    }
}

