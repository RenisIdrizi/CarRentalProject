package com.example.CarRentalProject.controllers;

import com.example.CarRentalProject.dtos.RequestCarDto;
import com.example.CarRentalProject.entities.Car;
import com.example.CarRentalProject.services.CarService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/car")
public class CarController {

    private final CarService carService;

    @GetMapping("/all")
    public ResponseEntity<List<Car>> findAll() {
        List<Car> cars = carService.findAll();
        if (cars.isEmpty()) {
            return ResponseEntity.status(405).body(cars);
        } else {

            return ResponseEntity.ok(cars);
        }

    }

    @PostMapping("/create")
    public Car create(@RequestBody RequestCarDto dto) {
        return carService.create(dto);
    }

    @GetMapping("/byId/{id}")
    public Car findById(@PathVariable Long id) {
        return carService.findById(id);
    }

    @PutMapping("/{carId}/book")
    public Car setCarBooked(@PathVariable Long carId) {
        return carService.setBooked(carId);
    }
    /**    "http://localhost:8080/car/1/update" need to be provided carId and branchId**/
    @PutMapping("/{carId}/update")
    public ResponseEntity<Car> update(@PathVariable Long carId, @RequestBody RequestCarDto dto) {
        Car updatedCar = carService.update( dto);
        return ResponseEntity.ok(updatedCar);
    }
    /** KA PROBLEM NE POSTMAN SEPSE NXJER LISTEN VETEM ME 1 MAKIN NGA 1 BRANCH QE KA 2 MAKINA **/
    @GetMapping("/byBranchId/{branchId}")
    public ResponseEntity<List<Car>> findAllByBranchId(@PathVariable Long branchId){
        List<Car> cars =carService.findAllByBranchId(branchId);
        return ResponseEntity.ok(cars);
    }

    @PutMapping("/{carId}/Unavailable")
    public Car setUnavailable(@PathVariable Long carId) {
        return carService.setUnavailable(carId);

    }
}