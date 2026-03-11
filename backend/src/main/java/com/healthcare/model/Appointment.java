package com.healthcare.model;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;
@Document(collection = "appointments")
public class Appointment {
    @Id private String id;
    private String patientName;
    private String doctorId;
    private LocalDateTime appointmentDate;
    private String status;
    public String getId() { return id; } public void setId(String id) { this.id = id; }
    public String getPatientName() { return patientName; } public void setPatientName(String patientName) { this.patientName = patientName; }
    public String getDoctorId() { return doctorId; } public void setDoctorId(String doctorId) { this.doctorId = doctorId; }
    public LocalDateTime getAppointmentDate() { return appointmentDate; } public void setAppointmentDate(LocalDateTime appointmentDate) { this.appointmentDate = appointmentDate; }
    public String getStatus() { return status; } public void setStatus(String status) { this.status = status; }
}
