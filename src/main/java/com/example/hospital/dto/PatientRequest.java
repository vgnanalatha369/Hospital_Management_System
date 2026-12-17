package com.example.hospital.dto;
import java.math.BigDecimal;
import java.time.*;
public record PatientRequest(String patientName,String email,String phone,LocalDate dateOfBirth,String gender,String bloodGroup,String address) {}
