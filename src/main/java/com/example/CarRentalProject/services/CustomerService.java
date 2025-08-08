package com.example.CarRentalProject.services;

import com.example.CarRentalProject.entities.Customer;

public interface CustomerService {
    Customer create(Customer customer);

    Customer update(Customer customer);

    Customer findCustomerByEmail(String email);
}
