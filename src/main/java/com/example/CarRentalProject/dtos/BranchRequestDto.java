package com.example.CarRentalProject.dtos;

import lombok.Data;

@Data
public class BranchRequestDto {
    private String name;
    private String address;
    private Long headquarterId;
}
