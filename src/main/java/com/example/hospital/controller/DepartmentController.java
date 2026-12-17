package com.example.hospital.controller;
   import com.example.hospital.model.Department;import com.example.hospital.dto.DepartmentRequest;import com.example.hospital.service.DepartmentService;
   import org.springframework.web.bind.annotation.*;import org.springframework.format.annotation.DateTimeFormat;import java.util.*;import java.time.LocalDate;
   @RestController @RequestMapping("/api/departments")
   public class DepartmentController {
    private final DepartmentService service;public DepartmentController(DepartmentService s){service=s;}
     @PostMapping("") public Department create(@RequestBody DepartmentRequest r){return service.save(r,null);}
@GetMapping("") public List<Department> all(){return service.all();}
@GetMapping("/{id}") public Department one(@PathVariable Long id){return service.one(id);}
@PutMapping("/{id}") public Department update(@PathVariable Long id, @RequestBody DepartmentRequest r){return service.save(r,id);}
@DeleteMapping("/{id}") public void delete(@PathVariable Long id){service.delete(id);}
   }
