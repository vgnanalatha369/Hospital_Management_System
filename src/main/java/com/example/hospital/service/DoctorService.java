package com.example.hospital.service;
import com.example.hospital.model.*;import com.example.hospital.dto.*;import com.example.hospital.repository.*;import com.example.hospital.exception.*;
import org.springframework.stereotype.Service;import java.util.*;
@Service public class DoctorService {
 private final DoctorRepository repo;private final DepartmentRepository deps;
 public DoctorService(DoctorRepository r,DepartmentRepository d){repo=r;deps=d;}
 public List<Doctor> all(){return repo.findAll();} public Doctor one(Long id){return repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Doctor not found: "+id));}
 public List<Doctor> byDepartment(Long id){return repo.findByDepartment_DepartmentId(id);} public List<Doctor> bySpecialization(String n){return repo.findBySpecializationContainingIgnoreCase(n);} public List<Doctor> available(){return repo.findByAvailabilityStatusIgnoreCase("AVAILABLE");}
 public Doctor save(DoctorRequest r,Long id){if(r.doctorName()==null||r.doctorName().isBlank())throw new IllegalArgumentException("Doctor name is required");Doctor d=id==null?new Doctor():one(id);Department dep=deps.findById(r.departmentId()).orElseThrow(()->new ResourceNotFoundException("Department not found"));d.setDoctorName(r.doctorName());d.setEmail(r.email());d.setPhone(r.phone());d.setSpecialization(r.specialization());d.setQualification(r.qualification());d.setConsultationFee(r.consultationFee());d.setDepartment(dep);d.setAvailabilityStatus(r.availabilityStatus()==null?"AVAILABLE":r.availabilityStatus().toUpperCase());if(d.getConsultationFee()==null||d.getConsultationFee().signum()<0)throw new IllegalArgumentException("Valid consultation fee is required");return repo.save(d);}
 public void delete(Long id){repo.delete(one(id));}
}
