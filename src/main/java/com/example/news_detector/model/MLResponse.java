package com.example.news_detector.model;

import java.util.List;

public class MLResponse {

    private double confidence;
    private String status;
    private List<String> key_phrases;

    public double getConfidence() {
        return confidence;
    }

    public void setConfidence(double confidence) {
        this.confidence = confidence;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<String> getKey_phrases(){
        return key_phrases;
    }

    public void setKey_phrases(List<String> key_phrases){
        this.key_phrases = key_phrases;
    }
}