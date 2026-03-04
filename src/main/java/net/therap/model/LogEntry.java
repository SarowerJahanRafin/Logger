package net.therap.model;

import java.time.LocalDateTime;


public class LogEntry {

    private LocalDateTime timestamp;
    private String uri;
    private String httpMethod;
    private int responseTimeMs;


    public LogEntry() {
    }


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
