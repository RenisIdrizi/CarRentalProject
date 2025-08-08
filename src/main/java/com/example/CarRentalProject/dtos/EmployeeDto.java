package com.example.CarRentalProject.dtos;

import com.example.CarRentalProject.entities.Employee;
import lombok.Data;

@Data
public class EmployeeDto {
    private Long employeeId;
    private Long branchId; // ID of the branch where the employee works
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String position;
    private String addressOfBranch;
    private String username;
    private String password;
    private Boolean status; // e.g., "ACTIVE", "INACTIVE"
    private String role; // e.g., "ADMIN", "USER"


    public static Employee toEntity(EmployeeDto employeeDto) {
        return Employee.builder()
                .employeeId(employeeDto.getEmployeeId())
                .firstName(employeeDto.getFirstName())
                .lastName(employeeDto.getLastName())
                .phoneNumber(employeeDto.getPhoneNumber())
                .position(employeeDto.getPosition())
                .addressOfBranch(employeeDto.getAddressOfBranch())
                .username(employeeDto.getUsername())
                .password(employeeDto.getPassword()) // Ensure to hash the password in real applications
                .build();
    }


}