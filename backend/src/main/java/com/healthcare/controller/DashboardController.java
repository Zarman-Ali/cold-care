package com.healthcare.controller;
import com.healthcare.model.AuditLog;
import com.healthcare.repository.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {
    private final AppointmentRepository aptRepo;
    private final DoctorRepository docRepo;
    private final AuditLogRepository auditRepo;
    public DashboardController(AppointmentRepository aptRepo, DoctorRepository docRepo, AuditLogRepository auditRepo) { this.aptRepo = aptRepo; this.docRepo = docRepo; this.auditRepo = auditRepo; }
    
    @GetMapping("/stats")
    public Map<String, Long> getStats() {
        Map<String, Long> stats = new HashMap<>();
        stats.put("totalAppointments", aptRepo.count());
        stats.put("totalDoctors", docRepo.count());
        stats.put("totalAuditLogs", auditRepo.count());
        return stats;
    }
    
    @GetMapping("/logs")
    public List<AuditLog> getRecentLogs() { return auditRepo.findAll(); }

    @DeleteMapping("/logs")
    public void clearLogs() { auditRepo.deleteAll(); }
}
