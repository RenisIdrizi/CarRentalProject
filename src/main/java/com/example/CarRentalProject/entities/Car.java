package com.example.CarRentalProject.entities;


import com.example.CarRentalProject.StaticData.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;



@Entity
@Table(name="cars")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Car {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long carId;
    private String brand;
    private String model;
    private Integer yearOfManufacture;
    private String bodyType;
    private String color;
    private String fuelType;
    private Integer quantity;
    private Long mileage;
    @Enumerated(value = EnumType.STRING)
    private Status status;
    private Double pricePerDay;
    @ManyToOne
    @JoinColumn(name="branch_id")
    private Branch branch;
}

