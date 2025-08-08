package com.example.CarRentalProject.controllers;

import com.example.CarRentalProject.dtos.RefundDto;
import com.example.CarRentalProject.entities.Refund;
import com.example.CarRentalProject.services.RefundService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/refunds")
@RequiredArgsConstructor
public class RefundController {

    private final RefundService refundService;
    @PostMapping("/create")
    public ResponseEntity<Refund> create(@RequestBody RefundDto refundDto) {
        Refund refund = refundService.create(refundDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(refund);
    }
}