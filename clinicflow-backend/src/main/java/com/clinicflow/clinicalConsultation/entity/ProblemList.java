package com.clinicflow.clinicalConsultation.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import lombok.Data;
import java.util.List;
@Data
@Entity
@Table(name = "problem_lists")
public class ProblemList {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "problem", nullable = false, length = 255)
    private String problem; // Changed to single string for simplicity
    @Column(name = "status", nullable = false, length = 50)
    private String status;
    public ProblemList() {
    }
    public ProblemList(Long id, String problem, String status) {
        this.id = id;
        this.problem = problem;
        this.status = status;
    }
}