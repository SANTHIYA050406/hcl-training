
package com.vehicle_service.vehicle_service.jobcard.dto;

import com.vehicle_service.vehicle_service.jobcard.entity.JobCardStatus;

import jakarta.validation.constraints.Positive;

public class JobCardUpdateRequest {

    @Positive(message = "Advisor ID must be positive")
    private Long advisorId;

    @Positive(message = "Technician ID must be positive")
    private Long technicianId;

    private JobCardStatus jobStatus;

    public Long getAdvisorId() {
        return advisorId;
    }

    public void setAdvisorId(Long advisorId) {
        this.advisorId = advisorId;
    }

    public Long getTechnicianId() {
        return technicianId;
    }

    public void setTechnicianId(Long technicianId) {
        this.technicianId = technicianId;
    }

    public JobCardStatus getJobStatus() {
        return jobStatus;
    }

    public void setJobStatus(JobCardStatus jobStatus) {
        this.jobStatus = jobStatus;
    }
}

