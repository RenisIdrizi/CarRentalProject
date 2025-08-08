package com.example.CarRentalProject.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ReservationDto {
    private Long carId;
    private LocalDate dateFrom;
    private LocalDate dateTo;
    private Long clientId;
    private Double amount;
    private Long branchOfLoanId;
    private Long returnBranchId;

}