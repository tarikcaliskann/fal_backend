// src/main/java/com/example/fal_bakma_backend/FalBakmaBackendApplication.java
package com.example.fal_bakma_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableCaching  // Redis cache desteğini etkinleştirir
@EnableFeignClients  // Feign Clients'i etkinleştirir
@SpringBootApplication
public class FalBakmaBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(FalBakmaBackendApplication.class, args);
	}
}
