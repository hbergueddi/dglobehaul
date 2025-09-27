package com.geniescale.dglobehaul.repository;

import com.geniescale.dglobehaul.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Integer>, JpaSpecificationExecutor<Vehicle> {

    @Query("select v from Vehicle v join  v.vehicleType t where t.id= ?1")
    List<Vehicle> findAllByVehicleTypeId(Integer id);
}
