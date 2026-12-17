package com.example.hospital.service;
import com.example.hospital.model.*;import com.example.hospital.dto.*;import com.example.hospital.repository.*;import com.example.hospital.exception.*;
import org.springframework.stereotype.Service;import java.util.*;
@Service public class DepartmentService {
 private final DepartmentRepository repo; public DepartmentService(DepartmentRepository r){repo=r;}
 public List<Department> all(){return repo.findAll();}
 public Department one(Long id){return repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Department not found: "+id));}
 public Department save(DepartmentRequest r,Long id){if(r.departmentName()==null||r.departmentName().isBlank())throw new IllegalArgumentException("Department name is required");Department d=id==null?new Department():one(id);d.setDepartmentName(r.departmentName());d.setDescription(r.description());d.setFloorNumber(r.floorNumber());d.setDepartmentStatus(r.departmentStatus()==null?"ACTIVE":r.departmentStatus().toUpperCase());return repo.save(d);}
 public void delete(Long id){repo.delete(one(id));}
}
