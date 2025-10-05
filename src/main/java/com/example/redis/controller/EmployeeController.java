package com.example.redis.controller;

import com.example.redis.model.Employee;
import com.example.redis.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService){
        this.employeeService=employeeService;
    }

    @GetMapping(value = "/employee", produces = "application/json")
    public ResponseEntity<List<Employee>> getEmployee(){
        List<Employee> lst = employeeService.getEmployees();
        if(lst.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(employeeService.getEmployees());
    }
}
