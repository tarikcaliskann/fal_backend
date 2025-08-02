// src/main/java/com/example/fal_bakma_backend/config/WebConfig.java
package com.example.fal_bakma_backend.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/fal/**")
                .allowedOrigins("*")          // veya mobil uygulamanızın origin’ini yazın
                .allowedMethods("GET","POST")
                .allowCredentials(true);
    }
}
