package com.clinicflow.userPatientManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.clinicflow.userPatientManagement.model.Patient;
@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

}
