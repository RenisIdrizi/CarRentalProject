package com.example.CarRentalProject.services;

import com.example.CarRentalProject.dtos.RequestCarDto;
import com.example.CarRentalProject.entities.Car;

import java.util.List;

public interface CarService {
    List<Car> findAll();
    Car findById(Long id);
//    Car create(Car car);

    Car create(RequestCarDto car);

    Car update(RequestCarDto dto);

    Car setBooked(Long carId);

    Car setUnavailable(Long carId);

    List<Car> findAllByBranchId(Long branchId);
    //Esht mir qe te gjitha me poshte te jene ne nje Metode te vetme
//    Car findByName(String name);
//    Car findByBrand(String brand);
//    Car findByModel(String model);
//    Car findByYearOfManufacture(String yearOfManufacture);
//    Car findByBodyType(String bodyType);
//    Car findByFuelType(String fuelType);
//    Car findByMileage(Long mileage);

}
