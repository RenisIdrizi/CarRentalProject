package com.example.CarRentalProject.services.impl;


import com.example.CarRentalProject.StaticData.ReservationStatus;
import com.example.CarRentalProject.entities.Reservation;
import com.example.CarRentalProject.entities.RevenuePool;
import com.example.CarRentalProject.repositories.ReservationRepository;
import com.example.CarRentalProject.services.RevenueService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

@Service
@RequiredArgsConstructor
public class RevenueServiceImpl implements RevenueService {

    @Autowired
    private ReservationRepository reservationRepository;

    @Override
    public RevenuePool calculate(RevenuePool newrevenue) {

        List<Reservation> reservations = reservationRepository.findCompletedReservationsByLoanAndBranch(newrevenue.getBranchid(),
                ReservationStatus.COMPLETED, newrevenue.getDateFrom(), newrevenue.getDateTo());
        AtomicReference<Double> totalRevenue= new AtomicReference<>(0.0);
        AtomicReference<Double> totalRefunds= new AtomicReference<>(0.0);
        AtomicReference<Double> netRevenue= new AtomicReference<>(0.0);
        reservations.forEach(reservation -> {
            totalRevenue.set(totalRevenue.get() + reservation.getAmount());
            if (reservation.getRefund() != null) {
                totalRefunds.set(totalRefunds.get() + reservation.getRefund().getSurcharge());
            }
        });
        netRevenue.set(totalRevenue.get() - totalRefunds.get());
        newrevenue.setTotalRevenue(totalRevenue.get());
        newrevenue.setTotalRefunds(totalRefunds.get());
        newrevenue.setNetRevenue(netRevenue.get());

        return newrevenue;
    }
}

