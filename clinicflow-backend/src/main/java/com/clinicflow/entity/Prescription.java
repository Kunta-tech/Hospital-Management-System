package com.clinicflow.entity;

import lombok.Data;
@Data
public class Prescription {
    private Long id;
    private String patientName;
    private String doctorName;
    private String medication;
    private Integer quantity;
    private String dosage;
    private String frequency;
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