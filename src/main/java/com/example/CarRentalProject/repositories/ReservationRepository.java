package com.example.CarRentalProject.repositories;


import com.example.CarRentalProject.StaticData.ReservationStatus;
import com.example.CarRentalProject.entities.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation,Long> {

    List<Reservation> findAllByClient_Email(String clientEmail);
    /**
     * Finds completed reservations for a specific loan and branch within a date range.
     *
     * @param loanId   the ID of the loan branch
     * @param status   the reservation status to filter by (should be completed)
     * @param dateFrom the start date of the range
     * @param dateTo   the end date of the range
     * @return a list of matching completed reservations
     */

    @Query("SELECT r FROM Reservation r WHERE r.branchOfLoan.id = :loanId AND r.status = :status and r.dateFrom between :dateFrom AND :dateTo")
    List<Reservation> findCompletedReservationsByLoanAndBranch(
            @Param("loanId") Long loanId,
            @Param( "status") ReservationStatus status,
            @Param("dateFrom") LocalDate dateFrom,
            @Param("dateTo")LocalDate dateTo);
    /**
     * Finds all reservations for a specific car where the status is pending
     * and the reservation start date is between two specified dates.
     *
     * @param carId the ID of the car
     * @param status the reservation status (should be pending)
     * @param dateFrom the start date of the range
     * @param dateTo the end date of the range
     * @return a list of matching reservations
     */

    @Query("SELECT r From Reservation r WHERE r.car.carId = :carId AND r.status = :status AND r.dateFrom BETWEEN :dateFrom AND :dateTo")
    List<Reservation> findAvailbCars(
            @Param("carId") Long carId,
            @Param("status") ReservationStatus status,
            @Param("dateFrom") LocalDate dateFrom,
            @Param("dateTo") LocalDate dateTo);



}

