// src/main/java/com/example/fal_bakma_backend/repository/FalResultRepository.java
package com.example.fal_bakma_backend.repository;

import com.example.fal_bakma_backend.entity.FalResult;
import com.example.fal_bakma_backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FalResultRepository extends JpaRepository<FalResult, Long> {
    List<FalResult> findAllByUser(User user);
}
