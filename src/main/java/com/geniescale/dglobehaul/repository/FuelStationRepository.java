package com.geniescale.dglobehaul.repository;


import com.geniescale.dglobehaul.model.FuelStation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface FuelStationRepository extends JpaRepository<FuelStation, Integer> , JpaSpecificationExecutor<FuelStation> {
}
