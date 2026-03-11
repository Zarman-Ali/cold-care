package com.healthcare.controller;
import com.healthcare.model.Doctor;
import com.healthcare.repository.DoctorRepository;
import com.healthcare.service.KafkaMessagingService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/doctors")
public class DoctorController {
    private final DoctorRepository repository;
    private final KafkaMessagingService kafkaService;
    public DoctorController(DoctorRepository repository, KafkaMessagingService kafkaService) { this.repository = repository; this.kafkaService = kafkaService; }
    @GetMapping
    public List<Doctor> getAll() { return repository.findAll(); }
    @PostMapping
    public Doctor create(@RequestBody Doctor doctor) {
        Doctor saved = repository.save(doctor);
        kafkaService.publishEvent("[SYSTEM] Added Staff: " + saved.getName());
        return saved;
    }
}
