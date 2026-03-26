package com.clinicflow.medicationPharmacy.repository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.clinicflow.medicationPharmacy.entity.DispenseRecord;
@Repository
public interface DispenseRecordRepository extends JpaRepository<DispenseRecord, Long> {
    
}
