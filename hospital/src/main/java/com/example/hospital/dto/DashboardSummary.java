package com.example.hospital.dto;
import java.math.BigDecimal;
public record DashboardSummary(long totalDepartments,long totalDoctors,long totalPatients,long todayAppointments,long pendingAppointments,long pendingPayments,BigDecimal collectedRevenue) {}
