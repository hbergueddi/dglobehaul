package com.geniescale.dglobehaul.repository;


import com.geniescale.dglobehaul.model.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface DriverRepository extends JpaRepository<Driver, Integer> , JpaSpecificationExecutor<Driver> {
}
