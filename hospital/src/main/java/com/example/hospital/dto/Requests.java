package com.example.hospital.dto;
import com.example.hospital.model.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal; import java.time.*;
public class Requests {
 public record DepartmentRequest(@NotBlank @Size(max=100) String departmentName,String description,Integer floorNumber,DepartmentStatus departmentStatus){}
 public record DoctorRequest(@NotBlank @Size(max=100) String doctorName,@Email @NotBlank String email,@NotBlank @Size(max=15) String phone,@NotBlank String specialization,@NotBlank String qualification,@DecimalMin("0.01") BigDecimal consultationFee,@NotNull Long departmentId,@NotNull AvailabilityStatus availabilityStatus){}
 public record PatientRequest(@NotBlank @Size(max=100) String patientName,@Email @NotBlank String email,@NotBlank @Size(max=15) String phone,@NotNull LocalDate dateOfBirth,@NotBlank String gender,@Size(max=5) String bloodGroup,@Size(max=255) String address){}
 public record AppointmentRequest(@NotNull Long patientId,@NotNull Long doctorId,@NotNull LocalDate appointmentDate,@NotNull LocalTime appointmentTime,@Size(max=2000) String reason,AppointmentStatus status){}
 public record MedicalRecordRequest(@NotNull Long patientId,@NotNull Long doctorId,@NotNull Long appointmentId,@Size(max=4000) String symptoms,@Size(max=4000) String diagnosis,@Size(max=4000) String prescription,@Size(max=4000) String notes){}
 public record PaymentRequest(@NotNull Long patientId,@NotNull Long appointmentId,@NotNull BigDecimal amount,@NotNull PaymentMethod paymentMethod,@NotNull PaymentStatus paymentStatus){}
 public record LoginRequest(@NotBlank String username,@NotBlank String password){}
}
