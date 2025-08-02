package com.example.fal_bakma_backend.controller;

import com.example.fal_bakma_backend.entity.User;
import com.example.fal_bakma_backend.payload.RegisterRequest;
import com.example.fal_bakma_backend.payload.LoginRequest;
import com.example.fal_bakma_backend.payload.AuthResponse;
import com.example.fal_bakma_backend.repository.UserRepository;
import com.example.fal_bakma_backend.security.JwtUtil;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authManager;
    private final JwtUtil jwtUtil;

    public AuthController(UserRepository userRepository,
                          PasswordEncoder passwordEncoder,
                          AuthenticationManager authManager,
                          JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authManager = authManager;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest dto) {
        if (userRepository.findByUsername(dto.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("Username already taken");
        }
        User u = new User();
        u.setUsername(dto.getUsername());
        u.setPassword(passwordEncoder.encode(dto.getPassword()));
        u.setRole("USER");

        System.out.println("Yeni kullanıcı kaydı: " + u.getUsername() + ", Şifre: " + u.getPassword());

        userRepository.save(u);
        return ResponseEntity.ok("User registered");
    }


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest rq) {
        System.out.println("LOGIN İSTEĞİ: username = " + rq.getUsername() + ", password = " + rq.getPassword());

        try {
            Authentication auth = authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(rq.getUsername(), rq.getPassword())
            );
            String token = jwtUtil.generateToken(auth);
            System.out.println("TOKEN OLUŞTU: " + token);
            return ResponseEntity.ok(new AuthResponse(token));
        } catch (Exception e) {
            System.out.println("LOGIN HATASI: " + e.getMessage());
            return ResponseEntity.status(403).body("Giriş başarısız: " + e.getMessage());
        }
    }

}
