package com.clinicflow.userPatientManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.clinicflow.userPatientManagement.model.InsurenceDetail;
@Repository
public interface InsurenceDetailRepository extends JpaRepository<InsurenceDetail, Long> {
    
}
