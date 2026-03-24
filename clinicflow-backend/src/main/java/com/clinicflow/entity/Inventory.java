package com.clinicflow.entity;
import lombok.Data;
@Data
public class Inventory {
    private Long id;
    private String medication;
    private Integer quantity;

    public Inventory() {
    }

    public Inventory(Long id, String medication, Integer quantity) {
        this.id = id;
        this.medication = medication;
        this.quantity = quantity;
    }
}
