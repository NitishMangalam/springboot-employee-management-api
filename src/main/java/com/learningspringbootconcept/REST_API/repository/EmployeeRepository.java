package com.learningspringbootconcept.REST_API.repository;

import com.learningspringbootconcept.REST_API.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee,Integer> {
}
