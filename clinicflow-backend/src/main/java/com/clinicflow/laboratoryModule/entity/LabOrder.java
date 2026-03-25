package com.clinicflow.laboratoryModule.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import lombok.Data;
@Data
@Entity
@Table(name = "lab_orders")
public class LabOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "test_name", nullable = false, length = 100)
    private String testName;
    @Column(name = "description", nullable = true, length = 255)
    private String description;
    public LabOrder() {
    }
    public LabOrder(Long id, String testName, String description) {
        this.id = id;
        this.testName = testName;
        this.description = description;
    }
}