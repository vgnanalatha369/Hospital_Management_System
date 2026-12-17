package com.example.hospital.service;
import com.example.hospital.model.*;import com.example.hospital.dto.*;import com.example.hospital.repository.*;import com.example.hospital.exception.*;
import org.springframework.stereotype.Service;import java.util.*;import java.time.*;
@Service public class AppointmentService {
 private final AppointmentRepository repo;private final PatientRepository patients;private final DoctorRepository doctors;private final MedicalRecordRepository records;
 public AppointmentService(AppointmentRepository r,PatientRepository p,DoctorRepository d,MedicalRecordRepository m){repo=r;patients=p;doctors=d;records=m;}
 public List<Appointment> all(){return repo.findAll();}public Appointment one(Long id){return repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Appointment not found: "+id));}
 public List<Appointment> byPatient(Long id){return repo.findByPatient_PatientId(id);}public List<Appointment> byDoctor(Long id){return repo.findByDoctor_DoctorId(id);}public List<Appointment> byDate(LocalDate d){return repo.findByAppointmentDate(d);}
 public Appointment save(AppointmentRequest r,Long id){
  if(r.appointmentDate()==null||r.appointmentDate().isBefore(LocalDate.now()))throw new IllegalArgumentException("Appointment date cannot be in the past");
  if(r.appointmentTime()==null)throw new IllegalArgumentException("Appointment time is required");
  Patient p=patients.findById(r.patientId()).orElseThrow(()->new ResourceNotFoundException("Patient must be registered before booking"));
  Doctor d=doctors.findById(r.doctorId()).orElseThrow(()->new ResourceNotFoundException("Doctor not found"));
  if(!"AVAILABLE".equalsIgnoreCase(d.getAvailabilityStatus()))throw new IllegalArgumentException("Doctor is unavailable");
  Appointment a=id==null?new Appointment():one(id);
  if(id!=null&&!List.of("BOOKED","CONFIRMED").contains(a.getStatus().toUpperCase()))throw new IllegalArgumentException("Only BOOKED or CONFIRMED appointments can be rescheduled");
  Optional<Appointment> slot=repo.findByDoctor_DoctorIdAndAppointmentDateAndAppointmentTime(d.getDoctorId(),r.appointmentDate(),r.appointmentTime());
  if(slot.isPresent()&&(id==null||!slot.get().getAppointmentId().equals(id)))throw new IllegalArgumentException("Doctor already has an appointment at this date and time");
  a.setPatient(p);a.setDoctor(d);a.setAppointmentDate(r.appointmentDate());a.setAppointmentTime(r.appointmentTime());a.setReason(r.reason());if(id==null)a.setStatus(r.status()==null?"BOOKED":r.status().toUpperCase());
  return repo.save(a);
 }
 public Appointment status(Long id,String status){Appointment a=one(id);String s=status.toUpperCase();if(!List.of("BOOKED","CONFIRMED","COMPLETED","CANCELLED").contains(s))throw new IllegalArgumentException("Invalid appointment status");if(a.getStatus().equalsIgnoreCase("CANCELLED")&&s.equals("COMPLETED"))throw new IllegalArgumentException("Cancelled appointment cannot be completed");if(s.equals("COMPLETED")&&!records.existsByAppointment_AppointmentId(id))throw new IllegalArgumentException("Create consultation record before completing appointment");a.setStatus(s);return repo.save(a);}
 public void delete(Long id){repo.delete(one(id));}
}
