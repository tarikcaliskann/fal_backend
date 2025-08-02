// src/main/java/com/example/fal_bakma_backend/client/GeminiClient.java
package com.example.fal_bakma_backend.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

import com.example.fal_bakma_backend.dto.GeminiImageResponse;

/**
 * Feign Client to communicate with the Gemini AI image analysis API.
 * The base URL is configured via 'gemini.api.url' in application.properties.
 */
@FeignClient(name = "gemini-client", url = "${gemini.api.url}")
public interface GeminiClient {

    /**
     * Sends an image file to the Gemini API for analysis.
     * @param image the image file uploaded from the mobile client
     * @return a response containing the AI-generated description
     */
    @PostMapping(value = "/analyze/image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    GeminiImageResponse analyzeImage(@RequestPart("image") MultipartFile image);
}
