package com.clinicflow.entity;
//Scheduling
import lombok.Data;
import jakarta.persistence.Entity;
@Data
@Entity
@Table(name = "slots")
public class Slot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "doctor_id")
    private String doctorId;
    private String date;
    private String time;
    public Slot() {
    }
    public Slot(String doctorId, String date, String time) {
        this.doctorId = doctorId;
        this.date = date;
        this.time = time;
    }
}