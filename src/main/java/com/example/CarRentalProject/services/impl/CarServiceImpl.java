package com.example.CarRentalProject.services.impl;

import com.example.CarRentalProject.StaticData.Status;
import com.example.CarRentalProject.dtos.RequestCarDto;
import com.example.CarRentalProject.entities.Branch;
import com.example.CarRentalProject.entities.Car;
import com.example.CarRentalProject.repositories.BranchRepository;
import com.example.CarRentalProject.repositories.CarRepository;
import com.example.CarRentalProject.services.CarService;
import lombok.Data;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@Data
@ConfigurationProperties(prefix="rental")  // This annotation is used to bind the properties from application.properties file to this class only if needed
public class CarServiceImpl implements CarService {
    @Autowired
    private CarRepository carRepository;
    @Autowired
    private BranchRepository branchRepository;


    //CRUD Operations for Car Entity
    @Override
    public List<Car> findAll() {
        return carRepository.findAll();
    }

    @Override
    public Car findById(Long id) {
        return carRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Car not found with id: " + id));
    }



    @Override
    public Car create(RequestCarDto newCar) {
        Car car=RequestCarDto.toEntity(newCar);
        car.setStatus(Status.AVAILABLE);
        Branch branch = getBranchById(newCar.getBranchId());
        car.setBranch(branch);
        return carRepository.save(car);
    }

    @Override
    public Car update(RequestCarDto dto) {
        if (carRepository.existsById(dto.getCarId())) {
            Car car = carRepository.findById(dto.getCarId()).get();
            RequestCarDto.mapToEntity(dto, car);
            if (!car.getBranch().getId().equals(dto.getBranchId())) {
                Branch branch = getBranchById(dto.getBranchId());
                car.setBranch(branch);
            }
            return carRepository.save(car);
        } else {
            throw new RuntimeException("Car not found with id: " + dto.getCarId());
        }
    }

    @Override
    public Car setBooked(Long carId) {
        Car car = this.findById(carId);
        car.setStatus(Status.BOOKED);
        return carRepository.save(car);
    }

    @Override
    public Car setUnavailable(Long carId) {
        Car car = this.findById(carId);
        car.setStatus(Status.UNAVAILABLE);
        return carRepository.save(car);
    }
    @Override
    public List<Car> findAllByBranchId(Long branchId) {
        return carRepository.findByBranchId(branchId);
    }

    private Branch getBranchById(Long branchId) {
        return branchRepository.findById(branchId).orElseThrow(() -> new RuntimeException
                ("Branch not found with id: " + branchId)
        );
    }

    public Boolean isCarAvailable(Long carId) {
        Car car = this.findById(carId);
        return car.getStatus() == Status.AVAILABLE;
    }
}
