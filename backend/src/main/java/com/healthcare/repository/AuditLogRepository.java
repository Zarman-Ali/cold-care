package com.healthcare.repository;
import com.healthcare.model.AuditLog;
import org.springframework.data.mongodb.repository.MongoRepository;
public interface AuditLogRepository extends MongoRepository<AuditLog, String> {}
