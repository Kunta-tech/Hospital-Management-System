package com.clinicflow.clinicalConsultation.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import lombok.Data;
@Data
@Entity
@Table(name = "diagnoses")
public class Diagnosis {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "diagnosis", nullable = false, length = 255)
    private String diagnosis;

    public Diagnosis() {
    }

    public Diagnosis(Long id, String diagnosis) {
        this.id = id;
        this.diagnosis = diagnosis;
    }
}