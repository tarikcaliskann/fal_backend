// src/main/java/com/example/fal_bakma_backend/service/FalService.java
package com.example.fal_bakma_backend.service;

import com.example.fal_bakma_backend.entity.Fal;
import com.example.fal_bakma_backend.repository.FalRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class FalService {

    private final FalRepository falRepository;

    public FalService(FalRepository falRepository) {
        this.falRepository = falRepository;
    }

    /**
     * Tüm fal kayıtlarını döner.
     */
    public List<Fal> getAllFal() {
        return falRepository.findAll();
    }

    /**
     * Veritabanındaki fal’lardan rastgele birini seçer.
     * Sonuç Redis cache'te saklanır; cache key: "randomFal".
     * Kayıt yoksa null dönebilir.
     */
    @Cacheable("randomFal")
    public Fal getRandomFal() {
        List<Fal> falList = falRepository.findAll();
        if (falList.isEmpty()) {
            return null;
        }
        int index = ThreadLocalRandom.current().nextInt(falList.size());
        return falList.get(index);
    }

    /**
     * Yeni bir fal oluşturur. Timestamp otomatik olarak ayarlanır.
     * Cache temizlenir, böylece bir sonraki getRandomFal yeni veriyi göz önünde bulundurur.
     */
    @CacheEvict(value = "randomFal", allEntries = true)
    public Fal createFal(Fal fal) {
        fal.setTimestamp(LocalDateTime.now());
        return falRepository.save(fal);
    }
}
