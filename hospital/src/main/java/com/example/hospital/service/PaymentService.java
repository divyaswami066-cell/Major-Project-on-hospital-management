package com.example.hospital.service;
import com.example.hospital.dto.Requests.PaymentRequest; import com.example.hospital.exception.*; import com.example.hospital.model.*; import com.example.hospital.repository.*;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service @Transactional
public class PaymentService {
 private final PaymentRepository payments; private final AppointmentRepository appointments; private final PatientRepository patients;
 public PaymentService(PaymentRepository p,AppointmentRepository a,PatientRepository t){payments=p;appointments=a;patients=t;}
 public Payment create(PaymentRequest r){
  Appointment a=appointments.findById(r.appointmentId()).orElseThrow(()->new ResourceNotFoundException("Appointment not found"));
  if(!a.getPatient().getPatientId().equals(r.patientId()))throw new BusinessRuleException("Payment patient does not match appointment");
  if(r.amount().compareTo(a.getDoctor().getConsultationFee())!=0)throw new BusinessRuleException("Payment amount must match the consultation fee");
  if(payments.findByAppointmentAppointmentId(r.appointmentId()).isPresent())throw new BusinessRuleException("Payment already exists for this appointment");
  Payment p=new Payment();p.setPatient(patients.findById(r.patientId()).orElseThrow());p.setAppointment(a);p.setAmount(r.amount());p.setPaymentMethod(r.paymentMethod());p.setPaymentStatus(r.paymentStatus());p.setTransactionDate(java.time.LocalDateTime.now());return payments.save(p);
 }
 @Transactional(readOnly=true) public List<Payment> findAll(){return payments.findAll();}
 @Transactional(readOnly=true) public Payment findById(Long id){return payments.findById(id).orElseThrow(()->new ResourceNotFoundException("Payment not found")); }
 public Payment update(Long id,PaymentRequest r){Payment p=findById(id);if(!p.getPatient().getPatientId().equals(r.patientId()))throw new BusinessRuleException("Payment patient does not match the existing payment");if(!p.getAppointment().getAppointmentId().equals(r.appointmentId()))throw new BusinessRuleException("Payment appointment does not match the existing payment");if(r.amount().compareTo(p.getAppointment().getDoctor().getConsultationFee())!=0)throw new BusinessRuleException("Payment amount must match the consultation fee");p.setAmount(r.amount());p.setPaymentMethod(r.paymentMethod());p.setPaymentStatus(r.paymentStatus());return payments.save(p);}
 public void delete(Long id){findById(id);payments.deleteById(id);}
 @Transactional(readOnly=true) public List<Payment> byPatient(Long id){return payments.findByPatientPatientId(id);}
 @Transactional(readOnly=true) public List<Payment> byStatus(PaymentStatus s){return payments.findByPaymentStatus(s);}
 @Transactional(readOnly=true) public Payment byAppointment(Long id){return payments.findByAppointmentAppointmentId(id).orElseThrow(()->new ResourceNotFoundException("Payment not found")); }
}
