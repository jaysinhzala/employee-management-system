package com.example.demo.controller;

import com.example.demo.dto.EmployeeDTO;
import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    // POST /api/employees/department/1


    @PostMapping("/department/{deptId}")
    public ResponseEntity<EmployeeDTO> createWithDept(
            @PathVariable Long deptId, @RequestBody EmployeeDTO employeeDTO) {
        EmployeeDTO savedEmployee = employeeService.createEmployee(deptId, employeeDTO);
        return ResponseEntity.status(201).body(savedEmployee);
    }

    @GetMapping("/{empId}")
    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable Long empId){
        EmployeeDTO employeeDTO = employeeService.getById(empId);
        return ResponseEntity.ok(employeeDTO);
    }
}
