package com.example.hospital.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity @Table(name="doctors", uniqueConstraints={@UniqueConstraint(name="uk_doctor_email",columnNames="email"),@UniqueConstraint(name="uk_doctor_phone",columnNames="phone")})
public class Doctor {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="doctor_id") private Long doctorId;
 @Column(name="doctor_name",nullable=false,length=100) private String doctorName;
 @Column(nullable=false,length=100) private String email;
 @Column(nullable=false,length=15) private String phone;
 @Column(nullable=false,length=100) private String specialization;
 @Column(nullable=false,length=100) private String qualification;
 @Column(name="consultation_fee",nullable=false,precision=10,scale=2) private BigDecimal consultationFee;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="department_id",nullable=false) private Department department;
 @Enumerated(EnumType.STRING) @Column(name="availability_status",nullable=false,length=20) private AvailabilityStatus availabilityStatus=AvailabilityStatus.AVAILABLE;
 public Long getDoctorId(){return doctorId;} public void setDoctorId(Long v){doctorId=v;}
 public String getDoctorName(){return doctorName;} public void setDoctorName(String v){doctorName=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
 public String getSpecialization(){return specialization;} public void setSpecialization(String v){specialization=v;}
 public String getQualification(){return qualification;} public void setQualification(String v){qualification=v;}
 public BigDecimal getConsultationFee(){return consultationFee;} public void setConsultationFee(BigDecimal v){consultationFee=v;}
 public Department getDepartment(){return department;} public void setDepartment(Department v){department=v;}
 public AvailabilityStatus getAvailabilityStatus(){return availabilityStatus;} public void setAvailabilityStatus(AvailabilityStatus v){availabilityStatus=v;}
}
