
package com.vehicle_service.vehicle_service.customer.repository;

import com.vehicle_service.vehicle_service.customer.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

}
