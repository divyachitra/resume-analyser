package com.techietact.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class GeminiAIServiceImpl implements GeminiAIService {

    @Value("${ai.groq.url}")
    private String apiUrl;

    @Value("${ai.groq.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    // Fetch available Groq models dynamically
    private List<String> fetchAvailableModels() {

        try {
            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", "Bearer " + apiKey);

            HttpEntity<Void> request = new HttpEntity<>(headers);

            ResponseEntity<Map> res =
                    restTemplate.exchange(
                            "https://api.groq.com/openai/v1/models",
                            HttpMethod.GET,
                            request,
                            Map.class
                    );

            List<Map<String, Object>> models =
                    (List<Map<String, Object>>) res.getBody().get("data");

            List<String> ids = new ArrayList<>();

            for (Map<String, Object> model : models) {
                String id = (String) model.get("id");

                // Keep only usable chat models
             // Allow ONLY real chat models
                if (
                        (id.contains("llama") || id.contains("gemma"))
                        && !id.contains("guard")
                        && !id.contains("scout")
                        && !id.contains("shield")
                        && !id.contains("moderation")
                        && !id.contains("vision")
                ) {
                    ids.add(id);
                }

            }

            return ids;

        } catch (Exception e) {
            return List.of();
        }
    }

    // Try a single model
    private String tryModel(String model, String prompt) throws Exception {

        Map<String, Object> body = Map.of(
                "model", model,
                "messages", List.of(
                        Map.of(
                                "role", "user",
                                "content", prompt
                        )
                ),
                "temperature", 0.7
        );

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + apiKey);

        HttpEntity<Map<String, Object>> request =
                new HttpEntity<>(body, headers);

        try {
            ResponseEntity<Map> response =
                    restTemplate.postForEntity(apiUrl, request, Map.class);

            List choices = (List) response.getBody().get("choices");
            Map choice = (Map) choices.get(0);
            Map message = (Map) choice.get("message");

            return message.get("content").toString();

        } catch (HttpClientErrorException.BadRequest ex) {

            // If Groq says model is dead → move to next
            if (ex.getResponseBodyAsString().contains("model_decommissioned")) {
                throw new Exception("DECOMMISSIONED");
            }

            throw ex;
        }
    }

    // Main method called from Controller
    @Override
    public String analyze(String prompt) {

        try {

            List<String> models = fetchAvailableModels();

            if (models.isEmpty())
                return "Groq Error: No models available right now.";

            for (String m : models) {
                try {
                    return tryModel(m, prompt);
                } catch (Exception ignore) {
                    // Try next model silently
                }
            }

            return "AI Service failed: All models rejected";

        } catch (Exception e) {
            return "AI Service failed: " + e.getMessage();
        }
    }
}
