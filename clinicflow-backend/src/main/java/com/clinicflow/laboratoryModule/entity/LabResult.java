package com.clinicflow.laboratoryModule.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import lombok.Data;

@Data
@Entity
@Table(name = "lab_results")
public class LabResult {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "test_name", nullable = false, length = 100)
    private String testName;
    @Column(name = "result_value", nullable = false, length = 50)
    private String resultValue;
    @Column(name = "unit", nullable = true, length = 20)
    private String unit;
    @Column(name = "reference_range", nullable = true, length = 50)
    private String referenceRange;
    @Column(name = "comments", nullable = true, length = 255)
    private String comments;
    
    public LabResult() {
    }
    public LabResult(Long id, String testName, String resultValue, String unit, String referenceRange, String comments) {
        this.id = id;
        this.testName = testName;
        this.resultValue = resultValue;
        this.unit = unit;
        this.referenceRange = referenceRange;
        this.comments = comments;
    }
}