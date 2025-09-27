package com.geniescale.dglobehaul.repository;


import com.geniescale.dglobehaul.model.FuelConsumption;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface FuelConsumptionRepository extends JpaRepository<FuelConsumption, Integer>, JpaSpecificationExecutor<FuelConsumption> {
}
