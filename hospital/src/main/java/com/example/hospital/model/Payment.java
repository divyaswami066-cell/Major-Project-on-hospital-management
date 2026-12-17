package com.example.hospital.model;
import jakarta.persistence.*;
import java.math.BigDecimal; import java.time.LocalDateTime;
@Entity @Table(name="payments",uniqueConstraints=@UniqueConstraint(name="uk_payment_appointment",columnNames="appointment_id"))
public class Payment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="payment_id") private Long paymentId;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="patient_id",nullable=false) private Patient patient;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="appointment_id",nullable=false) private Appointment appointment;
 @Column(nullable=false,precision=10,scale=2) private BigDecimal amount;
 @Enumerated(EnumType.STRING) @Column(name="payment_method",nullable=false,length=30) private PaymentMethod paymentMethod;
 @Enumerated(EnumType.STRING) @Column(name="payment_status",nullable=false,length=30) private PaymentStatus paymentStatus;
 @Column(name="transaction_date",nullable=false) private LocalDateTime transactionDate=LocalDateTime.now();
 public Long getPaymentId(){return paymentId;} public void setPaymentId(Long v){paymentId=v;}
 public Patient getPatient(){return patient;} public void setPatient(Patient v){patient=v;}
 public Appointment getAppointment(){return appointment;} public void setAppointment(Appointment v){appointment=v;}
 public BigDecimal getAmount(){return amount;} public void setAmount(BigDecimal v){amount=v;}
 public PaymentMethod getPaymentMethod(){return paymentMethod;} public void setPaymentMethod(PaymentMethod v){paymentMethod=v;}
 public PaymentStatus getPaymentStatus(){return paymentStatus;} public void setPaymentStatus(PaymentStatus v){paymentStatus=v;}
 public LocalDateTime getTransactionDate(){return transactionDate;} public void setTransactionDate(LocalDateTime v){transactionDate=v;}
}
