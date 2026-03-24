package com.clinicflow.entity;
import lombok.Data;
//Scheduling    
@Data
public class Clinician{
    private Long id;
    private String name;
    private String specialty;

    public Clinician() {
    }

    public Clinician(Long id, String name, String specialty) {
        this.id = id;
        this.name = name;
        this.specialty = specialty;
    }
}