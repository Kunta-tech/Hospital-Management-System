package com.clinicflow.entity;
import lombok.Data;
@Data
public class Allergy{
    private Long id;
    private String allergen;
    private String reaction;

    public Allergy() {
    }

    public Allergy(Long id, String allergen, String reaction) {
        this.id = id;
        this.allergen = allergen;
        this.reaction = reaction;
    }
}