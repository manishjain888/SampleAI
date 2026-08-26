package com.example.sampleai;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class GeminiService {

    private final RestClient restClient;
    private final GeminiProperties properties;

    public GeminiService(GeminiProperties properties) {
        this.properties = properties;
        this.restClient = RestClient.builder()
                .baseUrl("https://generativelanguage.googleapis.com/v1beta")
                .defaultHeader("x-goog-api-key", properties.getApiKey() == null ? "" : properties.getApiKey())
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .build();
    }

    public String sendPrompt(String prompt) {
        if (properties.getApiKey() == null || properties.getApiKey().isBlank()) {
            throw new IllegalStateException("GEMINI_API_KEY is missing. Set it before running the app.");
        }

        GenerateContentRequest request = new GenerateContentRequest(
                List.of(new Content(List.of(new Part(prompt))))
        );

        GenerateContentResponse response = restClient.post()
                .uri("/models/{model}:generateContent", properties.getModel())
                .body(request)
                .retrieve()
                .body(GenerateContentResponse.class);

        if (response == null || response.candidates() == null || response.candidates().isEmpty()) {
            throw new IllegalStateException("Gemini returned an empty response.");
        }

        Content content = response.candidates().get(0).content();
        if (content == null || content.parts() == null || content.parts().isEmpty()) {
            throw new IllegalStateException("Gemini returned an empty response.");
        }

        StringBuilder result = new StringBuilder();
        for (Part part : content.parts()) {
            if (part.text() != null) {
                result.append(part.text());
            }
        }
        return result.toString();
    }

    record GenerateContentRequest(List<Content> contents) {
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    record Content(List<Part> parts) {
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    record Part(String text) {
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    record GenerateContentResponse(List<Candidate> candidates) {
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    record Candidate(Content content) {
    }
}
