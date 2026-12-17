package com.example.hospital.controller;
import com.example.hospital.dto.Requests.PaymentRequest; import com.example.hospital.exception.BusinessRuleException; import com.example.hospital.model.*; import com.example.hospital.repository.UserAccountRepository; import com.example.hospital.service.PaymentService;
import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.security.access.prepost.PreAuthorize; import org.springframework.security.core.Authentication; import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/payments")
public class PaymentController{private final PaymentService service;private final UserAccountRepository users;public PaymentController(PaymentService s,UserAccountRepository u){service=s;users=u;}
 @PostMapping @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST')") public ResponseEntity<Payment> create(@Valid @RequestBody PaymentRequest r){return ResponseEntity.status(HttpStatus.CREATED).body(service.create(r));}
 @GetMapping @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST')") public List<Payment> all(){return service.findAll();}
 @GetMapping("/{id}") @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST','PATIENT')") public Payment one(@PathVariable Long id,Authentication a){Payment p=service.findById(id);checkPatient(p.getPatient().getPatientId(),a);return p;}
 @PutMapping("/{id}") @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST')") public Payment update(@PathVariable Long id,@Valid @RequestBody PaymentRequest r){return service.update(id,r);}
 @DeleteMapping("/{id}") @PreAuthorize("hasRole('ADMIN')") public ResponseEntity<Void> delete(@PathVariable Long id){service.delete(id);return ResponseEntity.noContent().build();}
 @GetMapping("/patient/{id}") @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST','PATIENT')") public List<Payment> byPatient(@PathVariable Long id,Authentication a){checkPatient(id,a);return service.byPatient(id);}
 @GetMapping("/status/{status}") @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST')") public List<Payment> byStatus(@PathVariable PaymentStatus status){return service.byStatus(status);}
 @GetMapping("/appointment/{id}") @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST','PATIENT','DOCTOR')") public Payment byAppointment(@PathVariable Long id){return service.byAppointment(id);}
 private void checkPatient(Long id,Authentication a){var u=users.findByUsernameIgnoreCase(a.getName()).orElseThrow();if(u.getRole()==Role.PATIENT&&(u.getPatient()==null||!u.getPatient().getPatientId().equals(id)))throw new BusinessRuleException("You can only access your own payments");}
}
