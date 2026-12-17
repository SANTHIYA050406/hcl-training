
package com.vehicle_service.vehicle_service.jobcard.service;

import com.vehicle_service.vehicle_service.jobcard.dto.JobCardRequest;
import com.vehicle_service.vehicle_service.jobcard.dto.JobCardUpdateRequest;
import com.vehicle_service.vehicle_service.jobcard.entity.JobCard;

import java.util.List;

public interface JobCardService {

    JobCard createJobCard(JobCardRequest request);

    List<JobCard> getAllJobCards();

    JobCard getJobCardById(Long id);

    JobCard updateJobCard(Long id, JobCardUpdateRequest request);

    void deleteJobCard(Long id);
}
