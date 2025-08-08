package com.example.CarRentalProject.services;

import com.example.CarRentalProject.dtos.LoanDto;
import com.example.CarRentalProject.entities.Loan;

public interface LoanService {
    Loan create (LoanDto newLoan);
}
