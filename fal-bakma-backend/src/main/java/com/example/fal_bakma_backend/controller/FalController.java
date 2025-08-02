// src/main/java/com/example/fal_bakma_backend/controller/FalController.java
package com.example.fal_bakma_backend.controller;

import com.example.fal_bakma_backend.entity.Fal;
import com.example.fal_bakma_backend.service.FalService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/fal")
public class FalController {

    private final FalService falService;

    public FalController(FalService falService) {
        this.falService = falService;
    }

    /**
     * Tüm fal kayıtlarını döner.
     * GET /fal
     */
    @GetMapping
    public ResponseEntity<List<Fal>> getAllFal() {
        List<Fal> list = falService.getAllFal();
        return ResponseEntity.ok(list);
    }

    /**
     * Rastgele bir fal döner.
     * GET /fal/random
     */
    @GetMapping("/random")
    public ResponseEntity<Fal> getRandomFal() {
        Fal f = falService.getRandomFal();
        if (f == null) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(f);
    }

    /**
     * Yeni bir fal oluşturur.
     * POST /fal
     * Sadece ADMIN rolüne izin verilir.
     */
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Fal> createFal(@RequestBody Fal fal) {
        Fal saved = falService.createFal(fal);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
}
