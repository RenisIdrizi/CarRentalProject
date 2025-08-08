package com.example.CarRentalProject.utilities;

import com.example.CarRentalProject.entities.Employee;
import com.example.CarRentalProject.repositories.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class EmployeeUtils {
    @Autowired
    private EmployeeRepository employeeRepository;

    public Employee findLoggedEmployee() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return employeeRepository.findByUsername(username)
                .orElseThrow(()-> new RuntimeException("Employee with username: " + username + " don't exists"));
    }

}

