package com.example.hms.controller;
import com.example.hms.dto.PatientDto;
import com.example.hms.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/patients")
public class PatientController {
    private final PatientService service;
    public PatientController(PatientService service) { this.service=service; }
    @PostMapping public ResponseEntity<PatientDto> addPatient(@Valid @RequestBody PatientDto dto) { return ResponseEntity.status(HttpStatus.CREATED).body(service.createPatient(dto)); }
    @GetMapping public List<PatientDto> getAllPatients() { return service.getAllPatients(); }
    @GetMapping("/{id}") public PatientDto getPatientById(@PathVariable Long id) { return service.getPatientById(id); }
    @PutMapping("/{id}") public PatientDto updatePatient(@PathVariable Long id,@Valid @RequestBody PatientDto dto) { return service.updatePatient(id,dto); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> deletePatient(@PathVariable Long id) { service.deletePatient(id);return ResponseEntity.noContent().build(); }
}
