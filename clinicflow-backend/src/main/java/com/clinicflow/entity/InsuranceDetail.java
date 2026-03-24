package com.clinicflow.entity;
import lombok.Data;
@Data
public class InsuranceDetail {
    private Long id;
    private String providerName;
    private String policyNumber;
    private String coverageDetails;
    public InsuranceDetail() {
    }
    public InsuranceDetail(Long id, String providerName, String policyNumber, String coverageDetails) {
        this.id = id;
        this.providerName = providerName;
        this.policyNumber = policyNumber;
        this.coverageDetails = coverageDetails;
    }
}
