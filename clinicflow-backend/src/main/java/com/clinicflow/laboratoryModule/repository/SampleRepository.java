package com.clinicflow.laboratoryModule.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.clinicflow.laboratoryModule.entity.Sample;
@Repository
public interface SampleRepository extends JpaRepository<Sample, Long> {

    
}
