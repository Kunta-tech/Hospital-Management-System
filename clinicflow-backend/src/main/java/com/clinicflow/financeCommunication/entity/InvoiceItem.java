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
@Table(name = "invoice_items")
public class InvoiceItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "description", nullable = false, length = 255)
    private String description;
    @Column(name = "amount", nullable = false)
    private double amount;
    @Column(name = "quantity", nullable = false)
    private int quantity;
    @Column(name = "total", nullable = false)
    private double total;

    public InvoiceItem() {
    }
    public InvoiceItem(Long id, String description, double amount, int quantity, double total) {
        this.id = id;
        this.description = description;
        this.amount = amount;
        this.quantity = quantity;
        this.total = total;
    }
}