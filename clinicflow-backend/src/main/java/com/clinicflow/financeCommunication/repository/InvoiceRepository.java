package com.clinicflow.financeCommunication.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;   
import com.clinicflow.financeCommunication.entity.Invoice;
@Repository     

public interface InvoiceRepository extends JpaRepository<Invoice, Long>     {
    
}
