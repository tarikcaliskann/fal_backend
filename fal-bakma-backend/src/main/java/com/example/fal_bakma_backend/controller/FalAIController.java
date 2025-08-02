package com.example.fal_bakma_backend.controller;

import com.example.fal_bakma_backend.entity.FalResult;
import com.example.fal_bakma_backend.entity.User;
import com.example.fal_bakma_backend.repository.UserRepository;
import com.example.fal_bakma_backend.service.FalResultService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/fal")
public class FalAIController {

    private final FalResultService falResultService;
    private final UserRepository userRepository;

    public FalAIController(FalResultService falResultService, UserRepository userRepository) {
        this.falResultService = falResultService;
        this.userRepository = userRepository;
    }

    /**
     * Mobil uygulamadan gelen fotoğrafı analiz eder, sonucu kaydeder ve döner.
     */
    @PostMapping("/analyze")
    public ResponseEntity<FalResult> analyzeImage(
            @RequestPart("image") MultipartFile image,
            Authentication authentication) {

        String username = authentication.getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        FalResult result = falResultService.createFalResult(user, image);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    /**
     * Kullanıcının geçmiş AI analiz sonuçlarını listeler.
     */
    @GetMapping("/history")
    public ResponseEntity<List<FalResult>> getHistory(Authentication authentication) {
        String username = authentication.getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<FalResult> history = falResultService.getHistoryByUser(user);
        return ResponseEntity.ok(history);
    }
}
