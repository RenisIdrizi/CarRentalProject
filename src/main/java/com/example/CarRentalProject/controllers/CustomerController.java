package com.example.CarRentalProject.controllers;


import com.example.CarRentalProject.entities.Customer;
import com.example.CarRentalProject.services.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/customer")
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping("/create")
    public Customer create(@RequestBody Customer customer) {
        return customerService.create(customer);
    }

    @PutMapping("/update/{id}")
    public Customer update(@PathVariable Long id, @RequestBody Customer updatedCustomer) {
        Customer customer = customerService.update(updatedCustomer);
        return customerService.update(customer);
    }

    @GetMapping("/findByEmail")
    public ResponseEntity<Customer> findCustomerByEmail(@RequestParam String email) {
        Customer customer = customerService.findCustomerByEmail(email);
        return ResponseEntity.ok(customer);
    }


}