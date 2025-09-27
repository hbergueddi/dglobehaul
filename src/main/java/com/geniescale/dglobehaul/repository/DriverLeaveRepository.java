package com.geniescale.dglobehaul.repository;

import com.geniescale.dglobehaul.model.DriverLeave;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface DriverLeaveRepository extends JpaRepository<DriverLeave, Integer> , JpaSpecificationExecutor<DriverLeave> {
}
