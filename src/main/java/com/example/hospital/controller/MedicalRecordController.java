package com.example.hospital.controller;
   import com.example.hospital.model.MedicalRecord;import com.example.hospital.dto.MedicalRecordRequest;import com.example.hospital.service.MedicalRecordService;
   import org.springframework.web.bind.annotation.*;import org.springframework.format.annotation.DateTimeFormat;import java.util.*;import java.time.LocalDate;
   @RestController @RequestMapping("/api/medical-records")
   public class MedicalRecordController {
    private final MedicalRecordService service;public MedicalRecordController(MedicalRecordService s){service=s;}
     @PostMapping("") public MedicalRecord create(@RequestBody MedicalRecordRequest r){return service.save(r,null);}
@GetMapping("") public List<MedicalRecord> all(){return service.all();}
@GetMapping("/{id}") public MedicalRecord one(@PathVariable Long id){return service.one(id);}
@PutMapping("/{id}") public MedicalRecord update(@PathVariable Long id, @RequestBody MedicalRecordRequest r){return service.save(r,id);}
@DeleteMapping("/{id}") public void delete(@PathVariable Long id){service.delete(id);}
@GetMapping("/patient/{id}") public List<MedicalRecord> byPatient(@PathVariable Long id){return service.byPatient(id);}
@GetMapping("/doctor/{id}") public List<MedicalRecord> byDoctor(@PathVariable Long id){return service.byDoctor(id);}
   }
