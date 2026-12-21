package com.example.hms.service;
import com.example.hms.dto.PatientDto;
import com.example.hms.entity.*;
import com.example.hms.repository.PatientRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.Locale;
@Service
public class PatientService {
    private final PatientRepository patients;
    public PatientService(PatientRepository patients) { this.patients=patients; }
    @Transactional public PatientDto createPatient(PatientDto dto) {
        Patient p=new Patient();updateFields(p,dto);return toDto(patients.save(p));
    }
    @Transactional(readOnly=true) public List<PatientDto> getAllPatients() { return patients.findByActiveTrueOrderByIdAsc().stream().map(this::toDto).toList(); }
    @Transactional(readOnly=true) public PatientDto getPatientById(Long id) { return toDto(find(id)); }
    @Transactional public PatientDto updatePatient(Long id,PatientDto dto) { Patient p=find(id);updateFields(p,dto);return toDto(patients.save(p)); }
    @Transactional public void deletePatient(Long id) { Patient p=find(id);p.setActive(false);patients.save(p); }
    private Patient find(Long id) { return patients.findByIdAndActiveTrue(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Patient not found")); }
    private void updateFields(Patient p,PatientDto dto) {
        Gender gender;
        try { gender=Gender.valueOf(dto.gender().trim().toUpperCase(Locale.ROOT)); }
        catch (IllegalArgumentException ex) { throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Gender must be MALE, FEMALE, or OTHER"); }
        p.setFullName(dto.name().trim());
        // This mini-project uses age in the API; an approximate DOB is stored in the existing entity.
        p.setDateOfBirth(LocalDate.now().minusYears(dto.age()));
        p.setGender(gender);p.setDisease(dto.disease());p.setAddress(dto.address());p.setPhoneNumber(dto.phoneNumber());
    }
    private PatientDto toDto(Patient p) {
        return new PatientDto(p.getId(),p.getFullName(),Period.between(p.getDateOfBirth(),LocalDate.now()).getYears(),p.getGender().name(),p.getDisease(),p.getAddress(),p.getPhoneNumber());
    }
}
