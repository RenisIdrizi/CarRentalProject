package com.example.CarRentalProject.entities;

import com.example.CarRentalProject.StaticData.ReservationStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;


@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "reservations")
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate dateOfBooking;
    @ManyToOne
    @JoinColumn(name = "client")
    private Customer client;
    @ManyToOne
    @JoinColumn(name = "car")
    private Car car;
    private LocalDate dateFrom;
    private LocalDate dateTo;
    @ManyToOne
    @JoinColumn(name = "loan_branch")
    private Branch branchOfLoan;
    @ManyToOne
    @JoinColumn(name = "return_branch")
    private Branch returnBranch;
    private Double amount;
    @Enumerated(value = EnumType.STRING)
    private ReservationStatus status;
    @ManyToOne
    @JoinColumn(name = "employees")
    private Employee employee;
    @OneToOne(mappedBy = "reservation")
    private Refund refund;
}
