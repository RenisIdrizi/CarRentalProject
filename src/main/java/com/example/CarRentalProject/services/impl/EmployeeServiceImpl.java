package com.example.CarRentalProject.services.impl;


import com.example.CarRentalProject.dtos.EmployeeDto;
import com.example.CarRentalProject.entities.Branch;
import com.example.CarRentalProject.entities.Employee;
import com.example.CarRentalProject.entities.UserRole;
import com.example.CarRentalProject.repositories.BranchRepository;
import com.example.CarRentalProject.repositories.EmployeeRepository;
import com.example.CarRentalProject.repositories.RoleRepository;
import com.example.CarRentalProject.services.EmployeeService;
import jakarta.annotation.PostConstruct;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@Data
public class EmployeeServiceImpl implements EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private BranchRepository branchRepository;
    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Override
    public Employee create(EmployeeDto newEmployee) {
        Employee employee = EmployeeDto.toEntity(newEmployee);
        employee.setPassword(passwordEncoder.encode(newEmployee.getPassword()));
        employee.setActive(true);
        Branch branch = branchRepository.findById(newEmployee.getBranchId()).orElseThrow(() ->
                new RuntimeException("Branch not found with id: " + newEmployee.getBranchId()));
        employee.setBranch(branch);

        employee.setRole(roleRepository.findById(newEmployee.getRole()).orElseThrow(() ->
                new RuntimeException("Role not found with id: " + newEmployee.getRole())));

        return employeeRepository.save(employee);
    }

    @Override
    public Employee setInactive(Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId).orElseThrow(() ->
                new RuntimeException("Employee not found with id: " + employeeId));
        employee.setActive(false);
        return employeeRepository.save(employee);
    }

    @Override
    public List<Employee> findAllByBranchId(Long branchId) {
        return employeeRepository.findAllByBranch_Id(branchId);
    }

    @Override
    public List<Employee> findAllByRoleAndBranch(String role, Long branchId) {
        return employeeRepository.findAllByRole_NameAndBranch_Id(role, branchId);

    }

    @Override
    public Employee findLoggedEmployee() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return employeeRepository.findByUsername(username).orElseThrow(() ->
                new RuntimeException("Logged employee not found with username: " + username));
    }

    @PostConstruct
    public void addRoles() {
        List<String> roles = List.of("ROLE_ADMIN", "ROLE_EMPLOYEE", "ROLE_MANAGER");
        roles.forEach(role -> {
            if (!roleRepository.existsById(role)) {
                UserRole userRole = new UserRole();
                userRole.setName(role);
                roleRepository.save(userRole);
            }
        });
        if (employeeRepository.findByUsername("admin").isEmpty()) {
            UserRole adminRole = roleRepository.findById("ROLE_ADMIN").orElseThrow(() -> new RuntimeException("Admin role not found"));
            Employee admin = new Employee();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin"));
            admin.setActive(true);
            admin.setRole(adminRole);
            employeeRepository.save(admin);
        }
    }


}