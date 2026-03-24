package com.clinicflow.entity;
import lombok.Data;
@Data
public class ClinicalNote {
    private Long id;
    private String note;

    public ClinicalNote() {
    }

    public ClinicalNote(Long id, String note) {
        this.id = id;
        this.note = note;
    }
}