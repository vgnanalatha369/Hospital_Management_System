package com.example.hospital.dto;
import java.math.BigDecimal;
import java.time.*;
public record DepartmentRequest(String departmentName,String description,Integer floorNumber,String departmentStatus) {}
