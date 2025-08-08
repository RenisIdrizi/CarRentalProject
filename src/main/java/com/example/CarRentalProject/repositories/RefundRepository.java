package com.example.CarRentalProject.repositories;

import com.example.CarRentalProject.entities.Refund;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface RefundRepository extends JpaRepository<Refund,Long> {

    @Query("SELECT r From Refund r where r.reservation.id = :reservationId")
    List<Refund>findByReservation(@Param("reservationId")Long reservationId);

}

