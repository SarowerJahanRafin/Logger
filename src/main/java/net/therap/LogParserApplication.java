/**
 * @author User
 * @since 2026-03-03
 */

package net.therap;

import net.therap.controller.LogParserController;

/**
 * Main application class for the Log Parser.
 * Entry point for the console application.
 */
public class LogParserApplication {

    private static final String SORT_FLAG = "--sort";

    /**
     * Main method - application entry point
     *
     * @param args command line arguments: <filename> [--sort]
     */
    public static void main(String[] args) {
        LogParserController controller = new LogParserController();

        if (args.length == 0) {
            controller.displayUsage();
            System.exit(1);
        }

        String filePath = args[0];
        boolean sortByCount = false;

        if (args.length > 1) {
            for (int i = 1; i < args.length; i++) {
                if (SORT_FLAG.equals(args[i])) {
                    sortByCount = true;
                    break;
                }
            }
        }

        controller.processLogFile(filePath, sortByCount);
    }
}

