package com.clinicflow.entity;
import lambok.Data;
@Data
public class Diagnosis {
    private Long id;
    private String diagnosis;

    public Diagnosis() {
    }

    public Diagnosis(Long id, String diagnosis) {
        this.id = id;
        this.diagnosis = diagnosis;
    }
}