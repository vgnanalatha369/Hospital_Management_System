package com.example.hospital.controller;
   import com.example.hospital.model.Patient;import com.example.hospital.dto.PatientRequest;import com.example.hospital.service.PatientService;
   import org.springframework.web.bind.annotation.*;import org.springframework.format.annotation.DateTimeFormat;import java.util.*;import java.time.LocalDate;
   @RestController @RequestMapping("/api/patients")
   public class PatientController {
    private final PatientService service;public PatientController(PatientService s){service=s;}
     @PostMapping("") public Patient create(@RequestBody PatientRequest r){return service.save(r,null);}
@GetMapping("") public List<Patient> all(){return service.all();}
@GetMapping("/{id}") public Patient one(@PathVariable Long id){return service.one(id);}
@PutMapping("/{id}") public Patient update(@PathVariable Long id, @RequestBody PatientRequest r){return service.save(r,id);}
@DeleteMapping("/{id}") public void delete(@PathVariable Long id){service.delete(id);}
@GetMapping("/search") public List<Patient> search(@RequestParam String name){return service.search(name);}
@GetMapping("/phone/{phone}") public Patient byPhone(@PathVariable String phone){return service.byPhone(phone);}
   }
