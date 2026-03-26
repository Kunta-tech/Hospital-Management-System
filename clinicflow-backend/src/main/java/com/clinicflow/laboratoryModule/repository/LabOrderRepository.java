package com.clinicflow.laboratoryModule.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.clinicflow.laboratoryModule.entity.LabOrder;
@Repository
public interface LabOrderRepository extends JpaRepository<LabOrder, Long> {

    
}