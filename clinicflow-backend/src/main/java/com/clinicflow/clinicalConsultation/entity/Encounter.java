package com.clinicflow.clinicalConsultation.entity;
// Clinical Consultation
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import lombok.Data;
@Data
@Entity
@Table(name = "encounters")
public class Encounter{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "patient_name", nullable = false, length = 100)
    private String patientName;
    @Column(name = "doctor_name", nullable = false, length = 100)
    private String doctorName;
    @Column(name = "diagnosis", nullable = false, length = 255)
    private String diagnosis;
    @Column(name = "treatment_plan", nullable = false, length = 500)
    private String treatmentPlan;

    public Encounter() {
    }

    public Encounter(Long id, String patientName, String doctorName, String diagnosis, String treatmentPlan) {
        this.id = id;
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.diagnosis = diagnosis;
        this.treatmentPlan = treatmentPlan;
    }
}