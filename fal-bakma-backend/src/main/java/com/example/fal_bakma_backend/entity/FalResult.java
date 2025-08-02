// src/main/java/com/example/fal_bakma_backend/entity/FalResult.java
package com.example.fal_bakma_backend.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 * Mobil uygulamadan gelen fotoğraf analizlerinin kayıt edildiği entity.
 */
@Entity
@Table(name = "fal_result")
public class FalResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** İsteği gönderen kullanıcı */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    /** Gönderilen prompt (örneğin fotoğraf ID veya açıklaması) */
    @Column(nullable = false, length = 1000)
    private String prompt;

    /** AI tarafından üretilen açıklama */
    @Column(nullable = false, length = 2000)
    private String result;

    /** Kaydın oluşturulma zamanı */
    @Column(nullable = false)
    private LocalDateTime timestamp;

    public FalResult() {}

    public FalResult(User user, String prompt, String result, LocalDateTime timestamp) {
        this.user = user;
        this.prompt = prompt;
        this.result = result;
        this.timestamp = timestamp;
    }

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getPrompt() {
        return prompt;
    }

    public void setPrompt(String prompt) {
        this.prompt = prompt;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
