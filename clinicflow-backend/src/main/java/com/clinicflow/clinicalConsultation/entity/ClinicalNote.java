package com.clinicflow.clinicalConsultation.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import lombok.Data;
@Data
@Entity
@Table(name = "clinical_notes")
public class ClinicalNote {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "note", nullable = false, length = 1000)
    private String note;

    public ClinicalNote() {
    }

    public ClinicalNote(Long id, String note) {
        this.id = id;
        this.note = note;
    }
}