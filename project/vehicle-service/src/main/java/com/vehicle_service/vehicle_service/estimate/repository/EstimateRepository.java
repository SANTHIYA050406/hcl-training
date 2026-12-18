package com.vehicle_service.vehicle_service.estimate.repository;

import com.vehicle_service.vehicle_service.estimate.entity.Estimate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EstimateRepository extends JpaRepository<Estimate, Long> {

    boolean existsByJobCardId(Long jobCardId);

    Optional<Estimate> findByJobCardId(Long jobCardId);
}