package com.geniescale.dglobehaul.repository;


import com.geniescale.dglobehaul.model.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface LocationRepository extends JpaRepository<Location, Integer> , JpaSpecificationExecutor<Location> {
}
