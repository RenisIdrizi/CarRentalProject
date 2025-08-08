package com.example.CarRentalProject.controllers;

import com.example.CarRentalProject.entities.RevenuePool;
import com.example.CarRentalProject.services.RevenueService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/revenues")
@RequiredArgsConstructor
public class RevenueController {
    private final RevenueService revenueService;

    @GetMapping("/calculate")
    public ResponseEntity<RevenuePool> calculateRevenue(RevenuePool revenuePool) {
        RevenuePool calculatedRevenue = revenueService.calculate(revenuePool);
        return ResponseEntity.status(HttpStatus.CREATED).body(calculatedRevenue);
    }
}

