
package com.vehicle_service.vehicle_service.vehicle.service;

import com.vehicle_service.vehicle_service.vehicle.entity.Vehicle;
import java.util.List;
import java.util.Optional;

public interface VehicleService {

    Vehicle createVehicle(Vehicle vehicle);

    List<Vehicle> getAllVehicles();

    Optional<Vehicle> getVehicleById(Long vehicleId);

    Vehicle updateVehicle(Long vehicleId, Vehicle vehicle);

    void deleteVehicle(Long vehicleId);
}
