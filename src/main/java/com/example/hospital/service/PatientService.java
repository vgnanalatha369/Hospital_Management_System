package com.example.hospital.service;
import com.example.hospital.model.*;import com.example.hospital.dto.*;import com.example.hospital.repository.*;import com.example.hospital.exception.*;
import org.springframework.stereotype.Service;import java.util.*;
@Service public class PatientService {
 private final PatientRepository repo;public PatientService(PatientRepository r){repo=r;}
 public List<Patient> all(){return repo.findAll();}public Patient one(Long id){return repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Patient not found: "+id));}
 public List<Patient> search(String n){return repo.findByPatientNameContainingIgnoreCase(n);}public Patient byPhone(String p){return repo.findByPhone(p).orElseThrow(()->new ResourceNotFoundException("Patient not found for phone: "+p));}
 public Patient save(PatientRequest r,Long id){if(r.patientName()==null||r.patientName().isBlank())throw new IllegalArgumentException("Patient name is required");Patient p=id==null?new Patient():one(id);p.setPatientName(r.patientName());p.setEmail(r.email());p.setPhone(r.phone());p.setDateOfBirth(r.dateOfBirth());p.setGender(r.gender());p.setBloodGroup(r.bloodGroup());p.setAddress(r.address());return repo.save(p);}
 public void delete(Long id){repo.delete(one(id));}
}
