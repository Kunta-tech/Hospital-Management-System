package com.clinicflow.laboratoryModule.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.clinicflow.laboratoryModule.entity.LabResult;
@Repository
public interface LabResultRepository extends JpaRepository<LabResult, Long> {

    
}