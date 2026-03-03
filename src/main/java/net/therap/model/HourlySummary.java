/**
 * @author User
 * @since 2026-03-03
 */

package net.therap.model;

import java.util.HashSet;
import java.util.Set;

/**
 * Represents a summary of log data for a single hour.
 * Contains GET/POST counts, unique URI count, and total response time.
 */
public class HourlySummary implements Comparable<HourlySummary> {

    private int hour;
    private int getCount;
    private int postCount;
    private Set<String> uniqueUris;
    private long totalResponseTime;

    /**
     * Constructor
     *
     * @param hour the hour of the day (0-23)
     */
    public HourlySummary(int hour) {
        this.hour = hour;
        this.getCount = 0;
        this.postCount = 0;
        this.uniqueUris = new HashSet<>();
        this.totalResponseTime = 0;
    }

    /**
     * Increments the GET request count
     */
    public void incrementGetCount() {
        this.getCount++;
    }

    /**
     * Increments the POST request count
     */
    public void incrementPostCount() {
        this.postCount++;
    }

    /**
     * Adds a URI to the set of unique URIs
     *
     * @param uri the URI to add
     */
    public void addUri(String uri) {
        this.uniqueUris.add(uri);
    }

    /**
     * Adds response time to the total
     *
     * @param responseTime the response time in milliseconds
     */
    public void addResponseTime(long responseTime) {
        this.totalResponseTime += responseTime;
    }

    /**
     * Gets the total count of GET and POST requests
     *
     * @return the total request count
     */
    public int getTotalCount() {
        return this.getCount + this.postCount;
    }

    public int getHour() {
        return hour;
    }

    public void setHour(int hour) {
        this.hour = hour;
    }

    public int getGetCount() {
        return getCount;
    }

    public void setGetCount(int getCount) {
        this.getCount = getCount;
    }

    public int getPostCount() {
        return postCount;
    }

    public void setPostCount(int postCount) {
        this.postCount = postCount;
    }

    public Set<String> getUniqueUris() {
        return uniqueUris;
    }

    public void setUniqueUris(Set<String> uniqueUris) {
        this.uniqueUris = uniqueUris;
    }

    public int getUniqueUriCount() {
        return uniqueUris.size();
    }

    public long getTotalResponseTime() {
        return totalResponseTime;
    }

    public void setTotalResponseTime(long totalResponseTime) {
        this.totalResponseTime = totalResponseTime;
    }

    @Override
    public int compareTo(HourlySummary other) {
        return Integer.compare(other.getTotalCount(), this.getTotalCount());
    }

    @Override
    public String toString() {
        return "HourlySummary{" +
                "hour=" + hour +
                ", getCount=" + getCount +
                ", postCount=" + postCount +
                ", uniqueUriCount=" + getUniqueUriCount() +
                ", totalResponseTime=" + totalResponseTime +
                '}';
    }
}

