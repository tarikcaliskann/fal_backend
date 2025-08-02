// src/main/java/com/example/fal_bakma_backend/dto/GeminiImageResponse.java
package com.example.fal_bakma_backend.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class GeminiImageResponse {

    @JsonProperty("description")
    private String description;

    public GeminiImageResponse() {
    }

    public GeminiImageResponse(String description) {
        this.description = description;
    }

    /**
     * AI’den dönen açıklamayı alır.
     */
    public String getDescription() {
        return description;
    }

    /**
     * AI’den dönen açıklamayı ayarlar.
     */
    public void setDescription(String description) {
        this.description = description;
    }
}
