
package com.vehicle_service.vehicle_service.customer.service;

import com.vehicle_service.vehicle_service.customer.entity.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

public interface CustomerService {

    Customer createCustomer(Customer customer);

    Page<Customer> getAllCustomers(Pageable pageable);

    Optional<Customer> getCustomerById(Long customerId);

    Customer updateCustomer(Long customerId, Customer customer);

    void deleteCustomer(Long customerId);
}
