package com.clinicflow.medicationPharmacy.repository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.clinicflow.medicationPharmacy.entity.Allergy;
@Repository
public interface AllergyRepository extends JpaRepository<Allergy, Long> {
	
}