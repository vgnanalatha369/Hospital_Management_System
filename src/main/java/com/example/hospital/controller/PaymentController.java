package com.example.hospital.controller;
   import com.example.hospital.model.Payment;import com.example.hospital.dto.PaymentRequest;import com.example.hospital.service.PaymentService;
   import org.springframework.web.bind.annotation.*;import org.springframework.format.annotation.DateTimeFormat;import java.util.*;import java.time.LocalDate;
   @RestController @RequestMapping("/api/payments")
   public class PaymentController {
    private final PaymentService service;public PaymentController(PaymentService s){service=s;}
     @PostMapping("") public Payment create(@RequestBody PaymentRequest r){return service.save(r,null);}
@GetMapping("") public List<Payment> all(){return service.all();}
@GetMapping("/{id}") public Payment one(@PathVariable Long id){return service.one(id);}
@PutMapping("/{id}") public Payment update(@PathVariable Long id, @RequestBody PaymentRequest r){return service.save(r,id);}
@DeleteMapping("/{id}") public void delete(@PathVariable Long id){service.delete(id);}
@GetMapping("/patient/{id}") public List<Payment> byPatient(@PathVariable Long id){return service.byPatient(id);}
@GetMapping("/status/{status}") public List<Payment> byStatus(@PathVariable String status){return service.byStatus(status);}
@GetMapping("/appointment/{id}") public List<Payment> byAppointment(@PathVariable Long id){return service.byAppointment(id);}
   }
