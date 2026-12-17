package com.example.hospital.controller;
   import com.example.hospital.model.Doctor;import com.example.hospital.dto.DoctorRequest;import com.example.hospital.service.DoctorService;
   import org.springframework.web.bind.annotation.*;import org.springframework.format.annotation.DateTimeFormat;import java.util.*;import java.time.LocalDate;
   @RestController @RequestMapping("/api/doctors")
   public class DoctorController {
    private final DoctorService service;public DoctorController(DoctorService s){service=s;}
     @PostMapping("") public Doctor create(@RequestBody DoctorRequest r){return service.save(r,null);}
@GetMapping("") public List<Doctor> all(){return service.all();}
@GetMapping("/{id}") public Doctor one(@PathVariable Long id){return service.one(id);}
@PutMapping("/{id}") public Doctor update(@PathVariable Long id, @RequestBody DoctorRequest r){return service.save(r,id);}
@DeleteMapping("/{id}") public void delete(@PathVariable Long id){service.delete(id);}
@GetMapping("/department/{id}") public List<Doctor> byDepartment(@PathVariable Long id){return service.byDepartment(id);}
@GetMapping("/specialization/{name}") public List<Doctor> bySpecialization(@PathVariable String name){return service.bySpecialization(name);}
@GetMapping("/available") public List<Doctor> available(){return service.available();}
   }
