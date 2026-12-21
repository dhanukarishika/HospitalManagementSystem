package com.example.hms.dto;
import jakarta.validation.constraints.*;
public record PatientDto(
    Long id,
    @NotBlank @Size(max=100) String name,
    @NotNull @Min(0) @Max(130) Integer age,
    @NotBlank String gender,
    @Size(max=200) String disease,
    @Size(max=500) String address,
    @NotBlank @Pattern(regexp="^[0-9+() -]{7,15}$") String phoneNumber
) {}
