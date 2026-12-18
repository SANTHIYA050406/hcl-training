package com.vehicle_service.vehicle_service.estimate.repository;

import com.vehicle_service.vehicle_service.estimate.entity.EstimateItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstimateItemRepository extends JpaRepository<EstimateItem, Long> {
}