// src/main/java/com/example/fal_bakma_backend/service/AIService.java
package com.example.fal_bakma_backend.service;

import com.example.fal_bakma_backend.client.GeminiClient;
import com.example.fal_bakma_backend.dto.GeminiImageResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class AIService {

    private final GeminiClient geminiClient;

    public AIService(GeminiClient geminiClient) {
        this.geminiClient = geminiClient;
    }

    /**
     * Mobil uygulamadan gelen fotoğrafı analiz eder ve AI yanıtını döner.
     * @param imageFile MultipartFile olarak gelen fotoğraf
     * @return AI tarafından üretilen açıklama metni
     */
    public String analyzeImage(MultipartFile imageFile) {
        // Feign client ile fotoğrafı gönderip AI yanıtını alıyoruz
        String result = geminiClient.analyzeImage(imageFile).getDescription();
        return result;
    }
}
