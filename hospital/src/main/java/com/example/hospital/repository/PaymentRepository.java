package com.example.hospital.repository;
import com.example.hospital.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.math.BigDecimal; import java.util.*;
public interface PaymentRepository extends JpaRepository<Payment,Long>{
 List<Payment> findByPatientPatientId(Long id);
 List<Payment> findByPaymentStatus(PaymentStatus status);
 Optional<Payment> findByAppointmentAppointmentId(Long id);
}
