package com.example.CarRentalProject.services.impl;

import com.example.CarRentalProject.entities.Customer;
import com.example.CarRentalProject.repositories.CustomerRepository;
import com.example.CarRentalProject.services.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceImpl implements CustomerService {
    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public Customer create(Customer customer) {
        if (customerRepository.existsByEmail(customer.getEmail()))
            throw new RuntimeException(String.format("Customer with email %s exists", customer.getEmail()));
        else {
            return customerRepository.save(customer);
        }
    }

    @Override
    public Customer update(Customer customer) {
        if (customerRepository.existsById(customer.getId())) {
            Customer existingCustomer = customerRepository.findById(customer.getId()).get();
            existingCustomer.setAddress(customer.getAddress() != null ? customer.getAddress() : existingCustomer.getAddress());
            existingCustomer.setLastname(customer.getLastname() != null ? customer.getLastname() : existingCustomer.getLastname());
            existingCustomer.setFirstName(customer.getFirstName() != null ? customer.getFirstName() : existingCustomer.getFirstName());
            return customerRepository.save(existingCustomer);
        } else {
            throw new RuntimeException("Customer not found with id " + customer.getId());
        }
    }

    @Override
    public Customer findCustomerByEmail(String email) {
        return customerRepository.findByEmail(email);
    }


}
