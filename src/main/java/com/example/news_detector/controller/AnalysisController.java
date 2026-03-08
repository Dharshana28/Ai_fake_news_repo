package com.example.news_detector.controller;

import com.example.news_detector.entity.Analysis;
import com.example.news_detector.model.AnalysisRequest;
import com.example.news_detector.model.AnalysisResponse;
import com.example.news_detector.model.AnalyticsResponse;
import com.example.news_detector.model.CompareRequest;
import com.example.news_detector.repository.AnalysisRepository;
import com.example.news_detector.service.DetectionService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class AnalysisController {

    private final DetectionService detectionService;
    private final AnalysisRepository analysisRepository;

    public AnalysisController(DetectionService detectionService,
                              AnalysisRepository analysisRepository) {
        this.detectionService = detectionService;
        this.analysisRepository = analysisRepository;
    }

    @PostMapping("/analyze")
    public AnalysisResponse analyze(@RequestBody AnalysisRequest request) {
        return detectionService.analyze(
                request.getText(),
                request.getSource_url()
        );
    }

    @GetMapping("/history")
    public List<Analysis> getHistory() {
        return analysisRepository.findAll();
    }

    @GetMapping("/analytics")
    public AnalyticsResponse getAnalytics() {

    List<Analysis> all = analysisRepository.findAll();

    long total = all.size();

    long fakeCount = all.stream()
            .filter(a -> a.getStatus() != null && a.getStatus().contains("FAKE"))
            .count();

    long realCount = total - fakeCount;

    double avgConfidence = all.stream()
            .mapToDouble(Analysis::getConfidence)
            .average()
            .orElse(0);

    AnalyticsResponse response = new AnalyticsResponse();
    response.setTotal(total);
    response.setFakeCount(fakeCount);
    response.setRealCount(realCount);
    response.setAverageConfidence(avgConfidence);

    return response;
    }

    @PostMapping("/compare")
public Map<String, Object> compare(@RequestBody CompareRequest request) {

    AnalysisResponse resultA =
            detectionService.analyze(request.getTextA(), null);

    AnalysisResponse resultB =
            detectionService.analyze(request.getTextB(), null);

    double difference = Math.abs(
            resultA.getRisk_index() - resultB.getRisk_index()
    );

    Map<String, Object> response = new HashMap<>();
    response.put("newsA", resultA);
    response.put("newsB", resultB);
    response.put("riskDifference", difference);

    return response;
}
}