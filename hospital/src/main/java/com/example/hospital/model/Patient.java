package com.example.hospital.model;
import jakarta.persistence.*;
import java.time.*;
@Entity @Table(name="patients",uniqueConstraints={@UniqueConstraint(name="uk_patient_email",columnNames="email"),@UniqueConstraint(name="uk_patient_phone",columnNames="phone")})
public class Patient {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="patient_id") private Long patientId;
 @Column(name="patient_name",nullable=false,length=100) private String patientName;
 @Column(nullable=false,length=100) private String email;
 @Column(nullable=false,length=15) private String phone;
 @Column(name="date_of_birth",nullable=false) private LocalDate dateOfBirth;
 @Column(nullable=false,length=20) private String gender;
 @Column(name="blood_group",length=5) private String bloodGroup;
 @Column(length=255) private String address;
 @Column(name="registered_at",nullable=false) private LocalDateTime registeredAt=LocalDateTime.now();
 public Long getPatientId(){return patientId;} public void setPatientId(Long v){patientId=v;}
 public String getPatientName(){return patientName;} public void setPatientName(String v){patientName=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
 public LocalDate getDateOfBirth(){return dateOfBirth;} public void setDateOfBirth(LocalDate v){dateOfBirth=v;}
 public String getGender(){return gender;} public void setGender(String v){gender=v;}
 public String getBloodGroup(){return bloodGroup;} public void setBloodGroup(String v){bloodGroup=v;}
 public String getAddress(){return address;} public void setAddress(String v){address=v;}
 public LocalDateTime getRegisteredAt(){return registeredAt;} public void setRegisteredAt(LocalDateTime v){registeredAt=v;}
}
