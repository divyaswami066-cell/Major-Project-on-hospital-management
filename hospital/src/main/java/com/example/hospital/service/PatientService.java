package com.example.hospital.service;
import com.example.hospital.dto.Requests.PatientRequest; import com.example.hospital.exception.*; import com.example.hospital.model.Patient;
import com.example.hospital.repository.PatientRepository;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service @Transactional
public class PatientService {
 private final PatientRepository repo; public PatientService(PatientRepository repo){this.repo=repo;}
 public Patient create(PatientRequest r){if(repo.findByEmailIgnoreCase(r.email()).isPresent())throw new BusinessRuleException("Patient email already exists");if(repo.findByPhone(r.phone()).isPresent())throw new BusinessRuleException("Patient phone already exists");Patient p=new Patient();apply(p,r);return repo.save(p);}
 @Transactional(readOnly=true) public List<Patient> findAll(){return repo.findAll();}
 @Transactional(readOnly=true) public Patient findById(Long id){return repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Patient not found")); }
 public Patient update(Long id,PatientRequest r){Patient p=findById(id);repo.findByEmailIgnoreCase(r.email()).ifPresent(existing->{if(!existing.getPatientId().equals(id))throw new BusinessRuleException("Patient email already exists");});repo.findByPhone(r.phone()).ifPresent(existing->{if(!existing.getPatientId().equals(id))throw new BusinessRuleException("Patient phone already exists");});apply(p,r);return repo.save(p);}
 public void delete(Long id){findById(id);repo.deleteById(id);}
 @Transactional(readOnly=true) public List<Patient> search(String name){return repo.findByPatientNameContainingIgnoreCase(name);}
 @Transactional(readOnly=true) public Patient byPhone(String phone){return repo.findByPhone(phone).orElseThrow(()->new ResourceNotFoundException("Patient not found")); }
 private void apply(Patient p,PatientRequest r){p.setPatientName(r.patientName());p.setEmail(r.email());p.setPhone(r.phone());p.setDateOfBirth(r.dateOfBirth());p.setGender(r.gender());p.setBloodGroup(r.bloodGroup());p.setAddress(r.address());}
}
