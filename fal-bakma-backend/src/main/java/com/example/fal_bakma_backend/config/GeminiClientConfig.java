// src/main/java/com/example/fal_bakma_backend/config/GeminiClientConfig.java
package com.example.fal_bakma_backend.config;

import feign.RequestInterceptor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GeminiClientConfig {

    @Value("${gemini.api.key}")
    private String apiKey;

    @Bean
    public RequestInterceptor geminiRequestInterceptor() {
        return requestTemplate -> {
            requestTemplate.header("Authorization", "Bearer " + apiKey);
        };
    }
}
