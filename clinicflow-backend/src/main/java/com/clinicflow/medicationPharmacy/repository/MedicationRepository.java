package com.clinicflow.medicationPharmacy.repository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.clinicflow.medicationPharmacy.entity.Medication;
@Repository
public interface MedicationRepository extends JpaRepository<Medication, Long> 
{
    
}   