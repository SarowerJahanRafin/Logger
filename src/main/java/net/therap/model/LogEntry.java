package net.therap.model;

import java.time.LocalDateTime;

/**
 * Represents a single log entry parsed from the log file.
 * Contains information about the URI, HTTP method, response time, and
 * timestamp.
 */
public class LogEntry {

    private LocalDateTime timestamp;
    private String uri;
    private String httpMethod;
    private int responseTimeMs;

    /**
     * Default constructor
     */
    public LogEntry() {
    }

    /**
     * Parameterized constructor
     *
     * @param timestamp      the timestamp of the log entry
     * @param uri            the URI accessed
     * @param httpMethod     the HTTP method (GET or POST)
     * @param responseTimeMs the response time in milliseconds
     */
    public LogEntry(LocalDateTime timestamp, String uri, String httpMethod, int responseTimeMs) {
        this.timestamp = timestamp;
        this.uri = uri;
        this.httpMethod = httpMethod;
        this.responseTimeMs = responseTimeMs;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getUri() {
        return uri;
    }

    public void setUri(String uri) {
        this.uri = uri;
    }

    public String getHttpMethod() {
        return httpMethod;
    }

    public void setHttpMethod(String httpMethod) {
        this.httpMethod = httpMethod;
    }

    public int getResponseTimeMs() {
        return responseTimeMs;
    }

    public void setResponseTimeMs(int responseTimeMs) {
        this.responseTimeMs = responseTimeMs;
    }

    @Override
    public String toString() {
        return "LogEntry{" +
                "timestamp=" + timestamp +
                ", uri='" + uri + '\'' +
                ", httpMethod='" + httpMethod + '\'' +
                ", responseTimeMs=" + responseTimeMs +
                '}';
    }
}
