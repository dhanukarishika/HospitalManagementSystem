package com.example.hms.controller;
import com.example.hms.dto.*;
import com.example.hms.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService service;
    public AuthController(AuthService service) { this.service=service; }
    @PostMapping("/register") public ResponseEntity<Map<String,String>> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("message",service.registerUser(request)));
    }
    @PostMapping("/login") public AuthResponse login(@Valid @RequestBody AuthRequest request) { return service.loginUser(request); }
}
