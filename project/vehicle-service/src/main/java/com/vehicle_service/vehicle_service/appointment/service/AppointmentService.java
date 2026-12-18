
package com.vehicle_service.vehicle_service.appointment.service;

import com.vehicle_service.vehicle_service.appointment.entity.Appointment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface AppointmentService {

    Appointment createAppointment(Appointment appointment);

    Page<Appointment> getAllAppointments(Pageable pageable);

    Appointment getAppointmentById(Long id);

    Appointment updateAppointment(Long id, Appointment appointment);

    void deleteAppointment(Long id);
}
