package com.example.redis.service;

import com.example.redis.model.Employee;
import com.example.redis.repository.EmployeeRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Cacheable(value = "EMPLOYEE_CACHE")
    public List<Employee> getEmployees() {
        return employeeRepository.findAll();
    }
}
