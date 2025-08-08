package com.example.CarRentalProject.controllers;


import com.example.CarRentalProject.StaticData.ReservationStatus;
import com.example.CarRentalProject.dtos.ReservationDto;
import com.example.CarRentalProject.entities.Reservation;
import com.example.CarRentalProject.services.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;


    @PostMapping("/create")
    public ResponseEntity<Reservation> create(@RequestBody ReservationDto reservationDto) {
        Reservation reservation = reservationService.create(reservationDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(reservation);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Reservation> updateReservation(@PathVariable Long id,
                                                         @RequestBody Reservation updatedReservation) {
        Reservation reservation = reservationService.updateReservation(id, updatedReservation);
        return ResponseEntity.ok(reservation);

    }

    @GetMapping("/all")
    public ResponseEntity<List<Reservation>> getAllReservation() {
        return ResponseEntity.ok(reservationService.getAllReservation());

    }

    @GetMapping("/customer")
    public List<Reservation> getReservationsByCustomer(@RequestParam String email) {
        return reservationService.getReservationByCustomer(email);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Reservation> changeStatus(@PathVariable Long id,
                                                    @RequestParam ReservationStatus newStatus) {
        Reservation reservation = reservationService.changeStatus(id, newStatus);
        return ResponseEntity.ok(reservation);
    }

    @GetMapping("/findById")
    public ResponseEntity<Reservation> findById(@RequestParam Long reservationId) {
        Reservation reservation = reservationService.findById(reservationId);
        return ResponseEntity.ok(reservation);
    }


}
