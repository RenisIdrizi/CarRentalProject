package com.example.CarRentalProject.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@Table(name = "refunds")
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Refund {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate date;
    @OneToOne
    @JoinColumn(name = "reservation")
    private Reservation reservation;
    private Double surcharge;
    private String comment;
    @ManyToOne
    @JoinColumn(name = "employee")
    private Employee employee;

}
