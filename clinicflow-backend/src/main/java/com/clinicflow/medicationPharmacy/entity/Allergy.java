package com.clinicflow.medicationPharmacy.entity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
@Data
@Entity
@Table(name = "allergies")
public class Allergy{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "allergen", nullable = false, length = 100)
    private String allergen;
    @Column(name = "reaction", nullable = false, length = 255)
    private String reaction;

    public Allergy() {
    }

    public Allergy(Long id, String allergen, String reaction) {
        this.id = id;
        this.allergen = allergen;
        this.reaction = reaction;
    }
}