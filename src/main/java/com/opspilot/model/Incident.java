
package com.opspilot.model;

import java.time.LocalDateTime;

public class Incident {

    private String id;
    private String title;
    private String severity;
    private String status;
    private LocalDateTime createdAt;

    public Incident(String id, String title, String severity,
                    String status, LocalDateTime createdAt) {

        this.id = id;
        this.title = title;
        this.severity = severity;
        this.status = status;
        this.createdAt = createdAt;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getSeverity() {
        return severity;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void updateStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Incident{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", severity='" + severity + '\'' +
                ", status='" + status + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}
