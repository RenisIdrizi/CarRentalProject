package com.example.CarRentalProject.services.impl;

import com.example.CarRentalProject.StaticData.ReservationStatus;
import com.example.CarRentalProject.dtos.LoanDto;
import com.example.CarRentalProject.entities.Loan;
import com.example.CarRentalProject.entities.Reservation;
import com.example.CarRentalProject.repositories.LoanRepository;
import com.example.CarRentalProject.services.EmployeeService;
import com.example.CarRentalProject.services.LoanService;
import com.example.CarRentalProject.services.ReservationService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@Transactional
@Data
public class LoanServiceImpl implements LoanService {
    @Autowired
    private LoanRepository loanRepository;
    @Autowired
    private ReservationService reservationService; // This service is used to find the reservation by ID and use all the methods in ReservationService without rewriting them again in Loan Service Impl since they are already created there.
    @Autowired
    private EmployeeService employeeService; // This service is used to find the employee by ID and use all the methods in EmployeeService without rewriting them again in Loan Service Impl since they are already created there.

    public Loan create(LoanDto newLoan) {
        Reservation reservation = reservationService.findById(newLoan.getReservationId());
        if (reservation.getStatus().equals(ReservationStatus.PENDING)) {
            reservation.setStatus(ReservationStatus.ACTIVE);
            Loan loan = new Loan();
            loan.setComments(newLoan.getComments());
            loan.setEmployee(employeeService.findLoggedEmployee());
            loan.setReservation(reservation);
            loan.setDateOfRental(LocalDate.now());
            reservationService.save(reservation);
            return loanRepository.save(loan);
        } else {
            throw new RuntimeException("Reservation with ID: " + newLoan.getReservationId() + " is not in PENDING status.");
        }
    }
}