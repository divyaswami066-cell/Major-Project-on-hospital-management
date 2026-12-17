package com.example.hospital.controller;
import com.example.hospital.dto.Requests.DepartmentRequest; import com.example.hospital.model.Department; import com.example.hospital.service.DepartmentService;
import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.security.access.prepost.PreAuthorize; import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/departments")
public class DepartmentController{private final DepartmentService service;public DepartmentController(DepartmentService s){service=s;}
 @PostMapping @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST')") public ResponseEntity<Department> create(@Valid @RequestBody DepartmentRequest r){return ResponseEntity.status(HttpStatus.CREATED).body(service.create(r));}
 @GetMapping @PreAuthorize("isAuthenticated()") public List<Department> all(){return service.findAll();}
 @GetMapping("/{id}") @PreAuthorize("isAuthenticated()") public Department one(@PathVariable Long id){return service.findById(id);}
 @PutMapping("/{id}") @PreAuthorize("hasRole('ADMIN')") public Department update(@PathVariable Long id,@Valid @RequestBody DepartmentRequest r){return service.update(id,r);}
 @DeleteMapping("/{id}") @PreAuthorize("hasRole('ADMIN')") public ResponseEntity<Void> delete(@PathVariable Long id){service.delete(id);return ResponseEntity.noContent().build();}
}
