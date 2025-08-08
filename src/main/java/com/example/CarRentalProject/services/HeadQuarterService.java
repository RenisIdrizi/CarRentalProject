package com.example.CarRentalProject.services;

import com.example.CarRentalProject.entities.HeadQuarter;

public interface HeadQuarterService {
    HeadQuarter create(HeadQuarter headQuarter);

    HeadQuarter findById(Long id);
}

