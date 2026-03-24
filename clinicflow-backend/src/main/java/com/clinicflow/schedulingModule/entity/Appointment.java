package com.clinicflow.entity;
//Scheduling
import lombok.Data;
@Data
public class Appointment{
    private Long id;
    private String date;
    private String time;
    private String doctorName;
    private String patientName;

    public Appointment() {
    }

    public Appointment(Long id, String date, String time, String doctorName, String patientName) {
        this.id = id;
        this.date = date;
        this.time = time;
        this.doctorName = doctorName;
        this.patientName = patientName;
    }
}