package com.clinicflow.medicationPharmacy.entity;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
@Data
@Entity
@Table(name = "dispense_records")
public class DispenseRecord{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "medication", nullable = false, length = 100)
    private String medication;
    @Column(name = "quantity", nullable = false)
    private Integer quantity;
    @Column(name = "date", nullable = false)
    private Date date;

    public DispenseRecord() {
    }

    public DispenseRecord(Long id, String medication, Integer quantity, Date date) {
        this.id = id;
        this.medication = medication;
        this.quantity = quantity;
        this.date = date;
    }
}