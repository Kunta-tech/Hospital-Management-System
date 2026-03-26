package com.clinicflow.userPatientManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.clinicflow.userPatientManagement.entity.InsurenceDetail;
@Repository
public interface InsuranceDetailRepository extends JpaRepository<InsuranceDetail, Long> {
    
}
