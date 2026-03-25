package com.clinicflow.entity;
import lombok.Data;
@Data
public class InvoiceItem {
    private String description;
    private double amount;
    private int quantity;
    private double total;

    public InvoiceItem() {
    }
    public InvoiceItem(String description, double amount, int quantity) {
        this.description = description;
        this.amount = amount;
        this.quantity = quantity;
        this.total = amount * quantity;
    }
}