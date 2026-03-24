package com.clinicflow.entity;
import lombok.Data;
@Data
public class Medication {
    private Long id;
    private String name;
    private String description;
    private Double price;
    private Integer quantity;

    public Medication() {
    }

    public Medication(Long id, String name, String description, Double price, Integer quantity) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
    }
}
