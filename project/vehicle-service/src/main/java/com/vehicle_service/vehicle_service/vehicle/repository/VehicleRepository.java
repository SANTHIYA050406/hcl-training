
package com.vehicle_service.vehicle_service.vehicle.repository;

import com.vehicle_service.vehicle_service.vehicle.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

}
