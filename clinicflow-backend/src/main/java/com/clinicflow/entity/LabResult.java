package com.clinicflow.entity;
import lambok.Data;

@Data
public class LabResult {
    private Long id;
    private String testName;
    private String resultValue;
    private String unit;
    private String referenceRange;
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