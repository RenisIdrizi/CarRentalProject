package com.example.CarRentalProject.repositories;

import com.example.CarRentalProject.entities.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    Optional<Employee> findByUsername(String username);
    List<Employee> findAllByBranch_Id(Long branchId);
    List<Employee> findAllByRole_NameAndBranch_Id(String roleName, Long branchId);
}

