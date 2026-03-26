package com.clinicflow.schedulingModule.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.clinicflow.schedulingModule.entity.Appointment;
@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

}
