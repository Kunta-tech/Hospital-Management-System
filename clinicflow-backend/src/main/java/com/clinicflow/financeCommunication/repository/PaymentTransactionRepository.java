package com.clinicflow.financeCommunication.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.clinicflow.financeCommunication.entity.PaymentTransaction;
@Repository     
public interface PaymentTransactionRepository extends JpaRepository<PaymentTransaction, Long> {
    
}
    