package com.example.hospital.config;
import com.example.hospital.model.Department;
import com.example.hospital.model.DepartmentStatus;
import com.example.hospital.model.Doctor;
import com.example.hospital.model.AvailabilityStatus;
import com.example.hospital.model.Patient;
import com.example.hospital.model.Role;
import com.example.hospital.model.UserAccount;
import com.example.hospital.repository.*;
import org.springframework.boot.CommandLineRunner; import org.springframework.context.annotation.*; import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.math.BigDecimal; import java.time.*;
@Component @Profile({"!prod"})
public class DataInitializer implements CommandLineRunner {
 private final DepartmentRepository departments; private final DoctorRepository doctors; private final PatientRepository patients; private final UserAccountRepository users; private final PasswordEncoder encoder;
 public DataInitializer(DepartmentRepository d,DoctorRepository dr,PatientRepository p,UserAccountRepository u,PasswordEncoder e){departments=d;doctors=dr;patients=p;users=u;encoder=e;}
 @Override public void run(String... args){
  Doctor doctor=doctors.findAll().stream().findFirst().orElse(null);
  Patient patient=patients.findAll().stream().findFirst().orElse(null);
  createUser("admin","Admin@123",Role.ADMIN,null,null);createUser("reception","Reception@123",Role.RECEPTIONIST,null,null);createUser("doctor1","Doctor@123",Role.DOCTOR,null,doctor);createUser("patient1","Patient@123",Role.PATIENT,patient,null);
 }
 private void createUser(String name,String password,Role role,Patient patient,Doctor doctor){if(users.findByUsernameIgnoreCase(name).isEmpty()){UserAccount u=new UserAccount();u.setUsername(name);u.setPasswordHash(encoder.encode(password));u.setRole(role);u.setPatient(patient);u.setDoctor(doctor);u.setEnabled(true);users.save(u);}}
}
