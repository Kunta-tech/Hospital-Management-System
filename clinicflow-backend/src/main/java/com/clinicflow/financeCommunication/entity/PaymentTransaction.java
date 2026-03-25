package com.clinicflow.entity;
import lombok.Data;
@Data
public class PaymentTransaction {
    private String transactionId;
    private String patientId;
    private double amount;
    private String paymentMethod;
    private String status;
    public PaymentTransaction() {
    }
    public PaymentTransaction(String transactionId, String patientId, double amount, String paymentMethod, String status) {
        this.transactionId = transactionId;
        this.patientId = patientId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.status = status;
    }
}
