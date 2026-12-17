package com.example.hospital.controller;
   import com.example.hospital.model.Appointment;import com.example.hospital.dto.AppointmentRequest;import com.example.hospital.service.AppointmentService;
   import org.springframework.web.bind.annotation.*;import org.springframework.format.annotation.DateTimeFormat;import java.util.*;import java.time.LocalDate;
   @RestController @RequestMapping("/api/appointments")
   public class AppointmentController {
    private final AppointmentService service;public AppointmentController(AppointmentService s){service=s;}
     @PostMapping("") public Appointment create(@RequestBody AppointmentRequest r){return service.save(r,null);}
@GetMapping("") public List<Appointment> all(){return service.all();}
@GetMapping("/{id}") public Appointment one(@PathVariable Long id){return service.one(id);}
@PutMapping("/{id}") public Appointment update(@PathVariable Long id, @RequestBody AppointmentRequest r){return service.save(r,id);}
@DeleteMapping("/{id}") public void delete(@PathVariable Long id){service.delete(id);}
@GetMapping("/patient/{id}") public List<Appointment> byPatient(@PathVariable Long id){return service.byPatient(id);}
@GetMapping("/doctor/{id}") public List<Appointment> byDoctor(@PathVariable Long id){return service.byDoctor(id);}
@GetMapping("/date/{date}") public List<Appointment> byDate(@PathVariable @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate date){return service.byDate(date);}
@PutMapping("/{id}/status/{status}") public Appointment status(@PathVariable Long id, @PathVariable String status){return service.status(id,status);}
   }
