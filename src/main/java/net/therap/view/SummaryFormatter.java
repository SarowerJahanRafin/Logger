/**
 * @author User
 * @since 2026-03-03
 */

package net.therap.view;

import net.therap.model.HourlySummary;

import java.util.List;

/**
 * Formats and displays the hourly summary data in a table format.
 * Responsible for all console output and formatting.
 */
public class SummaryFormatter {

    private static final String HEADER_TIME = "Time";
    private static final String HEADER_COUNT = "GET / POST Count";
    private static final String HEADER_UNIQUE_URI = "Unique URI Count";
    private static final String HEADER_RESPONSE_TIME = "Total Response Time";

    private static final String TABLE_SEPARATOR = "|";
    private static final String ROW_SEPARATOR = "-";

    private static final int MIN_TIME_WIDTH = 25;
    private static final int MIN_COUNT_WIDTH = 20;
    private static final int MIN_URI_WIDTH = 20;
    private static final int MIN_RESPONSE_WIDTH = 25;

    /**
     * Displays the hourly summaries in a formatted table
     *
     * @param summaries the list of HourlySummary objects to display
     */
    public void displaySummaries(List<HourlySummary> summaries) {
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

    /**
     * Prints the table header
     */
    private void printHeader() {
        String header = String.format("%s %-" + MIN_TIME_WIDTH + "s %s %-" + MIN_COUNT_WIDTH + "s %s %-" +
                        MIN_URI_WIDTH + "s %s %-" + MIN_RESPONSE_WIDTH + "s %s",
                TABLE_SEPARATOR, HEADER_TIME,
                TABLE_SEPARATOR, HEADER_COUNT,
                TABLE_SEPARATOR, HEADER_UNIQUE_URI,
                TABLE_SEPARATOR, HEADER_RESPONSE_TIME,
                TABLE_SEPARATOR);

        System.out.println(header);
    }

    /**
     * Prints the separator line between header and data rows
     */
    private void printSeparator() {
        int totalWidth = MIN_TIME_WIDTH + MIN_COUNT_WIDTH + MIN_URI_WIDTH + MIN_RESPONSE_WIDTH + 10;
        StringBuilder separator = new StringBuilder(TABLE_SEPARATOR);

        for (int i = 0; i < totalWidth - 2; i++) {
            separator.append(ROW_SEPARATOR);
        }

        separator.append(TABLE_SEPARATOR);
        System.out.println(separator.toString());
    }

    /**
     * Prints a single summary row
     *
     * @param summary the HourlySummary to display
     */
    private void printSummaryRow(HourlySummary summary) {
        String timeRange = formatTimeRange(summary.getHour());
        String counts = summary.getGetCount() + "/" + summary.getPostCount();
        String uniqueUris = String.valueOf(summary.getUniqueUriCount());
        String responseTime = summary.getTotalResponseTime() + "ms";

        String row = String.format("%s %-" + MIN_TIME_WIDTH + "s %s %-" + MIN_COUNT_WIDTH + "s %s %-" +
                        MIN_URI_WIDTH + "s %s %-" + MIN_RESPONSE_WIDTH + "s %s",
                TABLE_SEPARATOR, timeRange,
                TABLE_SEPARATOR, counts,
                TABLE_SEPARATOR, uniqueUris,
                TABLE_SEPARATOR, responseTime,
                TABLE_SEPARATOR);

        System.out.println(row);
    }

    /**
     * Formats an hour into a time range string
     *
     * @param hour the hour (0-23)
     * @return a formatted time range string
     */
    private String formatTimeRange(int hour) {
        int nextHour = (hour + 1) % 24;

        String startTime = formatHour(hour);
        String endTime = formatHour(nextHour);

        return startTime + " - " + endTime;
    }

    /**
     * Formats an hour into a 12-hour time string with AM/PM
     *
     * @param hour the hour (0-23)
     * @return a formatted time string
     */
    private String formatHour(int hour) {
        int displayHour = hour % 12;

        if (displayHour == 0) {
            displayHour = 12;
        }

        String period = hour < 12 ? "am" : "pm";

        return String.format("%d.00 %s", displayHour, period);
    }

    /**
     * Displays an error message
     *
     * @param message the error message to display
     */
    public void displayError(String message) {
        System.err.println("Error: " + message);
    }

    /**
     * Displays usage information
     */
    public void displayUsage() {
        System.out.println("Usage: java LogParser <filename> [--sort]");
        System.out.println();
        System.out.println("Arguments:");
        System.out.println("  <filename>  Path to the log file to parse");
        System.out.println("  --sort      Optional flag to sort output by total GET and POST count");
    }
}

