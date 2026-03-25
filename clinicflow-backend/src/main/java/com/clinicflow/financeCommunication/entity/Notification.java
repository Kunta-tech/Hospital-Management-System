package com.clinicflow.financeCommunication.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import lombok.Data;
@Data
@Entity
@Table(name = "notifications")
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "message", nullable = false, length = 255)
    private String message;
    @Column(name = "recipient_id", nullable = false, length = 50)
    private String recipientId;
    @Column(name = "read", nullable = false)
    private boolean read;
    public Notification() {
    }
    public Notification(Long id, String message, String recipientId, boolean read) {
        this.id = id;
        this.message = message;
        this.recipientId = recipientId;
        this.read = read;
    }
}
