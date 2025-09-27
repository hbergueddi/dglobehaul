package com.geniescale.dglobehaul.repository;


import com.geniescale.dglobehaul.model.VehicleMileageLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface VehicleMileageLogRepository extends JpaRepository<VehicleMileageLog, Integer>, JpaSpecificationExecutor<VehicleMileageLog> {
}
