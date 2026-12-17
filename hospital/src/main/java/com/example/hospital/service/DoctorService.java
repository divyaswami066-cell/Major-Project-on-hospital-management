package com.example.hospital.service;
import com.example.hospital.dto.Requests.DoctorRequest; import com.example.hospital.exception.*; import com.example.hospital.model.*;
import com.example.hospital.repository.*;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service @Transactional
public class DoctorService {
 private final DoctorRepository repo; private final DepartmentRepository departments;
 public DoctorService(DoctorRepository repo,DepartmentRepository departments){this.repo=repo;this.departments=departments;}
 public Doctor create(DoctorRequest r){if(repo.findByEmailIgnoreCase(r.email()).isPresent())throw new BusinessRuleException("Doctor email already exists");Department d=departments.findById(r.departmentId()).orElseThrow(()->new ResourceNotFoundException("Department not found"));Doctor x=new Doctor();apply(x,r,d);return repo.save(x);}
 @Transactional(readOnly=true) public List<Doctor> findAll(){return repo.findAll();}
 @Transactional(readOnly=true) public Doctor findById(Long id){return repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Doctor not found")); }
 public Doctor update(Long id,DoctorRequest r){Doctor x=findById(id);Department d=departments.findById(r.departmentId()).orElseThrow(()->new ResourceNotFoundException("Department not found"));repo.findByEmailIgnoreCase(r.email()).ifPresent(existing->{if(!existing.getDoctorId().equals(id))throw new BusinessRuleException("Doctor email already exists");});repo.findByPhone(r.phone()).ifPresent(existing->{if(!existing.getDoctorId().equals(id))throw new BusinessRuleException("Doctor phone already exists");});apply(x,r,d);return repo.save(x);}
 public void delete(Long id){findById(id);repo.deleteById(id);}
 @Transactional(readOnly=true) public List<Doctor> byDepartment(Long id){return repo.findByDepartmentDepartmentId(id);}
 @Transactional(readOnly=true) public List<Doctor> bySpecialization(String s){return repo.findBySpecializationContainingIgnoreCase(s);}
 @Transactional(readOnly=true) public List<Doctor> available(){return repo.findByAvailabilityStatus(AvailabilityStatus.AVAILABLE);}
 private void apply(Doctor x,DoctorRequest r,Department d){x.setDoctorName(r.doctorName());x.setEmail(r.email());x.setPhone(r.phone());x.setSpecialization(r.specialization());x.setQualification(r.qualification());x.setConsultationFee(r.consultationFee());x.setDepartment(d);x.setAvailabilityStatus(r.availabilityStatus());}
}
