
package com.vehicle_service.vehicle_service.jobcard.controller;

import com.vehicle_service.vehicle_service.jobcard.dto.JobCardRequest;
import com.vehicle_service.vehicle_service.jobcard.dto.JobCardUpdateRequest;
import com.vehicle_service.vehicle_service.jobcard.entity.JobCard;
import com.vehicle_service.vehicle_service.jobcard.service.JobCardService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/job-cards")
public class JobCardController {

    private final JobCardService jobCardService;

    public JobCardController(JobCardService jobCardService) {
        this.jobCardService = jobCardService;
    }

    // Create Job Card
    @PostMapping
    public JobCard createJobCard(
            @Valid @RequestBody JobCardRequest request) {

        return jobCardService.createJobCard(request);
    }

    // Get all Job Cards
    @GetMapping
    public ResponseEntity<Page<JobCard>> getAllJobCards(
            Pageable pageable) {

        return ResponseEntity.ok(
                jobCardService.getAllJobCards(pageable)
        );
    }

    // Get Job Card by ID
    @GetMapping("/{id}")
    public JobCard getJobCardById(@PathVariable Long id) {
        return jobCardService.getJobCardById(id);
    }

    // Update Job Card
    @PutMapping("/{id}")
    public JobCard updateJobCard(
            @PathVariable Long id,
            @Valid @RequestBody JobCardUpdateRequest request) {

        return jobCardService.updateJobCard(id, request);
    }

    // Delete Job Card
    @DeleteMapping("/{id}")
    public String deleteJobCard(@PathVariable Long id) {

        jobCardService.deleteJobCard(id);

        return "Job Card deleted successfully";
    }
}
