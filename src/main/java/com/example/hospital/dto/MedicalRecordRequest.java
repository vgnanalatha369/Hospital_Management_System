package com.example.hospital.dto;
import java.math.BigDecimal;
import java.time.*;
public record MedicalRecordRequest(Long patientId,Long doctorId,Long appointmentId,String symptoms,String diagnosis,String prescription,String notes) {}
