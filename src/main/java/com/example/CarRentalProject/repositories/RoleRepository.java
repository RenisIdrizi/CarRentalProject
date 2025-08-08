package com.example.CarRentalProject.repositories;


import com.example.CarRentalProject.entities.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<UserRole, String> {
    // Additional query methods can be defined here if needed
}
