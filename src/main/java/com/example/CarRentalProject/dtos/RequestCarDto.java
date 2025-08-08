package com.example.CarRentalProject.dtos;

import com.example.CarRentalProject.StaticData.Status;
import com.example.CarRentalProject.entities.Car;
import jakarta.validation.constraints.Min;
import lombok.Data;



@Data
public class RequestCarDto {
    private Long carId;
    private String brand;
    private String model;
    private String bodyType;
    private String fuelType;
    private Long mileage;
    private String status;
    private Double pricePerDay;
    private Long branchId;
    private Integer yearOfManufacture;
    private String color;
    @Min(value=1,message="Quantity must be at least 1")
    private Integer quantity;



    //Ky process quhet Mapping,  duhet ber ne nje klas tjeter qe do te quhet CarServiceMap
    public static Car toEntity(RequestCarDto carDto){
        return Car.builder()
                .carId(carDto.getCarId())
                .brand(carDto.getBrand())
                .model(carDto.getModel())
                .bodyType(carDto.getBodyType())
                .fuelType(carDto.getFuelType())
                .mileage(carDto.getMileage())
                .status(Status.valueOf(carDto.getStatus().toUpperCase())) // Convert string status to enum
                .pricePerDay(carDto.getPricePerDay())
                .yearOfManufacture(carDto.getYearOfManufacture())
                .color(carDto.getColor())
                .quantity(carDto.getQuantity())
                .build();
    }
    //Mapping nga RequestCarDto ne Car, kjo metod do te perdoret kur te behet update i nje Car kjo zevendeson "if"
    public static void mapToEntity(RequestCarDto carDto, Car car) {
        car.setBrand(carDto.getBrand() != null ? carDto.getBrand() : car.getBrand());
        car.setModel(carDto.getModel() != null ? carDto.getModel() : car.getModel());
        car.setBodyType(carDto.getBodyType() != null ? carDto.getBodyType() : car.getBodyType());
        car.setFuelType(carDto.getFuelType() != null ? carDto.getFuelType() : car.getFuelType());
        car.setMileage(carDto.getMileage() != null ? carDto.getMileage() : car.getMileage());
        car.setStatus( carDto.getStatus() != null ? Status.valueOf(carDto.getStatus().toUpperCase()) : car.getStatus()); // Convert string status to enum
        car.setPricePerDay(carDto.getPricePerDay() != null ? carDto.getPricePerDay() : car.getPricePerDay());
        car.setYearOfManufacture(carDto.getYearOfManufacture() != null ? carDto.getYearOfManufacture() : car.getYearOfManufacture());
        car.setColor(carDto.getColor() != null ? carDto.getColor() : car.getColor());
        car.setQuantity(carDto.getQuantity() != null ? carDto.getQuantity() : car.getQuantity());
    }
}
