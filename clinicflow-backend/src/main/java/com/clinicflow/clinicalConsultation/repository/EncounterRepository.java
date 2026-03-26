package com.clinicflow.clinicalConsultation.repository;
import com.clinicflow.clinicalConsultation.entity.encounter.Encounter;
import org.springframework.data.jpa.repository.JpaRepository;   
import org.springframework.stereotype.Repository;
@Repository
public interface EncounterRepository extends JpaRepository<Encounter, Long> {
    
}