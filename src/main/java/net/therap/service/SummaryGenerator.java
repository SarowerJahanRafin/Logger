/**
 * @author Sarower Jahan Rafin
 * @since 2026-03-03
 */

package net.therap.service;

import net.therap.model.HourlySummary;
import net.therap.model.LogEntry;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class SummaryGenerator {

    private static final int HOURS_IN_DAY = 24;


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


    private List<HourlySummary> initializeSummaries() {
        List<HourlySummary> summaries = new ArrayList<>();

        for (int hour = 0; hour < HOURS_IN_DAY; hour++) {
            summaries.add(new HourlySummary(hour));
        }

        return summaries;
    }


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

