package com.healthcare.controller;
import com.healthcare.model.Appointment;
import com.healthcare.repository.AppointmentRepository;
import com.healthcare.service.KafkaMessagingService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {
    private final AppointmentRepository repository;
    private final KafkaMessagingService kafkaService;
    public AppointmentController(AppointmentRepository repository, KafkaMessagingService kafkaService) { this.repository = repository; this.kafkaService = kafkaService; }
    
    @GetMapping
    public List<Appointment> getAll() { return repository.findAll(); }
    
    @PostMapping
    public Appointment create(@RequestBody Appointment appointment) {
        Appointment saved = repository.save(appointment);
        kafkaService.publishEvent("[CREATE] Appointment " + saved.getId() + " - Patient: " + saved.getPatientName());
        return saved;
    }
    
    @PutMapping("/{id}")
    public Appointment update(@PathVariable String id, @RequestBody Appointment details) {
        Appointment apt = repository.findById(id).orElseThrow();
        apt.setPatientName(details.getPatientName());
        apt.setDoctorId(details.getDoctorId());
        apt.setAppointmentDate(details.getAppointmentDate());
        kafkaService.publishEvent("[UPDATE] Modified Appointment " + id);
        return repository.save(apt);
    }

    @PatchMapping("/{id}/status")
    public void updateStatus(@PathVariable String id, @RequestParam String status) {
        Appointment apt = repository.findById(id).orElseThrow();
        apt.setStatus(status);
        repository.save(apt);
        kafkaService.publishEvent("[STATUS] Appt " + id + " -> " + status);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        repository.deleteById(id);
        kafkaService.publishEvent("[DELETE] Terminated Appointment " + id);
    }
}
