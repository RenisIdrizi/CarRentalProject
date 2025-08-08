package com.example.CarRentalProject.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "employees")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long employeeId;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String position;
    private String addressOfBranch;
    @Column(unique=true)
    private String username; //Employee eshte User ne te njejten kohe
    private String password;
    private Boolean active;
    @ManyToOne
    private UserRole role;
    @ManyToOne
    @JoinColumn(name = "branch_id")
    private Branch branch;
}