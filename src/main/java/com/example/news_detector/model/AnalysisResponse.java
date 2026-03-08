package com.example.news_detector.model;

import java.util.List;

public class AnalysisResponse {

    private double ai_confidence;
    private String status;
    private String bias_level;
    private double linguistic_score;
    private double source_credibility;
    private String sentiment;
    private String recommendation;
    private List<String> key_phrases;
    private double risk_index;


    public double getAi_confidence() {
        return ai_confidence;
    }

    public void setAi_confidence(double ai_confidence) {
        this.ai_confidence = ai_confidence;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getBias_level() {
        return bias_level;
    }

    public void setBias_level(String bias_level) {
        this.bias_level = bias_level;
    }

    public double getLinguistic_score() {
        return linguistic_score;
    }

    public void setLinguistic_score(double linguistic_score) {
        this.linguistic_score = linguistic_score;
    }

    public double getSource_credibility() {
        return source_credibility;
    }

    public void setSource_credibility(double source_credibility) {
        this.source_credibility = source_credibility;
    }

    public String getSentiment() {
        return sentiment;
    }

    public void setSentiment(String sentiment) {
        this.sentiment = sentiment;
    }

    public String getRecommendation() {
        return recommendation;
    }

    public void setRecommendation(String recommendation) {
        this.recommendation = recommendation;
    }

    public List<String> getKey_phrases() {
        return key_phrases;
    }

    public void setKey_phrases(List<String> key_phrases) {
        this.key_phrases = key_phrases;
    }

    public double getRisk_index() {
        return risk_index;
    }

    public void setRisk_index(double risk_index) {
        this.risk_index = risk_index;
    }
}