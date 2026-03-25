package com.clinicflow.medicationPharmacy.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import lombok.Data;
@Data
@Entity
@Table(name = "inventories")
public class Inventory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "medication", nullable = false, length = 100)
    private String medication;
    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    public Inventory() {
    }

    public Inventory(Long id, String medication, Integer quantity) {
        this.id = id;
        this.medication = medication;
        this.quantity = quantity;
    }
}
