package com.example.hospital.dto;
import com.example.hospital.model.Role;
public record LoginResponse(String username, Role role, Long patientId, Long doctorId) {}
