package com.opspilot.model;

import java.time.LocalDateTime;

public class LogEvent {

    private String id;
    private String serviceId;
    private String level;
    private String message;
    private LocalDateTime timestamp;

    public LogEvent(String id, String serviceId, String level,
                    String message, LocalDateTime timestamp) {

        this.id = id;
        this.serviceId = serviceId;
        this.level = level;
        this.message = message;
        this.timestamp = timestamp;
    }

    public String getId() {
        return id;
    }

    public String getServiceId() {
        return serviceId;
    }

    public String getLevel() {
        return level;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return "LogEvent{" +
                "id='" + id + '\'' +
                ", serviceId='" + serviceId + '\'' +
                ", level='" + level + '\'' +
                ", message='" + message + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }
}
