package com.clinicflow.entity;
//Scheduling
import lombok.Data;
@Data
public class Slot {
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