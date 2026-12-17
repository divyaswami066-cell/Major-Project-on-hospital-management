package com.example.hospital.repository;
import com.example.hospital.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface DoctorRepository extends JpaRepository<Doctor,Long>{
 List<Doctor> findByDepartmentDepartmentId(Long id);
 List<Doctor> findBySpecializationContainingIgnoreCase(String name);
 List<Doctor> findByAvailabilityStatus(AvailabilityStatus status);
 Optional<Doctor> findByEmailIgnoreCase(String email);
 Optional<Doctor> findByPhone(String phone);
}
