package com.clinicflow.schedulingModule.entity;
//Scheduling
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
@Data
@Entity
@Table(name = "appointments")
public class Appointment{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "date", nullable = false, length = 20)
    private String date;
    @Column(name = "time", nullable = false, length = 20)
    private String time;
    @Column(name = "doctor_name", nullable = false, length = 100)
    private String doctorName;
    @Column(name = "patient_name", nullable = false, length = 100)
    private String patientName;

    public Appointment() {
    }

    public Appointment(Long id, String date, String time, String doctorName, String patientName) {
        this.id = id;
        this.date = date;
        this.time = time;
        this.doctorName = doctorName;
        this.patientName = patientName;
    }
}