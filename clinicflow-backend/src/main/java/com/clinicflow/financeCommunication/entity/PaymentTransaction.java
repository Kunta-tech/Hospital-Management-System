package com.clinicflow.financeCommunication.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import lombok.Data;
@Data
@Entity
@Table(name = "payment_transactions")
public class PaymentTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "transaction_id", nullable = false, length = 50)
    private String transactionId;
    @Column(name = "patient_id", nullable = false, length = 50)
    private String patientId;
    @Column(name = "amount", nullable = false)
    private double amount;
    @Column(name = "payment_method", nullable = false, length = 50)
    private String paymentMethod;
    @Column(name = "status", nullable = false, length = 20)
    private String status;
    public PaymentTransaction() {
    }
    public PaymentTransaction(Long id, String transactionId, String patientId, double amount, String paymentMethod, String status) {
        this.id = id;
        this.transactionId = transactionId;
        this.patientId = patientId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.status = status;
    }
}
