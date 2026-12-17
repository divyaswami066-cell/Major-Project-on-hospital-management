package com.example.hospital.controller;
import com.example.hospital.dto.*; import com.example.hospital.service.DashboardService;
import org.springframework.security.access.prepost.PreAuthorize; import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api/dashboard")
public class DashboardController{private final DashboardService service;public DashboardController(DashboardService s){service=s;}
 @GetMapping("/summary") @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST','DOCTOR')") public DashboardSummary summary(){return service.summary();}
 @GetMapping("/revenue") @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST')") public List<Map<String,Object>> revenue(){return service.revenue();}
 @GetMapping("/today-appointments") @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST','DOCTOR')") public List<AppointmentResponse> today(){return service.today();}
}
