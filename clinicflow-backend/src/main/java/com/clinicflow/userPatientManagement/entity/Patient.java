package com.clinicflow.entity;

import lambok.Data;
@Data
public class Patient {
    private Long id;
    private String name;
    private String email;
    private String phoneNumber;
    public Patient() {
    }
    public Patient(Long id, String name, String email, String phoneNumber) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }
}
