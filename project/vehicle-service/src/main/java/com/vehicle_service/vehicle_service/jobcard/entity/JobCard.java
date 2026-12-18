
package com.vehicle_service.vehicle_service.jobcard.entity;

import com.vehicle_service.vehicle_service.appointment.entity.Appointment;
import com.vehicle_service.vehicle_service.vehicle.entity.Vehicle;
import com.vehicle_service.vehicle_service.employee.entity.Employee;

import jakarta.persistence.*;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(
        name = "job_cards",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_jobcard_appointment",
                        columnNames = "appointment_id"
                )
        }
)
@Getter
@Setter
public class JobCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "job_card_id")
    private Long jobCardId;

    @NotNull(message = "Appointment is required")
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "appointment_id",
            nullable = false,
            unique = true
    )
    private Appointment appointment;

    @NotNull(message = "Vehicle is required")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "vehicle_id", nullable = false)
    private Vehicle vehicle;

    @NotNull(message = "Service advisor is required")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "advisor_id", nullable = false)
    private Employee advisor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "technician_id")
    private Employee technician;

    @NotNull(message = "Opening date is required")
    @Column(
            name = "opening_date",
            nullable = false,
            updatable = false
    )
    private LocalDateTime openingDate;

    @Column(name = "closing_date")
    private LocalDateTime closingDate;

    @NotNull(message = "Job status is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "job_status", nullable = false, length = 30)
    private JobCardStatus jobStatus = JobCardStatus.OPEN;

    // Job Parts relationship
    @OneToMany(mappedBy = "jobCard", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<JobPart> jobParts = new ArrayList<>();

    // Job Labour relationship
    @OneToMany(mappedBy = "jobCard", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<JobLabour> jobLabours = new ArrayList<>();

    // Job Complaints relationship
    @OneToMany(mappedBy = "jobCard", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<JobComplaint> complaints = new ArrayList<>();

    @PrePersist
    protected void onCreate() {
        if (openingDate == null) {
            openingDate = LocalDateTime.now();
        }

        if (jobStatus == null) {
            jobStatus = JobCardStatus.OPEN;
        }
    }

    @AssertTrue(message = "Closing date cannot be before opening date")
    public boolean isValidClosingDate() {
        if (closingDate == null || openingDate == null) {
            return true;
        }

        return !closingDate.isBefore(openingDate);
    }

    @AssertTrue(message = "Completed job cards must have a closing date")
    public boolean isValidCompletedJobCard() {
        if (jobStatus != JobCardStatus.COMPLETED) {
            return true;
        }

        return closingDate != null;
    }
}
