package com.clinicflow.entity;
import lambok.Data;
@Data
public class Notification {
    private String id;
    private String message;
    private String recipientId;
    private boolean read;
    public Notification() {
    }
    public Notification(String id, String message, String recipientId, boolean read) {
        this.id = id;
        this.message = message;
        this.recipientId = recipientId;
        this.read = read;
    }
}
