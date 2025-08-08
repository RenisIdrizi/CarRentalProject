package com.example.CarRentalProject.controllers;


import com.example.CarRentalProject.dtos.BranchRequestDto;
import com.example.CarRentalProject.entities.Branch;
import com.example.CarRentalProject.services.BranchService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/branches")
public class BranchController {

    private final BranchService branchService;

    @PostMapping("/create")
    public Branch create(@RequestBody BranchRequestDto dto) {
        return branchService.create(dto);
    }

    @GetMapping("/byId/{id}")
    public Branch findById(@PathVariable Long id) {
        return branchService.findById(id);
    }


}
