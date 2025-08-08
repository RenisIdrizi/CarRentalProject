package com.example.CarRentalProject.services.impl;

import com.example.CarRentalProject.entities.HeadQuarter;
import com.example.CarRentalProject.repositories.HeadQuarterRepository;
import com.example.CarRentalProject.services.HeadQuarterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class HeadQuarterServiceImpl implements HeadQuarterService {
    @Autowired
    private HeadQuarterRepository headQuarterRepository;

    @Override
    public HeadQuarter create(HeadQuarter headQuarter) {
        return headQuarterRepository.save(headQuarter);
    }

    @Override
    public HeadQuarter findById(Long id) {
        return headQuarterRepository.findById(id).orElseThrow();
    }


}
