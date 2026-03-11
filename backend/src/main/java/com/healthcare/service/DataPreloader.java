package com.healthcare.service;
import com.healthcare.model.Doctor;
import com.healthcare.repository.DoctorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
@Component
public class DataPreloader implements CommandLineRunner {
    private final DoctorRepository doctorRepo;
    public DataPreloader(DoctorRepository doctorRepo) { this.doctorRepo = doctorRepo; }
    @Override
    public void run(String... args) throws Exception {
        if (doctorRepo.count() == 0) {
            doctorRepo.save(new Doctor("Dr. Zaid", "Neurology", "Active"));
            doctorRepo.save(new Doctor("Dr. Sarah Jenkins", "Cardiology", "Active"));
        }
    }
}
