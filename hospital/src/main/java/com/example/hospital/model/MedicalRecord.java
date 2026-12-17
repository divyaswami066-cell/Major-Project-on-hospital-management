package com.example.hospital.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="medical_records",uniqueConstraints=@UniqueConstraint(name="uk_record_appointment",columnNames="appointment_id"))
public class MedicalRecord {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="record_id") private Long recordId;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="patient_id",nullable=false) private Patient patient;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="doctor_id",nullable=false) private Doctor doctor;
 @OneToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="appointment_id",nullable=false) private Appointment appointment;
 @Column(columnDefinition="TEXT") private String symptoms;
 @Column(columnDefinition="TEXT") private String diagnosis;
 @Column(columnDefinition="TEXT") private String prescription;
 @Column(columnDefinition="TEXT") private String notes;
 @Column(name="record_date",nullable=false) private LocalDateTime recordDate=LocalDateTime.now();
 public Long getRecordId(){return recordId;} public void setRecordId(Long v){recordId=v;}
 public Patient getPatient(){return patient;} public void setPatient(Patient v){patient=v;}
 public Doctor getDoctor(){return doctor;} public void setDoctor(Doctor v){doctor=v;}
 public Appointment getAppointment(){return appointment;} public void setAppointment(Appointment v){appointment=v;}
 public String getSymptoms(){return symptoms;} public void setSymptoms(String v){symptoms=v;}
 public String getDiagnosis(){return diagnosis;} public void setDiagnosis(String v){diagnosis=v;}
 public String getPrescription(){return prescription;} public void setPrescription(String v){prescription=v;}
 public String getNotes(){return notes;} public void setNotes(String v){notes=v;}
 public LocalDateTime getRecordDate(){return recordDate;} public void setRecordDate(LocalDateTime v){recordDate=v;}
}
