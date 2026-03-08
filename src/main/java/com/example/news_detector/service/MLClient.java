package com.example.news_detector.service;

import com.example.news_detector.model.MLResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class MLClient {

    private final WebClient webClient;

    public MLClient(WebClient.Builder builder) {
        this.webClient = builder.baseUrl("http://localhost:8000").build();
    }

    public MLResponse analyze(String text) {
        return webClient.post()
                .uri("/analyze")
                .bodyValue(new MLRequest(text))
                .retrieve()
                .bodyToMono(MLResponse.class)
                .block();
    }

    private static class MLRequest {
        private final String text;

        public MLRequest(String text) {
            this.text = text;
        }

        public String getText() {
            return text;
        }
    }
}