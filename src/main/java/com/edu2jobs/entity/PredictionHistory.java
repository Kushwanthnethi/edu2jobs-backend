package com.edu2jobs.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "prediction_history")
public class PredictionHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "prediction_id")
    private Integer predictionId;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // ✅ Store full prediction map as JSON string
    @Column(name = "predicted_roles", columnDefinition = "JSON", nullable = false)
    private String predictedRoles;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    // ---------- getters/setters ----------

    public Integer getPredictionId() {
        return predictionId;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setPredictedRoles(String predictedRoles) {
        this.predictedRoles = predictedRoles;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
