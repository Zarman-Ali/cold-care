package com.healthcare.model;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;
@Document(collection = "audit_logs")
public class AuditLog {
    @Id private String id;
    private String eventMessage;
    private LocalDateTime timestamp;
    public AuditLog(String eventMessage) { this.eventMessage = eventMessage; this.timestamp = LocalDateTime.now(); }
    public String getId() { return id; } public String getEventMessage() { return eventMessage; } public LocalDateTime getTimestamp() { return timestamp; }
}
