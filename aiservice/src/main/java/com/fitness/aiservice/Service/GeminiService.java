package com.fitness.aiservice.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Map;

@Service
public class GeminiService {
    private final WebClient webClient;

    private String geminiApiUrl="https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent";

    @Value("${Gemini_api_key}")
    private String getGeminiApiKey;



    public GeminiService(WebClient.Builder webClientBuilder){
        this.webClient= WebClient.builder().build();
    }

    public String getRecommendations(String details){
        Map<String,Object> requestBody=Map.of(
                "contents",new Object[]{
                        Map.of("parts",new Object[]{
                                Map.of("text",details)
                        })
                }
        );
        String response=webClient.post()
                .uri(geminiApiUrl)
                .header("Content-Type","application/json")
                .header("X-goog-api-key",getGeminiApiKey)
                .bodyValue(requestBody)
                .retrieve()
                .onStatus(status -> status.value() == 503,
                        clientResponse -> Mono.error(new RuntimeException("Gemini API is unavailable. Try again later.")))
                .bodyToMono(String.class)
                .block();

        return response;
    }

}
