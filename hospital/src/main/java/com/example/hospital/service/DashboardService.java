package com.example.hospital.service;
import com.example.hospital.dto.*; import com.example.hospital.model.*; import com.example.hospital.repository.*;
import org.springframework.stereotype.Service;
import java.math.BigDecimal; import java.time.LocalDate; import java.util.*;
@Service
public class DashboardService {
 private final DepartmentRepository departments; private final DoctorRepository doctors; private final PatientRepository patients; private final AppointmentRepository appointments; private final PaymentRepository payments;
 public DashboardService(DepartmentRepository de,DoctorRepository d,PatientRepository p,AppointmentRepository a,PaymentRepository y){departments=de;doctors=d;patients=p;appointments=a;payments=y;}
 public DashboardSummary summary(){BigDecimal revenue=payments.findAll().stream().filter(p->p.getPaymentStatus()==PaymentStatus.PAID).map(Payment::getAmount).reduce(BigDecimal.ZERO,BigDecimal::add);long today=appointments.findByAppointmentDate(LocalDate.now()).size();long pendingAppointments=appointments.findAll().stream().filter(a->a.getStatus()==AppointmentStatus.BOOKED||a.getStatus()==AppointmentStatus.CONFIRMED).count();long pendingPayments=payments.findAll().stream().filter(p->p.getPaymentStatus()==PaymentStatus.PENDING).count();return new DashboardSummary(departments.count(),doctors.count(),patients.count(),today,pendingAppointments,pendingPayments,revenue);}
 public List<Map<String,Object>> revenue(){Map<String,Object> result=new LinkedHashMap<>(); result.put("paid",payments.findByPaymentStatus(PaymentStatus.PAID).stream().map(Payment::getAmount).reduce(BigDecimal.ZERO,BigDecimal::add));result.put("pending",payments.findByPaymentStatus(PaymentStatus.PENDING).stream().map(Payment::getAmount).reduce(BigDecimal.ZERO,BigDecimal::add));return List.of(result);}
 public List<com.example.hospital.dto.AppointmentResponse> today(){return appointments.findByAppointmentDate(LocalDate.now()).stream().map(a->new com.example.hospital.dto.AppointmentResponse(a.getAppointmentId(),a.getPatient().getPatientId(),a.getPatient().getPatientName(),a.getDoctor().getDoctorId(),a.getDoctor().getDoctorName(),a.getAppointmentDate(),a.getAppointmentTime(),a.getReason(),a.getStatus(),a.getCreatedAt())).toList();}
}
