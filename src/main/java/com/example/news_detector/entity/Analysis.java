package com.example.news_detector.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Analysis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 5000)
    private String text;

    private double confidence;
    private String status;
    private double linguisticScore;
    private String biasLevel;
    private double sourceCredibility;
    private LocalDateTime createdAt;
    private double riskIndex;

    public Long getId() {
        return id;
    }

    public String getText() {
        return text;
    }

    public double getConfidence() {
        return confidence;
    }

    public String getStatus() {
        return status;
    }

    public double getLinguisticScore() {
        return linguisticScore;
    }

    public String getBiasLevel() {
        return biasLevel;
    }

    public double getSourceCredibility() {
        return sourceCredibility;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public double getRiskIndex() {
        return riskIndex;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void setConfidence(double confidence) {
        this.confidence = confidence;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setLinguisticScore(double linguisticScore) {
        this.linguisticScore = linguisticScore;
    }

    public void setBiasLevel(String biasLevel) {
        this.biasLevel = biasLevel;
    }

    public void setSourceCredibility(double sourceCredibility) {
        this.sourceCredibility = sourceCredibility;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setRiskIndex(double riskIndex) {
        this.riskIndex = riskIndex;
    }
}