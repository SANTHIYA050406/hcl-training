
package com.vehicle_service.vehicle_service.vehicle.entity;

import com.vehicle_service.vehicle_service.customer.entity.Customer;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "vehicles")
@Getter
@Setter
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vehicle_id")
    private Long vehicleId;

    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @Column(name = "registration_number", nullable = false, unique = true)
    private String registrationNumber;

    private String brand;

    private String model;

    @Column(name = "manufacturing_year")
    private Integer manufacturingYear;
}
