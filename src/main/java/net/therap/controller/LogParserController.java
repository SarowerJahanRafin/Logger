package net.therap.controller;

import net.therap.Helper.LogParserHelper;
import net.therap.service.LogFileReader;
import net.therap.service.SummaryGenerator;
import net.therap.view.SummaryFormatter;

import java.util.List;

/**
 * @author Sarower Jahan Rafin
 * @since 2026-03-03
 */

public class LogParserController {

    private LogParserHelper logParserHelper;

    public LogParserController() {
        LogFileReader logFileReader = new LogFileReader();
        SummaryGenerator summaryGenerator = new SummaryGenerator();
        SummaryFormatter summaryFormatter = new SummaryFormatter();

        this.logParserHelper = new LogParserHelper(logFileReader, summaryGenerator,
                summaryFormatter);
    }

    public void parseAndProcess(String[] args) {
        List<String> errors = logParserHelper.validateArgs(args);
        if (!errors.isEmpty()) {
            logParserHelper.displayErrorsAndUsage(errors);
            return;
        }

        String rawPath = logParserHelper.extractFilePath(args);
        errors = logParserHelper.validatePathSanity(rawPath);
        if (!errors.isEmpty()) {
            logParserHelper.displayErrorsAndUsage(errors);
            return;
        }

        String filePath = logParserHelper.sanitizeFilePath(rawPath);
        errors = logParserHelper.validateFilePath(filePath);
        if (!errors.isEmpty()) {
            logParserHelper.displayErrorsAndUsage(errors);
            return;
        }

        boolean sortOption = logParserHelper.parseSortOption(args);
        errors = logParserHelper.processLogFile(filePath, sortOption);
        if (!errors.isEmpty()) {
            logParserHelper.displayErrors(errors);
        }
    }
}
