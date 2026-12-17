package com.example.hospital.controller;
import com.example.hospital.dto.Requests.PatientRequest; import com.example.hospital.exception.BusinessRuleException; import com.example.hospital.model.Patient; import com.example.hospital.repository.UserAccountRepository; import com.example.hospital.service.PatientService;
import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.security.access.prepost.PreAuthorize; import org.springframework.security.core.Authentication; import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/patients")
public class PatientController{private final PatientService service;private final UserAccountRepository users;public PatientController(PatientService s,UserAccountRepository u){service=s;users=u;}
 @PostMapping @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST','PATIENT')") public ResponseEntity<Patient> create(@Valid @RequestBody PatientRequest r){return ResponseEntity.status(HttpStatus.CREATED).body(service.create(r));}
 @GetMapping @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST','DOCTOR')") public List<Patient> all(){return service.findAll();}
 @GetMapping("/{id}") @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST','DOCTOR','PATIENT')") public Patient one(@PathVariable Long id,Authentication a){checkOwn(id,a);return service.findById(id);}
 @PutMapping("/{id}") @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST','PATIENT')") public Patient update(@PathVariable Long id,@Valid @RequestBody PatientRequest r,Authentication a){checkOwn(id,a);return service.update(id,r);}
 @DeleteMapping("/{id}") @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST')") public ResponseEntity<Void> delete(@PathVariable Long id){service.delete(id);return ResponseEntity.noContent().build();}
 @GetMapping("/search") @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST','DOCTOR')") public List<Patient> search(@RequestParam String name){return service.search(name);}
 @GetMapping("/phone/{phone}") @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST','DOCTOR')") public Patient phone(@PathVariable String phone){return service.byPhone(phone);}
 private void checkOwn(Long id,Authentication a){var u=users.findByUsernameIgnoreCase(a.getName()).orElseThrow();if(u.getRole().name().equals("PATIENT")&&(u.getPatient()==null||!u.getPatient().getPatientId().equals(id)))throw new BusinessRuleException("You can only access your own profile");}
}
