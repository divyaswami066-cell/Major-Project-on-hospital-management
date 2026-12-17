package com.example.hospital.controller;
import com.example.hospital.dto.Requests.DoctorRequest; import com.example.hospital.model.Doctor; import com.example.hospital.service.DoctorService;
import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.security.access.prepost.PreAuthorize; import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/doctors")
public class DoctorController{private final DoctorService service;public DoctorController(DoctorService s){service=s;}
 @PostMapping @PreAuthorize("hasRole('ADMIN')") public ResponseEntity<Doctor> create(@Valid @RequestBody DoctorRequest r){return ResponseEntity.status(HttpStatus.CREATED).body(service.create(r));}
 @GetMapping @PreAuthorize("isAuthenticated()") public List<Doctor> all(){return service.findAll();}
 @GetMapping("/{id}") @PreAuthorize("isAuthenticated()") public Doctor one(@PathVariable Long id){return service.findById(id);}
 @PutMapping("/{id}") @PreAuthorize("hasRole('ADMIN')") public Doctor update(@PathVariable Long id,@Valid @RequestBody DoctorRequest r){return service.update(id,r);}
 @DeleteMapping("/{id}") @PreAuthorize("hasRole('ADMIN')") public ResponseEntity<Void> delete(@PathVariable Long id){service.delete(id);return ResponseEntity.noContent().build();}
 @GetMapping("/department/{id}") @PreAuthorize("isAuthenticated()") public List<Doctor> department(@PathVariable Long id){return service.byDepartment(id);}
 @GetMapping("/specialization/{name}") @PreAuthorize("isAuthenticated()") public List<Doctor> specialization(@PathVariable String name){return service.bySpecialization(name);}
 @GetMapping("/available") @PreAuthorize("isAuthenticated()") public List<Doctor> available(){return service.available();}
}
