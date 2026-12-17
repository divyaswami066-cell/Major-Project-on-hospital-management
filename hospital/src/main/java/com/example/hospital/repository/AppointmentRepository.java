package com.example.hospital.repository;
import com.example.hospital.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.*; import java.util.*;
public interface AppointmentRepository extends JpaRepository<Appointment,Long>{
 List<Appointment> findByPatientPatientId(Long id);
 List<Appointment> findByDoctorDoctorId(Long id);
 List<Appointment> findByAppointmentDate(LocalDate date);
 Optional<Appointment> findByDoctorDoctorIdAndAppointmentDateAndAppointmentTime(Long id,LocalDate date,LocalTime time);
 List<Appointment> findByAppointmentDateAndStatusNot(LocalDate date,AppointmentStatus status);
}
