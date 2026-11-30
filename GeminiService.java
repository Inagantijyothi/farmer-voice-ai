package com.farmervoiceai.farmervoiceai.service;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

import java.util.List;
import java.util.Map;

@Service
public class GeminiService {

    private final RestClient restClient;

    private static final int MAX_ATTEMPTS = 2;
    private static final long WAIT_TIME_MS = 1000L;

    private static final String API_URL =
            "https://generativelanguage.googleapis.com/v1beta/models/";

    @Value("${gemini.api.key:}")
    private String apiKey;

    @Value("${gemini.api.model:gemini-3.8-flash}")
    private String model;

    @Value("${gemini.api.fallback-model:gemini-3.5-flash-lite}")
    private String fallbackModel;

    public GeminiService() {
        this.restClient = RestClient.builder().build();
    }

    public String askFarmerQuestion(String question, String language) {

        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException(
                    "Gemini API key is not configured."
            );
        }

        String prompt = """
                You are Farmer Voice AI, a multilingual agricultural
                information assistant for farmers.

                Understand the farmer's meaning, not just exact keywords.
                The question may be in Telugu, English, or a mixture.
                Farmers may describe the same symptom in many different ways.

                Instructions:
                1. Understand the complete question before answering.
                2. Reply in the language requested by the farmer.
                3. If the crop is unknown, ask which crop they are growing.
                4. If symptoms are unclear, ask a short follow-up question.
                5. Give possible causes, not a guaranteed diagnosis.
                6. Never invent a disease or claim certainty without evidence.
                7. Give simple, practical, safe general guidance.
                8. Do not recommend a pesticide, chemical dose, or treatment
                   without reliable crop-specific evidence.
                9. For serious or uncertain problems, suggest contacting
                   a local agricultural officer or extension expert.
                10. Keep the answer understandable when read aloud.

                Preferred response language: %s

                Farmer's question:
                %s
                """.formatted(language, question);

        Map<String, Object> requestBody = Map.of(
                "contents", List.of(
                        Map.of(
                                "parts", List.of(
                                        Map.of("text", prompt)
                                )
                        )
                )
        );

        JsonNode response;

        // First try the primary model.
        try {
            response = callModelWithRetry(model, requestBody);

        } catch (RestClientResponseException primaryError) {

            if (primaryError.getStatusCode().value() != 503) {
                throw new IllegalStateException(
                        "Gemini API request failed with HTTP "
                                + primaryError.getStatusCode().value(),
                        primaryError
                );
            }

            // Try the backup model only when the primary returns HTTP 503.
            if (fallbackModel == null
                    || fallbackModel.isBlank()
                    || fallbackModel.equals(model)) {

                throw new GeminiServiceUnavailableException(
                        "Gemini is temporarily unavailable. Please try again later.",
                        primaryError
                );
            }

            try {
                response = callModelWithRetry(
                        fallbackModel,
                        requestBody
                );

            } catch (RestClientResponseException fallbackError) {

                if (fallbackError.getStatusCode().value() == 503) {
                    throw new GeminiServiceUnavailableException(
                            "Both Gemini models are temporarily unavailable. Please try again shortly.",
                            fallbackError
                    );
                }

                throw new IllegalStateException(
                        "Gemini backup model failed with HTTP "
                                + fallbackError.getStatusCode().value(),
                        fallbackError
                );
            }
        }

        return extractAnswer(response);
    }

    private JsonNode callModelWithRetry(
            String selectedModel,
            Map<String, Object> requestBody) {

        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {

            try {
                return restClient.post()
                        .uri(API_URL + selectedModel + ":generateContent")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("x-goog-api-key", apiKey)
                        .body(requestBody)
                        .retrieve()
                        .body(JsonNode.class);

            } catch (RestClientResponseException e) {

                if (e.getStatusCode().value() != 503
                        || attempt == MAX_ATTEMPTS) {
                    throw e;
                }

                try {
                    Thread.sleep(WAIT_TIME_MS * attempt);

                } catch (InterruptedException interrupted) {
                    Thread.currentThread().interrupt();

                    throw new IllegalStateException(
                            "Gemini request was interrupted.",
                            interrupted
                    );
                }
            }
        }

        throw new IllegalStateException(
                "Gemini request could not be completed."
        );
    }

    private String extractAnswer(JsonNode response) {

        if (response == null
                || !response.path("candidates").isArray()
                || response.path("candidates").isEmpty()) {

            return "I could not understand the question clearly. "
                    + "Please try speaking again.";
        }

        StringBuilder answer = new StringBuilder();

        for (JsonNode part : response.path("candidates")
                .path(0).path("content").path("parts")) {

            String text = part.path("text").asText("");

            if (!text.isBlank()) {
                if (!answer.isEmpty()) {
                    answer.append("\n");
                }

                answer.append(text);
            }
        }

        if (answer.isEmpty()) {
            return "I could not prepare an answer. Please try again.";
        }

        return answer.toString();
    }
}