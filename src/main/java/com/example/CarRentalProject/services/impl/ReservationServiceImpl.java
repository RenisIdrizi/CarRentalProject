package com.example.CarRentalProject.services.impl;

import com.example.CarRentalProject.StaticData.ReservationStatus;
import com.example.CarRentalProject.StaticData.Status;
import com.example.CarRentalProject.dtos.ReservationDto;
import com.example.CarRentalProject.entities.Car;
import com.example.CarRentalProject.entities.Reservation;
import com.example.CarRentalProject.repositories.BranchRepository;
import com.example.CarRentalProject.repositories.CarRepository;
import com.example.CarRentalProject.repositories.CustomerRepository;
import com.example.CarRentalProject.repositories.ReservationRepository;
import com.example.CarRentalProject.services.ReservationService;
import com.example.CarRentalProject.utilities.EmployeeUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class ReservationServiceImpl implements ReservationService {

    private final CarRepository carRepository;
    private final BranchRepository branchRepository;
    private final ReservationRepository reservationRepository;
    private final CustomerRepository customerRepository;
    private final EmployeeUtils employeeUtils;


    @Override
    public Reservation create(ReservationDto reservationDto) {
        if (!carRepository.existsById(reservationDto.getCarId())) {
            throw new RuntimeException("Car with ID" + reservationDto.getCarId() + " don't exists");
        } else if (!branchRepository.existsById(reservationDto.getReturnBranchId())) {
            throw new RuntimeException("Branch with id: " + reservationDto.getReturnBranchId() + " does not exists");
        } else if (!customerRepository.existsById(reservationDto.getClientId())) {
            throw new RuntimeException("Customer with id: " + reservationDto.getClientId() + " does not exists");
        } else if (!isCarAvailable(reservationDto.getCarId(), reservationDto.getDateFrom(), reservationDto.getDateTo())){
            throw new RuntimeException("Car with id: " + reservationDto.getCarId() + " is not available for the selected dates");
        } else {
            Reservation reservation = new Reservation();
            reservation.setDateFrom(reservationDto.getDateFrom());
            reservation.setDateTo(reservationDto.getDateTo());
            reservation.setDateOfBooking(LocalDate.now());
            reservation.setReturnBranch(branchRepository.findById(reservationDto.getReturnBranchId()).get());
            reservation.setClient(customerRepository.findById(reservationDto.getClientId()).get());
            reservation.setEmployee(employeeUtils.findLoggedEmployee());
            Car car = carRepository.findById(reservationDto.getCarId()).get();
            reservation.setCar(car);
            long days = ChronoUnit.DAYS.between(reservationDto.getDateFrom(), reservationDto.getDateTo());
            Double amount = days * car.getPricePerDay();
            reservation.setAmount(amount);

            /**   TESTING PURPOSES OF Amount Value   **/
            //System.out.println("Persisted Amount: " + amount);
            // Reservation saved = reservationRepository.save(reservation);
            //System.out.println("Persisted Amount: " + saved.getAmount());


            reservation.setBranchOfLoan(car.getBranch());
            reservation.setStatus(ReservationStatus.PENDING);
            return reservationRepository.save(reservation);

        }


    }

    @Override
    public Reservation changeStatus(Long id, ReservationStatus newStatus) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));
        switch (reservation.getStatus()) {
            case PENDING:
                if (newStatus != ReservationStatus.ACTIVE && newStatus != ReservationStatus.CANCELLED) {
                    throw new RuntimeException("From PENDING, you can go to ACTIVE OR CANCELLED");
                }
                break;
            case ACTIVE:
                if (newStatus != ReservationStatus.COMPLETED ) {
                    throw new RuntimeException("From ACTIVE you can go to COMPLETED");
                }
                break;
            default:
                throw new RuntimeException("You can't change the current status: " + reservation.getStatus());
        }
        reservation.setStatus(newStatus);
        return reservationRepository.save(reservation);
    }

    @Override
    public List<Reservation> getAllReservation() {
        return reservationRepository.findAll();
    }

    @Override
    public List<Reservation> getReservationByCustomer(String email) {
        return reservationRepository.findAllByClient_Email(email);
    }

    @Override
    public Reservation updateReservation(Long id, Reservation updatereservation) {
        Reservation exists = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation with Id " + id + " not exists"));
        Car selectedCar = updatereservation.getCar();
        if (selectedCar.getStatus() == Status.UNAVAILABLE) {
            throw new RuntimeException("The car is currently unavailable");
        }else if(selectedCar.getStatus() == Status.AVAILABLE) {
            throw new RuntimeException("The car is available");
        }
        exists.setDateFrom(updatereservation.getDateFrom());
        exists.setDateTo(updatereservation.getDateTo());
        exists.setAmount(updatereservation.getAmount());
        exists.setBranchOfLoan(updatereservation.getBranchOfLoan());
        exists.setReturnBranch(updatereservation.getReturnBranch());
        exists.setCar(selectedCar);
        exists.setClient(updatereservation.getClient());
        return reservationRepository.save(exists);
    }

    @Override
    public Reservation findById(Long reservationId) {
        return reservationRepository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("Reservation with id: " + reservationId + " does not exists"));
    }

    @Override
    public void save(Reservation reservation) {
        reservationRepository.save(reservation);

//        Reservation saved = reservationRepository.save(reservation);
//        System.out.println("Saved amount: " + saved.getAmount());
    }

    private boolean isCarAvailable(Long carId, LocalDate dateFrom, LocalDate dateTo) {
        List<Reservation> reservations = reservationRepository.findAvailbCars(carId, ReservationStatus.PENDING, dateFrom, dateTo);
        return reservations.isEmpty();
    }
}