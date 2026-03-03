/**
 * @author User
 * @since 2026-03-03
 */

package net.therap.controller;

import net.therap.model.HourlySummary;
import net.therap.model.LogEntry;
import net.therap.service.LogFileReader;
import net.therap.service.SummaryGenerator;
import net.therap.view.SummaryFormatter;

import java.io.IOException;
import java.util.List;

/**
 * Controller that coordinates the log parsing process.
 * Acts as the bridge between the model, view, and service layers following MVC pattern.
 */
public class LogParserController {

    private LogFileReader logFileReader;
    private SummaryGenerator summaryGenerator;
    private SummaryFormatter summaryFormatter;

    /**
     * Constructor - initializes all components
     */
    public LogParserController() {
        this.logFileReader = new LogFileReader();
        this.summaryGenerator = new SummaryGenerator();
        this.summaryFormatter = new SummaryFormatter();
    }

    /**
     * Processes a log file and displays the results
     *
     * @param filePath    the path to the log file
     * @param sortByCount whether to sort results by request count
     */
    public void processLogFile(String filePath, boolean sortByCount) {
        if (!validateFilePath(filePath)) {
            return;
        }

        try {
            List<LogEntry> logEntries = readLogEntries(filePath);

            if (logEntries.isEmpty()) {
                summaryFormatter.displayError("No valid PROFILER entries found in the log file.");
                return;
            }

            List<HourlySummary> summaries = generateSummaries(logEntries, sortByCount);
            displayResults(summaries);

        } catch (IOException e) {
            summaryFormatter.displayError("Failed to read log file: " + e.getMessage());
        } catch (Exception e) {
            summaryFormatter.displayError("An unexpected error occurred: " + e.getMessage());
        }
    }

    /**
     * Validates the file path
     *
     * @param filePath the file path to validate
     * @return true if valid, false otherwise
     */
    private boolean validateFilePath(String filePath) {
        if (filePath == null || filePath.trim().isEmpty()) {
            summaryFormatter.displayError("File path cannot be empty.");
            summaryFormatter.displayUsage();
            return false;
        }

        if (!logFileReader.isFileReadable(filePath)) {
            summaryFormatter.displayError("Cannot read file: " + filePath);
            summaryFormatter.displayError("Please check if the file exists and you have read permissions.");
            return false;
        }

        return true;
    }

    /**
     * Reads log entries from the specified file
     *
     * @param filePath the path to the log file
     * @return a list of LogEntry objects
     * @throws IOException if there's an error reading the file
     */
    private List<LogEntry> readLogEntries(String filePath) throws IOException {
        return logFileReader.readLogFile(filePath);
    }

    /**
     * Generates hourly summaries from log entries
     *
     * @param logEntries  the list of log entries
     * @param sortByCount whether to sort by request count
     * @return a list of HourlySummary objects
     */
    private List<HourlySummary> generateSummaries(List<LogEntry> logEntries, boolean sortByCount) {
        return summaryGenerator.generateSummaries(logEntries, sortByCount);
    }

    /**
     * Displays the summaries using the formatter
     *
     * @param summaries the list of summaries to display
     */
    private void displayResults(List<HourlySummary> summaries) {
        summaryFormatter.displaySummaries(summaries);
    }

    /**
     * Displays usage information
     */
    public void displayUsage() {
        summaryFormatter.displayUsage();
    }
}

