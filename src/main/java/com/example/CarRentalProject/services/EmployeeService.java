package com.example.CarRentalProject.services;

import com.example.CarRentalProject.dtos.EmployeeDto;
import com.example.CarRentalProject.entities.Employee;

import java.util.List;

public interface EmployeeService {
    Employee create(EmployeeDto newEmployee);

    Employee setInactive(Long employeeId);

    // Define methods for employee-related operations
    // For example:
    // Employee createEmployee(Employee employee);
    // List<Employee> getAllEmployees();
    // Employee getEmployeeById(Long id);
    // void deleteEmployee(Long id);
    // Employee updateEmployee(Employee employee);
    // Additional methods can be added as needed
    // Example method signatures:
    // Employee findByUsername(String username);
    // Boolean existsByUsername(String username);
    // List<Employee> findByDepartment(String department);
    // List<Employee> findBySalaryLessThan(Double salary);
    List<Employee> findAllByBranchId(Long branchId);
    List<Employee> findAllByRoleAndBranch(String role, Long branchId);


    Employee findLoggedEmployee();

    void addRoles();
}
