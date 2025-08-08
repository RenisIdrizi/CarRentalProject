package com.example.CarRentalProject.controllers;


import com.example.CarRentalProject.dtos.EmployeeDto;
import com.example.CarRentalProject.entities.Employee;
import com.example.CarRentalProject.services.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("/employees")
public class EmployeeController {
    private final EmployeeService employeeService;

    @PostMapping("/create")
    public Employee create(@RequestBody EmployeeDto dto) {
        return employeeService.create(dto);
    }

    @PutMapping("/{employeeId}/setInactive")
    public Employee setInactive(@PathVariable Long employeeId) {
        return employeeService.setInactive(employeeId);
    }

    @GetMapping("/byBranchId/{branchId}")
    public ResponseEntity<List<Employee>> findAllByBranchId(@PathVariable Long branchId) {
        List<Employee> employees = employeeService.findAllByBranchId(branchId);
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/filter")
    public ResponseEntity<List<Employee>> getEmployeesByRoleAndBranch(
            @RequestParam String role,
            @RequestParam Long branchId) {
        List<Employee> employees = employeeService.findAllByRoleAndBranch(role, branchId);
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/logged")
    // GET /employees/logged/{username}  this type of endpoint is not secure typing username in address bar may expose it to others
    public ResponseEntity<Employee> getLoggedEmployee() {
        Employee employee = employeeService.findLoggedEmployee();
        return ResponseEntity.ok(employee);
    }
}
