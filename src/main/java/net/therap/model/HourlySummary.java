/**
 * @author Sarower Jahan Rafin
 * @since 2026-03-03
 */

package net.therap.model;

import java.util.HashSet;
import java.util.Set;


public class HourlySummary implements Comparable<HourlySummary> {

    private int hour;
    private int getCount;
    private int postCount;
    private Set<String> uniqueUris;
    private long totalResponseTime;


    public HourlySummary(int hour) {
        this.hour = hour;
        this.getCount = 0;
        this.postCount = 0;
        this.uniqueUris = new HashSet<>();
        this.totalResponseTime = 0;
    }


    public void incrementGetCount() {
        this.getCount++;
    }

    public void incrementPostCount() {
        this.postCount++;
    }

    public void addUri(String uri) {
        this.uniqueUris.add(uri);
    }

    public void addResponseTime(long responseTime) {
        this.totalResponseTime += responseTime;
    }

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
        return Integer.compare(this.getTotalCount(), other.getTotalCount());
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

