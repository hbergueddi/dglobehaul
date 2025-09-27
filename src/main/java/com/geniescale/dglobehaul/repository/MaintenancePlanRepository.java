package com.geniescale.dglobehaul.repository;


import com.geniescale.dglobehaul.model.MaintenancePlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface MaintenancePlanRepository extends JpaRepository<MaintenancePlan, Integer>, JpaSpecificationExecutor<MaintenancePlan> {
}
