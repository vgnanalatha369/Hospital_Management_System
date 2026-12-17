package com.example.hospital.dto;
import java.math.BigDecimal;
import java.time.*;
public record DoctorRequest(String doctorName,String email,String phone,String specialization,String qualification,BigDecimal consultationFee,Long departmentId,String availabilityStatus) {}
