// src/main/java/com/example/fal_bakma_backend/repository/FalRepository.java
package com.example.fal_bakma_backend.repository;

import com.example.fal_bakma_backend.entity.Fal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FalRepository extends JpaRepository<Fal, Long> {
}
