package com.example.hospital.controller;
import com.example.hospital.dto.*; import com.example.hospital.dto.Requests.AppointmentRequest; import com.example.hospital.exception.BusinessRuleException; import com.example.hospital.model.*; import com.example.hospital.repository.UserAccountRepository; import com.example.hospital.service.AppointmentService;
import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.security.access.prepost.PreAuthorize; import org.springframework.security.core.Authentication; import org.springframework.web.bind.annotation.*;
import java.time.LocalDate; import java.util.List;
@RestController @RequestMapping("/api/appointments")
public class AppointmentController{private final AppointmentService service;private final UserAccountRepository users;public AppointmentController(AppointmentService s,UserAccountRepository u){service=s;users=u;}
 @PostMapping @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST','PATIENT')") public ResponseEntity<AppointmentResponse> create(@Valid @RequestBody AppointmentRequest r,Authentication a){checkPatient(r.patientId(),a);return ResponseEntity.status(HttpStatus.CREATED).body(service.create(r));}
 @GetMapping @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST','DOCTOR')") public List<AppointmentResponse> all(Authentication a){if(a.getAuthorities().stream().anyMatch(x->x.getAuthority().equals("ROLE_DOCTOR"))){var u=users.findByUsernameIgnoreCase(a.getName()).orElseThrow();if(u.getDoctor()==null)throw new BusinessRuleException("Doctor profile not linked");return service.byDoctor(u.getDoctor().getDoctorId());}return service.findAll();}
 @GetMapping("/{id}") @PreAuthorize("isAuthenticated()") public AppointmentResponse one(@PathVariable Long id,Authentication a){var r=service.findById(id);checkAppointment(r.patientId(),r.doctorId(),a);return r;}
 @PutMapping("/{id}") @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST','PATIENT')") public AppointmentResponse update(@PathVariable Long id,@Valid @RequestBody AppointmentRequest r,Authentication a){checkPatient(r.patientId(),a);return service.update(id,r);}
 @DeleteMapping("/{id}") @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST','PATIENT')") public ResponseEntity<Void> delete(@PathVariable Long id,Authentication a){var r=service.findById(id);checkPatient(r.patientId(),a);service.delete(id);return ResponseEntity.noContent().build();}
 @GetMapping("/patient/{id}") @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST','DOCTOR','PATIENT')") public List<AppointmentResponse> byPatient(@PathVariable Long id,Authentication a){checkPatient(id,a);return service.byPatient(id);}
 @GetMapping("/doctor/{id}") @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST','DOCTOR')") public List<AppointmentResponse> byDoctor(@PathVariable Long id,Authentication a){checkDoctor(id,a);return service.byDoctor(id);}
 @GetMapping("/date/{date}") @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST','DOCTOR')") public List<AppointmentResponse> byDate(@PathVariable LocalDate date){return service.byDate(date);}
 @PutMapping("/{id}/status/{status}") @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST','DOCTOR','PATIENT')") public AppointmentResponse status(@PathVariable Long id,@PathVariable AppointmentStatus status,Authentication a){
  AppointmentResponse existing=service.findById(id);checkPatient(existing.patientId(),a);checkDoctor(existing.doctorId(),a);var u=users.findByUsernameIgnoreCase(a.getName()).orElseThrow();
  if(u.getRole()==Role.PATIENT&&status!=AppointmentStatus.CANCELLED)throw new BusinessRuleException("Patients may only cancel appointments");
  if(u.getRole()==Role.DOCTOR&&status!=AppointmentStatus.CONFIRMED&&status!=AppointmentStatus.COMPLETED&&status!=AppointmentStatus.CANCELLED)throw new BusinessRuleException("Invalid doctor status update");
  return service.status(id,status);
 }
 private void checkPatient(Long id,Authentication a){var u=users.findByUsernameIgnoreCase(a.getName()).orElseThrow();if(u.getRole()==Role.PATIENT&&(u.getPatient()==null||!u.getPatient().getPatientId().equals(id)))throw new BusinessRuleException("You can only access your own appointments");}
 private void checkDoctor(Long id,Authentication a){var u=users.findByUsernameIgnoreCase(a.getName()).orElseThrow();if(u.getRole()==Role.DOCTOR&&(u.getDoctor()==null||!u.getDoctor().getDoctorId().equals(id)))throw new BusinessRuleException("You can only access your own appointments");}
 private void checkAppointment(Long patientId,Long doctorId,Authentication a){checkPatient(patientId,a);checkDoctor(doctorId,a);}
}
