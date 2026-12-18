
package com.vehicle_service.vehicle_service.customer.controller;

import com.vehicle_service.vehicle_service.customer.entity.Customer;
import com.vehicle_service.vehicle_service.customer.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    public Customer createCustomer(@Valid @RequestBody Customer customer) {
        return customerService.createCustomer(customer);
    }

    // Get All Customers
    @GetMapping
    public ResponseEntity<Page<Customer>> getAllCustomers(
            Pageable pageable) {

        return ResponseEntity.ok(
                customerService.getAllCustomers(pageable)
        );
    }

    // Get Customer By ID
    @GetMapping("/{id}")
    public Optional<Customer> getCustomerById(@PathVariable Long id) {
        return customerService.getCustomerById(id);
    }

    // Update Customer
    @PutMapping("/{id}")
    public Customer updateCustomer(
            @PathVariable Long id,
         @Valid @RequestBody Customer customer) {
        return customerService.updateCustomer(id, customer);
    }

    // Delete Customer


    @DeleteMapping("/{id}")
    public void deleteCustomer(@PathVariable Long id) {
        customerService.deleteCustomer(id);
    }
}
