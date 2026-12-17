package com.example.hospital;
import com.example.hospital.dto.Requests.AppointmentRequest;
import com.example.hospital.exception.BusinessRuleException;
import com.example.hospital.model.*;
import com.example.hospital.repository.*;
import com.example.hospital.service.AppointmentService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;
@ExtendWith(MockitoExtension.class)
class AppointmentServiceTest {
 @Mock AppointmentRepository appointments; @Mock PatientRepository patients; @Mock DoctorRepository doctors; @Mock MedicalRecordRepository records;
 @Test void rejectsPastAppointmentDate(){
  AppointmentService service=new AppointmentService(appointments,patients,doctors,records);
  Patient p=new Patient();p.setPatientId(1L);
  Doctor d=new Doctor();d.setDoctorId(1L);d.setAvailabilityStatus(AvailabilityStatus.AVAILABLE);Department dep=new Department();dep.setDepartmentStatus(DepartmentStatus.ACTIVE);d.setDepartment(dep);
  when(patients.findById(1L)).thenReturn(java.util.Optional.of(p));when(doctors.findById(1L)).thenReturn(java.util.Optional.of(d));
  AppointmentRequest r=new AppointmentRequest(1L,1L,LocalDate.now().minusDays(1),LocalTime.of(10,0),"test",AppointmentStatus.BOOKED);
  assertThrows(BusinessRuleException.class,()->service.create(r));
 }
 @Test void rejectsUnavailableDoctor(){
  AppointmentService service=new AppointmentService(appointments,patients,doctors,records);
  Patient p=new Patient();p.setPatientId(1L);Doctor d=new Doctor();d.setDoctorId(1L);d.setAvailabilityStatus(AvailabilityStatus.UNAVAILABLE);Department dep=new Department();dep.setDepartmentStatus(DepartmentStatus.ACTIVE);d.setDepartment(dep);
  when(patients.findById(1L)).thenReturn(java.util.Optional.of(p));when(doctors.findById(1L)).thenReturn(java.util.Optional.of(d));
  AppointmentRequest r=new AppointmentRequest(1L,1L,LocalDate.now().plusDays(1),LocalTime.of(10,0),"test",AppointmentStatus.BOOKED);
  assertThrows(BusinessRuleException.class,()->service.create(r));
 }
}
