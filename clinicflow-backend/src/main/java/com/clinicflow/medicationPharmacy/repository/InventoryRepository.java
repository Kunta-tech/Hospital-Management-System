package com.clinicflow.medicationPharmacy.repository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.clinicflow.medicationPharmacy.entity.Inventory;
@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Long> {
    
}
