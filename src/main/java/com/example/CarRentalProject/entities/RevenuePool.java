package com.example.CarRentalProject.entities;

import lombok.Data;

import java.time.LocalDate;

//@Entity
@Data
//@Table(name = "revenues")
public class RevenuePool {
    //    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
    private LocalDate dateFrom;
    private LocalDate dateTo;
    private Double totalRevenue;
    private Double totalRefunds;
    private Double netRevenue;

    //    @ManyToOne
//    @JoinColumn(name = "branch_id")
    private Long branchid;

}