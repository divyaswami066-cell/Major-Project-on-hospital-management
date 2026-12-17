package com.example.hospital.model;
import jakarta.persistence.*;
import java.time.*;
@Entity @Table(name="appointments",
 uniqueConstraints=@UniqueConstraint(name="uk_doctor_slot",columnNames={"doctor_id","appointment_date","appointment_time"}),
 indexes=@Index(name="ix_appointment_status",columnList="status"))
public class Appointment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="appointment_id") private Long appointmentId;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="patient_id",nullable=false) private Patient patient;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="doctor_id",nullable=false) private Doctor doctor;
 @Column(name="appointment_date",nullable=false) private LocalDate appointmentDate;
 @Column(name="appointment_time",nullable=false) private LocalTime appointmentTime;
 @Column(columnDefinition="TEXT") private String reason;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=30) private AppointmentStatus status=AppointmentStatus.BOOKED;
 @Column(name="created_at",nullable=false) private LocalDateTime createdAt=LocalDateTime.now();
 public Long getAppointmentId(){return appointmentId;} public void setAppointmentId(Long v){appointmentId=v;}
 public Patient getPatient(){return patient;} public void setPatient(Patient v){patient=v;}
 public Doctor getDoctor(){return doctor;} public void setDoctor(Doctor v){doctor=v;}
 public LocalDate getAppointmentDate(){return appointmentDate;} public void setAppointmentDate(LocalDate v){appointmentDate=v;}
 public LocalTime getAppointmentTime(){return appointmentTime;} public void setAppointmentTime(LocalTime v){appointmentTime=v;}
 public String getReason(){return reason;} public void setReason(String v){reason=v;}
 public AppointmentStatus getStatus(){return status;} public void setStatus(AppointmentStatus v){status=v;}
 public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){createdAt=v;}
}
