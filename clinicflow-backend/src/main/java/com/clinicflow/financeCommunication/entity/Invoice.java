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
@Table(name = "invoices")
public class Invoice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "patient_id", nullable = false, length = 50)
    private String patientId;
    @Column(name = "doctor_id", nullable = false, length = 50)
    private String doctorId;
    @Column(name = "appointment_id", nullable = false, length = 50)
    private String appointmentId;
    @Column(name = "amount", nullable = false)
    private double amount;
    @Column(name = "status", nullable = false, length = 20)
    private String status; // e.g., "PAID", "UNPAID", "CANCELLED"
    public Invoice() {
    }
    public Invoice(Long id, String patientId, String doctorId, String appointmentId, double amount, String status) {
        this.id = id;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.appointmentId = appointmentId;
        this.amount = amount;
        this.status = status;
    }
}
