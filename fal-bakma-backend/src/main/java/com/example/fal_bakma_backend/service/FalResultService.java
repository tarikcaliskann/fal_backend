// src/main/java/com/example/fal_bakma_backend/service/FalResultService.java
package com.example.fal_bakma_backend.service;

import com.example.fal_bakma_backend.entity.FalResult;
import com.example.fal_bakma_backend.entity.User;
import com.example.fal_bakma_backend.repository.FalResultRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;

/**
 * FalResult kayıt ve sorgulama işlemlerini yönetir.
 */
@Service
public class FalResultService {

    private final FalResultRepository falResultRepository;
    private final AIService aiService;

    public FalResultService(FalResultRepository falResultRepository, AIService aiService) {
        this.falResultRepository = falResultRepository;
        this.aiService = aiService;
    }

    /**
     * Kullanıcı ve fotoğraf dosyası alarak AI analizini yaptıktan sonra sonucu kaydeder.
     * @param user Fotoğrafı gönderen kullanıcı
     * @param imageFile MultipartFile olarak gelen fotoğraf
     * @return Kaydedilmiş FalResult nesnesi
     */
    public FalResult createFalResult(User user, MultipartFile imageFile) {
        String prompt = imageFile.getOriginalFilename();
        String aiResult = aiService.analyzeImage(imageFile);
        FalResult falResult = new FalResult(user, prompt, aiResult, LocalDateTime.now());
        return falResultRepository.save(falResult);
    }

    /**
     * Belirli bir kullanıcıya ait FalResult geçmişini döner.
     * @param user Tarihçesi alınacak kullanıcı
     * @return O kullanıcıya ait FalResult listesi
     */
    public List<FalResult> getHistoryByUser(User user) {
        return falResultRepository.findAllByUser(user);
    }
}
