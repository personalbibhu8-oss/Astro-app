package com.astro.app.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;

@Service
public class AIService {

    private final WebClient webClient;

    @Value("${groq.api.key}")
    private String apiKey;

    private static final String GROQ_URL = "https://api.groq.com/openai/v1/chat/completions";

    public AIService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.build();
    }

    public String generateHoroscope(String zodiacSign, int numerologyNumber, String category) {

        String prompt = buildPrompt(zodiacSign, numerologyNumber, category);

        Map<String, Object> requestBody = Map.of(
                "model", "llama-3.3-70b-versatile",
                "messages", List.of(
                        Map.of("role", "user", "content", prompt)
                ),
                "temperature", 0.8
        );

        Map response = webClient.post()
                .uri(GROQ_URL)
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(Map.class)
                .block();

        return extractText(response);
    }

    private String buildPrompt(String zodiacSign, int numerologyNumber, String category) {
        return String.format(
                "You are a warm, insightful astrologer. Write a short, personalized %s horoscope " +
                "(120-150 words) for a person whose zodiac sign is %s and numerology life-path number is %d. " +
                "Make it positive, specific, and practical — avoid generic filler. Do not use headers or markdown.",
                category, zodiacSign, numerologyNumber
        );
    }

    @SuppressWarnings("unchecked")
    private String extractText(Map response) {
        try {
            List<Map> choices = (List<Map>) response.get("choices");
            Map message = (Map) choices.get(0).get("message");
            return (String) message.get("content");
        } catch (Exception e) {
            return "Unable to generate horoscope right now. Please try again later.";
        }
    }
}