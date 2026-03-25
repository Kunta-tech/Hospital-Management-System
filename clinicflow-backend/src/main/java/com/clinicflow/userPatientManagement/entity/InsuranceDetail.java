package com.clinicflow.userPatientManagement.entity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "insurance_details")
public class InsuranceDetail {
    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "provider_name", nullable = false, length = 100)
    private String providerName;
    
    @Column(name = "policy_number", nullable = false, length = 50)
    private String policyNumber;
    
    @Column(name = "coverage_details", nullable = true)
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
