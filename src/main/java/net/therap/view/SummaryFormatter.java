/**
 * @author Sarower Jahan Rafin
 * @since 2026-03-03
 */

package net.therap.view;

import java.util.List;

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

 
    public void displaySummaries(List<String[]> rows) {
        if (rows == null || rows.isEmpty()) {
            System.out.println("No data to display.");
            return;
        }

        printHeader();
        printSeparator();

        for (String[] columns : rows) {
            printRow(columns);
        }
    }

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


    private void printSeparator() {
        int totalWidth = MIN_TIME_WIDTH + MIN_COUNT_WIDTH + MIN_URI_WIDTH + MIN_RESPONSE_WIDTH + 10;
        StringBuilder separator = new StringBuilder(TABLE_SEPARATOR);

        for (int i = 0; i < totalWidth - 2; i++) {
            separator.append(ROW_SEPARATOR);
        }

        separator.append(TABLE_SEPARATOR);
        System.out.println(separator.toString());
    }


    private void printRow(String[] cols) {
        String row = String.format("%s %-" + MIN_TIME_WIDTH + "s %s %-" + MIN_COUNT_WIDTH + "s %s %-" +
                MIN_URI_WIDTH + "s %s %-" + MIN_RESPONSE_WIDTH + "s %s",
                TABLE_SEPARATOR, cols[0],
                TABLE_SEPARATOR, cols[1],
                TABLE_SEPARATOR, cols[2],
                TABLE_SEPARATOR, cols[3],
                TABLE_SEPARATOR);
        System.out.println(row);
    }


    public void displayError(String message) {
        System.err.println("Error: " + message);
    }

    public void displayUsage() {
        System.out.println("Usage: java LogParser <filename> [--sort]");
        System.out.println();
        System.out.println("Arguments:");
        System.out.println("  <filename>  Path to the log file to parse");
        System.out.println(
                "  --sort      Optional flag to sort output by total GET/POST count (ties broken by GET then POST)");
    }
}
