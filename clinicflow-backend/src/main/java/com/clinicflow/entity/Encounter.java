package com.clinicflow.entity;
// Clinical Consultation
import lombok.Data;
@Data
public class Encounter{
    private Long id;
    private String patientName;
    private String doctorName;
    private String diagnosis;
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