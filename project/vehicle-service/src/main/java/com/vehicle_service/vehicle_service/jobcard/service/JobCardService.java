
package com.vehicle_service.vehicle_service.jobcard.service;

import com.vehicle_service.vehicle_service.jobcard.dto.JobCardRequest;
import com.vehicle_service.vehicle_service.jobcard.dto.JobCardUpdateRequest;
import com.vehicle_service.vehicle_service.jobcard.entity.JobCard;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface JobCardService {

    JobCard createJobCard(JobCardRequest request);

    Page<JobCard> getAllJobCards(Pageable pageable);

    JobCard getJobCardById(Long id);

    JobCard updateJobCard(Long id, JobCardUpdateRequest request);

    void deleteJobCard(Long id);
}
