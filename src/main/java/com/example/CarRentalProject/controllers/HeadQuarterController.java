package com.example.CarRentalProject.controllers;

import com.example.CarRentalProject.entities.HeadQuarter;
import com.example.CarRentalProject.services.HeadQuarterService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/rental")
public class HeadQuarterController {

    private final HeadQuarterService headQuarterService;

    @PostMapping("/create")
    public HeadQuarter create(@RequestBody HeadQuarter headQuarter) {
        return headQuarterService.create(headQuarter);
    }

    @GetMapping("/byId/{id}")
    public HeadQuarter findById(@PathVariable Long id) {
        return headQuarterService.findById(id);
    }
}