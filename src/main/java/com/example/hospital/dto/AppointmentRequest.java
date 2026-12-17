package com.example.hospital.dto;
import java.math.BigDecimal;
import java.time.*;
public record AppointmentRequest(Long patientId,Long doctorId,LocalDate appointmentDate,LocalTime appointmentTime,String reason,String status) {}
