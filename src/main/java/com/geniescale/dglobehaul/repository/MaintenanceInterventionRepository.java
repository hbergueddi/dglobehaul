package com.geniescale.dglobehaul.repository;


import com.geniescale.dglobehaul.model.MaintenanceIntervention;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface MaintenanceInterventionRepository extends JpaRepository<MaintenanceIntervention, Integer>, JpaSpecificationExecutor<MaintenanceIntervention> {
}
