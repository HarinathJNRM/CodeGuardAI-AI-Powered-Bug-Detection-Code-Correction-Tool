package com.harinath.aibugdetector.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;

import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;

@Service
public class AIService {

    @Value("${groq.api.key}")
    private String apiKey;

    private final WebClient webClient;

    public AIService(WebClient.Builder builder) {

        this.webClient = builder.baseUrl(
                "https://api.groq.com/openai/v1"
        ).build();
    }

    public String analyzeCode(String code) {

        try {

            String prompt = """
                    Analyze the Java code.

                    Return ONLY valid JSON.

                    Example:

                    {
                      "errorDetails": "Line 5: ArithmeticException",
                      "reason": "Division by zero causes ArithmeticException",
                      "correctedCode": "corrected code here"
                    }

                    Do not return markdown.
                    Do not return explanation.
                    Return only JSON.

                    Code:
                    """ + code;

            Map<String, Object> requestBody = Map.of(

                    "model", "llama-3.3-70b-versatile",

                    "messages", List.of(
                            Map.of(
                                    "role", "user",
                                    "content", prompt
                            )
                    )

            );

            String response = webClient.post()

                    .uri("/chat/completions")

                    .header(
                            HttpHeaders.AUTHORIZATION,
                            "Bearer " + apiKey
                    )

                    .contentType(MediaType.APPLICATION_JSON)

                    .bodyValue(requestBody)

                    .retrieve()

                    .bodyToMono(String.class)

                    .block();

            ObjectMapper mapper = new ObjectMapper();

            JsonNode jsonNode =
                    mapper.readTree(response);

            String aiResponse =
                    jsonNode
                            .get("choices")
                            .get(0)
                            .get("message")
                            .get("content")
                            .asText();

            aiResponse = aiResponse
                    .replace("```json", "")
                    .replace("```", "")
                    .trim();

            return aiResponse;

        } catch (Exception e) {

            e.printStackTrace();

            return """
                    {
                      "errorDetails":"Analysis Failed",
                      "reason":"Unable to process the request",
                      "correctedCode":""
                    }
                    """;
        }
    }
}