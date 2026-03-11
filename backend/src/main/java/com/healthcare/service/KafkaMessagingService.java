package com.healthcare.service;
import com.healthcare.model.AuditLog;
import com.healthcare.repository.AuditLogRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
@Service
public class KafkaMessagingService {
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final AuditLogRepository auditLogRepository;
    public KafkaMessagingService(KafkaTemplate<String, String> kafkaTemplate, AuditLogRepository auditLogRepository) {
        this.kafkaTemplate = kafkaTemplate; this.auditLogRepository = auditLogRepository;
    }
    public void publishEvent(String message) { kafkaTemplate.send("appointment-events", message); }
    @KafkaListener(topics = "appointment-events", groupId = "healthcare-audit-group")
    public void consumeEvent(String message) { auditLogRepository.save(new AuditLog(message)); }
}
