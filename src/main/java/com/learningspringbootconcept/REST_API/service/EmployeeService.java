package com.learningspringbootconcept.REST_API.service;

import com.learningspringbootconcept.REST_API.dto.EmployeeDTO;
import com.learningspringbootconcept.REST_API.model.Employee;
import com.learningspringbootconcept.REST_API.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    public Employee getEmployeeById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id " + id));
    }

    public Employee addEmployee(EmployeeDTO dto) {
        Employee employee = new Employee();
        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setDepartment(dto.getDepartment());
        employee.setSalary(dto.getSalary());
        employee.setActive(true); // ✅ default value
        return repository.save(employee);
    }

    public Employee updateEmployee(int id, EmployeeDTO dto) {
        Employee employee = getEmployeeById(id);
        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setDepartment(dto.getDepartment());
        employee.setSalary(dto.getSalary());
        // active NOT updated from DTO
        return repository.save(employee);
    }

    public void deleteEmployee(int id) {
        Employee employee = getEmployeeById(id);
        repository.delete(employee);
    }
}
