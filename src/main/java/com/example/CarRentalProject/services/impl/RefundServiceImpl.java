package com.example.CarRentalProject.services.impl;

import com.example.CarRentalProject.StaticData.ReservationStatus;
import com.example.CarRentalProject.StaticData.Status;
import com.example.CarRentalProject.dtos.RefundDto;
import com.example.CarRentalProject.entities.Car;
import com.example.CarRentalProject.entities.Refund;
import com.example.CarRentalProject.entities.Reservation;
import com.example.CarRentalProject.repositories.CarRepository;
import com.example.CarRentalProject.repositories.RefundRepository;
import com.example.CarRentalProject.services.RefundService;
import com.example.CarRentalProject.services.ReservationService;
import com.example.CarRentalProject.utilities.EmployeeUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Transactional
public class RefundServiceImpl implements RefundService {

    private final RefundRepository refundRepository;
    private final EmployeeUtils employeeUtils;
    private final ReservationService reservationService;
    private final CarRepository carRepository;

    @Override
    public Refund create(RefundDto dto){
        Reservation reservation = reservationService.findById(dto.getReservationId());
        Refund refund = new Refund();
        LocalDate date = LocalDate.now();
        refund.setDate(date);
        refund.setEmployee(employeeUtils.findLoggedEmployee());
        refund.setComment(dto.getComment());
        refund.setReservation(reservation);
        Long days = ChronoUnit.DAYS.between(reservation.getDateTo(), date);
        Double surcharge = days * reservation.getCar().getPricePerDay();
        refund.setSurcharge(surcharge);
        Car car = reservation.getCar();
        car.setBranch(reservation.getReturnBranch());
        car.setStatus(Status.AVAILABLE);
        carRepository.save(car);
        reservation.setStatus(ReservationStatus.COMPLETED);
        reservationService.save(reservation);
        return refundRepository.save(refund);
    }

}