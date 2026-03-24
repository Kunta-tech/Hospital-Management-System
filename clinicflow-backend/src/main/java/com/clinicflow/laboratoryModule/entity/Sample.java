package com.clinicflow.entity;

import lambok.Data;
@Data
public class Sample {
    private String id;
    private String name;
    private String description;
    public Sample() {
    }
    public Sample(String id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }
}