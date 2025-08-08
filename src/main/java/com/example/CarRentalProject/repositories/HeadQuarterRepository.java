package com.example.CarRentalProject.repositories;


import com.example.CarRentalProject.entities.HeadQuarter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HeadQuarterRepository extends JpaRepository<HeadQuarter, Long> {
}
