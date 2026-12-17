package com.example.hospital.dto;
import java.math.BigDecimal;
import java.time.*;
public record PaymentRequest(Long patientId,Long appointmentId,BigDecimal amount,String paymentMethod,String paymentStatus) {}
