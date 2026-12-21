package com.example.hms.repository;
import com.example.hms.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
public interface PatientRepository extends JpaRepository<Patient, Long> {
    List<Patient> findByActiveTrueOrderByIdAsc();
    Optional<Patient> findByIdAndActiveTrue(Long id);
}
