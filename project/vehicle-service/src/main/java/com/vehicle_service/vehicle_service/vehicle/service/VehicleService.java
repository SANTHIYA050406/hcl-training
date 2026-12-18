
package com.vehicle_service.vehicle_service.vehicle.service;

import com.vehicle_service.vehicle_service.vehicle.entity.Vehicle;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

public interface VehicleService {

    Vehicle createVehicle(Vehicle vehicle);

    Page<Vehicle> getAllVehicles(Pageable pageable);

    Optional<Vehicle> getVehicleById(Long vehicleId);

    Vehicle updateVehicle(Long vehicleId, Vehicle vehicle);

    void deleteVehicle(Long vehicleId);
}
