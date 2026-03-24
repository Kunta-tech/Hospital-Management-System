package com.clinicflow.entity;
import lombok.Data;
//Scheduling    
@Data
public class clinician{
    private Long id;
    private String name;
    private String specialty;

    public clinician() {
    }

    public clinician(Long id, String name, String specialty) {
        this.id = id;
        this.name = name;
        this.specialty = specialty;
    }
}