package com.HealthMonitorPortal.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class HealthDataEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private UserEntity user;

    private String healthMetric;
    private String value;

    private LocalDateTime recordedAt;

    // ----- Getters & Setters -----

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public UserEntity getUser() {
        return user;
    }

    public void setUser(UserEntity user) {
        this.user = user;
    }

    public String getHealthMetric() {
        return healthMetric;
    }

    public void setHealthMetric(String healthMetric) {
        this.healthMetric = healthMetric;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public LocalDateTime getRecordedAt() {
        return recordedAt;
    }

    public void setRecordedAt(LocalDateTime recordedAt) {
        this.recordedAt = recordedAt;
    }
}
