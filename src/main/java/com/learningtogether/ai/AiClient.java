package com.learningtogether.ai;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class AiClient {
    private final RestTemplate restTemplate = new RestTemplate();
    private final String apiKey;
    private final String baseUrl;

    public AiClient(@Value("${ai.api.key}") String apiKey, @Value("${ai.base.url}") String baseUrl) {
        this.apiKey = apiKey;
        this.baseUrl = baseUrl;
    }

    public String callChatApi(String prompt) {
        String url = baseUrl + "/v1/chat/completions";
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + apiKey);
        headers.setContentType(MediaType.APPLICATION_JSON);

        // Properly escape quotes inside JSON
        String safePrompt = prompt.replace("\"", "\\\"");
        String body = String.format(
                "{\"model\":\"gpt-4o-mini\",\"messages\":[{\"role\":\"user\",\"content\":\"%s\"}]}",
                safePrompt
        );

        HttpEntity<String> entity = new HttpEntity<>(body, headers);
        ResponseEntity<String> resp = restTemplate.postForEntity(url, entity, String.class);
        return resp.getBody();
    }
}
