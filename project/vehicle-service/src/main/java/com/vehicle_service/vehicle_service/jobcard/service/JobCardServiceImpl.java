
package com.vehicle_service.vehicle_service.jobcard.service;

import com.vehicle_service.vehicle_service.appointment.entity.Appointment;
import com.vehicle_service.vehicle_service.appointment.repository.AppointmentRepository;
import com.vehicle_service.vehicle_service.employee.entity.Employee;
import com.vehicle_service.vehicle_service.employee.repository.EmployeeRepository;
import com.vehicle_service.vehicle_service.jobcard.dto.JobCardRequest;
import com.vehicle_service.vehicle_service.jobcard.dto.JobCardUpdateRequest;
import com.vehicle_service.vehicle_service.jobcard.entity.JobCard;
import com.vehicle_service.vehicle_service.jobcard.entity.JobCardStatus;
import com.vehicle_service.vehicle_service.jobcard.repository.JobCardRepository;
import com.vehicle_service.vehicle_service.vehicle.entity.Vehicle;
import com.vehicle_service.vehicle_service.vehicle.repository.VehicleRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class JobCardServiceImpl implements JobCardService {

    private final JobCardRepository jobCardRepository;
    private final AppointmentRepository appointmentRepository;
    private final EmployeeRepository employeeRepository;
    private final VehicleRepository vehicleRepository;

    public JobCardServiceImpl(
            JobCardRepository jobCardRepository,
            AppointmentRepository appointmentRepository,
            EmployeeRepository employeeRepository,
            VehicleRepository vehicleRepository) {

        this.jobCardRepository = jobCardRepository;
        this.appointmentRepository = appointmentRepository;
        this.employeeRepository = employeeRepository;
        this.vehicleRepository = vehicleRepository;
    }

    // Create Job Card
    @Override
    public JobCard createJobCard(JobCardRequest request) {

        Appointment appointment = appointmentRepository.findById(
                request.getAppointmentId()
        ).orElseThrow(() ->
                new IllegalArgumentException("Appointment not found"));

        if (jobCardRepository.existsByAppointment_AppointmentId(
                request.getAppointmentId())) {

            throw new IllegalArgumentException(
                    "A Job Card already exists for this appointment");
        }

        Vehicle vehicle = vehicleRepository.findById(
                request.getVehicleId()
        ).orElseThrow(() ->
                new IllegalArgumentException("Vehicle not found"));

        if (!vehicle.getVehicleId().equals(
                appointment.getVehicle().getVehicleId())) {

            throw new IllegalArgumentException(
                    "Selected vehicle does not belong to this appointment");
        }

        Employee advisor = validateEmployee(
                request.getAdvisorId(),
                "SERVICE_ADVISOR"
        );

        Employee technician = null;

        if (request.getTechnicianId() != null) {
            technician = validateEmployee(
                    request.getTechnicianId(),
                    "TECHNICIAN"
            );
        }

        JobCard jobCard = new JobCard();

        jobCard.setAppointment(appointment);
        jobCard.setVehicle(vehicle);
        jobCard.setAdvisor(advisor);
        jobCard.setTechnician(technician);
        jobCard.setOpeningDate(LocalDateTime.now());
        jobCard.setJobStatus(JobCardStatus.OPEN);

        return jobCardRepository.save(jobCard);
    }

    // Get all Job Cards
    @Override
    @Transactional(readOnly = true)
    public Page<JobCard> getAllJobCards(Pageable pageable) {
        return jobCardRepository.findAll(pageable);
    }

    // Get Job Card by ID
    @Override
    @Transactional(readOnly = true)
    public JobCard getJobCardById(Long id) {

        return jobCardRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Job Card not found"));
    }

    // Update Job Card
    @Override
    public JobCard updateJobCard(
            Long id,
            JobCardUpdateRequest request) {

        JobCard existingJobCard = getJobCardById(id);

        if (existingJobCard.getJobStatus() == JobCardStatus.COMPLETED
                || existingJobCard.getJobStatus() == JobCardStatus.CANCELLED) {

            throw new IllegalArgumentException(
                    "Completed or cancelled Job Cards cannot be updated");
        }

        if (request.getAdvisorId() == null
                && request.getTechnicianId() == null
                && request.getJobStatus() == null) {

            throw new IllegalArgumentException(
                    "At least one field must be provided for update");
        }

        if (request.getAdvisorId() != null) {

            Employee advisor = validateEmployee(
                    request.getAdvisorId(),
                    "SERVICE_ADVISOR"
            );

            existingJobCard.setAdvisor(advisor);
        }

        if (request.getTechnicianId() != null) {

            Employee technician = validateEmployee(
                    request.getTechnicianId(),
                    "TECHNICIAN"
            );

            existingJobCard.setTechnician(technician);
        }

        if (request.getJobStatus() != null) {

            JobCardStatus newStatus = request.getJobStatus();

            if (newStatus == JobCardStatus.COMPLETED) {
                existingJobCard.setClosingDate(LocalDateTime.now());
            }

            existingJobCard.setJobStatus(newStatus);
        }

        return jobCardRepository.save(existingJobCard);
    }

    // Delete Job Card
    @Override
    public void deleteJobCard(Long id) {

        JobCard existingJobCard = getJobCardById(id);

        if (existingJobCard.getJobStatus() == JobCardStatus.IN_PROGRESS
                || existingJobCard.getJobStatus() == JobCardStatus.COMPLETED) {

            throw new IllegalArgumentException(
                    "Job Cards that have started or completed cannot be deleted");
        }

        jobCardRepository.delete(existingJobCard);
    }

    // Validate employee role and active status
    private Employee validateEmployee(
            Long employeeId,
            String requiredRole) {

        if (employeeId == null) {
            throw new IllegalArgumentException(
                    requiredRole + " ID is required");
        }

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Employee not found"));

        if (!Boolean.TRUE.equals(employee.getIsActive())) {
            throw new IllegalArgumentException(
                    "Employee is inactive and cannot be assigned");
        }

        if (!requiredRole.equalsIgnoreCase(employee.getRole())) {
            throw new IllegalArgumentException(
                    "Employee must have the role: " + requiredRole);
        }

        return employee;
    }
}
