package com.clinicflow.entity;
import lombok.Data;
import java.util.Date;
@Data
public class DispenseRecord{
    private Long id;
    private String medication;
    private Integer quantity;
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