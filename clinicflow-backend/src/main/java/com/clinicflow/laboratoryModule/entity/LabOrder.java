package com.clinicflow.entity;
import lombok.Data;
@Data
public class LabOrder {
    private Long id;
    private String testName;
    private String description;
    public LabOrder() {
    }
    public LabOrder(Long id, String testName, String description) {
        this.id = id;
        this.testName = testName;
        this.description = description;
    }
}