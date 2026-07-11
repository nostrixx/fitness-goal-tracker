package com.examly.springapp.controller;

import com.examly.springapp.model.*;
import com.examly.springapp.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
        // Login keeps its own try/catch: invalid credentials should return 401,
        // not the 400/403 that GlobalExceptionHandler maps other business errors to.
        try {
            return ResponseEntity.ok(authService.login(request));
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.status(401).body(e.getMessage());
        }
    }

    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(@Valid @RequestBody PasswordResetRequest request) {
        authService.resetPassword(request);
        return ResponseEntity.ok("Password updated successfully");
    }
}
