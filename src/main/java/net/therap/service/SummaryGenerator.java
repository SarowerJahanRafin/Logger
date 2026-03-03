/**
 * @author User
 * @since 2026-03-03
 */

package net.therap.service;

import net.therap.model.HourlySummary;
import net.therap.model.LogEntry;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Generates hourly summaries from parsed log entries.
 * Aggregates data by hour and optionally sorts the results.
 */
public class SummaryGenerator {

    private static final int HOURS_IN_DAY = 24;

    /**
     * Generates hourly summaries from a list of log entries.
     *
     * @param logEntries the list of log entries to process
     * @param sortByCount whether to sort the summaries by total request count
     * @return a list of HourlySummary objects
     */
    public List<HourlySummary> generateSummaries(List<LogEntry> logEntries, boolean sortByCount) {
        List<HourlySummary> summaries = initializeSummaries();

        for (LogEntry entry : logEntries) {
            int hour = entry.getTimestamp().getHour();
            HourlySummary summary = summaries.get(hour);

            if ("GET".equals(entry.getHttpMethod())) {
                summary.incrementGetCount();
            } else if ("POST".equals(entry.getHttpMethod())) {
                summary.incrementPostCount();
            }

            summary.addUri(entry.getUri());
            summary.addResponseTime(entry.getResponseTimeMs());
        }

        if (sortByCount) {
            Collections.sort(summaries);
        }

        return summaries;
    }

    /**
     * Initializes a list of HourlySummary objects for all 24 hours
     *
     * @return a list of initialized HourlySummary objects
     */
    private List<HourlySummary> initializeSummaries() {
        List<HourlySummary> summaries = new ArrayList<>();

        for (int hour = 0; hour < HOURS_IN_DAY; hour++) {
            summaries.add(new HourlySummary(hour));
        }

        return summaries;
    }

    /**
     * Filters out hours with no activity
     *
     * @param summaries the list of summaries to filter
     * @return a filtered list containing only hours with activity
     */
    public List<HourlySummary> filterEmptyHours(List<HourlySummary> summaries) {
        List<HourlySummary> filtered = new ArrayList<>();

        for (HourlySummary summary : summaries) {
            if (summary.getTotalCount() > 0) {
                filtered.add(summary);
            }
        }

        return filtered;
    }
}

