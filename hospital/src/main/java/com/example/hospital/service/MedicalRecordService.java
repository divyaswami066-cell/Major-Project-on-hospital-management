package com.example.hospital.service;
import com.example.hospital.dto.Requests.MedicalRecordRequest; import com.example.hospital.exception.*; import com.example.hospital.model.*; import com.example.hospital.repository.*;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service @Transactional
public class MedicalRecordService {
 private final MedicalRecordRepository records; private final AppointmentRepository appointments; private final PatientRepository patients; private final DoctorRepository doctors;
 public MedicalRecordService(MedicalRecordRepository r,AppointmentRepository a,PatientRepository p,DoctorRepository d){records=r;appointments=a;patients=p;doctors=d;}
 public MedicalRecord create(MedicalRecordRequest rq){
  Appointment a=appointments.findById(rq.appointmentId()).orElseThrow(()->new ResourceNotFoundException("Appointment not found"));
  if(!a.getPatient().getPatientId().equals(rq.patientId())||!a.getDoctor().getDoctorId().equals(rq.doctorId()))throw new BusinessRuleException("Record details do not match the appointment");
  if(records.findByAppointmentAppointmentId(rq.appointmentId()).isPresent())throw new BusinessRuleException("A medical record already exists for this appointment");
  MedicalRecord r=new MedicalRecord();r.setPatient(patients.findById(rq.patientId()).orElseThrow());r.setDoctor(doctors.findById(rq.doctorId()).orElseThrow());r.setAppointment(a);r.setSymptoms(rq.symptoms());r.setDiagnosis(rq.diagnosis());r.setPrescription(rq.prescription());r.setNotes(rq.notes());r.setRecordDate(java.time.LocalDateTime.now());return records.save(r);
 }
 @Transactional(readOnly=true) public List<MedicalRecord> findAll(){return records.findAll();}
 @Transactional(readOnly=true) public MedicalRecord findById(Long id){return records.findById(id).orElseThrow(()->new ResourceNotFoundException("Medical record not found")); }
 public MedicalRecord update(Long id,MedicalRecordRequest rq){MedicalRecord r=findById(id);r.setSymptoms(rq.symptoms());r.setDiagnosis(rq.diagnosis());r.setPrescription(rq.prescription());r.setNotes(rq.notes());return records.save(r);}
 public void delete(Long id){findById(id);records.deleteById(id);}
 @Transactional(readOnly=true) public List<MedicalRecord> byPatient(Long id){return records.findByPatientPatientId(id);}
 @Transactional(readOnly=true) public List<MedicalRecord> byDoctor(Long id){return records.findByDoctorDoctorId(id);}
}
