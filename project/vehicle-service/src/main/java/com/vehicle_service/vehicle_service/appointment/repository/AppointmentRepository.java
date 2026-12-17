
package com.vehicle_service.vehicle_service.appointment.repository;

import com.vehicle_service.vehicle_service.appointment.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

}
