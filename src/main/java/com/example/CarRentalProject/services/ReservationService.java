package com.example.CarRentalProject.services;

import com.example.CarRentalProject.StaticData.ReservationStatus;
import com.example.CarRentalProject.dtos.ReservationDto;
import com.example.CarRentalProject.entities.Reservation;

import java.util.List;

public interface ReservationService {

    Reservation create(ReservationDto rDto);

    Reservation changeStatus(Long id, ReservationStatus newStatus);

    List<Reservation> getAllReservation();

    List<Reservation> getReservationByCustomer(String email);

    Reservation updateReservation(Long id, Reservation updatereservation);

    Reservation findById(Long reservationId);

    void save(Reservation reservation);
}