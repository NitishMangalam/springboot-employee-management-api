package com.learningspringbootconcept.REST_API.controller;

import com.learningspringbootconcept.REST_API.dto.EmployeeDTO;
import com.learningspringbootconcept.REST_API.model.Employee;
import com.learningspringbootconcept.REST_API.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService service;
    public EmployeeController(EmployeeService service) {
        this.service=service;
    }
    @GetMapping
    public List<Employee> getAllEmployees() {
        return service.getAllEmployees();
    }
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable int id) {
        return service.getEmployeeById(id);
    }
    @PostMapping()
    public Employee addEmployee(@Valid @RequestBody EmployeeDTO dto) {
        return service.addEmployee(dto);
    }
    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable int id, @Valid @RequestBody EmployeeDTO dto) {
        return service.updateEmployee(id,dto);
    }
    @DeleteMapping("/{id}")
        public String deleteEmployee(@PathVariable int id) {
            service.deleteEmployee(id);
            return "Employee deleted successfully";
        }
    }

