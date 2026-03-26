package com.clinicflow.schedulingModule.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.clinicflow.schedulingModule.entity.Clinician;
@Repository
public interface ClinicianRepository extends JpaRepository<Clinician, Long> {

}
