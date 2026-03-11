package com.healthcare.repository;
import com.healthcare.model.Doctor;
import org.springframework.data.mongodb.repository.MongoRepository;
public interface DoctorRepository extends MongoRepository<Doctor, String> {}
