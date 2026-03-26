package com.clinicflow.clinicalConsultation.repository;
import com.clinicflow.clinicalConsultation.entity.symptom.Symptom;
import org.springframework.data.jpa.repository.JpaRepository;   
import org.springframework.stereotype.Repository;
@Repository
public interface SymptomRepository extends JpaRepository<Symptom, Long> {
    
}