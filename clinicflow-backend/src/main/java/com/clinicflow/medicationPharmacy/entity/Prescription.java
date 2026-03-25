package com.clinicflow.medicationPharmacy.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import lombok.Data;
@Data
@Entity
@Table(name = "prescriptions")
public class Prescription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "patient_name", nullable = false, length = 100)
    private String patientName;
    @Column(name = "doctor_name", nullable = false, length = 100)
    private String doctorName;
    @Column(name = "medication", nullable = false, length = 100)
    private String medication;
    @Column(name = "quantity", nullable = false)
    private Integer quantity;
    @Column(name = "dosage", nullable = false, length = 50)
    private String dosage;
    @Column(name = "frequency", nullable = false, length = 50)
    private String frequency;
    @Column(name = "duration", nullable = false, length = 50)
    private String duration;

    public Prescription() {
    }

    public Prescription(Long id, String patientName, String doctorName, String medication, Integer quantity, String dosage, String frequency, String duration) {
        this.id = id;
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.medication = medication;
        this.quantity = quantity;
        this.dosage = dosage;
        this.frequency = frequency;
        this.duration = duration;
    }
}