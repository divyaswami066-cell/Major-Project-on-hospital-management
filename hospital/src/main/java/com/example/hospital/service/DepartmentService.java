package com.example.hospital.service;
import com.example.hospital.dto.Requests.DepartmentRequest;
import com.example.hospital.exception.*; import com.example.hospital.model.Department;
import com.example.hospital.repository.DepartmentRepository;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service @Transactional
public class DepartmentService {
 private final DepartmentRepository repository;
 public DepartmentService(DepartmentRepository repository){this.repository=repository;}
 public Department create(DepartmentRequest r){if(repository.findByDepartmentNameIgnoreCase(r.departmentName()).isPresent()) throw new BusinessRuleException("Department name already exists");Department d=new Department();apply(d,r);return repository.save(d);}
 @Transactional(readOnly=true) public List<Department> findAll(){return repository.findAll();}
 @Transactional(readOnly=true) public Department findById(Long id){return repository.findById(id).orElseThrow(()->new ResourceNotFoundException("Department not found")); }
 public Department update(Long id,DepartmentRequest r){Department d=findById(id);repository.findByDepartmentNameIgnoreCase(r.departmentName()).ifPresent(x->{if(!x.getDepartmentId().equals(id))throw new BusinessRuleException("Department name already exists");});apply(d,r);return repository.save(d);}
 public void delete(Long id){findById(id);repository.deleteById(id);}
 private void apply(Department d,DepartmentRequest r){d.setDepartmentName(r.departmentName().trim());d.setDescription(r.description());d.setFloorNumber(r.floorNumber());d.setDepartmentStatus(r.departmentStatus()==null?com.example.hospital.model.DepartmentStatus.ACTIVE:r.departmentStatus());}
}
