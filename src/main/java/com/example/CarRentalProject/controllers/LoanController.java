package com.example.CarRentalProject.controllers;

import com.example.CarRentalProject.dtos.LoanDto;
import com.example.CarRentalProject.entities.Loan;
import com.example.CarRentalProject.services.LoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/loan")
public class LoanController {
    private final LoanService loanService;

    @PostMapping("/create")
    public ResponseEntity<Loan> create (@RequestBody LoanDto loanDto) {
        Loan loan = loanService.create(loanDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(loan);
    }
}
