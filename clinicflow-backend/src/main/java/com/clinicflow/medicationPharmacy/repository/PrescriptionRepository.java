package com.clinicflow.medicationPharmacy.repository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.clinicflow.medicationPharmacy.entity.Prescription;
@Repository
public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {
    
}
