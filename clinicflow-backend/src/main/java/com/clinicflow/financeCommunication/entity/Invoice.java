package com.clinicflow.entity;
import lombok.Data;
@Data
public class Invoice {
    private String id;
    private String patientId;
    private String doctorId;
    private String appointmentId;
    private double amount;
    private String status; // e.g., "PAID", "UNPAID", "CANCELLED"
    public Invoice() {
    }
    public Invoice(String id, String patientId, String doctorId, String appointmentId, double amount, String status) {
        this.id = id;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.appointmentId = appointmentId;
        this.amount = amount;
        this.status = status;
    }
}
