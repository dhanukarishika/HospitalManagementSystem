package com.example.hms.dto;
import jakarta.validation.constraints.*;
public record AuthRequest(@NotBlank @Email String email, @NotBlank String password) {}
