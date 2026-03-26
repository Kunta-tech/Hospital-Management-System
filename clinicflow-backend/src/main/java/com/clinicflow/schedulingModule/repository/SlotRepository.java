package com.clinicflow.schedulingModule.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.clinicflow.schedulingModule.entity.Slot;
@Repository
public interface SlotRepository extends JpaRepository<Slot, Long> {

}
