package com.clinicflow.clinicalConsultation.repository;
import com.clinicflow.clinicalConsultation.entity.Diagnosis;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface DiagnosisRepository extends JpaRepository<Diagnosis, Long> {
    
}