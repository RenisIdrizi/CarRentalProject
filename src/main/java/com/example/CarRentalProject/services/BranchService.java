package com.example.CarRentalProject.services;

import com.example.CarRentalProject.dtos.BranchRequestDto;
import com.example.CarRentalProject.entities.Branch;

import java.util.List;

public interface BranchService {
    Branch create(BranchRequestDto dto);
    List<Branch> getAllBranches=null;

    List<Branch> getAllBranches();

    Branch findById(Long id);
}
