package com.clinicflow.entity;
import lombok.Data;

@Data
public class Symptom {
    private Long id;
    private String name;
    private String description;
    public Symptom() {
    }
    public Symptom(Long id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }
}