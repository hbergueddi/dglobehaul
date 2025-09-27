package com.geniescale.dglobehaul.repository;


import com.geniescale.dglobehaul.model.VehicleDoc;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VehicleDocRepository extends JpaRepository<VehicleDoc, Integer> {

    List<VehicleDoc> findAllByVehicleId(Integer vehicleId);
}
