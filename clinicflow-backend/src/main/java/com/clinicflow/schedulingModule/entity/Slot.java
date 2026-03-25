package com.clinicflow.schedulingModule.entity;
//Scheduling
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import jakarta.persistence.Entity;
@Data
@Entity
@Table(name = "slots")
public class Slot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "doctor_id")
    private String doctorId;
    @Column(name = "date", nullable = false, length = 20)
    private String date;
    @Column(name = "time", nullable = false, length = 20)
    private String time;
    public Slot() {
    }
    public Slot(Long id, String doctorId, String date, String time) {
        this.id = id;
        this.doctorId = doctorId;
        this.date = date;
        this.time = time;
    }
}