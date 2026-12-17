package com.vehicle_service.vehicle_service.jobcard.repository;

import com.vehicle_service.vehicle_service.jobcard.entity.JobCard;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JobCardRepository extends JpaRepository<JobCard, Long> {

    Optional<JobCard> findByAppointment_AppointmentId(Long appointmentId);

    boolean existsByAppointment_AppointmentId(Long appointmentId);
}