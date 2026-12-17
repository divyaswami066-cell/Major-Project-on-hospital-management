package com.example.hospital.model;
import jakarta.persistence.*;
@Entity @Table(name="user_accounts",uniqueConstraints=@UniqueConstraint(name="uk_username",columnNames="username"))
public class UserAccount {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="user_id") private Long userId;
 @Column(nullable=false,length=100) private String username;
 @Column(nullable=false,length=255) private String passwordHash;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private Role role;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="patient_id") private Patient patient;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="doctor_id") private Doctor doctor;
 @Column(nullable=false) private Boolean enabled=true;
 public Long getUserId(){return userId;} public void setUserId(Long v){userId=v;}
 public String getUsername(){return username;} public void setUsername(String v){username=v;}
 public String getPasswordHash(){return passwordHash;} public void setPasswordHash(String v){passwordHash=v;}
 public Role getRole(){return role;} public void setRole(Role v){role=v;}
 public Patient getPatient(){return patient;} public void setPatient(Patient v){patient=v;}
 public Doctor getDoctor(){return doctor;} public void setDoctor(Doctor v){doctor=v;}
 public Boolean getEnabled(){return enabled;} public void setEnabled(Boolean v){enabled=v;}
}
