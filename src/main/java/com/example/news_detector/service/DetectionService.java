package com.example.news_detector.service;

import com.example.news_detector.entity.Analysis;
import com.example.news_detector.model.AnalysisResponse;
import com.example.news_detector.model.MLResponse;
import com.example.news_detector.repository.AnalysisRepository;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class DetectionService {

    private final MLClient mlClient;
    private final AnalysisRepository analysisRepository;

    public DetectionService(MLClient mlClient,
                            AnalysisRepository analysisRepository) {
        this.mlClient = mlClient;
        this.analysisRepository = analysisRepository;
    }

    public AnalysisResponse analyze(String text, String sourceUrl) {

        MLResponse mlResponse = mlClient.analyze(text);

        double confidence = mlResponse.getConfidence();
        String status = mlResponse.getStatus();

        double linguisticScore = calculateLinguisticScore(text);
        String biasLevel = calculateBiasLevel(confidence);
        double sourceCredibility = calculateSourceCredibility(sourceUrl);
        double riskIndex =
        (confidence * 0.5)
      + (linguisticScore * 0.2)
      + ((100 - sourceCredibility) * 0.2)
      + (biasLevel.equals("High") ? 10 : 0);
      
        Analysis analysis = new Analysis();
        analysis.setText(text);
        analysis.setConfidence(confidence);
        analysis.setStatus(status);
        analysis.setLinguisticScore(linguisticScore);
        analysis.setBiasLevel(biasLevel);
        analysis.setSourceCredibility(sourceCredibility);
        analysis.setCreatedAt(LocalDateTime.now());
        analysis.setRiskIndex(riskIndex);

        analysisRepository.save(analysis);

        AnalysisResponse response = new AnalysisResponse();
        response.setAi_confidence(confidence);
        response.setStatus(status);
        response.setLinguistic_score(linguisticScore);
        response.setBias_level(biasLevel);
        response.setSource_credibility(sourceCredibility);
        response.setSentiment(status.contains("FAKE") ? "NEGATIVE" : "POSITIVE");
        response.setRecommendation(confidence > 80 ? "High confidence prediction" : "Moderate confidence prediction");
        response.setRisk_index(riskIndex);
        response.setKey_phrases(mlResponse.getKey_phrases());
        return response;
    }

    private double calculateLinguisticScore(String text) {
        int wordCount = text.split("\\s+").length;
        return Math.min(wordCount * 0.5, 100);
    }

    private String calculateBiasLevel(double confidence) {
        if (confidence > 80) return "High";
        if (confidence > 50) return "Medium";
        return "Low";
    }

    private double calculateSourceCredibility(String sourceUrl) {
        if (sourceUrl == null || sourceUrl.isEmpty()) return 50;
        if (sourceUrl.contains(".gov") || sourceUrl.contains(".edu")) return 90;
        return 40;
    }

    private String extractFromUrl(String url) {
    try {
        Document doc = Jsoup.connect(url).get();
        return doc.body().text();
    } catch (Exception e) {
        return "";
    }
}
}