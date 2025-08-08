package com.example.CarRentalProject.services.impl;

import com.example.CarRentalProject.dtos.BranchRequestDto;
import com.example.CarRentalProject.entities.Branch;
import com.example.CarRentalProject.entities.HeadQuarter;
import com.example.CarRentalProject.repositories.BranchRepository;
import com.example.CarRentalProject.services.BranchService;
import com.example.CarRentalProject.services.HeadQuarterService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
@RequiredArgsConstructor
public class BranchServiceImpl implements BranchService {

    private final BranchRepository branchRepository;
    private HeadQuarterService headQuarterService;


    @Override
    public Branch create(BranchRequestDto dto) {
        HeadQuarter headQuarter = headQuarterService.findById(dto.getHeadquarterId());
        Branch branch = new Branch();
        branch.setHeadQuarter(headQuarter);
        branch.setCityAddress(dto.getAddress());
        branch.setName(dto.getName());
        return branchRepository.save(branch);
    }

    @Override
    public List<Branch> getAllBranches() {
        return branchRepository.findAll();
    }

    @Override
    public Branch findById(Long id) {
        return branchRepository.findById(id).orElseThrow();
    }
}
