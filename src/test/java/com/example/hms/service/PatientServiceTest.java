package com.example.hms.service;

import com.example.hms.dto.PatientDto;
import com.example.hms.entity.Patient;
import com.example.hms.repository.PatientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PatientServiceTest {
    private final PatientRepository repo = mock(PatientRepository.class);
    private final PatientService service = new PatientService(repo);

    @Test void missingPatientReturns404() {
        when(repo.findByIdAndActiveTrue(99L)).thenReturn(Optional.empty());
        ResponseStatusException ex = assertThrows(ResponseStatusException.class, () -> service.getPatientById(99L));
        assertEquals(404, ex.getStatusCode().value());
    }

    @Test void deletePatientUsesSoftDelete() {
        Patient p = new Patient();
        p.setActive(true);
        when(repo.findByIdAndActiveTrue(1L)).thenReturn(Optional.of(p));
        service.deletePatient(1L);
        assertFalse(p.isActive());
        verify(repo).save(p);
        verify(repo, never()).delete(any(Patient.class));
    }

    @Test void invalidGenderReturns400() {
        PatientDto dto = new PatientDto(null, "Test", 20, "invalid", "Fever", "Chennai", "9876543210");
        ResponseStatusException ex = assertThrows(ResponseStatusException.class, () -> service.createPatient(dto));
        assertEquals(400, ex.getStatusCode().value());
    }
}
