package com.example.hospital.service;
import com.example.hospital.dto.AppointmentResponse;
import com.example.hospital.dto.Requests.AppointmentRequest;
import com.example.hospital.exception.*; import com.example.hospital.model.*; import com.example.hospital.repository.*;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
import java.time.*; import java.util.*;
@Service @Transactional
public class AppointmentService {
 private final AppointmentRepository appointments; private final PatientRepository patients; private final DoctorRepository doctors; private final MedicalRecordRepository records;
 public AppointmentService(AppointmentRepository a,PatientRepository p,DoctorRepository d,MedicalRecordRepository r){appointments=a;patients=p;doctors=d;records=r;}
 public AppointmentResponse create(AppointmentRequest r){
  Patient p=patients.findById(r.patientId()).orElseThrow(()->new ResourceNotFoundException("Patient not found"));
  Doctor d=doctors.findById(r.doctorId()).orElseThrow(()->new ResourceNotFoundException("Doctor not found"));
  validate(p,d,r.appointmentDate(),r.appointmentTime(),null,r.status());
  Appointment a=new Appointment();a.setPatient(p);a.setDoctor(d);a.setAppointmentDate(r.appointmentDate());a.setAppointmentTime(r.appointmentTime());a.setReason(r.reason());a.setStatus(r.status()==null?AppointmentStatus.BOOKED:r.status());a.setCreatedAt(LocalDateTime.now());
  return to(appointments.save(a));
 }
 @Transactional(readOnly=true) public List<AppointmentResponse> findAll(){return appointments.findAll().stream().map(this::to).toList();}
 @Transactional(readOnly=true) public AppointmentResponse findById(Long id){return to(findEntity(id));}
 public AppointmentResponse update(Long id,AppointmentRequest r){
  Appointment a=findEntity(id); if(a.getStatus()==AppointmentStatus.CANCELLED||a.getStatus()==AppointmentStatus.COMPLETED)throw new BusinessRuleException("Cancelled or completed appointments cannot be rescheduled");
  Doctor d=doctors.findById(r.doctorId()).orElseThrow(()->new ResourceNotFoundException("Doctor not found"));Patient p=patients.findById(r.patientId()).orElseThrow(()->new ResourceNotFoundException("Patient not found"));
  validate(p,d,r.appointmentDate(),r.appointmentTime(),id,r.status());
  a.setPatient(p);a.setDoctor(d);a.setAppointmentDate(r.appointmentDate());a.setAppointmentTime(r.appointmentTime());a.setReason(r.reason());
  if(r.status()!=null)a.setStatus(r.status()); return to(appointments.save(a));
 }
 public void delete(Long id){findEntity(id);appointments.deleteById(id);}
 @Transactional(readOnly=true) public List<AppointmentResponse> byPatient(Long id){return appointments.findByPatientPatientId(id).stream().map(this::to).toList();}
 @Transactional(readOnly=true) public List<AppointmentResponse> byDoctor(Long id){return appointments.findByDoctorDoctorId(id).stream().map(this::to).toList();}
 @Transactional(readOnly=true) public List<AppointmentResponse> byDate(LocalDate date){return appointments.findByAppointmentDate(date).stream().map(this::to).toList();}
 public AppointmentResponse status(Long id,AppointmentStatus status){Appointment a=findEntity(id);if(a.getStatus()==AppointmentStatus.CANCELLED&&status==AppointmentStatus.COMPLETED)throw new BusinessRuleException("A cancelled appointment cannot become completed");if(status==AppointmentStatus.COMPLETED&&records.findByAppointmentAppointmentId(id).isEmpty())throw new BusinessRuleException("An appointment cannot be completed without a medical record");a.setStatus(status);return to(appointments.save(a));}
 public Appointment findEntity(Long id){return appointments.findById(id).orElseThrow(()->new ResourceNotFoundException("Appointment not found")); }
 private void validate(Patient p,Doctor d,LocalDate date,LocalTime time,Long excludeId,AppointmentStatus status){
  if(date==null||time==null||date.isBefore(LocalDate.now()))throw new BusinessRuleException("Appointment date and time must be in the future");
  if(d.getAvailabilityStatus()!=AvailabilityStatus.AVAILABLE)throw new BusinessRuleException("Doctor is unavailable");
  if(d.getDepartment()==null||d.getDepartment().getDepartmentStatus()!=DepartmentStatus.ACTIVE)throw new BusinessRuleException("Doctor is not associated with an active department");
  appointments.findByDoctorDoctorIdAndAppointmentDateAndAppointmentTime(d.getDoctorId(),date,time).ifPresent(a->{if(excludeId==null||!a.getAppointmentId().equals(excludeId))throw new BusinessRuleException("Doctor already has an appointment at this date and time");});
 }
 private AppointmentResponse to(Appointment a){return new AppointmentResponse(a.getAppointmentId(),a.getPatient().getPatientId(),a.getPatient().getPatientName(),a.getDoctor().getDoctorId(),a.getDoctor().getDoctorName(),a.getAppointmentDate(),a.getAppointmentTime(),a.getReason(),a.getStatus(),a.getCreatedAt());}
}
