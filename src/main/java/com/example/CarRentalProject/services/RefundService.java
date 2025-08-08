package com.example.CarRentalProject.services;

import com.example.CarRentalProject.dtos.RefundDto;
import com.example.CarRentalProject.entities.Refund;

public interface RefundService {
    Refund create(RefundDto dto);
}
