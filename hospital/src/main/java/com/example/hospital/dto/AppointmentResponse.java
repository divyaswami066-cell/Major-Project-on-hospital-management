package com.example.hospital.dto;
import com.example.hospital.model.AppointmentStatus;
import java.time.*;
public record AppointmentResponse(Long appointmentId,Long patientId,String patientName,Long doctorId,String doctorName,LocalDate appointmentDate,LocalTime appointmentTime,String reason,AppointmentStatus status,LocalDateTime createdAt){}
