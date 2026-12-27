package com.dev.ProductCatalog.service;

import com.dev.ProductCatalog.dto.GroqPitchResponseDto;
import com.dev.ProductCatalog.model.Product;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class PitchService {

    private final String GROQ_URL = "https://api.groq.com/openai/v1/chat/completions";
    private static String MODEL_NAME = "openai/gpt-oss-120b";
    private static final String System_Prompt = "You are a product marketing expert. You will be given a product name, description, price and category. You will generate a short and catchy product pitch for the product. The pitch should be less than 50 words.";

    private final RestClient restClient;
    private final String apiKey;

    public PitchService(RestClient.Builder builder, @Value("${groq.api-key}") String apiKey) {
        this.restClient = builder.build();
        this.apiKey = apiKey;
    }

    public String generatePitch(Product product) {
        try {

            // headers need Auth and Media type
            HttpHeaders headers = new HttpHeaders();
            headers.setBearerAuth(apiKey);
            headers.setContentType(MediaType.APPLICATION_JSON);


            Map<String, Object> requestBody = Map.of(
                    "model", MODEL_NAME,
                    "messages", List.of(
                            Map.of("role", "system", "content", System_Prompt),
                            Map.of("role", "user", "content", buildPrompt(product))
                    )
            );

            ResponseEntity<GroqPitchResponseDto> response = restClient.post()
                    .uri(GROQ_URL)
                    .headers(httpHeaders -> httpHeaders.addAll(headers))
                    .body(requestBody)
                    .retrieve()
                    .toEntity(GroqPitchResponseDto.class);

            if (response.getStatusCode().is2xxSuccessful()) {
                return response.getBody().getChoices().get(0).getMessage().getContent();
            }

            return "New Arrival " + product.getName() + " is now available for just $" + product.getPrice() + ". Get yours today!";
        } catch (Exception e) {
            log.error("Groq API error: {}", e.getMessage());
            return "New Arrival " + product.getName() + " is now available for just $" + product.getPrice() + ". Get yours today!";
        }
    }

    String buildPrompt(Product product) {
        return "Write one push notification for this product" +
                "Rules: " +
                "1. The push notification should be less than 50 words." +
                "2. Mention the price" +
                "3. At Most 1 emoji" +
                "4. No hash tags" +
                "5. Reply with only Notification text" +
                "Product: %s, Description: %s, Price: %s, Category: %s".formatted(product.getName(), product.getDescription(), product.getPrice(), product.getCategory().getName());
    }
}
